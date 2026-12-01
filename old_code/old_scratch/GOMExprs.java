public class GOMExprs {
    // from matlab

    // opt eigvs
    oPValRe = transpose(osolv.getPVals());
    oPValIm = transpose(osolv.getPValsImag());
    ofem.PVals = oPValRe + 1i*oPValIm;

    // opt postproc
    ofem.lambdasC = 2*pi*c./ofem.PVals;
    ofem.lambdaAll = -2*pi*c./oPValIm; // --> lambdaAll
    ofem.fOAll = c./ofem.lambdaAll;

    // opt norm, mode volume
    lambdaAll = ofem.lambdaAll;
    wO = c./lambdaAll;
    epsE2Str = 'abs(emw.normE)^2*emw.epsrAv*epsilon0_const';
    LV = symFac*mphint2(epsE2Str)       // 'volume','dataset','odset','selection','all','solnum',oModes);
    LVmax = mphmax(epsE2Str)            // 'volume','dataset','odset','selection','all','solnum',oModes);
    // - in new code, remove factor of 2 in 2n
    cpl.Veff = (LV./LVmax)./((lambdaAll(oModes)./(2*n)).^3);   %norm to cubic eff wavelength
    V_numer = LV;
    V_denom = LVmax*(lambdaAll/(2*n))^3;

    // mech norm, zpf
    mPValRe = transpose(msolv.getPVals());
    mPValIm = transpose(msolv.getPValsImag());
    mfem.PVals = mPValRe + 1i*mPValIm;
    mfem.freqs = abs(mPValIm)/(2*pi);

    dispSqInt = mphint2('solid.disp^2');    // 'volume','dataset','mdset','selection',bdom,'solnum','all');
    dispSqMax = mphmax('solid.disp^2');     // 'volume','dataset','mdset','selection',bdom,'solnum','all');
    maxDisp = mphmax('abs(solid.disp)');    // 'volume','dataset','mdset','selection','all','solnum',mModes);
    mfem.meff = symFac*P.rho*(dispSqInt./dispSqMax);
    mfem.xzpf = sqrt(hbar./(2.*mfem.meff.*2.*pi.*mfem.freqs));  // --> xzpf

    // MB
    mDispExpr = 'data2(u*nX + v*nY + w*nZ)';
    oEtExpr = ['Dn2*epsilon0_const*data1( abs(emw.normE)^2 - abs(nx*emw.Ex+ny*emw.Ey+nz*emw.Ez)^2 )'];
    oDnExpr = ['Dn2_1/epsilon0_const*data1( abs(nx*emw.Dx)^2 + abs(ny*emw.Dy)^2 + abs(nz*emw.Dz)^2 )'];
    MB = [mDispExpr,'*(',oEtExpr,'-',oDnExpr,')'];

    // PE
    // strain components, Voigt notation
    S = cell(6,1);
    S{1,1} = 'data2(solid.eXX)';
    S{2,1} = 'data2(solid.eYY)';
    S{3,1} = 'data2(solid.eZZ)';
    S{4,1} = 'data2(2*solid.eYZ)';
    S{5,1} = 'data2(2*solid.eXZ)';
    S{6,1} = 'data2(2*solid.eXY)';

    // electric field components
    Ex2 = 'data1(epsilon0_const*abs(emw.Ex)^2)';
    Ey2 = 'data1(epsilon0_const*abs(emw.Ey)^2)';
    Ez2 = 'data1(epsilon0_const*abs(emw.Ez)^2)';
    Eyz = 'data1(epsilon0_const*real(emw.Ey*conj(emw.Ez)))';
    Exz = 'data1(epsilon0_const*real(emw.Ex*conj(emw.Ez)))';
    Exy = 'data1(epsilon0_const*real(emw.Ex*conj(emw.Ey)))';










}

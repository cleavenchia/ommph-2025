public class matlabsnippets {
    private static void codeFromCalcGOM() {
        // to add below to params

        Params.setParam(model, "mIdx", 1, "Mechanical eigenmode index");
        Params.setParam(model, "oIdx", 1, "Optical eigenmode index");
        Params.setParam(model, "symFac", "2^(xsym+ysym+zsym)", "Total no. of sectors in full structure");
        Params.setParam(model, "Delta_n2", "n^2-1", "n_dia^2 - n_air^2");
        Params.setParam(model, "Delta_n2_1", "1/n^2-1", "1/n_dia^2 - 1/n_air^2");

        // e.g. of adding vars
        String cmpt = "compt";
        model.component(cmpt).variable().create("var1");
        model.component(cmpt).variable("var1")
        .set("Ex", "withsol(osolv, ewfd.Ex, setind(lambda, oIdx))", "E-field, x-compt")
        .set("Ey", "withsol(osolv, ewfd.Ey, setind(lambda, oIdx))", "E-field, y-compt")
        .set("Ez", "withsol(osolv, ewfd.Ez, setind(lambda, oIdx))", "E-field, z-compt")
        .set("Excc", "withsol(osolv, conj(ewfd.Ex), setind(lambda, oIdx))", "E-field, x-compt, complex conjugate")
        .set("Eycc", "withsol(osolv, conj(ewfd.Ey), setind(lambda, oIdx))", "E-field, y-compt, complex conjugate")
        .set("Ezcc", "withsol(osolv, conj(ewfd.Ez), setind(lambda, oIdx))", "E-field, z-compt, complex conjugate")
        .set("epsE2", "root.epsilon0_const*ewfd.epsrAv*abs(ewfd.normE)^2", "eps*|E|^2");

        // optical
        % postprocessing: wavelengths, frequencies, Q
        ofem.lambdasC = 2*pi*c./ofem.PVals;
        ofem.lambdaAll = -2*pi*c./oPValIm;
        ofem.fOAll = c./ofem.lambdaAll;
        ofem.QAll = (-oPValIm)./(2*oPValRe);

        % extract results for high-Q optical modes
        Qcut = 0; % default 1e4
        ofem.hiQSol = find(ofem.QAll>Qcut);
        ofem.lambda = ofem.lambdaAll(ofem.hiQSol);
        ofem.Q = ofem.QAll(ofem.hiQSol);

        // troubleshoot mode volume calc
        // emw --> ewfd
        // instead of normE, use E*.E?
        lambdaAll = ofem.lambdaAll;
        wO = c./lambdaAll;
        epsE2Str = 'abs(emw.normE)^2*emw.epsrAv*epsilon0_const';
        LV = symFac*mphint2(model,epsE2Str,'volume','dataset','odset','selection','all','solnum',oModes);
        LVmax = mphmax(model,epsE2Str,'volume','dataset','odset','selection','all','solnum',oModes);
        cpl.Veff = (LV./LVmax)./((lambdaAll(oModes)./(2*n)).^3);   %norm to cubic eff wavelength

        // TODO: add to vars
        epsE2 = root.epsilon0_const*ewfd.epsrAv*abs(ewfd.normE)^2;
        Vnorm = 4*intopAll(epsE2)/maxopAll(epsE2)/(0.5*ewfd.lambda0/root.n)^3;

        // mech
        extractLocMechModes = 1;
        if extractLocMechModes
            
            maxX = 2*P.a;
            maxY = P.w;
            stepWeight = ['if(((abs(x-',num2str(xc),')<',num2str(maxX),')',...
                            '&&(abs(y)<',num2str(maxY),')',...
                            '),1,0)'];
            totDisp = mphint2(model,'solid.disp','volume',...
                            'dataset','mdset','selection',bdom,'solnum','all');
            locDisp = mphint2(model,[stepWeight,'*solid.disp'],'volume',...
                            'dataset','mdset','selection',bdom,'solnum','all');
            mfem.locRatio = locDisp./totDisp;
            mfem.locInd = find(locDisp./totDisp>0.35);
            mfem.locFreqs = mfem.freqs(mfem.locInd);
        else
            mfem.locRatio = zeros(1,length(mfem.freqs));
            mfem.locFreqs = mfem.freqs;
            mfem.locInd = 1:P.mneigs;
        end

        % effective mass and zero-point displacement
        dispSqInt = mphint2(model,'solid.disp^2','volume','dataset','mdset','selection',bdom,'solnum','all');
        dispSqMax = mphmax(model,'solid.disp^2','volume','dataset','mdset','selection',bdom,'solnum','all');
        mfem.meff = symFac*P.rho*(dispSqInt./dispSqMax);
        mfem.xzpf = sqrt(hbar./(2.*mfem.meff.*2.*pi.*mfem.freqs));

        // TODO: add to vars
        meff = 4*root.rho_d*intopNB(solid.disp^2)/maxopNB(solid.disp^2);
        xzpf = sqrt(hbar_const/(2*meff*solid.omega));

        // MB integrand
        mDispExpr = 'data2(u*nX + v*nY + w*nZ)';
        oEtExpr = ['(',num2str(Dn2),')*epsilon0_const*data1(',...
                    'abs(emw.normE)^2-abs(nx*emw.Ex+ny*emw.Ey+nz*emw.Ez)^2)'];
        oDnExpr = ['(',num2str(Dn2_1),')/epsilon0_const*data1(',...
                    'abs(nx*emw.Dx)^2+abs(ny*emw.Dy)^2+abs(nz*emw.Dz)^2)'];
        MB = [mDispExpr,'*(',oEtExpr,'-',oDnExpr,')'];

    }

    private static void codeFromBrillouinTut() {
        // withsol(sol_opt_p,emw_p.Ex,setind(lambda,i_opt_p))
        //  - sol_opt_p = 'sol2' is solver tag
        //  - emw_p.Ex is expression to be evaluated
        //  - setind(lambda,i_opt_p) applies for eiganvalue solvers, i_opt_p = 1 means expr evaluated for1st eigenvalue

        // cavity_variables\basic_optical
        // likewise for electric displacement field
        model.component("comp1").variable().create("var8");
        model.component("comp1").variable("var8")
        .set("Ep1", "withsol(sol_opt_p,emw_p.Ex,setind(lambda,i_opt_p))", "Electric field (p) - comp. 1")
        .set("Ep2", "withsol(sol_opt_p,emw_p.Ey,setind(lambda,i_opt_p))", "Electric field (p) - comp. 2")
        .set("Ep3", "withsol(sol_opt_p,emw_p.Ez,setind(lambda,i_opt_p))", "Electric field (p) - comp. 3")
        .set("int_norm_energy_s", 
                "epsilon0_const*material.def.epsilonr_iso* (abs(Es1)^2+abs(Es2)^2+abs(Es3)^2)", 
                        "Electric energy normalization integrand (p)")
        .set("norm_p", "intop_opt(int_norm_energy_p)", "Normalization integral (p)")
        .set("we_p", "2*int_norm_energy_p", "Electric energy density (s)")

        // cavity_variables\basic_mechanical
        model.component("comp1").variable().create("var11");
        model.component("comp1").variable("var11")
        .set("meff", "mass_factor*intop_mech(rhoeff)/dispmax^2", "effective mass per unit length")
        .set("keff", "meff*solid.omega^2", "effective stiffness per unit length")
        .set("dispmax", "maxop_mech(disptot)", "max. displaceent")
        .set("disptot", "sqrt(disptot2)", "total displacement")
        .set("disptot2", "abs(u)^2+abs(v)^2+abs(w)^2", "total displacement square")
        .set("xzpf", "sqrt(hbar_const/(2*meff*solid.omega)/Lwg)", "zero-point fluctuation")
        .set("rhoeff", "material.def.rho*(abs(u)^2+abs(v)^2+abs(w)^2)", 
        "material.def.rho*withsol('sol2',(abs(u)^2+abs(v)^2+abs(w)^2)/maxop1(abs(u)^2+abs(v)^2+abs(w)^2),setind(lambda,i_mech))");
        // to check above line: rho*(|u|^2 + |v|^2 + |w|^2)

        //
        
        .set("Dn2", "conj(Ds1*nx + Ds2*ny) * (Dp1*nx + Dp2*ny)", "conj(Dn_s)*Dn_p (normal D)");
        .set("Et2", "conj(Es3)*Ep3 + conj(Es1*tx + Es2*ty) * (Ep1*tx + Ep2*ty)", "conj(Et_s)*Et_p (tangential E)");
        .set("deps", "down(material.def.epsilonr_iso)-up(material.def.epsilonr_iso)", "relative permeability difference");
        .set("deps_inv", "down(1/material.def.epsilonr_iso)-up(1/material.def.epsilonr_iso)", "relative inverse permeability difference");
        .set("MB_int_nor", "-1/epsilon0_const*deps_inv*Dn2", "MB integrand - normal D contribution");
        .set("MB_int_tan", "epsilon0_const*deps*Et2", "MB integrand - tangential E contribution");
        .set("MB_int", "(MB_int_tan+MB_int_nor)", "MB integrand");
        .set("fMB_density", "1/sqrt(abs(Popt_s*Popt_p))*MB_int", "MB force density - [N/W/m^2]");
        .set("fMB_z_density", "1/sqrt(abs(Popt_s*Popt_p))*epsilon0_const*deps*conj(Es3)*Ep3", "MB force density, z-comp.- [N/W/m^2]");
        .set("fMB_t_density", "1/sqrt(abs(Popt_s*Popt_p))*epsilon0_const*deps*(conj(Es1*tx + Es2*ty) * (Ep1*tx + Ep2*ty))", "MB force density, transverse-comp.- [N/W/m^2]");
        .set("fMB_n_density", "1/sqrt(abs(Popt_s*Popt_p))*MB_int_nor", "MB force density, normal-comp.- [N/W/m^2]");
    


    }
}

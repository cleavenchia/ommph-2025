import java.util.*;

import com.comsol.model.*;
import com.comsol.model.util.*;

public class Variables {
    public static void addVars(Model model) {
        String cmpt = model.param().get("comptName");
        String vars = "vars";

        // opt mode volume
        model.component(cmpt).variable().create(vars);
        model.component(cmpt).variable(vars)
            .set("epsE2", "epsilon0_const*material.def.epsilonr_iso*abs(ewfd.normE)^2", "eps*|E|^2")
            .set("Vl", "(ewfd.lambda0/n)^3")
            .set("Vnorm", "symFac*intopAll(epsE2)/maxopAll(epsE2)/Vl", "mode volume, normalized");
        
        // mech mode volume, zpf
        model.component(cmpt).variable(vars)
        .set("uMaxAbs", "maxopNB(abs(solid.disp))", "Max displacement max(abs(u))")
        .set("uSq", "solid.disp^2", "Squared displacement u^2")
        .set("meff", "symFac*rho_d*intopNB(uSq)/maxopNB(uSq)", "Effective mass")
        .set("xzpf", "sqrt(hbar_const/(2*meff*solid.omega))", "Zero-point mechanical displacement");

    }

    public static void addVarsGOM(Model model) {
        // add variables for OM coupling calc
        String cmpt = model.param().get("comptName");
        String vars = "vars";

        

        // Electric D-field
        SymbMat D = new SymbMat(3,1);
        D.withVector("ewfd.Dx", "ewfd.Dy", "ewfd.Dz");
        
        // normal vector
        SymbMat nvec = new SymbMat(3,1);
        nvec.withVector("nx", "ny", "nz");

        // displacement vector
        SymbMat u = new SymbMat(3,1);
        u.withVector("u", "v", "w");

        // normalization factors
        SymbExp mNorm = new SymbExp("xzpf/uMaxAbs");
        SymbExp oNorm = new SymbExp("intopAll(epsE2)");
        model.component(cmpt).variable(vars)
        .set("mNorm", mNorm.getString(), "Mech normalization: xzpf/max(abs(u))")
        .set("oNorm", oNorm.getString(), "Opt normalization: intopAll(epsE2)");
        
        // prefactor
        SymbExp oPreMB = new SymbExp("-0.5*ewfd.omega");
        model.component(cmpt).variable(vars)
        .set("oPreMB", oPreMB.getString(), "Opt prefactor for MB: -0.5*omega_o");

        // MB: u dot n
        SymbMat uDotnM = u.vecDot(nvec);
        SymbExp uDotn = new SymbExp(uDotnM.getString());

        // MB: \Delta\eps * E_//^2
        SymbExp epsEt = new SymbExp("Delta_n2 * epsilon0_const " + 
                                    "* ( abs(ewfd.normE)^2 " + 
                                        "- abs(nx*ewfd.Ex+ny*ewfd.Ey+nz*ewfd.Ez)^2 )");

        // MB: (\Delta\eps)^-1 * D_perp^2
        SymbExp invepsDn = new SymbExp("Delta_n2_1 / epsilon0_const " + 
                                        "* ( abs(nx*ewfd.Dx+ny*ewfd.Dy+nz*ewfd.Dz)^2 )");
        model.component(cmpt).variable(vars)
        .set("uDotn", uDotn.getString(), "Mech term for MB: u dot n")
        .set("epsEt", epsEt.getString(), "Opt term for MB: D_n2 * eps0 * E_//^2")
        .set("invepsDn", invepsDn.getString(), "Opt term for MB: D_invn2 / eps0 * D_perp^2");

        // total MB - in results node

        // PE: prefactor
        SymbExp oPrePE = new SymbExp("0.5*ewfd.omega*epsilon0_const*n^4");
        model.component(cmpt).variable(vars)
        .set("oPrePE", oPrePE.getString(), "Prefactor for PE: 0.5*omega_o*eps_0*n^4");

        // PE: strain tensor, Voigt notation
        String[][] eij = new String[6][1];
        eij[0][0] = "solid.eXX";
        eij[1][0] = "solid.eYY";
        eij[2][0] = "solid.eZZ";
        eij[3][0] = "2*solid.eYZ";
        eij[4][0] = "2*solid.eXZ";
        eij[5][0] = "2*solid.eXY";
        SymbMat SVo = new SymbMat(eij);

        // PE: PE matrix
        // TODO: to call from material
        String[][] Pstr = { {"P11", "P12", "P13", "0", "0", "0"}, 
                            {"P12", "P11", "P13", "0", "0", "0"}, 
                            {"P13", "P13", "P33", "0", "0", "0"}, 
                            {"0", "0", "0", "P44", "0", "0"}, 
                            {"0", "0", "0", "0", "P44", "0"}, 
                            {"0", "0", "0", "0", "0", "P66"}};
        SymbMat PVo = new SymbMat(Pstr);

        SymbMat PSVo = PVo.times(SVo,true).encap("data2");
        // PSVo.show();
        // System.out.println("");

        String[][] PSdat = PSVo.getData();
        // add to variables as PS1 to 6
        for (int i=0; i<6; i++) {
            String PSname = "PS"+i;
            model.component(cmpt).variable(vars)
            .set(PSname, PSdat[i][0], "PS term: 0,1,2,3,4,5 for xx,yy,zz,yz,xz,xy components");
        }


        
    }


    

    // public static String exprWithsol(String expr, String physics) {
    //     // physics = "o" for optical or "m" for mechanical
    //     String outExpr = "withsol(";
    //     outExpr += physics + "solv, ";
    //     outExpr += expr + ", ";
    //     outExpr += "setind(lambda, " + physics + "Idx)";
    //     outExpr += ")";
    //     return outExpr;
    // }

    // public static String opBrac(String op, String expr) {
    //     // add operator brackets, e.g. data1(expr)
    //     // op = "" for output = (expr)
    //     String outExpr = op + "(" + expr + ")";
    //     return outExpr;
    // }

    
    
    public static void prepExprs() {
        // E-field
        SymbMat E = new SymbMat(3,1);
        E.withVector("ewfd.Ex", "ewfd.Ey", "ewfd.Ez");
        E.show();

        // E-field, complex conjugate
        // SymbMat Ec = new SymbMat(3,1);
        // Ec.withVector("conj(ewfd.Ex)", "conj(ewfd.Ey)", "conj(ewfd.Ez)");
        SymbMat Ec = E.encap("conj");
        Ec.show();

        // Electric D-field
        SymbMat D = new SymbMat(3,1);
        D.withVector("ewfd.Dx", "ewfd.Dy", "ewfd.Dz");
        D.show();

        // Electric D-field, complex conjugate
        // SymbMat Dc = new SymbMat(3,1);
        // Dc.withVector("conj(ewfd.Dx)", "conj(ewfd.Dy)", "conj(ewfd.Dz)");
        // Dc.show();
        
        // normal vector
        SymbMat nvec = new SymbMat(3,1);
        nvec.withVector("nx", "ny", "nz");
        nvec.show();

        // displacement vector
        SymbMat u = new SymbMat(3,1);
        u.withVector("u", "v", "w");
        u.show();

        // MB, PE integrals
        // - group terms into optical, mechanical
        // - define in variables node
        // - indexing taken care of in join dataset
        // - at global eval node, encap with data1(), data2()
        // TODO: sgnCpl

        // normalization factors
        SymbExp mNorm = new SymbExp("xzpf/uMaxAbs");
        SymbExp oNorm = new SymbExp("intopAll(epsE2)");
        
        // prefactor
        SymbExp oPreMB = new SymbExp("-0.5*ewfd.omega");

        // MB: u dot n
        SymbMat uDotnM = u.vecDot(nvec);
        SymbExp uDotn = new SymbExp(uDotnM.getString());

        // MB: \Delta\eps * E_//^2
        SymbExp epsEt = new SymbExp("Delta_n2 * epsilon0_const " + 
                                    "* ( abs(ewfd.normE)^2 " + 
                                        "- abs(nx*ewfd.Ex+ny*ewfd.Ey+nz*ewfd.Ez)^2 )");

        // MB: (\Delta\eps)^-1 * D_perp^2
        SymbExp invepsDn = new SymbExp("Delta_n2_1 / epsilon0_const " + 
                                        "* ( abs(nx*ewfd.Dx+ny*ewfd.Dy+nz*ewfd.Dz)^2 )");
        
        // total MB
        SymbExp mTermMB = mNorm.times(uDotn).brac("data2");
        SymbExp oTermMB = epsEt.plus(invepsDn).brac("").times(oPreMB).div(oNorm).brac("data1");
        mTermMB.show();
        oTermMB.show();
        String integrandMB = oTermMB.times(mTermMB).getString();

        // PE: prefactor
        SymbExp oPrePE = new SymbExp("0.5*ewfd.omega*epsilon0_const*n^4");

        // PE: strain tensor, Voigt notation
        String[][] eij = new String[6][1];
        eij[0][0] = "solid.eXX";
        eij[1][0] = "solid.eYY";
        eij[2][0] = "solid.eZZ";
        eij[3][0] = "2*solid.eYZ";
        eij[4][0] = "2*solid.eXZ";
        eij[5][0] = "2*solid.eXY";
        SymbMat SVo = new SymbMat(eij);
        SVo.show();
        System.out.println("");

        // PE: PE matrix
        String[][] Pstr = { {"P11", "P12", "P13", "0", "0", "0"}, 
                            {"P12", "P11", "P13", "0", "0", "0"}, 
                            {"P13", "P13", "P33", "0", "0", "0"}, 
                            {"0", "0", "0", "P44", "0", "0"}, 
                            {"0", "0", "0", "0", "P44", "0"}, 
                            {"0", "0", "0", "0", "0", "P66"}};
        SymbMat PVo = new SymbMat(Pstr);
        PVo.show();
        System.out.println("");

        SymbMat PSVo = PVo.times(SVo,true).encap("data2");
        PSVo.show();
        System.out.println("");

        String[][] PSd = PSVo.getData();
        String[][] PSstr = {{PSd[0][0], PSd[5][0], PSd[4][0]},
                            {PSd[5][0], PSd[1][0], PSd[3][0]},
                            {PSd[4][0], PSd[3][0], PSd[2][0]}};
        SymbMat PS = new SymbMat(PSstr);

        SymbMat PSxE = PS.times(E.encap("data1"),true);
        PSxE.show();
        System.out.println("");

        SymbMat EcxPSxE = Ec.encap("data1").transpose().times(PSxE,true);
        EcxPSxE.show();
        System.out.println("");

        String peint = EcxPSxE.getString();
        System.out.println("peint");
        System.out.println(peint);

        SymbExp oTermPE = oPrePE.div(oNorm).brac("data1");
        SymbExp mTermPE = mNorm.brac("data2");
        SymbExp ecPSeTerm = new SymbExp(peint);
        String integrandPE = oTermPE.times(mTermPE).times(ecPSeTerm).getString();
        System.out.println("integrandPE");
        System.out.println(integrandPE);
        // 

        // String Ex2 = "data1(epsilon0_const*abs(emw.Ex)^2)";
        // String Ey2 = "data1(epsilon0_const*abs(emw.Ey)^2)";
        // String Ez2 = "data1(epsilon0_const*abs(emw.Ez)^2)";
        // String Eyz = "data1(epsilon0_const*real(emw.Ey*conj(emw.Ez)))";
        // String Exz = "data1(epsilon0_const*real(emw.Ex*conj(emw.Ez)))";
        // String Exy = "data1(epsilon0_const*real(emw.Ex*conj(emw.Ey)))";


    }

    public static void main(String[] args) {
        prepExprs();

        
        // output:
        // MB:
        // data1( ( Delta_n2 * epsilon0_const * ( abs(ewfd.normE)^2 - abs(nx*ewfd.Ex+ny*ewfd.Ey+nz*ewfd.Ez)^2 ) 
        // + Delta_n2_1 / epsilon0_const * ( abs(nx*ewfd.Dx+ny*ewfd.Dy+nz*ewfd.Dz)^2 ) ) 
        // * intopAll(epsE2) * -0.5*ewfd.omega )

        // EPSE:
        // (conj(ewfd.Ex)*((P11*solid.eXX + P12*solid.eYY + P13*solid.eZZ)*ewfd.Ex 
        //                 + (P66*2*solid.eXY)*ewfd.Ey 
        //                 + (P44*2*solid.eXZ)*ewfd.Ez) 
        // + conj(ewfd.Ey)*((P66*2*solid.eXY)*ewfd.Ex 
        //                 + (P12*solid.eXX + P11*solid.eYY + P13*solid.eZZ)*ewfd.Ey 
        //                 + (P44*2*solid.eYZ)*ewfd.Ez) 
        // + conj(ewfd.Ez)*((P44*2*solid.eXZ)*ewfd.Ex 
        //                 + (P44*2*solid.eYZ)*ewfd.Ey 
        //                 + (P13*solid.eXX + P13*solid.eYY + P33*solid.eZZ)*ewfd.Ez))
        
        // conj(ewfd.Ex)*(P11*solid.eXX + P12*solid.eYY + P13*solid.eZZ)*ewfd.Ex 
        // conj(ewfd.Ey)*(P12*solid.eXX + P11*solid.eYY + P13*solid.eZZ)*ewfd.Ey 
        // conj(ewfd.Ez)*(P13*solid.eXX + P13*solid.eYY + P33*solid.eZZ)*ewfd.Ez

        // conj(ewfd.Ey)*(P44*2*solid.eYZ)*ewfd.Ez
        // conj(ewfd.Ez)*(P44*2*solid.eYZ)*ewfd.Ey 
        
        // conj(ewfd.Ez)*(P44*2*solid.eXZ)*ewfd.Ex 
        // conj(ewfd.Ex)*(P44*2*solid.eXZ)*ewfd.Ez 

        // conj(ewfd.Ex)*(P66*2*solid.eXY)*ewfd.Ey 
        // conj(ewfd.Ey)*(P66*2*solid.eXY)*ewfd.Ex 
        
        // PE:
        // data1( 0.5*ewfd.omega*epsilon0_const*n^4 / intopAll(epsE2) ) 
        // * data2( xzpf/uMaxAbs ) 
        // * ( data1(conj(ewfd.Ex))*(  data2((P11*solid.eXX + P12*solid.eYY + P13*solid.eZZ))*data1(ewfd.Ex) 
        //                           + data2((P66*2*solid.eXY))*data1(ewfd.Ey) 
        //                           + data2((P44*2*solid.eXZ))*data1(ewfd.Ez)) 
        //   + data1(conj(ewfd.Ey))*(  data2((P66*2*solid.eXY))*data1(ewfd.Ex) 
        //                           + data2((P12*solid.eXX + P11*solid.eYY + P13*solid.eZZ))*data1(ewfd.Ey) 
        //                           + data2((P44*2*solid.eYZ))*data1(ewfd.Ez)) 
        //   + data1(conj(ewfd.Ez))*(  data2((P44*2*solid.eXZ))*data1(ewfd.Ex) 
        //                           + data2((P44*2*solid.eYZ))*data1(ewfd.Ey) 
        //                           + data2((P13*solid.eXX + P13*solid.eYY + P33*solid.eZZ))*data1(ewfd.Ez))
        //   )
        
        
        
    }
}

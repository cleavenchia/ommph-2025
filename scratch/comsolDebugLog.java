public class comsolDebugLog {
    private static void getSolverMsg() {
        model.sol("om_msol").feature("om_osol_e").getString("message");
        // "<---- Eigenvalue Solver {om_osol_e} in Eigenmode Study: om {om}/Eigenmode\n      Solver: om (sol1) {sol1} -------------------------------------------------\nStarted at Aug 6, 2025, 1:11:39 PM.\nEigenvalue solver\nNumber of degrees of freedom solved for: 808176.\nSymmetric matrices found.\nScales for dependent variables:\nElectric Field (Spatial Frame) (compt.E): 2.9e+06\nOrthonormal null-space function used.\nNonsymmetric eigenvalue solver\nIter      ErrEst  Nconv\n   1     1.6e-07      2\n20 linear system solutions.\n20 matrix multiplications.\n19 re-orthogonalizations.\nSolution time: 43 s.\nPhysical memory: 15.15 GB\nVirtual memory: 16.63 GB\nEnded at Aug 6, 2025, 1:12:22 PM.\n----- Eigenvalue Solver {om_osol_e} in Eigenmode Study: om {om}/Eigenmode\n      Solver: om (sol1) {sol1} ------------------------------------------------>\n"
        model.sol("om_msol").feature("om_msol_e").getString("message");
        // "<---- Eigenvalue Solver 2 {om_msol_e} in Eigenmode Study: om {om}/Eigenmode\n      Solver: om (sol1) {sol1} -------------------------------------------------\nStarted at Aug 6, 2025, 1:12:24 PM.\nValues of linearization point: Eigenmode Solver: om (sol1), lambda=4.068E13-1.2128E15i [Automatic (single solution)].\nEigenvalue solver\nNumber of degrees of freedom solved for: 135138.\nSymmetric matrices found.\nScales for dependent variables:\nDisplacement Field (compt.u): 1\nOrthonormal null-space function used.\nNonsymmetric eigenvalue solver\nIter      ErrEst  Nconv\n   1       0.011     15\n   2     0.00049     18\n   3     6.5e-09     20\n63 linear system solutions.\n63 matrix multiplications.\n62 re-orthogonalizations.\nSolution time: 42 s.\nPhysical memory: 4.28 GB\nVirtual memory: 4.47 GB\nEnded at Aug 6, 2025, 1:13:07 PM.\n----- Eigenvalue Solver 2 {om_msol_e} in Eigenmode Study: om {om}/Eigenmode\n      Solver: om (sol1) {sol1} ------------------------------------------------>\n…
    }

    private static void renameDsetTag() {
        clearDebugLog();
        String dset = "";
        String solIn = "";

        solIn = model.param().get("mecsol");
        debugLog(solIn);

        String[] dsettags = model.result().dataset().tags();
        debugLog(dsettags);

        debugLog(model.result().dataset("dset2").getString("solution"));

        for (String dt : dsettags) {
        debugLog("========");
        debugLog(dt);
        String solType = model.result().dataset(dt).getType();
        debugLog(solType);
        if (solType.equals("Solution")) {
            String soln = model.result().dataset(dt).getString("solution");
            debugLog(soln);
            model.result().dataset(dt).tag(soln+"_dset");
            debugLog(model.result().dataset().tags());
        } else {
            debugLog("not a solution dset");
        }
        
        }



        //dset = "mdsetFull";
        //model.result().dataset().create(dset, "Solution");
        //model.result().dataset(dset).label("Mech sol dset, full geom");
        //model.result().dataset(dset).set("solution", solIn);
        //model.result().dataset(dset).set("comp", "compt1");
        //model.result().dataset(dset).set("frametype", "material");
        //model.result().dataset(dset).selection().named("sel_NBdom1");

        //String mir = "";
        //mir = "mirx";
        //model.result().dataset().create(mir, "Mirror3D");
        //model.result().dataset(mir).label("Mirror dataset, X-symmetry");
        //model.result().dataset(mir).set("data", solIn);
        //model.result().dataset(mir).set("quickplane", "yz");
        //model.result().dataset(mir).set("quickx", 0);
        //
        //model.result().dataset("mir1").set("quickplane", "xz");
        //model.result().dataset("mir1").set("data", "dset2");

    }
    private static void solutionInfo() {
        clearDebugLog();
        debugLog(model.getFilePath());
        String[] soltags = model.sol().tags();
        for (String st : soltags) {
        debugLog("==== "+st+" ====");
        SolutionInfo info = model.sol(st).getSolutioninfo();
        debugLog(info.getIndices(1, null));
        debugLog(info.getIndices(0, null));
        debugLog(info.getVals(0, null));
        debugLog(info.getValsImag(0, null));
        debugLog(info.getOuterSolnum());
        
        // getSol(int outersolnum) returns the solver sequence tag
        // for the index one based outer solution number outersolnum.
        // If the solution number is invalid, null is returned.
        debugLog(info.getSol(1));
        debugLog(info.getSol(2));
        debugLog(info.getSol(3));
        }
        // above returns:
        //C: \Users\cleav\comsol\test20250603\newoptbands_rect_ewfd_direct_solved.mph
        //  == == opt_sol == ==
        //{}
        //{1, 2, 3, 4}
        //{{4.258375737889342E9, -2.039218061774407E10, 0.2403939312831397, -552.8067165064485}}
        //{{-5.8418093455E9, -1.01794447739625E11, -1.0281034897367381E15, -1.2498401939724355E15}}
        //{}
        //
        //
        //
        //== == psolv == ==
        //{1, 2, 3}
        //{1, 2, 3, 4, 5, 6}
        //{{-0.01586586966209162, -0.05879406243925667, -0.005390757532132014, 0.024414406365041916, 0.03100899816279218, -46.65743166397288}}
        //{{-5.895260623544238E14, -5.962876142298418E14, -6.353754960076922E14, -6.469520491618559E14, -6.695821749240462E14, -6.839200218218709E14}}
        //{1, 2, 3}
        //sol1
        //  sol2
        //  sol3
        //  == == sol1 == ==
        //{}
        //{1, 2, 3, 4, 5, 6}
        //{{-0.01586586966209162, -0.05879406243925667, -0.005390757532132014, 0.024414406365041916, 0.03100899816279218, -46.65743166397288}}
        //{{-5.895260623544238E14, -5.962876142298418E14, -6.353754960076922E14, -6.469520491618559E14, -6.695821749240462E14, -6.839200218218709E14}}
        //{}
        //
        //
        //
        //== == sol2 == ==
        //{}
        //{1, 2, 3, 4, 5, 6}
        //{{0.35068646692716476, -0.17362239618613967, 0.029184240011868375, 0.019049677684342053, 34.28537823912221, -8844.415351124882}}
        //{{-7.359673284268224E14, -8.26092043434953E14, -8.507380843048935E14, -8.544583226143515E14, -8.888219510534531E14, -8.990867942043918E14}}
        //{}
        //
        //
        //
        //== == sol3 == ==
        //{}
        //{1, 2, 3, 4}
        //{{4.258375737889342E9, -2.039218061774407E10, 0.2403939312831397, -552.8067165064485}}
        //{{-5.8418093455E9, -1.01794447739625E11, -1.0281034897367381E15, -1.2498401939724355E15}}
        //{}
        //
        //
        //
        //

        debugLog(model.result("onormESurfSlc").properties());
        debugLog(model.result("onormESurfSlc").getString("data"));
        String dset = model.result("onormESurfSlc").getString("data");
        debugLog(model.result().dataset(dset).getString("solution"));
        String soln = model.result().dataset(dset).getString("solution");
        // returns:
        //{progressactive, hasbeenplotted, renderinfo, ispendingzoom, isforexport, colortheme, isforreport, preventautozoomextents, needsstylerepaint, stylerepaintinprogress, defaultaxisunits, animating, playing, animboundingbox, legendactivechanged, defaultPlotID, data, solutionparams, config, solrepresentation, oldanalysistype, oldouteranalysistype, outertype, outersolnum, solvertype, solnum, timeinterp, t, showlooplevel, looplevel, showinterp, interp, solutiontouchtype, previousnextlevel, previousnextlevelinitialized, applyselectiontodatasetedges, phasetype, phase, savedatainmodel, titlenumberformatkey, titletype, titlecolor, customtitlecolor, titlenumberformat, titletrailingzeros, titleprecision, titleintegerdigits, titledecimals, titlealwayssign, titlealwaysimaginary, titleexponentdigits, titlealwayssignexp, datasetintitle, phaseintitle, solutionintitle, filenameintitle, dateintitle, timeintitle, prefixintitle, suffixintitle, typeintitle, descriptionintitle, expressionintitle, unitintitle, titleparamindicator, title, paramindicator, help1, help2, help3, temptitleexpr, temptitleunit, evaluatedtitle, evaluatedparamindicator, forceviewupdate, view, ignoreview, showhiddenobjects, inherithide, edges, edgecolor, customedgecolor, frametype, renderdatacached, inputmode, cutmode, planedepth, lastinputmode, linefirst, linesecond, lineisinit, planefirst, planesecond, planeisinit, cutlineds, cutlinedshash, cutplaneds, cutplanedshash, cutlinepg, cutlinepgds, cutplanepg, cutplanepgds, cutlineplot, cutplaneplot, showlegends, showlegendsmaxmin, showlegendsunit, legendpos, legendcolor, customlegendcolor, legendactive, legendnotation, legendcommonexp, legendtrailingzeros, legendprecision, legendupdate, axisactive, axisnotation, axiscommonexp, axistrailingzeros, axisprecision, axisupdate, plotarrayenable, arrayshape, arrayaxis, displacementlinear, paddinglinear, relpadding, padding, celldisp, arrayplane, order, displacementsquare, paddingsquare, relrowpadding, relcolumnpadding, rowpadding, columnpadding, rowdisp, columndisp, boxlengths, window, showwindowtitle, windowtitle, windowtitleactive, allowtableupdate}
        //odsetFull
        //  psolv

        SolutionInfo info1 = model.sol(soln).getSolutioninfo();
        int[] osolnum = info1.getOuterSolnum();
        debugLog(osolnum);
        for (int i : osolnum) {
            String subsol = info1.getSol(i);
            SolutionInfo infoi = model.sol(subsol).getSolutioninfo();
            double[] paramvals = model.sol(subsol).getParamVals();
            double[][] valsi = infoi.getValsImag(0, null);
            
            debugLog(subsol);
            debugLog(paramvals);
            for (double vi : valsi[0]) {
                debugLog(vi*-0.5/Math.PI);
            }
        
        }
        // returns:
        //{1, 2, 3}
        //sol1
        //{0}
        //9.382598690520745E13
        //  9.49021213091525E13
        //  1.0112315090908903E14
        //  1.0296561656754025E14
        //  1.065673129453841E14
        //  1.0884925215246767E14
        //  sol2
        //{2708269.5289567183}
        //1.1713283827326517E14
        //  1.3147663216155748E14
        //  1.3539917139365339E14
        //  1.3599126571008347E14
        //  1.4146040703873972E14
        //  1.430941075662746E14
        //  sol3
        //{5416539.057913437}
        //9.297528339367548E8
        //  1.620108953707093E10
        //  1.6362775240162956E14
        //  1.989182449456464E14
        //
    }
}


import com.comsol.model.*;
import com.comsol.model.util.*;

public class codesnippets {
    private static void pml() {
        // selection
        model.component("compt").coordSystem("pml2").selection().all();
        model.component("compt").coordSystem("pml2").selection().set(1, 2, 3, 4);
        model.component("compt").coordSystem("pml2").selection().set();
        model.component("compt").coordSystem("pml2").selection().set(4);
        model.component("compt").coordSystem("pml2").selection().set(3, 4);
        model.component("compt").coordSystem("pml2").selection().named("sel_NBdom");

        // geometry type: user defined, cyl, sph, cart
        model.component("compt").coordSystem("pml2").set("ScalingType", "userDefined");
        model.component("compt").coordSystem("pml2").set("directions", "1");
        model.component("compt").coordSystem("pml2").set("directions", "2");
        model.component("compt").coordSystem("pml2").setIndex("d", "z", 0);
        model.component("compt").coordSystem("pml2").setIndex("dmax", "rPMLCyl", 0);
        model.component("compt").coordSystem("pml2").setIndex("d", "y", 1);
        model.component("compt").coordSystem("pml2").setIndex("dmax", "rPMLCyl", 1);
        model.component("compt").coordSystem("pml2").set("ScalingType", "Cylindrical");
        model.component("compt").coordSystem("pml2").set("ScalingType", "Spherical");
        model.component("compt").coordSystem("pml2").set("ScalingType", "Cartesian");

        // scaling - coordinate stretching type
        model.component("compt").coordSystem("pml2").set("stretchingType", "userDefined");
        model.component("compt").coordSystem("pml2").set("stretchingType", "rational");
        model.component("compt").coordSystem("pml2").set("stretchingType", "polynomial");

        // typical wavelength from physics
        model.component("compt").coordSystem("pml2").set("wavelengthSourceType", "fromPhysics");
        model.component("compt").coordSystem("pml2").set("wavelengthSource", "smech");
        model.component("compt").coordSystem("pml2").set("wavelengthSource", "ewfd");

        // typical wavelength is user defined
        model.component("compt").coordSystem("pml2").set("wavelengthSourceType", "userDefined");
        model.component("compt").coordSystem("pml2").set("typicalWavelength", "optWvl");
        
        // pml scaling factor and curvature parameter (gamma)
        model.component("compt").coordSystem("pml2").set("PMLfactor", "1.1");
        model.component("compt").coordSystem("pml2").set("PMLgamma", "1.1");
    }
    private static void blocktetgeom() {
        // session content
    // Imports
    // import com.comsol.api.*;
    // import com.comsol.api.database.*;
    // import com.comsol.api.database.param.*;
    // import com.comsol.api.database.result.*;
    // import com.comsol.model.*;
    // import com.comsol.model.physics.*;
    // import com.comsol.model.application.*;
    // import static com.comsol.api.ApplicationLanguageBase.*;
    // Variables
    // String geomname = "beam"
    // GeomSequence beam = Geometry {beam}
    // ExpressionBase param = Parameters
    // GeomFeature beamWP = Work Plane (beamWP) {beamWP}
    // GeomFeature tether = Rectangle (tether) {tether}
    // GeomFeature block0 = Rectangle 2 (block0) {block0}
    // GeomFeature block1 = Rectangle 1 (block1) {block1}
    // GeomFeature blockm1 = Rectangle 1a (blockm1) {blockm1}
    // GeomFeature block2 = Rectangle 2a (block2) {block2}
    // GeomFeature blockm2 = Rectangle 2b (blockm2) {blockm2}
    // GeomFeature beamComp = Compose (beamComp) {beamComp}
    // GeomFeature ext = Extrude (ext) {ext}
    // need to create compt first!
    String geomname = "beam";
    model.geom().create(geomname, 3);
    model.param().set("a", 200e-9)
model.param().set("w", 400e-9)
model.param().set("a", 500e-9)
model.param().set("bx", 300e-9)
model.param().set("by", 400e-9)
model.param().set("ty", 100e-9)
model.geom("beam").feature().create("beamWP", "WorkPlane")
model.geom("beam").feature("beamWP").set("quickz", "-thi/2")
model.geom("beam").run("beamWP")
model geom().create(geomname, 3)
model.geom().create(geomname, 3)
model.param().set("a", 200e-9)
model.param().set("w", 400e-9)
model.param().set("a", 500e-9)
model.param().set("bx", 300e-9)
model.param().set("by", 400e-9)
model.param().set("ty", 100e-9)
model.geom("beam").feature().create("beamWP", "WorkPlane")
model.geom("beam").feature("beamWP").set("quickz", "-thi/2")
model.geom("beam").feature("beamWP").run()
model.geom("beam").feature("beamWP").geom().run()
model.geom("beam").run("beamWP")
model.geom("beam").feature("beamWP").geom().feature().create("tether", "Rectangle")
model.geom("beam").feature("beamWP").geom().feature("tether").set("type", "solid").set("base", "center")
model.geom("beam").feature("beamWP").geom().feature("tether").set("pos", new int[]{0, 0})
model.geom("beam").feature("beamWP").geom().feature("tether").set("size", new String[]{"5*a", "ty"})
model.geom("beam").run("beamWP")
model.geom("beam").feature("beamWP").geom().feature().create("block0", "Rectangle")
model.geom("beam").feature("beamWP").geom().feature("block0")
  .set("type", "solid")
  .set("base", "center")
  .set("pos", new int[]{0, 0})
  .set("size", new String[]{"bx", "by"})
model.geom("beam").run("beamWP")
model.geom("beam").feature("beamWP").geom().feature("block1")
  .set("type", "solid")
  .set("base", "center")
  .set("pos", new String[]{"a", "0"})
  .set("size", new String[]{"0.9*bx", "0.9*by"})
model.geom("beam").run("beamWP")
model.geom("beam").feature("beamWP").geom().feature().create("blockm1", "Rectangle")
model.geom("beam").feature("beamWP").geom().feature("blockm1")
  .set("type", "solid")
  .set("base", "center")
  .set("pos", new String[]{"-a", "0"})
  .set("size", new String[]{"0.9*bx", "0.9*by"})
model.geom("beam").feature("beamWP").geom().feature().create("block2", "Rectangle")
model.geom("beam").feature("beamWP").geom().feature("block2")
  .set("type", "solid")
  .set("base", "center")
  .set("pos", new String[]{"2*a", "0"})
  .set("size", new String[]{"0.7*bx", "0.7*by"})
model.geom("beam").feature("beamWP").geom().feature().create("blockm2", "Rectangle")
model.geom("beam").feature("beamWP").geom().feature("blockm2")
  .set("type", "solid")
  .set("base", "center")
  .set("pos", new String[]{"-2*a", "0"})
  .set("size", new String[]{"0.7*bx", "0.7*by"})
model.geom("beam").run("beamWP")
model.geom("beam").feature("beamWP").geom().feature().create("beamComp", "Compose")
model.geom("beam").feature("beamWP").geom().feature("beamComp").selection("input").set(new String[]{"tether", "block0", "block1", "block2", "blockm1", "blockm2"})
model.geom("beam").feature("beamWP").geom().feature("beamComp").set("formula", new String[]{"tether + block0+block1+block2+blockm1+blockm2"})
model.geom("beam").feature("beamWP").geom().feature("beamComp").set("intbnd", false)
model.geom("beam").run("beamWP")
model.geom("beam").feature().create("ext", "Extrude")
model.geom("beam").feature("ext").set("distance", "thi")

model.geom("beam").run("ext")

model.component("mod1").geom("beam").create("mov1", "Move");
model.component("mod1").geom("beam").feature("mov1").selection("input").set("ext");
model.component("mod1").geom("beam").feature("mov1").set("specify", "displ");
model.component("mod1").geom("beam").feature("mov1").set("keep", false);
model.component("mod1").geom("beam").feature("mov1").set("displx", "5e-7");
model.component("mod1").geom("beam").feature("mov1").set("disply", "5e-7");
model.component("mod1").geom("beam").run("mov1");
    }

    private static void movegeom() {
        model.component("compt").geom("geom").create("mov1", "Move");
        model.component("compt").geom("geom").feature("mov1").selection("input").set("trisymBeamHoles");
        model.component("compt").geom("geom").feature("mov1").set("specify", "displ");
        model.component("compt").geom("geom").feature("mov1").set("displx", "1E-6");
        model.component("compt").geom("geom").feature("mov1").set("disply", "2E-6");
        model.component("compt").geom("geom").feature("mov1").set("displz", "-3E-6");
        model.component("compt").geom("geom").feature("mov1").set("workplane", "xyplane")
        .set("keep", false);;
        model.component("compt").geom("geom").run("mov1");
    }
    private static void filterModeInStudy() {
        model.study("std1").feature("eig").set("neigsactive", true);
model.study("std1").feature("eig").set("neigs", "neigsE");
model.study("std1").feature("eig").set("eigunit", "Hz");
model.study("std1").feature("eig").set("shift", "c_const/optWvl[m]");
model.study("std1").feature("eig").setIndex("filtereigdescription", "", 0);
model.study("std1").feature("eig").setIndex("filtereigexpression", "compt.ewfd.Qfactor>1e4", 0);
model.study("std1").feature("eig2").set("neigsactive", true);
model.study("std1").feature("eig2").set("neigs", "neigs");
model.study("std1").feature("eig2").set("eigunit", "Hz");
model.study("std1").feature("eig2").set("shift", "mechFreq");
model.study("std1").feature("eig2").setIndex("filtereigdescription", "", 0);
model.study("std1").feature("eig2").setIndex("filtereigexpression", "compt.modeLoc>0", 0);

    }
    private static void testLocMechMode() {
        model.result().numerical().create("gev1", "EvalGlobal");
        model.result().numerical("gev1")
            .setIndex("expr", "compt.intdVNB(solid.disp*(abs(x)<2*a))/compt.intdVNB(solid.disp)", 0);
        model.result().numerical("gev1").set("table", "tbl1");
        model.result().numerical("gev1")
            .setIndex("expr", "compt.intdVNB(solid.disp^2*(abs(x)<2*a))/compt.intdVNB(solid.disp^2)", 1);

        model.result().numerical("gev1").run();
        // model.result().numerical("gev1").computeResult()[0][0][0]
        // model.result().numerical("gev1").computeResult()[0]

        // output from testnanobeam05Res
        // breathing mode is at 8.5778 GHz
        // Eigenfrequency (Hz)	compt.intdVNB(solid.disp*(abs(x)<2*a))/compt.intdVNB(solid.disp) (1)	compt.intdVNB(solid.disp^2*(abs(x)<2*a))/compt.intdVNB(solid.disp^2) (1)
        // 5.4013E9	0.23250	0.13158
        // 6.1851E9	0.27908	0.16192
        // 6.9474E9	0.62736	0.71123
        // 7.4156E9	0.91203	0.99354
        // 8.5778E9	0.69069	0.90048
        // 8.9516E9	0.41216	0.49614
        // 9.3058E9	0.10808	0.047687
        // 9.4258E9	0.028060	0.0054648
        // 9.4399E9	0.042763	0.0097145
        // 9.5281E9	0.045193	0.013358
        // 9.5918E9	0.067933	0.026848
        // 9.6888E9	0.042800	0.011261
        // 9.8253E9	0.081513	0.041174
        // 9.9128E9	0.038040	0.0084538
        // 1.0125E10	0.094369	0.055639
        // 1.0289E10	0.018343	0.0019731
        // 1.0445E10	0.091497	0.053378
        // 1.0569E10	0.043283	0.010807
        // 1.0786E10	0.087770	0.049536
        // 1.0885E10	0.055361	0.018622
        
    }
    private static void evalgSiVincpos() {
        model.result().evaluationGroup().create("eg1", "EvaluationGroup");
        model.result().evaluationGroup("eg1").set("data", "mdsetFull");
        model.result().evaluationGroup("eg1").create("max1", "MaxVolume");
        model.result().evaluationGroup("eg1").feature("max1").setIndex("expr", "gSiV111XpYpZp", 0);
        model.result().evaluationGroup("eg1").feature("max1").setIndex("expr", "gSiV111XmYpZp", 1);
        model.result().evaluationGroup("eg1").run();
        model.result().evaluationGroup("eg1").feature("max1").selection().named("sel_NBdom1");
        model.result().evaluationGroup("eg1").feature("max1").set("includepos", true);
        model.result().evaluationGroup("eg1").run();
        model.result().evaluationGroup("eg1").feature("max1").setIndex("expr", "", 1);
        model.result().evaluationGroup("eg1").feature().duplicate("max2", "max1");
        model.result().evaluationGroup("eg1").feature("max2").setIndex("expr", "gSiV111XmYpZp", 0);
        model.result().evaluationGroup("eg1").feature().duplicate("max3", "max1");
        model.result().evaluationGroup("eg1").feature("max3").setIndex("expr", "gSiV111XpYmZp", 0);
        model.result().evaluationGroup("eg1").feature().duplicate("max4", "max3");
        model.result().evaluationGroup("eg1").feature("max4").setIndex("expr", "gSiV111XmYmZp", 0);
        model.result().evaluationGroup("eg1").set("type", "general");
        model.result().evaluationGroup("eg1").set("generalexpr", "max(max(max(max1,max2), max3), max4)");
        model.result().evaluationGroup("eg1").set("keepchildnodes", true);
        model.result().evaluationGroup("eg1").set("generalheader", "maxall");
        model.result().evaluationGroup("eg1").run();

        // model.result().evaluationGroup("eg1").getReal()[mode_index][col]
        // Eigenfrequency (Hz)	General	General (m)	General (m)	General (m)	gSiV111XpYpZp (rad/s)	x (m)	y (m)	z (m)	gSiV111XmYpZp	x (m)	y (m)	z (m)	gSiV111XpYmZp	x (m)	y (m)	z (m)	gSiV111XmYmZp	x (m)	y (m)	z (m)
        // 3.3442E9	1.9384E6	3.6029E-6	2.8610E-7	7.6907E-8	1.9384E6	3.6029E-6	2.8610E-7	7.6907E-8	1.4653E6	-3.5555E-6	2.8569E-7	7.6323E-8	1.8391E6	3.6029E-6	-2.8610E-7	7.6907E-8	1.3993E6	-3.5555E-6	-2.8569E-7	7.6323E-8
        // 3.8311E9	1.3096E6	2.4767E-6	2.0618E-7	-3.7237E-8	1.3096E6	2.4767E-6	2.0618E-7	-3.7237E-8	8.3284E5	-1.4012E-6	1.6400E-7	-9.7476E-8	1.2293E6	2.4767E-6	-2.0618E-7	-3.7237E-8	8.0555E5	-1.3796E-6	-1.5902E-7	-1.0458E-7
        // 4.0126E9	1.8872E6	5.9229E-6	2.8610E-7	7.6907E-8	1.8872E6	5.9229E-6	2.8610E-7	7.6907E-8	1.7459E6	-6.4560E-6	2.8610E-7	7.6907E-8	1.8345E6	5.9229E-6	-2.8610E-7	7.6907E-8	1.6705E6	-4.7160E-6	-2.8610E-7	7.6907E-8
        // 4.1034E9	2.1419E6	6.5029E-6	2.8610E-7	7.6907E-8	1.9411E6	6.5029E-6	2.8610E-7	7.6907E-8	2.1419E6	-6.4560E-6	2.8610E-7	7.6907E-8	1.8829E6	6.5029E-6	-2.8610E-7	7.6907E-8	2.0381E6	-6.4560E-6	-2.8610E-7	7.6907E-8
        // 4.2430E9	1.4788E6	3.6029E-6	2.8610E-7	7.6907E-8	1.4788E6	3.6029E-6	2.8610E-7	7.6907E-8	1.4383E6	-4.1360E-6	2.8610E-7	7.6907E-8	1.4034E6	3.6029E-6	-2.8610E-7	7.6907E-8	1.3695E6	-4.1360E-6	-2.8610E-7	7.6907E-8
        // 4.2699E9	7.7115E5	4.7584E-6	2.8967E-7	3.3169E-7	6.5497E5	4.7584E-6	2.8967E-7	3.1410E-7	5.9326E5	-5.3005E-6	2.8967E-7	3.1410E-7	7.7115E5	4.7116E-6	-2.8323E-7	3.3169E-7	7.0439E5	-4.7607E-6	-2.8823E-7	3.1609E-7
        // 4.2983E9	1.4374E6	3.0234E-6	2.4120E-7	1.2777E-8	1.2116E6	3.0234E-6	2.4120E-7	1.2777E-8	1.4374E6	-2.4237E-6	2.0618E-7	-3.7237E-8	1.1398E6	3.0234E-6	-2.4120E-7	1.2777E-8	1.3427E6	-2.4237E-6	-2.0618E-7	-3.7237E-8
        // 4.3424E9	8.6082E5	5.3624E-6	2.8610E-7	3.3169E-7	7.8499E5	5.3624E-6	2.7527E-7	6.1438E-8	7.9660E5	-4.7160E-6	2.8610E-7	7.6907E-8	8.6082E5	4.7116E-6	-2.8323E-7	3.3169E-7	8.2915E5	-4.1807E-6	-2.8823E-7	3.1609E-7
        // 4.3519E9	1.4180E6	5.9229E-6	2.8610E-7	7.6907E-8	1.4180E6	5.9229E-6	2.8610E-7	7.6907E-8	1.1567E6	-4.7160E-6	2.8610E-7	7.6907E-8	1.3765E6	5.9229E-6	-2.8610E-7	7.6907E-8	1.1061E6	-4.7160E-6	-2.8610E-7	7.6907E-8
        // 4.7914E9	2.5558E6	3.0234E-6	2.4120E-7	1.2777E-8	2.4110E6	3.0234E-6	2.4120E-7	1.2777E-8	2.5558E6	-2.9751E-6	2.4096E-7	1.2439E-8	2.2731E6	3.0234E-6	-2.4120E-7	1.2777E-8	2.4195E6	-2.9751E-6	-2.4096E-7	1.2439E-8
        // 5.0792E9	1.4237E6	3.0234E-6	2.4120E-7	1.2777E-8	1.2329E6	3.0234E-6	2.4120E-7	1.2777E-8	1.4237E6	-1.8797E-6	1.7540E-7	-8.1193E-8	1.1598E6	3.0234E-6	-2.4120E-7	1.2777E-8	1.3570E6	-1.8797E-6	-1.7540E-7	-8.1193E-8
        // 5.5110E9	1.6835E6	1.4899E-6	1.9779E-7	-4.9209E-8	1.6835E6	1.4899E-6	1.5183E-7	-1.1485E-7	1.5199E6	-2.4010E-6	1.9779E-7	-4.9209E-8	1.6039E6	1.4899E-6	-1.5183E-7	-1.1485E-7	1.4608E6	-2.4010E-6	-1.9779E-7	-4.9209E-8
        // 5.5631E9	2.1833E6	2.4994E-6	2.4096E-7	1.2439E-8	2.1833E6	2.4994E-6	1.9779E-7	-4.9209E-8	1.7256E6	-2.9751E-6	2.4096E-7	1.2439E-8	2.1218E6	2.4994E-6	-1.9779E-7	-4.9209E-8	1.6294E6	-2.9751E-6	-2.4096E-7	1.2439E-8
        // 5.9994E9	2.2729E6	2.4994E-6	1.9779E-7	-4.9209E-8	2.1408E6	2.4994E-6	1.9779E-7	-4.9209E-8	2.2729E6	-2.4010E-6	1.9779E-7	-4.9209E-8	2.0806E6	2.4994E-6	-1.9779E-7	-4.9209E-8	2.1785E6	-2.4010E-6	-1.9779E-7	-4.9209E-8
        // 6.0506E9	1.6627E6	7.8037E-7	0.0000	3.3169E-7	1.5882E6	7.8037E-7	-9.2953E-24	3.0515E-7	1.6627E6	-7.8037E-7	0.0000	3.3169E-7	1.5938E6	7.8037E-7	-9.2953E-24	3.0515E-7	1.6242E6	-7.8037E-7	0.0000	3.3169E-7
        // 6.1146E9	3.3801E6	1.6338E-7	0.0000	3.3169E-7	3.3801E6	1.6338E-7	0.0000	3.3169E-7	3.2683E6	-1.6338E-7	0.0000	3.3169E-7	3.2546E6	1.6338E-7	0.0000	3.3169E-7	3.2866E6	-1.6338E-7	0.0000	3.3169E-7
        // 6.3088E9	2.8846E6	1.6338E-7	0.0000	3.3169E-7	2.8661E6	1.6338E-7	0.0000	3.3169E-7	2.8777E6	-1.6338E-7	0.0000	3.3169E-7	2.7570E6	1.6338E-7	0.0000	3.3169E-7	2.8846E6	-1.6338E-7	0.0000	3.3169E-7
        // 6.4636E9	3.0232E6	1.5800E-6	0.0000	3.3169E-7	3.0232E6	1.5800E-6	0.0000	3.3169E-7	2.9325E6	-1.5800E-6	0.0000	3.3169E-7	2.9446E6	1.5800E-6	0.0000	3.3169E-7	2.9991E6	-1.5800E-6	0.0000	3.3169E-7
        // 6.5972E9	3.4719E6	1.9935E-6	1.7540E-7	-8.1193E-8	3.4719E6	1.9935E-6	1.6670E-7	-9.3620E-8	2.4499E6	-1.8797E-6	1.7540E-7	-8.1193E-8	3.3621E6	1.9935E-6	-1.6670E-7	-9.3620E-8	2.3294E6	-1.8797E-6	-1.7540E-7	-8.1193E-8
        // 6.7824E9	2.0853E6	1.0993E-6	0.0000	3.3169E-7	2.0853E6	1.0993E-6	0.0000	3.3169E-7	1.9621E6	-1.0993E-6	0.0000	3.3169E-7	2.0084E6	1.0993E-6	0.0000	3.3169E-7	1.9911E6	-1.0993E-6	0.0000	3.3169E-7
    }
    private static void plotE() {
        model.result().create("eYMSlc1", "PlotGroup3D");
        model.result("eYMSlc1").set("showlegends", "off");
        model.result("eYMSlc1").create("mslcXpYpZp", "Multislice");
        // title:
        // Ey / max(Ey), max(Ey)=eval(compt.maxAll(ewfd.Ey)), max(normE) = eval(compt.maxAll(ewfd.normE))
        // param indicator:
        // Freq = eval(compt.ewfd.omega/2/pi/1E12) THz
        // view: viewAllXY
        // Ey slc: 
        // compt.geXpYpZpAll(ewfd.Ey) / compt.maxAll(abs(ewfd.Ey))
        // compt.geXpYpZpAll(ewfd.Ey) / compt.maxAll(abs(ewfd.Ey))
        // compt.geXpYpZpAll(ewfd.Ey) / compt.maxAll(abs(ewfd.Ey))
        // compt.geXpYpZpAll(ewfd.Ey) / compt.maxAll(abs(ewfd.Ey))
        

    }

    private static void plotWCutPlane() {
        model.result().dataset().create("cpl2", "CutPlane");
        model.result().dataset("cpl2").label("cutplanebeamtop");
        model.result().dataset("cpl2").set("data", "mdsetFull");
        model.result().dataset("cpl2").set("quickplane", "xy");
        model.result().dataset("cpl2").set("quickz", "th/2");

        model.result().dataset().create("cpl3", "CutPlane");
        model.result().dataset("cpl3").set("data", "mdsetFull");
        model.result().dataset("cpl3").label("Cut Plane xm");
        model.result().dataset("cpl3").set("quickx", "-a/2*(1-maxdef)");
        model.result().dataset("cpl3").set("genparaactive", true);
        model.result().dataset("cpl3").set("genparadist", "a*(1-maxdef)");
        

        model.result().create("pg1", "PlotGroup3D");
        model.result("pg1").set("applyselectiontodatasetedges", false);
        model.result("pg1").run();
        model.result("pg1").label("uCPL");
        model.result("pg1").set("data", "cpl2");
        model.result("pg1").set("looplevel", new int[]{16});
        model.result("pg1").set("titletype", "manual");
        model.result("straineXXMSlc").set("applyselectiontodatasetedges", true);
        model.result("straineXXMSlc").run();
        model.result("pg1").set("applyselectiontodatasetedges", false);
        model.result("pg1").run();
        model.result("pg1")
            .set("title", "solid.eXX / max(solid.eXX), max(solid.eXX)=eval(compt.maxNB(solid.eXX)), max(disp) = eval(compt.maxNB(solid.disp))");
        model.result("straineXXMSlc").set("applyselectiontodatasetedges", true);
        model.result("straineXXMSlc").run();
        model.result("pg1").set("applyselectiontodatasetedges", false);
        model.result("pg1").run();
        model.result("pg1").set("paramindicator", "Freq = eval(compt.solid.omega/2/pi/1E9) GHz");
        model.result("pg1").set("view", "viewNBXY");
        model.result("pg1").create("surf1", "Surface");
        model.result("pg1").feature("surf1").label("surface sector XpYpZp");
        model.result("straineXXMSlc").run();
        model.result("pg1").run();
        model.result("pg1").feature().copy("surf2", "pg1/surf1");
        model.result("pg1").feature().remove("surf1");
        model.result("pg1").feature("surf2").tag("surf1");
        model.result("pg1").feature("surf1").label("surface sector XpYpZp");
        model.result("pg1").feature("surf1").set("titletype", "auto");
        model.result("pg1").feature("surf1").set("titletype", "auto");
        model.result("pg1").feature("surf1").set("titletype", "auto");
        model.result("pg1").feature("surf1").set("titletype", "auto");
        model.result("pg1").feature("surf1").set("titletype", "auto");
        model.result("pg1").feature("surf1").set("titletype", "auto");
        model.result("pg1").feature("surf1").set("titletype", "auto");
        model.result("pg1").feature("surf1").set("coloring", "colortable");
        model.result("pg1").feature("surf1").set("coloring", "colortable");
        model.result("pg1").feature("surf1").set("coloring", "colortable");
        model.result("pg1").feature("surf1").set("coloring", "colortable");
        model.result("pg1").feature("surf1").set("coloring", "colortable");
        model.result("pg1").feature("surf1").set("coloring", "colortable");
        model.result("pg1").feature("surf1").set("coloring", "colortable");
        model.result("pg1").feature("surf1").set("coloring", "colortable");
        model.result("pg1").feature("surf1").set("coloring", "colortable");
        model.result("pg1").feature("surf1").set("coloring", "colortable");
        model.result("pg1").feature("surf1").set("coloring", "colortable");
        model.result("pg1").feature("surf1").set("coloring", "colortable");
        model.result("pg1").feature("surf1").set("coloring", "colortable");
        model.result("pg1").feature("surf1").set("coloring", "colortable");
        model.result("pg1").feature("surf1").set("coloring", "colortable");
        model.result("pg1").feature("surf1").set("coloring", "colortable");
        model.result("pg1").feature("surf1").set("coloring", "colortable");
        model.result("pg1").run();
        model.result("pg1").feature("surf1").set("expr", "1 * compt.geXpYpZp(solid.eXX) / compt.maxNB(abs(solid.eXX))");
        model.result("pg1").feature("surf1").set("rangecoloractive", true);
        model.result("pg1").feature("surf1").set("rangecolormin", -1);
        model.result("pg1").feature("surf1").set("rangecolormax", 1);
        model.result("pg1").run();
        model.result("pg1").run();
        model.result("pg1").run();
        model.result("pg1").set("showlegends", false);
        model.result("pg1").run();
        model.result("pg1").feature("surf1").set("colortable", "WaveLightClassic");
        model.result("pg1").create("surf2", "Surface");
        model.result("pg1").feature("surf2").label("Surface sector XpYmZp");
        model.result("eYMSlc1").run();
        model.result("straineXXMSlc").run();
        model.result("pg1").run();
        model.result("pg1").feature("surf2").set("expr", "py * compt.geXpYmZp(solid.eXX) / compt.maxNB(abs(solid.eXX))");
        model.result("pg1").feature("surf2").set("rangecoloractive", true);
        model.result("pg1").feature("surf2").set("rangecolormin", -1);
        model.result("pg1").feature("surf2").set("rangecolormax", 1);
        model.result("pg1").feature("surf2").set("colortable", "WaveLightClassic");
        model.result("pg1").create("surf3", "Surface");
        model.result("pg1").feature("surf3").label("Surface sector XmYpZp");
        model.result("straineXXMSlc").run();
        model.result("pg1").run();
        model.result("pg1").feature("surf3").set("expr", "px * compt.geXmYpZp(solid.eXX) / compt.maxNB(abs(solid.eXX))");
        model.result("pg1").feature("surf3").set("rangecoloractive", true);
        model.result("pg1").feature("surf3").set("rangecolormin", -1);
        model.result("pg1").feature("surf3").set("rangecolormax", 1);
        model.result("pg1").create("surf4", "Surface");
        model.result("pg1").run();
        model.result("pg1").feature("surf3").set("colortable", "WaveLightClassic");
        model.result("pg1").run();
        model.result("pg1").feature("surf4").label("Surface sector XmYmZp");
        model.result("straineXXMSlc").run();
        model.result("pg1").run();
        model.result("pg1").feature("surf4")
            .set("expr", "py*px * compt.geXmYmZp(solid.eXX) / compt.maxNB(abs(solid.eXX))");
        model.result("pg1").feature("surf4").set("rangecoloractive", true);
        model.result("pg1").feature("surf4").set("rangecolormin", "-");
        model.result("pg1").feature("surf4").set("rangecolormin", -1);
        model.result("pg1").feature("surf4").set("rangecolormax", 1);
        model.result("pg1").feature("surf4").set("colortable", "WaveLightClassic");
    }
    private static void buildfullgeomaftholes() {
        model.component("compt").geom("geom").feature("beamWP").geom().create("boxsel1", "BoxSelection");
        model.component("compt").geom("geom").feature("beamWP").geom().feature("boxsel1").set("entitydim", 1);
        model.component("compt").geom("geom").feature("beamWP").geom().feature("boxsel1").set("xmin", "-stol");
        model.component("compt").geom("geom").feature("beamWP").geom().feature("boxsel1").set("xmax", "stol");
        model.component("compt").geom("geom").feature("beamWP").geom().feature("boxsel1").set("ymin", "-w/2-stol");
        model.component("compt").geom("geom").feature("beamWP").geom().feature("boxsel1").set("ymax", "w/2+stol");
        model.component("compt").geom("geom").feature("beamWP").geom().feature("boxsel1").set("condition", "inside");
        model.component("compt").geom("geom").feature("beamWP").geom().feature("boxsel1")
            .set("condition", "allvertices");
        model.component("compt").geom("geom").feature("beamWP").geom().run("boxsel1");
        model.component("compt").geom("geom").feature("beamWP").geom().create("mir1", "Mirror");
        model.component("compt").geom("geom").feature("beamWP").geom().feature("mir1").selection("input")
            .set("beamWPComp");
        model.component("compt").geom("geom").feature("beamWP").geom().feature("mir1").set("keep", true);
        model.component("compt").geom("geom").feature("beamWP").geom().feature("mir1").set("pos", new int[]{1, 0});
        model.component("compt").geom("geom").feature("beamWP").geom().feature("mir1").set("pos", new int[]{0, 0});
        model.component("compt").geom("geom").feature("beamWP").geom().feature("mir1").set("pos", new int[]{0, 1});
        model.component("compt").geom("geom").feature("beamWP").geom().feature("mir1").set("pos", new int[]{0, 0});
        model.component("compt").geom("geom").feature("beamWP").geom().feature("mir1").set("axis", new int[]{0, 0});
        model.component("compt").geom("geom").feature("beamWP").geom().feature("mir1").set("axis", new int[]{1, 0});
        model.component("compt").geom("geom").feature("beamWP").geom().feature("mir1").set("axis", new int[]{1, 1});
        model.component("compt").geom("geom").feature("beamWP").geom().feature("mir1").set("axis", new int[]{1, 0});
        model.component("compt").geom("geom").feature("beamWP").geom().feature("mir1").set("propagatesel", false);
        model.component("compt").geom("geom").feature("beamWP").geom().run("mir1");
        model.component("compt").geom("geom").feature("beamWP").geom().create("fin", "FormAssembly");
        model.component("compt").geom("geom").feature("beamWP").geom().run("fin");
        model.component("compt").geom("geom").feature("beamWP").geom().create("ige1", "IgnoreEdges");
        model.component("compt").geom("geom").feature("beamWP").geom().feature("fin").set("action", "union");
        model.component("compt").geom("geom").feature("beamWP").geom().run("fin");
        model.component("compt").geom("geom").feature("beamWP").geom().feature("ige1").selection("input")
            .named("boxsel1");
        model.component("compt").geom("geom").feature("beamWP").geom().feature("ige1").set("ignorevtx", false);
        model.component("compt").geom("geom").feature("beamWP").geom().run("ige1");
        model.component("compt").geom("geom").feature("rectBeamHoles").setIndex("distance", "th", 0);
        model.component("compt").geom("geom").run("rectBeamHoles");
        model.component("compt").geom("geom").feature("beamWP").geom().feature("ige1").set("ignorevtx", true);
        model.component("compt").geom("geom").feature("beamWP").geom().run("ige1");
        model.component("compt").geom("geom").run("rectBeamHoles");
        model.component("compt").geom("geom").feature("triWP").setIndex("genpoints", 0, 0, 0);
        model.component("compt").geom("geom").feature("triWP").setIndex("genpoints", 0, 1, 0);
        model.component("compt").geom("geom").feature("triWP").setIndex("genpoints", 0, 2, 0);
        model.component("compt").geom("geom").feature("triWP").setIndex("genpoints", "-beamLen", 0, 0);
        model.component("compt").geom("geom").feature("triWP").setIndex("genpoints", "-beamLen", 1, 0);
        model.component("compt").geom("geom").feature("triWP").setIndex("genpoints", "-beamLen", 2, 0);
        model.component("compt").geom("geom").run("triWP");
        model.component("compt").geom("geom").feature("triWPExt").setIndex("distance", "2*beamLen", 0);
        model.component("compt").geom("geom").run("triWPExt");
        model.component("compt").geom("geom").run("triBeamHoles");

    }
    private static void views2() {
        // nanobeam
        // perspective
        model.component("compt1").view("view13").camera().set("orthoscale", 1.5142487427510787E-5);
        model.component("compt1").view("view13").camera().set("zoomanglefull", 11.173565864562988);
        model.component("compt1").view("view13").camera()
            .set("position", new double[]{-3.982266935054213E-5, -5.3096893680049106E-5, 3.982266935054213E-5});
        model.component("compt1").view("view13").camera()
            .set("up", new double[]{0.3086974024772644, 0.4115965962409973, 0.8574929237365723});
        model.component("compt1").view("view13").camera()
            .set("viewoffset", new double[]{0.020316308364272118, 0.02666290474871358});

        // xy-view
        model.component("compt1").view().create("view9", "geom1");
        model.component("compt1").view("view9").hideEntities().create("hide1");
        model.component("compt1").view("view9").hideEntities("hide1").named("sel_CylDom1");
        model.component("compt1").view("view9").camera().set("projection", "orthographic");
        model.component("compt1").view("view9").camera().set("orthoscale", 1.667222022661008E-5);
        model.component("compt1").view("view9").camera().set("zoomanglefull", 12.294098854064941);
        model.component("compt1").view("view9").camera().set("position", new double[]{0, 0, 7.740136061329395E-5});
        model.component("compt1").view("view9").camera().set("up", new double[]{0, 1, 4.371138828673793E-8});
        model.component("compt1").view("view9").camera().set("viewoffset", new double[]{0, -0.03157894655277854});

        // yz-view
        model.component("compt").view().duplicate("view10", "view9");
        model.component("compt1").view("view10").camera().set("projection", "orthographic");
        model.component("compt1").view("view10").camera().set("orthoscale", 2.8741840196744306E-6);
        model.component("compt1").view("view10").camera().set("zoomanglefull", 2.1273488998413086);
        model.component("compt1").view("view10").camera().set("position", new double[]{7.740136061329395E-5, 0, 0});
        model.component("compt1").view("view10").camera().set("up", new double[]{4.371138828673793E-8, 0, 1});
        model.component("compt1").view("view10").camera().set("viewoffset", new double[]{0, -0.031578892120405246});

        
        model.component("compt1").view("view9").set("locked", true);
        model.component("compt1").view("view10").set("locked", true);

        // nanobeam + cyl
        // perspective
        model.component("compt1").view().create("view5", "geom1");
        model.component("compt1").view("view5").camera().set("orthoscale", 2.8267897505429573E-5);
        model.component("compt1").view("view5").camera().set("zoomanglefull", 18.334400177001953);
        model.component("compt1").view("view5").camera()
        .set("position", new double[]{-4.5061231503495947E-5, -6.008164200466126E-5, 4.5061231503495947E-5});
        model.component("compt1").view("view5").camera()
        .set("up", new double[]{0.3086974024772644, 0.4115965962409973, 0.8574929237365723});
        model.component("compt1").view("view5").camera()
        .set("viewoffset", new double[]{0.00626472570002079, 0.02564857597206975});

        // xy-view
        model.component("compt1").view().create("view11", "geom1");
        model.component("compt1").view("view11").label("View 11 full xy");
        model.component("compt1").view("view11").camera().set("orthoscale", 1.7526896044728346E-5);
        model.component("compt1").view("view11").camera().set("zoomanglefull", 11.427816390991211);
        model.component("compt1").view("view11").camera().set("position", new double[]{0, 0, 8.758329204283655E-5});
        model.component("compt1").view("view11").camera().set("up", new double[]{0, 1, 4.371138828673793E-8});


        // yz-view
        model.component("compt1").view().create("view12", "geom1");
        model.component("compt1").view("view12").label("View 12 full yz");
        model.component("compt1").view("view12").camera().set("orthoscale", 1.5630144844180904E-5);
        model.component("compt1").view("view12").camera().set("zoomanglefull", 10.198016166687012);
        model.component("compt1").view("view12").camera().set("position", new double[]{8.758329204283655E-5, 0, 0});
        model.component("compt1").view("view12").camera().set("up", new double[]{4.371138828673793E-8, 0, 1});

    }
    private static void mirdset_setvars() {

        model.result().dataset("mir3").set("hasvar", true);
        model.result().dataset("mir3").set("spacevars", new String[]{"mir3x", "mir3y", "mir3z"});
        model.result().dataset("mir3").set("sidevar", "mir3side");
        
    }
    private static void mirsecdset() {
        model.result().dataset().create("mir1", "Mirror3D");
        // model.result().dataset("mir1").set("data", "dset2");
        model.result().dataset("mir1").set("data", "dset1");
        model.result().dataset("mir1").set("quickplane", "xy");
        // model.result().dataset("mir1").set("quickplane", "zx");
        model.result().dataset("mir1").set("quicky", 0);
        model.result().dataset("mir1").set("hasvar", true);
        model.result().dataset("mir1").set("sidevar", "mir1side1");
        model.result().dataset("mir1").set("spacevars", new String[]{"mir1x1", "mir1y", "mir1z"});
        // model.result().dataset("mir1").set("vectortrans", "antisymmetric");
        model.result().dataset("mir1").set("vectortrans", "symmetric");
        // model.result().dataset("mir1").set("removesymelem", true);
        model.result().dataset("mir1").set("removesymelem", false);

        
        model.result().dataset().create("mir2", "Mirror3D");
        model.result().dataset("mir2").set("data", "mir1");
        // model.result().dataset("mir2").set("quickplane", "xy");
        model.result().dataset("mir2").set("quickplane", "yz");
        // model.result().dataset("mir2").set("vectortrans", "antisymmetric");
        model.result().dataset("mir2").set("vectortrans", "symmetric");

        model.result().dataset().create("dset3", "Solution");
        model.result().dataset("dset3").label("Soln 1");
        model.result().dataset("dset3").tag("sol1dset");
        model.result().dataset().create("dset3", "Solution");
        model.result().dataset("dset3").label("Soln 2");
        model.result().dataset("dset3").set("solution", "sol2");
        model.result().dataset("dset3").tag("sol2dset");
        model.result().dataset("sol1dset").label("Mech soln");
        model.result().dataset("sol1dset").tag("msoldset");
        model.result().dataset("sol2dset").label("Opt soln");
        model.result().dataset("sol2dset").tag("osoldset");
        model.result().dataset().create("mir1", "Mirror3D");
        model.result().dataset("mir1").label("Mech sol mir x");
        model.result().dataset("mir1").set("data", "dset2");
        model.result().dataset("mir1").set("data", "msoldset");
        model.result().dataset().create("mir2", "Mirror3D");
        model.result().dataset("mir2").label("Mec sol mir y");
        model.result().dataset("mir2").set("data", "mir1");
        model.result().dataset("mir2").set("quickplane", "xz");
        model.result().dataset().create("mir3", "Mirror3D");
        model.result().dataset("mir3").label("Opt sol mir x");
        model.result().dataset("mir3").set("data", "osoldset");
        model.result().dataset("mir3").set("vectortrans", "antisymmetric");
        model.result().dataset().create("mir4", "Mirror3D");
        model.result().dataset("mir4").label("Opt sol mir y");
        model.result().dataset("mir4").set("data", "mir3");
        model.result().dataset("mir4").set("quickplane", "xz");
        model.result().dataset("mir4").set("vectortrans", "antisymmetric");
        model.result("pg1").run();
        model.result("pg1").set("data", "msoldset");
        model.result("pg1").set("looplevel", new int[]{16});
        model.result("pg1").create("vol1", "Volume");
        model.result("pg1").run();
        model.result("pg1").feature("vol1").set("filteractive", true);
        model.result("pg1").feature("vol1").set("filteractive", false);
        model.result("pg1").run();
        model.result("pg1").run();
        model.result("pg1").feature("vol1").create("filt1", "Filter");
        model.result("pg1").run();
        model.result("pg1").feature("vol1").feature("filt1").set("expr", "dom");
        model.result("pg1").run();
        model.result("pg1").feature("vol1").feature("filt1").set("expr", "dom==2");
        model.result("pg1").run();
        model.result("pg1").feature("vol1").feature("filt1").set("expr", "dom==1");
        model.result("pg1").run();
        model.result("pg1").feature("vol1").feature().remove("filt1");
        model.result("pg1").run();
        model.study("std1").feature("eig").set("useadvanceddisable", true);
        model.study("std1").feature("eig").set("useadvanceddisable", false);
        model.sol("sol1").feature("st2").set("useent", "selected");
        model.sol("sol1").feature("st2").set("entsel", new String[]{"sel_NBdom"});
        model.sol("sol1").updateSolution();
        model.result("pg1").run();
        model.result("pg1").selection().geom("geom", 3);
        model.result("pg1").selection().named("sel_NBdom");
        model.result("pg1").run();
        model.result("pg1").selection().inherit(false);
        model.result("pg1").run();
        model.result("pg1").selection().inherit(true);
        model.result("pg1").set("showhiddenobjects", true);
        model.result("pg1").set("showhiddenobjects", false);
        model.result("pg1").run();
        model.result("pg1").feature("vol1").create("sel1", "Selection");
        model.result("pg1").feature("vol1").feature("sel1").selection().named("sel_NBdom");
        model.result("pg1").run();
        model.result("pg1").feature("vol1").feature().remove("sel1");
        model.result("pg1").run();
        model.result("pg1").feature("vol1").create("def1", "Deform");
        model.result("pg1").run();
        model.result("pg1").run();
        model.result("pg1").set("data", "mir1");
        model.result("pg1").run();
        model.result("pg1").set("data", "mir2");
        model.result("pg1").run();
        model.component("compt").view().duplicate("view7", "view1");
        model.component("compt").view("view7").hideObjects().create("hide1");
        model.component("compt").view("view7").hideObjects("hide1").init(3);
        model.component("compt").view("view7").hideObjects("hide1").set("trisymBeamHoles", 1);
        model.result("pg1").run();
        model.result("pg1").set("view", "view7");
        model.result("pg1").run();
        model.result("pg1").set("edges", false);
        model.result("pg1").run();
        model.result().create("pg2", "PlotGroup3D");
        model.result("pg2").run();
        model.result("pg2").create("mslc1", "Multislice");
        model.result("pg2").run();
        model.result("pg2").set("data", "osoldset");
        model.result("pg2").set("looplevel", new int[]{2});
        model.result("pg2").run();
        model.result("pg2").feature("mslc1").set("expr", "ewfd.normE");
        model.result("pg2").feature("mslc1").set("multiplanexmethod", "coord");
        model.result("pg2").feature("mslc1").set("xcoord", "a/2*(1-maxdef)");
        model.result("pg2").feature("mslc1").set("multiplaneymethod", "coord");
        model.result("pg2").feature("mslc1").set("ycoord", 0);
        model.result("pg2").feature("mslc1").set("multiplanezmethod", "coord");
        model.result("pg2").feature("mslc1").set("zcoord", "th/2");
        model.result("pg2").run();
        model.result("pg2").run();
        model.result("pg2").set("view", "view1");
        model.result("pg2").run();
        model.result("pg2").run();
        model.result("pg2").set("data", "mir3");
        model.result("pg2").run();
        model.result("pg2").set("data", "mir4");
        model.result("pg2").run();
        model.result("pg2").set("edges", false);
        model.result("pg2").run();
        model.result("pg2").run();
        model.result("pg2").feature("mslc1").set("expr", "ewfd.Ey");
        model.result("pg2").run();
        model.result().dataset("mir3").set("vectortrans", "symmetric");
        model.result().dataset("mir3").set("vectortrans", "antisymmetric");
        model.result("pg1").run();
        model.result("pg2").run();
        model.result("pg2").set("edges", true);
        model.result("pg2").run();
        model.result().dataset("mir3").set("vectortrans", "symmetric");
        model.result("pg2").run();
        model.result("pg2").run();
        model.result("pg2").run();
        model.result("pg2").set("data", "mir3");
        model.result("pg2").run();
        model.result("pg2").set("data", "mir4");
        model.result("pg2").run();
        model.result().dataset("mir3").set("vectortrans", "antisymmetric");
        model.result().dataset("mir4").set("vectortrans", "symmetric");
        model.result("pg2").run();
        model.result("pg2").run();
        model.result("pg2").set("data", "mir3");
        model.result("pg2").run();
        model.result("pg2").set("data", "mir4");
        model.result("pg2").run();
        model.result().dataset("mir4").set("vectortrans", "antisymmetric");
        model.result("pg2").run();
        model.result().dataset().create("sec1", "Sector3D");
        model.result().dataset("sec1").set("data", "osoldset");
        model.result().dataset("sec1").set("method", "pointdir");
        model.result().dataset("sec1").label("opt sec dset");
        model.result().dataset("sec1").set("method", "twopoint");
        model.result().dataset("sec1").set("include", "manual");
        model.result().dataset("sec1").set("include", "all");
        model.result().dataset("sec1").set("trans", "rotrefl");
        model.result().dataset("sec1").set("sectors", 4);
        model.result().dataset("sec1").set("rotinv", true);
        model.result().dataset("sec1").set("reflinv", true);
        model.result("pg2").run();
        model.result("pg2").set("data", "mir2");
        model.result("pg2").set("data", "sec1");
        model.result("pg2").run();
        model.result().dataset("sec1").set("rotinv", false);
        model.result("pg2").run();
        model.result().dataset("sec1").set("reflinv", false);
        model.result("pg2").run();
        model.result().dataset("sec1").set("reflinv", true);
        model.result("pg2").run();
        model.result().dataset("sec1").set("rotinv", true);
        model.result().dataset("sec1").set("reflinv", false);
        model.result("pg2").run();
        model.result().dataset("mir4").set("quickplane", "zx");
        model.result("pg2").run();
        model.result("pg2").set("data", "mir4");
        model.result("pg2").run();
        model.result().dataset("mir3").set("quickplane", "zy");
        model.result("pg2").run();
        model.result().dataset("mir3").set("vectortrans", "symmetric");
        model.result("pg2").run();
        model.result().dataset("mir4").set("vectortrans", "symmetric");
        model.result("pg2").run();
        model.result("pg2").run();
        model.result().dataset("mir3").set("vectortrans", "antisymmetric");
        model.result("pg2").run();
        model.result().dataset("sec1").set("sectors", 2);
        model.result("pg2").run();
        model.result("pg2").set("data", "sec1");
        model.result("pg2").run();
        model.result().dataset("sec1").label("opt sec dset y");
        model.result().dataset().create("sec2", "Sector3D");
        model.result().dataset("sec2").label("opt sec dset ");
        model.result().dataset("sec1").label("opt sec dset x");
        model.result().dataset("sec2").label("opt sec dset y");
        model.result().dataset("sec1").set("method", "pointdir");
        model.result().dataset("sec1").set("trans", "rot");
        model.result().dataset("sec1").set("trans", "rotrefl");
        model.result().dataset("sec1").set("reflaxis", new int[]{0, 0, 0});
        model.result().dataset("sec1").set("reflaxis", new int[]{0, 1, 0});
        model.result().dataset("sec2").set("data", "sec1");
        model.result().dataset("sec2").set("trans", "rotrefl");
        model.result().dataset("sec2").set("method", "pointdir");
        model.result("pg2").run();
        model.result().dataset("sec1").set("reflinv", true);
        model.result("pg2").run();
        model.result("pg2").set("data", "sec2");
        model.result("pg2").run();
        model.result().dataset("sec2").set("reflinv", true);
        model.result("pg2").run();
        model.result().dataset("sec2").set("reflinv", false);
        model.result("pg2").run();
        model.result("pg2").feature("mslc1").set("expr", "ewfd.Ex");
        model.result("pg2").run();
        model.result("pg2").feature("mslc1").set("expr", "ewfd.Ez");
        model.result("pg2").run();
        model.result().dataset("sec1").set("sectors", 4);
        model.result("pg2").run();
        model.result("pg2").set("data", "sec1");
        model.result("pg2").run();
        model.result("pg2").run();
        model.result("pg2").feature("mslc1").set("expr", "ewfd.Ey");
        model.result("pg2").run();
        model.result("pg2").feature("mslc1").set("expr", "ewfd.Ex");
        model.result("pg2").run();
        model.result().dataset("sec1").set("rotinv", false);
        model.result("pg2").run();
        model.result("pg2").run();
        model.result("pg2").run();
        model.result("pg2").run();
        app.mainWindow().set("title", "Testnanobeam02Res testmirdset");
        model.result().dataset("mir3").set("planetype", "general");
        model.result().dataset("mir3").set("genmethod", "pointnormal");
        model.result().dataset("mir3").set("genpnvec", new int[]{-1, 0, 1});
        model.result().dataset("mir3").set("genpnvec", new int[]{-1, 0, 0});
        model.result().dataset("mir4").set("planetype", "general");
        model.result().dataset("mir4").set("genmethod", "pointnormal");
        model.result().dataset("mir4").set("genpnvec", new int[]{0, 0, 0});
        model.result().dataset("mir4").set("genpnvec", new int[]{0, -1, 0});
        model.result("pg2").run();
        model.result("pg2").run();
        model.result("pg2").set("data", "mir4");
        model.result("pg2").run();
        model.result("pg2").run();
        model.result("pg2").feature("mslc1").set("expr", "ewfd.Ey");
        model.result("pg2").run();
        model.result("pg2").feature("mslc1").set("expr", "ewfd.Ez");
        model.result("pg2").run();
        model.result("pg2").feature("mslc1").set("expr", "ewfd.Ey");
        model.result("pg2").run();
        model.result("pg2").feature("mslc1").set("expr", "ewfd.Ex");
        model.result("pg2").run();
        model.result().dataset("mir4").set("genpnvec", new int[]{0, 1, 0});
        model.result("pg2").run();
        model.result("pg2").feature("mslc1").set("expr", "ewfd.Ey");
        model.result("pg2").run();
        model.result().dataset("mir4").set("vectortrans", "antisymmetric");
        model.result("pg2").run();
        model.result("pg2").run();
        model.result("pg2").run();
        model.result("pg2").run();
        model.result("pg2").set("data", "mir3");
        model.result("pg2").run();
        model.result("pg2").set("data", "mir4");
        model.result("pg2").run();
        model.result("pg2").run();
        model.result("pg2").feature("mslc1").set("expr", "ewfd.Ex");
        model.result("pg2").run();
        model.result("pg2").feature("mslc1").set("expr", "ewfd.Ez");
        model.result("pg2").run();
        model.result().dataset("mir4").set("vectortrans", "symmetric");
        model.result("pg2").run();
        model.result("pg2").feature("mslc1").set("expr", "ewfd.Ey");
        model.result("pg2").run();
        model.result("pg2").feature("mslc1").set("expr", "ewfd.normE");
        model.result("pg2").run();
        model.result("pg2").feature("mslc1").set("expr", "ewfd.Ey");
        model.result("pg2").run();
        model.result("pg2").run();
        model.result("pg2").set("looplevel", new int[]{1});
        model.result("pg2").run();
        model.result("pg2").set("looplevel", new int[]{2});
        model.result("pg2").run();
        model.result("pg2").run();
        model.result().dataset("sec1").set("method", "twopoint");
        model.result().dataset("sec1").set("reflaxis", new String[]{"0", "", "0"});
        model.result().dataset("sec1").set("reflaxis", new String[]{"0", "", "1"});
        model.result().dataset("sec1").set("reflaxis", new int[]{0, 0, 1});
        model.result().dataset("sec1").set("reflaxis", new int[]{1, 0, 1});
        model.result().dataset("sec1").set("reflaxis", new int[]{1, 0, 0});
        model.result().dataset("sec1").set("reflinv", false);
        model.result().dataset("sec1").set("rotinv", true);
        model.result("pg2").run();
        model.result("pg2").run();
        model.result("pg2").set("data", "sec1");
        model.result("pg2").run();
        model.result("pg2").run();
        model.result("pg2").feature("mslc1").set("expr", "ewfd.Ex");
        model.result("pg2").run();
        model.result("pg2").feature("mslc1").set("expr", "ewfd.Ez");
        model.result("pg2").run();
        model.result("pg2").feature("mslc1").set("colortable", "WaveLightClassic");
        model.result("pg2").feature("mslc1").set("colortable", "WaveLight");
        model.result("pg2").feature("mslc1").set("colortable", "WaveLightClassic");
        model.result("pg2").run();
        model.result("pg2").run();
        model.result("pg2").set("data", "mir4");
        model.result("pg2").run();
        model.result().dataset("mir4").set("vectortrans", "antisymmetric");
        model.result("pg2").run();
        model.result("pg2").feature("mslc1").set("expr", "ewfd.Ey");
        model.result("pg2").run();
        model.result("pg2").feature("mslc1").set("expr", "ewfd.Ex");
        model.result("pg2").run();
        model.result().dataset("mir4").set("genpnvec", new int[]{0, -1, 0});
        model.result("pg2").run();
        model.result("pg2").feature("mslc1").set("expr", "ewfd.Ey");
        model.result("pg2").run();
        model.result().dataset("mir4").set("data", "osoldset");
        model.result("pg2").run();

    }
    private static void defaultPGs() {
        model.sol("sol1").updateSolution();
        model.result().create("pg1", "PlotGroup3D");
        model.result("pg1").set("data", "dset1");
        model.result("pg1").setIndex("looplevel", 1, 0);
        model.result("pg1").label("Mode Shape (smech)");
        model.result("pg1").set("showlegends", false);
        model.result("pg1").create("surf1", "Surface");
        model.result("pg1").feature("surf1").set("expr", new String[]{"solid.disp"});
        model.result("pg1").feature("surf1").set("threshold", "manual");
        model.result("pg1").feature("surf1").set("thresholdvalue", 0.2);
        model.result("pg1").feature("surf1").set("colortable", "Rainbow");
        model.result("pg1").feature("surf1").set("colortabletrans", "none");
        model.result("pg1").feature("surf1").set("colorscalemode", "linear");
        model.result("pg1").feature("surf1").set("colortable", "AuroraBorealis");
        model.result("pg1").feature("surf1").create("def", "Deform");
        model.result("pg1").feature("surf1").feature("def").set("expr", new String[]{"u", "v", "w"});
        model.result("pg1").feature("surf1").feature("def").set("descr", "Displacement field");
        model.result().evaluationGroup().create("std1EvgFrq", "EvaluationGroup");
        model.result().evaluationGroup("std1EvgFrq").set("data", "dset1");
        model.result().evaluationGroup("std1EvgFrq").label("Eigenfrequencies (Study 1)");
        model.result().evaluationGroup("std1EvgFrq").create("gev1", "EvalGlobal");
        model.result().evaluationGroup("std1EvgFrq").feature("gev1").setIndex("expr", "2*pi*freq", 0);
        model.result().evaluationGroup("std1EvgFrq").feature("gev1").setIndex("unit", "rad/s", 0);
        model.result().evaluationGroup("std1EvgFrq").feature("gev1").setIndex("descr", "Angular frequency", 0);
        model.result().evaluationGroup("std1EvgFrq").feature("gev1").setIndex("expr", "imag(freq)/abs(freq)", 1);
        model.result().evaluationGroup("std1EvgFrq").feature("gev1").setIndex("unit", "1", 1);
        model.result().evaluationGroup("std1EvgFrq").feature("gev1").setIndex("descr", "Damping ratio", 1);
        model.result().evaluationGroup("std1EvgFrq").feature("gev1").setIndex("expr", "abs(freq)/imag(freq)/2", 2);
        model.result().evaluationGroup("std1EvgFrq").feature("gev1").setIndex("unit", "1", 2);
        model.result().evaluationGroup("std1EvgFrq").feature("gev1").setIndex("descr", "Quality factor", 2);
        model.result().evaluationGroup("std1EvgFrq").run();
        model.result().create("pg2", "PlotGroup3D");
        model.result("pg2").label("Electric Field (ewfd)");
        model.result("pg2").set("frametype", "spatial");
        model.result("pg2").feature().create("mslc1", "Multislice");
        model.result("pg2").feature("mslc1").set("expr", "ewfd.normE");
        model.result("pg2").feature("mslc1").set("colortable", "RainbowLight");
        model.result("pg2").feature("mslc1").set("smooth", "internal");
        model.result("pg2").feature("mslc1").set("data", "parent");model.result("pg2").run();
        model.result("pg2").feature("mslc1").set("multiplanexmethod", "coord");
        model.result("pg2").feature("mslc1").set("xcoord", "a/2*(1-maxdef)");
        model.result("pg2").feature("mslc1").set("multiplaneymethod", "coord");
        model.result("pg2").feature("mslc1").set("ycoord", 0);
        model.result("pg2").feature("mslc1").set("multiplanezmethod", "coord");
        model.result("pg2").feature("mslc1").set("zcoord", "th/2");
        model.result("pg2").run();
        model.result("pg2").feature("mslc1").set("expr", "ewfd.Ey");
        model.result("pg2").run();

        model.result().numerical().create("gev1", "EvalGlobal");
        model.result().numerical("gev1").label("Eigenfrequencies (ewfd)");
        model.result().numerical("gev1").set("data", "dset1");
        model.result().numerical("gev1").set("expr", new String[]{"ewfd.freq", "ewfd.Qfactor"});
        model.result().numerical("gev1").set("unit", new String[]{"Hz", "1"});
        model.result().table().create("tbl1", "Table");
        model.result().numerical("gev1").set("table", "tbl1");
        model.result().numerical("gev1").run();
        model.result().numerical("gev1").setResult();
        model.result("pg1").run();
        app.mainWindow().set("title", "Testnanobeam02Res");
        model.result().numerical("gev2").computeResult();
        model.result().numerical("gev2").computeResult();
        model.result().numerical("gev2").computeResult();
        model.result().numerical("gev2").set("data", "dset2"); // = sol store 1 = opt sims
        model.result().numerical("gev2").set("data", "dset1");

        model.result().numerical().create("gev3", "EvalGlobal");
        model.result().numerical("gev3").set("data", "dset2");
        model.result().numerical("gev3").setIndex("expr", "ewfd.Qfactor", 0);
        model.result().table().create("tbl3", "Table");
        model.result().table("tbl3").comments("Global Evaluation 3 {gev3}");
        model.result().numerical("gev3").set("table", "tbl3");
        model.result().numerical("gev3").setResult();

        
        model.result().evaluationGroup().create("eg1", "EvaluationGroup");
        model.result().evaluationGroup("eg1").set("data", "dset2");
        model.result().evaluationGroup("eg1").set("data", "dset1");
        model.result().evaluationGroup("eg1").create("gev1", "EvalGlobal");
        model.result().evaluationGroup("eg1").feature("gev1").setIndex("expr", "gMB", 0);
        model.result().evaluationGroup("eg1").feature("gev1").setIndex("expr", "gPE", 1);
        model.result().evaluationGroup("eg1").feature("gev1").setIndex("expr", "gMB+gPE", 2);
        model.result().evaluationGroup("eg1").run();
        model.result().evaluationGroup("eg1").create("gev2", "EvalGlobal"); model.result().table().create("tbl5", "Table");
        model.result().evaluationGroup("eg1").copyToTable("tbl5");
        model.result().table().remove("tbl5");
        model.result().evaluationGroup("eg1").set("type", "general");
        model.result().evaluationGroup("eg1").set("type", "none");
        model.result("pg2").run();

        model.result().evaluationGroup("eg1").feature("gev2").set("data", "dset2");
        model.result().evaluationGroup("eg1").feature("gev2").setIndex("expr", "Vmode", 0);
        model.result().evaluationGroup("eg1").feature("gev2").setIndex("expr", "Vmodeo", 0);
        model.result().evaluationGroup("eg1").run();
        model.result().evaluationGroup("eg1").feature("gev1").set("data", "none");
        model.result().evaluationGroup("eg1").feature("gev1").set("data", "parent");
        model.result().evaluationGroup("eg1").feature("gev1").set("data", "dset1");
        model.result().evaluationGroup("eg1").feature("gev1").setIndex("looplevelinput", "first", 0);
        model.result().evaluationGroup("eg1").feature("gev1").setIndex("looplevelinput", "last", 0);
        model.result().evaluationGroup("eg1").run();
        model.result().evaluationGroup("eg1").feature("gev1").set("solutionparams", "parent");
        model.result().evaluationGroup("eg1").run();
        model.result().table().create("tbl4", "Table");
        model.result().evaluationGroup("eg1").copyToTable("tbl4");


    }
    private static void gevGOM() {
        model.result().numerical().create("gev2", "EvalGlobal");
        model.result().numerical("gev2").setIndex("expr", "gMB/1000", 0);
        model.result().numerical("gev2").setIndex("expr", "gPE/1000", 1);
        model.result().numerical("gev2").setIndex("expr", "(gMB+gPE)/1000", 2);
        model.result().table().create("tbl2", "Table");
        model.result().table("tbl2").comments("Global Evaluation 2 {gev2}");
        model.result().numerical("gev2").set("table", "tbl2");
        model.result().numerical("gev2").setResult();
        String[] res16 = model.result().numerical("gev2").computeResult()[0][15]; // for flapping mode
    }
    private static void volumeint() {
        model.result().numerical().create("int1", "IntVolume");
        model.result().numerical("int1").selection().named("sel_dom");
        model.result().numerical("int1").setIndex("expr", "epsilon0_const*ewfd.epsilonr_iso*abs(ewfd.normE)^2", 0);
        model.result().numerical("int1")
            .setIndex("expr", "symFac*epsilon0_const*ewfd.epsilonr_iso*abs(ewfd.normE)^2/maxopNB(epsilon0_const*ewfd.epsilonr_iso*abs(ewfd.normE)^2)/(0.5*ewfd.lambda0/sqrt(ewfd.epsilonr_iso))^3", 1);
        model.result().numerical("int1").set("table", "tbl2");
        model.result().numerical("int1").run();
        model.result().numerical("int1").computeResult()[0][0][0];  // eval real scalar 
        model.result().numerical("int1").computeResult()[0];        // eval real matrix
        model.result().numerical("int1").computeResult()[1][0][0];  // eval imag scalar
        model.result().numerical("int1").computeResult()[1];        // eval imag matrix


    }
    private static void vars() {
        model.component("compt").variable().create("var1");
        model.component("compt").variable("var1").set("Dn2", "n^2 - 1");
        model.component("compt").variable("var1").set("Dn2_1", "1/n^2 - 1");
        model.component("compt").variable("var1").set("Dn2", "root.n^2 - 1");
        model.component("compt").variable("var1").set("Dn2_1", "1/root.n^2 - 1");
        model.component("compt").variable("var1").set("epsE2", "root.epsilon0_const*ewfd.epsrAv*abs(ewfd.normE)^2");
        model.component("compt").variable("var1").descr("epsE2", "eps*|E|^2");
        model.sol("osolv").updateSolution();
        model.result().numerical("gev1").setIndex("expr", "4*intopAll(epsE2)/maxopAll(epsE2)", 2);
        model.result().table().remove("tbl2");
        model.result().table().remove("tbl1");
        model.result().table().create("tbl1", "Table");
        model.result().table("tbl1").comments("Global Evaluation 1 {gev1}");
        model.result().numerical("gev1").set("table", "tbl1");
        model.result().numerical("gev1").setResult();
        model.result().numerical("gev1")
            .setIndex("expr", "4*intopAll(epsE2)/maxopAll(epsE2)/(0.5*ewfd.lambda0/root.n)^3", 3);
        model.result().table().remove("tbl1");
        model.result().table().create("tbl1", "Table");
        model.result().table("tbl1").comments("Global Evaluation 1 {gev1}");
        model.result().numerical("gev1").set("table", "tbl1");
        model.result().numerical("gev1").setResult();
        model.result().numerical("gev1").setIndex("expr", "ewfd.epsrAv", 4);
        model.result().table().create("tbl2", "Table");
        model.result().table("tbl2").comments("Global Evaluation 1 {gev1}");
        model.result().numerical("gev1").set("table", "tbl2");
        model.component("compt").variable("var1")
            .set("epsE2", "root.epsilon0_const*material.def.epsilonr_iso*abs(ewfd.normE)^2");
        model.sol("osolv").updateSolution();
        model.result().numerical("gev1").setIndex("expr", "material.ded.epsilonr_iso", 4);
        model.result().table().remove("tbl2");
        model.result().table().remove("tbl1");
        model.result().table().create("tbl1", "Table");
        model.result().table("tbl1").comments("Global Evaluation 1 {gev1}");
        model.result().numerical("gev1").set("table", "tbl1");
        model.result().numerical("gev1").setIndex("expr", "material.def.epsilonr_iso", 4);
        model.result().numerical("gev1").set("table", "tbl1");
        model.result().numerical("gev1").setIndex("expr", "", 4);
        model.result().table().create("tbl2", "Table");
        model.result().table("tbl2").comments("Global Evaluation 1 {gev1}");
        model.result().numerical("gev1").set("table", "tbl2");
        model.result().numerical("gev1").setResult();
        model.result().numerical("gev1").setIndex("expr", "4*intopNB(epsE2)/maxopNB(epsE2)", 2);
        model.result().numerical("gev1")
            .setIndex("expr", "4*intopNB(epsE2)/maxopNB(epsE2)/(0.5*ewfd.lambda0/root.n)^3", 3);
        model.result().table().create("tbl3", "Table");
        model.result().table("tbl3").comments("Global Evaluation 1 {gev1}");
        model.result().numerical("gev1").set("table", "tbl3");
        model.result().numerical("gev1").setResult();
        model.result().numerical().create("gev2", "EvalGlobal");
        model.result().numerical("gev2").set("data", "mdset");
        model.result().numerical("gev1").set("data", "odset");
        model.result().table().remove("tbl3");
        model.result().table().remove("tbl1");
        model.result().table().remove("tbl2");
        model.result().table().create("tbl1", "Table");
        model.result().table("tbl1").comments("Global Evaluation 1 {gev1}");
        model.result().numerical("gev1").set("table", "tbl1");
        model.result().numerical("gev1").setResult();
        model.result().numerical("gev2")
            .setIndex("expr", "4*material.def.rho*intopNB(solid.disp^2)/maxopNB(solid.disp^2)", 0);
        model.result().table().create("tbl2", "Table");
        model.result().table("tbl2").comments("Global Evaluation 2 {gev2}");
        model.result().numerical("gev2").set("table", "tbl2");
        model.result().numerical("gev2").setIndex("expr", "4*root.rho_d*intopNB(solid.disp^2)/maxopNB(solid.disp^2)", 0);
        model.result().numerical("gev2").set("table", "tbl2");
        model.result().numerical("gev2").setResult();
        model.result().numerical("gev2")
            .setIndex("expr", "sqrt(hbar_const/(2*(4*root.rho_d*intopNB(solid.disp^2)/maxopNB(solid.disp^2))*solid.omega))", 1);
        model.result().numerical("gev2").set("table", "tbl2");
        model.result().numerical("gev2").appendResult();
    }
    private static void evals() {
        model.result().numerical().create("int1", "IntVolume");
        model.result().numerical("int1").set("data", "dset2");
        model.result().numerical("int1").selection().named("sel_NBdom");
        model.result().numerical("int1").setIndex("expr", "solid.rho*(solid.diap)^2", 0);
        model.result().table().create("tbl1", "Table");
        model.result().table("tbl1").comments("Volume Integration 1 {int1}");
        model.result().numerical("int1").set("table", "tbl1");
        model.result().numerical("int1").setIndex("expr", "solid.rho*(solid.disp)^2", 0);
        model.result().table().create("tbl2", "Table");
        model.result().table("tbl2").comments("Volume Integration 1 {int1}");
        model.result().numerical("int1").set("table", "tbl2");
        model.result().numerical("int1").setResult();
        model.result().numerical().create("gev1", "EvalGlobal");
        model.result().numerical("gev1").setIndex("expr", "eefd.Qfactor", 0);
        model.result().numerical("gev1").setIndex("expr", "ewfd.Qfactor", 0);
        model.result().table().create("tbl3", "Table");
        model.result().table("tbl3").comments("Global Evaluation 1 {gev1}");
        model.result().numerical("gev1").set("table", "tbl3");
        model.result().numerical("gev1").setResult();
        model.result().numerical().create("gev2", "EvalGlobal");
    }
    private static void createOMdsets() {
        // bnd datasets
        // dif1 = selection for MB
        model.result().dataset().duplicate("dset3", "dset1");
        model.result().dataset("dset3").label("Optical Sol (Bnd)");
        model.result().dataset("dset3").selection().geom("geom", 2);
        model.result().dataset("dset3").selection().named("dif1");
        model.result().dataset().duplicate("dset4", "dset2");
        model.result().dataset("dset4").label("Mechanical Sol (Bnd)");
        model.result().dataset("dset4").selection().geom("geom", 2);
        model.result().dataset("dset4").selection().named("dif1");

        // join datasets - bnd
        // loop over solnum, solnum2
        model.result().dataset().create("join1", "Join");
        model.result().dataset("join1").label("Join dset for MB");
        model.result().dataset("join1").set("data", "dset3");
        model.result().dataset("join1").set("solutions", "one");
        model.result().dataset("join1").set("solnum", 2);
        model.result().dataset("join1").set("data2", "dset4");
        model.result().dataset("join1").set("solutions2", "one");
        model.result().dataset("join1").set("solnum2", 16);
        model.result().dataset("join1").set("method", "explicit");
        // model.result().dataset("join1").set("method", "difference");
        // model.result().dataset("join1").set("method", "differencenorm");
        // model.result().dataset("join1").set("method", "general");
        // model.result().dataset("join1").set("method", "product");
        // model.result().dataset("join1").set("method", "quotient");
        // model.result().dataset("join1").set("method", "sum");
        // model.result().dataset("join1").set("method", "explicit");

        // datasets - vol
        model.result().dataset().duplicate("dset5", "dset1");
        model.result().dataset("dset5").label("Optical Sol (Dom)");
        model.result().dataset("dset5").selection().geom("geom", 3);
        model.result().dataset("dset5").selection().named("sel_NBdom");
        model.result().dataset().duplicate("dset6", "dset2");
        model.result().dataset("dset6").label("Mechanical Sol (Dom)");
        model.result().dataset("dset6").selection().geom("geom", 3);
        model.result().dataset("dset6").selection().named("sel_NBdom");

        // join datasets - vol
        model.result().dataset().create("join2", "Join");
        model.result().dataset("join2").set("data", "dset5");
        model.result().dataset("join2").set("solutions", "one");
        model.result().dataset("join2").set("solnum", 2);
        model.result().dataset("join2").set("data2", "dset6");
        model.result().dataset("join2").set("solutions2", "one");
        model.result().dataset("join2").set("solnum2", 16);
        model.result().dataset("join2").set("method", "explicit");
    }
    private static void meshcontrol() {
        model.component("compt").mesh("mesh").automatic(true);
        model.component("compt").mesh("mesh").autoMeshSize(5);
        model.component("compt").mesh("mesh").contribute("physics/smech", true);
        model.component("compt").mesh("mesh").contribute("physics/ewfd", true);
        model.component("compt").physics("ewfd").prop("MeshControl").set("SizeControlParameter", "FromStudy");
        model.study().create("std2");
        model.study("std2").create("eig", "Eigenfrequency");
        model.study("std2").feature("eig").set("ftplistmethod", "manual");
        model.study("std2").feature("eig").set("linpsolnum", "auto");
        model.study("std2").feature("eig").set("solnum", "auto");
        model.study("std2").feature("eig").set("notsolnum", "auto");
        model.study("std2").feature("eig").set("outputmap", new String[]{});
        model.study("std2").feature("eig").set("ngenAUX", "1");
        model.study("std2").feature("eig").set("goalngenAUX", "1");
        model.study("std2").feature("eig").set("ngenAUX", "1");
        model.study("std2").feature("eig").set("goalngenAUX", "1");
        model.study("std2").label("Optical Eigenmode Study");
        model.study("std2").feature("eig").set("eigsolver", "arpack");
        model.study("std2").feature("eig").set("eigmethod", "manual");
        model.study("std2").feature("eig").set("neigsactive", true);
        model.study("std2").feature("eig").set("neigs", 5);
        model.study("std2").feature("eig").set("eigunit", "Hz");
        model.study("std2").feature("eig").set("shift", "c_const/optWvl[m]");
        model.study("std2").feature("eig").setSolveFor("/physics/smech", false);
        model.study("std2").feature("eig").setSolveFor("/physics/ewfd", true);
        model.study("std2").feature("eig").set("usesol", true);
        model.study("std2").feature("eig").set("notsolmethod", "sol");
        model.study("std2").showAutoSequences("all");
        model.sol("sol2").label("Optical Eigenmode Solver");
        model.sol("sol2").feature("st1").set("useent", "selected");
        model.sol("sol2").feature("st1").set("entsel", new String[]{"sel_dom"});
        model.sol("sol2").feature("v1").set("control", "user");
        model.sol("sol2").feature("v1").set("control", "eig");
        model.sol("sol2").feature("e1").feature("d1").set("linsolver", "pardiso");
    }
    private static void addtoMat() {
        model.component("compt").material().create("diamond", "Common");
        model.component("compt").material("diamond").label("diamond");
        model.component("compt").material("diamond").propertyGroup("def").set("density", "rho_d");
        model.component("compt").material("diamond").propertyGroup()
            .create("AnisotropicVoGrp", "Anisotropic, Voigt notation");
        model.component("compt").material("diamond").propertyGroup("AnisotropicVoGrp")
            .set("DVo", new String[]{"D11", "D12", "D13", "0", "0", "0", "D12", "D11", "D13", "0", 
            "0", "0", "D13", "D13", "D33", "0", "0", "0", "0", "0", 
            "0", "D44", "0", "0", "0", "0", "0", "0", "D44", "0", 
            "0", "0", "0", "0", "0", "D66"});
        model.component("compt").material("diamond").selection().named("sel_dom");

        model.component("compt").material("diamond").selection().named("sel_NBdom");
        model.component("compt").material("diamond").propertyGroup("def").set("electricconductivity", "");
        model.component("compt").material("diamond").propertyGroup("def").set("relpermeability", "");
        model.component("compt").material("diamond").propertyGroup("def")
            .set("relpermittivity", new String[]{"2.386^2"});
        model.component("compt").material("diamond").propertyGroup("def").set("relpermeability", new String[]{"1"});
        model.component("compt").material("diamond").propertyGroup("def")
            .set("electricconductivity", new String[]{"1e-12"});
        model.component("compt").material("diamond").propertyGroup()
            .create("RefractiveIndex", "RefractiveIndex", "Refractive_index");
        model.component("compt").material("diamond").propertyGroup("RefractiveIndex").set("n", new String[]{"2.386"});
        model.component("compt").material().create("mat1", "Common");

        model.component("compt").material("mat1").label("Air");
        model.component("compt").material("mat1").tag("air");
        model.component("compt").material("air").selection().named("sel_CylDom");
        model.component("compt").material("air").propertyGroup("def").set("electricconductivity", "");
        model.component("compt").material("air").propertyGroup("def").set("relpermeability", "");
        model.component("compt").material("air").propertyGroup("def").set("relpermittivity", "");
        model.component("compt").material("air").propertyGroup("def").set("electricconductivity", new String[]{"0"});
        model.component("compt").material("air").propertyGroup("def").set("relpermeability", new String[]{"1"});
        model.component("compt").material("air").propertyGroup("def").set("relpermittivity", new String[]{"1"});
        model.component("compt").material("air").propertyGroup()
            .create("RefractiveIndex", "RefractiveIndex", "Refractive_index");
        model.component("compt").material("air").propertyGroup("RefractiveIndex").set("n", new String[]{"1"});

    }
    private static void newEwfd() {
        model.component("compt").physics().create("ewfd", "ElectromagneticWavesFrequencyDomain", "geom");
        model.component("compt").physics("ewfd").feature("wee1").set("DisplacementFieldModel", "RelativePermittivity");
        model.component("compt").physics("ewfd").feature("wee1").set("epsilonr_mat", "from_mat");
        model.component("compt").physics("ewfd").create("pmc1", "PerfectMagneticConductor", 2);

        
        // to apply to xsym plane
        model.component("compt").physics("ewfd").feature("pmc1").selection().named("sel1");

        model.component("compt").physics("ewfd").feature("pmc1").selection().named("sel_xsym");
        model.component("compt").physics("ewfd").feature("pmc1").selection().named("sel_cyl_xsym");
        model.component("compt").physics("ewfd").feature("pmc1").selection().set(1, 4, 7, 10);
        model.component("compt").physics("ewfd").create("sctr1", "Scattering", 2);
        model.component("compt").physics("ewfd").feature("sctr1").selection().named("sel_CylCurvBnd");

    }

    private static void newSme() {
        model.study().create("std1");
        model.study("std1").create("eig", "Eigenfrequency");
        model.study("std1").label("Mechanical Eigenmode Study");
        // auto-generated
        // model.study("std1").feature("eig").set("storefact", false);
        // model.study("std1").feature("eig").set("solnum", "auto");
        // model.study("std1").feature("eig").set("notsolnum", "auto");
        // model.study("std1").feature("eig").set("outputmap", new String[]{});
        // model.study("std1").feature("eig").set("ngenAUX", "1");
        // model.study("std1").feature("eig").set("goalngenAUX", "1");
        // model.study("std1").feature("eig").set("ngenAUX", "1");
        // model.study("std1").feature("eig").set("goalngenAUX", "1");
        // model.study("std1").feature("eig").setSolveFor("/physics/smech", true);
        // model.component("compt").common().create("mpf1", "ParticipationFactors");
        
        model.study("std1").feature("eig").set("shift", "5E9[Hz]");
        model.study("std1").feature("eig").set("eigsolver", "arpack");
        model.study("std1").feature("eig").set("eigmethod", "manual");
        model.study("std1").feature("eig").set("neigsactive", true);
        model.study("std1").feature("eig").set("neigs", 10);
        // // l = largest, s = smallest, r = real, i = imag
        // model.study("std1").feature("eig").set("eigwhich", "lr"); 
        // model.study("std1").feature("eig").set("eigwhich", "sr");
        // model.study("std1").feature("eig").set("eigwhich", "li");
        // model.study("std1").feature("eig").set("eigwhich", "si");
        model.study("std1").feature("eig").set("eigwhich", "lm");

        model.study("std1").feature("eig").set("useadvanceddisable", false);
        model.study("std1").feature("eig").setSolveFor("/physics/smech", true);

        // model.study("std1").showAutoSequences("all");
        model.sol().create("sol1");
        model.sol("sol1").attach("std1");
        model.sol("sol1").label("Mechanical Eigenmode Solver");
        model.sol("sol1").create("st1", "StudyStep");
        model.sol("sol1").create("v1", "Variables");
        model.sol("sol1").create("e1", "Eigenvalue");
        
    }
    private static void differenceSelection() {
        // model.component("compt").selection().create("dif1", "Difference");
        // model.component("compt").geom("geom").run();
        // model.component("compt").selection("dif1").set("entitydim", 2);
        // model.component("compt").selection("dif1").set("add", new String[]{"sel_bnd"});
        // model.component("compt").selection("dif1").set("add", new String[]{"sel_bnd", "sel_NBbnd"});
        // model.component("compt").selection("dif1").set("add", new String[]{"sel_bnd"});
        // model.component("compt").selection("dif1").set("subtract", new String[]{"sel_NBbnd"});

    }
    private static void newEwfd() {
        // model.component("comp").physics().create("ewfd", "ElectromagneticWavesFrequencyDomain", "beam");
        // model.study("mstudy").feature("mstd_eigv").setSolveFor("/physics/ewfd", true);
        // app.mainWindow().set("title", "ExampleOMC20190915 mechonly");
        // model.component("comp").physics("ewfd").create("sctr1", "Scattering", 2);
        // model.component("comp").physics("ewfd").feature("sctr1").selection().named("beam_cylXendSel");
        // model.component("comp").physics("ewfd").feature("sctr1").selection().named("beam_cylCurvSel");
        // model.component("comp").physics("ewfd").feature("sctr1").selection().named("beam_cylCurv2Sel");
        // model.component("comp").physics("ewfd").feature("sctr1").selection().named("beam_cylXendSel");
        // model.component("comp").physics("ewfd").feature("sctr1").selection().set(3, 86, 87, 88, 89);
        // model.component("comp").physics("ewfd").feature("sctr1").selection().set(3, 6, 86, 87, 88, 89);
        // model.component("comp").mesh("mesh").run();
        // model.study().create("std1");
        // model.study("std1").create("eig", "Eigenfrequency");
        // model.study("std1").feature("eig").set("plotgroup", "Default");
        // model.study("std1").feature("eig").set("ftplistmethod", "manual");
        // model.study("std1").feature("eig").set("linpsolnum", "auto");
        // model.study("std1").feature("eig").set("solnum", "auto");
        // model.study("std1").feature("eig").set("notsolnum", "auto");
        // model.study("std1").feature("eig").set("outputmap", new String[]{});
        // model.study("std1").feature("eig").set("ngenAUX", "1");
        // model.study("std1").feature("eig").set("goalngenAUX", "1");
        // model.study("std1").feature("eig").set("ngenAUX", "1");
        // model.study("std1").feature("eig").set("goalngenAUX", "1");
        // model.study("std1").feature("eig").setSolveFor("/physics/smech", false);
        // model.study("std1").feature("eig").setSolveFor("/physics/ewfd", true);
        // model.study("std1").label("Optical Eigenmode Study");
        // model.study("std1").feature("eig").set("neigsactive", true);
        // model.study("std1").feature("eig").set("neigs", 1);
        // model.study("std1").feature("eig").set("shift", "1");
        // model.study("std1").feature("eig").set("shift", "200");
        // model.study("std1").feature("eig").set("shift", "c_const/1.55[um]");
        // model.study("std1").showAutoSequences("all");
        // model.sol("sol1").label("Optical Eigenmode Solver");
        // model.sol("sol1").feature("e1").feature("dDef").set("linsolver", "pardiso");
        // model.sol("sol1").feature("e1").feature("dDef").active(true);
        // model.study("std1").createAutoSequences("all");
        // model.result().create("pg1", "PlotGroup3D");
        // model.result("pg1").label("Electric Field (ewfd)");
        // model.result("pg1").set("data", "dset1");
        // model.result("pg1").setIndex("looplevel", 1, 0);
        // model.result("pg1").set("frametype", "spatial");
        // model.result("pg1").feature().create("mslc1", "Multislice");
        // model.result("pg1").feature("mslc1").set("expr", "ewfd.normE");
        // model.result("pg1").feature("mslc1").set("colortable", "RainbowLight");
        // model.result("pg1").feature("mslc1").set("smooth", "internal");
        // model.result("pg1").feature("mslc1").set("data", "parent");
        // model.result().numerical().create("gev1", "EvalGlobal");
        // model.result().numerical("gev1").label("Eigenfrequencies (ewfd)");
        // model.result().numerical("gev1").set("data", "dset1");
        // model.result().numerical("gev1").set("expr", new String[]{"ewfd.freq", "ewfd.Qfactor"});
        // model.result().numerical("gev1").set("unit", new String[]{"THz", "1"});
        // model.result().table().create("tbl1", "Table");
        // model.result().numerical("gev1").set("table", "tbl1");
        // model.result().numerical("gev1").run();
        // model.result().remove("pg1");
        // model.result().numerical().remove("gev1");
        // model.component("comp").physics("ewfd").feature("wee1").set("minput_frequency_src", "userdef");
        // model.component("comp").physics("ewfd").feature("wee1").set("minput_frequency", "root.freq");
        // model.component("comp").physics("ewfd").feature("wee1").set("minput_temperature_src", "userdef");
        // model.component("comp").physics("ewfd").feature("wee1").set("DisplacementFieldModel", "RelativePermittivity");
        // model.component("comp").physics("ewfd").feature("wee1").set("epsilonr_mat", "userdef");
        // model.component("comp").physics("ewfd").feature("wee1").set("epsilonr_mat", "from_mat");
        // model.study("std1").createAutoSequences("all");
        // model.sol("sol1").runAll();
        // model.result().create("pg1", "PlotGroup3D");
        // model.result("pg1").label("Electric Field (ewfd)");
        // model.result("pg1").set("data", "dset1");
        // model.result("pg1").setIndex("looplevel", 1, 0);
        // model.result("pg1").set("frametype", "spatial");
        // model.result("pg1").feature().create("mslc1", "Multislice");
        // model.result("pg1").feature("mslc1").set("expr", "ewfd.normE");
        // model.result("pg1").feature("mslc1").set("colortable", "RainbowLight");
        // model.result("pg1").feature("mslc1").set("smooth", "internal");
        // model.result("pg1").feature("mslc1").set("data", "parent");
        // model.result().numerical().create("gev1", "EvalGlobal");
        // model.result().numerical("gev1").label("Eigenfrequencies (ewfd)");
        // model.result().numerical("gev1").set("data", "dset1");
        // model.result().numerical("gev1").set("expr", new String[]{"ewfd.freq", "ewfd.Qfactor"});
        // model.result().numerical("gev1").set("unit", new String[]{"THz", "1"});
        // model.result().table().create("tbl1", "Table");
        // model.result().numerical("gev1").set("table", "tbl1");
        // model.result().numerical("gev1").run();
        // model.result().numerical("gev1").setResult();
        // model.result("pg1").run();
        // model.result("pg1").run();
        // model.result("pg1").feature("mslc1").set("multiplaneymethod", "coord");
        // model.result("pg1").feature("mslc1").set("ycoord", 0);
        // model.result("pg1").run();
        // model.result("pg1").feature("mslc1").set("multiplanexmethod", "coord");
        // model.result("pg1").feature("mslc1").set("xcoord", 0);
        // model.result("pg1").run();
        // model.study("mstudy").feature("mstd_eigv").set("useadvanceddisable", false);
        // model.study("mstudy").feature("mstd_eigv").setSolveFor("/physics/ewfd", false);

    }
    private static void printPVals() {
        // // retrieves and prints eigenvalues using getPVals, getPValsImag
        // String[] strarr = new String[] {"v", "1", "2", "3", "4", "5", "6", "7", "8", "9", "10"};
        // for (String s : strarr) {
        // // for (int s = 1; s <= 10; s++) {
        //     String solname = "sol" + s;
        //     double[] pv = model.sol(solname).getPVals();
        //     double[] pvi = model.sol(solname).getPValsImag();
        //     int pvlen = pv.length;
        //     int pvilen = pvi.length;
        //     System.out.println(pvlen == pvilen);

            
        //     for (int i = 0; i < pvlen; i++) {
        //         double pRe = pv[i]/-2.0/Math.PI;
        //         double pIm = pvi[i]/-2.0/Math.PI;
        //         String pReStr = String.format("%.3e", pRe);
        //         String pImStr = String.format("%.3e", pIm);
        //         System.out.println(
        //             solname + ", i=" + i + ", " + 
        //             "-Re(p)/(2*pi) = " + pReStr + ", " + 
        //             "-Im(p)/(2*pi) = " + pImStr);
        //     }
        // }
    }
/* 
Rotated system
model.component("compt").coordSystem().create("sys2", "Rotated");
model.component("compt").coordSystem("sys2").set("angle", new String[]{"pi/4", "0", "0"});
model.component("compt").coordSystem("sys2").set("frametype", "material");

model.component("compt").physics("smech").feature("lemm1").set("coordinateSystem", "sys2");


*/



/* 
Getting eigenvalues
- prints out 2*pi*f

String[] strarr = new String[] {"v", "1", "2", "3", "4", "5", "6", "7", "8", "9", "10"};
for (String s : strarr) {
// for (int s = 1; s <= 10; s++) {
    String solname = "sol" + s;
    double[] pv = model.sol(solname).getPVals();
    double[] pvi = model.sol(solname).getPValsImag();
    int pvlen = pv.length;
    int pvilen = pvi.length;
    System.out.println(pvlen == pvilen);

    
    for (int i = 0; i < pvlen; i++) {
        System.out.println(solname + ", i=" + i + ", Re(p) = " + pv[i] + ", Im(p) = " + pvi[i]);
    }
    // System.out.println(solname + " PVals: " + Arrays.toString(pv));
    // System.out.println(solname + " PValsImag: " + Arrays.toString(pvi));
}

*/

// export

// // from testband1: use auto-generated plot grp and study eval

// model.study("study").createAutoSequences("all");
// model.batch("pbatch").run("compute");
// model.result().create("pg1", "PlotGroup3D");
// model.result("pg1").set("data", "dset1");
// model.result("pg1").setIndex("looplevel", 1, 0);
// model.result("pg1").label("Mode Shape (smech)");
// model.result("pg1").set("showlegends", false);
// model.result("pg1").create("surf1", "Surface");
// model.result("pg1").feature("surf1").set("expr", new String[]{"solid.disp"});
// model.result("pg1").feature("surf1").set("threshold", "manual");
// model.result("pg1").feature("surf1").set("thresholdvalue", 0.2);
// model.result("pg1").feature("surf1").set("colortable", "Rainbow");
// model.result("pg1").feature("surf1").set("colortabletrans", "none");
// model.result("pg1").feature("surf1").set("colorscalemode", "linear");
// model.result("pg1").feature("surf1").set("colortable", "AuroraBorealis");
// model.result("pg1").feature("surf1").create("def", "Deform");
// model.result("pg1").feature("surf1").feature("def").set("expr", new String[]{"u", "v", "w"});
// model.result("pg1").feature("surf1").feature("def").set("descr", "Displacement field");
// model.result().evaluationGroup().create("studyEvgFrq", "EvaluationGroup");
// model.result().evaluationGroup("studyEvgFrq").set("data", "dset1");
// model.result().evaluationGroup("studyEvgFrq").label("Eigenfrequencies (Study)");
// model.result().evaluationGroup("studyEvgFrq").create("gev1", "EvalGlobal");
// model.result().evaluationGroup("studyEvgFrq").feature("gev1").setIndex("expr", "2*pi*freq", 0);
// model.result().evaluationGroup("studyEvgFrq").feature("gev1").setIndex("unit", "rad/s", 0);
// model.result().evaluationGroup("studyEvgFrq").feature("gev1").setIndex("descr", "Angular frequency", 0);
// model.result().evaluationGroup("studyEvgFrq").feature("gev1").setIndex("expr", "imag(freq)/abs(freq)", 1);
// model.result().evaluationGroup("studyEvgFrq").feature("gev1").setIndex("unit", "1", 1);
// model.result().evaluationGroup("studyEvgFrq").feature("gev1").setIndex("descr", "Damping ratio", 1);
// model.result().evaluationGroup("studyEvgFrq").feature("gev1").setIndex("expr", "abs(freq)/imag(freq)/2", 2);
// model.result().evaluationGroup("studyEvgFrq").feature("gev1").setIndex("unit", "1", 2);
// model.result().evaluationGroup("studyEvgFrq").feature("gev1").setIndex("descr", "Quality factor", 2);
// model.result().evaluationGroup("studyEvgFrq").run();
// model.result("pg1").run();
// model.result("pg1").run();
// model.result("pg1").set("data", "dset2");
// model.result("pg1").set("looplevel", new int[]{1, 1});
// model.result("pg1").set("looplevel", new int[]{3, 1});
// model.result("pg1").run();
// model.result("pg1").feature("surf1").set("expr", "solid.disp/maxop_mech(solid.disp)");
// model.result("pg1").run();
// model.result("pg1").set("showlegends", true);
// app.mainWindow().set("title", "Testband1b");
// model.result().evaluationGroup("studyEvgFrq").set("data", "dset2");
// model.result().evaluationGroup("studyEvgFrq").run();
// model.result().evaluationGroup("studyEvgFrq").feature("gev1").set("tablecols", "inner");
// model.result().evaluationGroup("studyEvgFrq").run();
// model.result().evaluationGroup("studyEvgFrq").feature("gev1").set("tablecols", "data");
// model.result().evaluationGroup("studyEvgFrq").run();



// // parameter index (outer)
// model.result().numerical("max1").setIndex("looplevelinput", "manualindices", 1);
// model.result().numerical("max1").setIndex("looplevelindices", 1, 1);
// // eig index (inner)
// model.result().numerical("max1").setIndex("looplevelinput", "manualindices", 0);
// model.result().numerical("max1").setIndex("looplevelindices", 3, 0);

// in bands_eveny_evenz_exp.java
// bef ln 2210: setting different inner and outer indices for plot groups
// see aft ln 2211 for table, export etc.

// table and export
// model.result().numerical().create("gev2", "EvalGlobal");
// model.result().numerical("gev2").set("data", "pdset");
// model.result().numerical("gev2").setIndex("looplevelinput", "all", 1);
// model.result().numerical("gev2").setIndex("looplevelinput", "all", 0);
// model.result().numerical("gev2").set("tablecols", "inner");
// model.result().numerical("gev2").setIndex("expr", "freq", 0);
// model.result().table().create("tbl2", "Table");
// model.result().table("tbl2").comments("Global Evaluation 2");
// model.result().numerical("gev2").set("table", "tbl2");
// model.result().numerical("gev2").setResult();
// model.result().table("tbl2").save("D:\\chiac\\testcomsoljava\\freqs.csv");

// plotting
// model.result("dispplot").run();
// int array: first is inner/eigenfreq, second is outer/param value (kx)
// model.result("dispplot").set("looplevel", new int[]{1, 1});
// model.result("dispplot").set("looplevel", new int[]{3, 1});
// model.result("dispplot").run();
// model.result("dispplot").feature("dispplot_vol").set("expr", "solid.disp");
// for auto data and color range
// model.result("dispplot").feature("dispplot_vol").set("rangecoloractive", false);
// model.result("dispplot").feature("dispplot_vol").set("rangedataactive", false);
// model.result("dispplot").run();

// model.result("strplot").set("looplevel", new int[]{1, 9});
// model.result("strplot").run();
// model.result("strplot").set("looplevel", new int[]{1, 1});
// model.result("strplot").run();
// model.result("strplot").set("looplevel", new int[]{3, 1});
// model.result("strplot").run();
// model.result("strplot").run();
// model.result("strplot").feature("strplot_slc").set("expr", "solid.eXX+solid.eYY+solid.eZZ");
// model.result("strplot").run();
// model.result("strplot").feature("strplot_slc").set("rangecoloractive", false);
// model.result("strplot").feature("strplot_slc").set("rangedataactive", false);
// model.result("strplot").feature("strplot_slc").set("colortable", "WaveLight");
// model.result("strplot").run();

// view - yz view
// model.view().create("view4", "ResultView3D");
// model.view("view4").camera().set("orthoscale", 1.1750577186830924E-6);
// model.view("view4").camera().set("zoomanglefull", 11.691311836242676);
// model.view("view4").camera().set("position", new double[]{6.017621672071982E-6, 0, 0});
// model.view("view4").camera().set("target", new double[]{2.789947757264599E-7, 0, 0});
// model.view("view4").camera().set("up", new double[]{4.371138828673793E-8, 0, 1});
// model.view("view4").camera().set("rotationpoint", new double[]{2.7899469046133163E-7, 0, 0});
// model.view("view4").camera().set("viewoffset", new double[]{-0.044838372617959976, 0});
// model.view("view4").light().create("lgt1", "DirectionalLight");

// view - perspective
// model.view("view6").camera().set("orthoscale", 2.491283339622896E-6);
// model.view("view6").camera().set("zoomanglefull", 24.49358558654785);
// model.view("view6").camera()
//     .set("position", new double[]{-2.6735042411019094E-6, -3.9366655073536094E-6, 2.9524990168283693E-6});
// model.view("view6").camera().set("target", new double[]{2.789947757264599E-7, 0, 0});
// model.view("view6").camera()
//     .set("up", new double[]{0.30869725346565247, 0.4115965962409973, 0.8574926257133484});
// model.view("view6").camera().set("rotationpoint", new double[]{2.7899469046133163E-7, 0, 0});
// model.view("view6").camera().set("viewoffset", new double[]{-0.043552499264478683, 0.027267973013790345});

// img export
// model.result("dispplot").set("titletype", "label");
// model.result("dispplot").set("titletype", "auto");
// model.result("dispplot").set("titletype", "custom");
// model.result("dispplot").set("solutionintitle", false);
// model.result("dispplot").set("solutionintitle", true);
// model.result("dispplot").set("unitintitle", false);
// model.result("dispplot").set("unitintitle", true);
// model.result("dispplot").set("unitintitle", false);
// model.result("dispplot").set("unitintitle", true);
// model.result("dispplot").set("typeintitle", false);
// model.result("dispplot").set("typeintitle", true);
// model.result("dispplot").set("typeintitle", false);
// model.result("dispplot").set("descriptionintitle", false);
// model.result("dispplot").set("expressionintitle", true);
// model.result("dispplot").set("titleparamindicator", false);
// model.result("dispplot").set("solutionintitle", false);
// model.result("dispplot").set("solutionintitle", true);
// model.result("dispplot").set("expressionintitle", false);
// model.result("dispplot").set("expressionintitle", true);
// model.result("dispplot").set("unitintitle", false);
// model.result("dispplot").set("unitintitle", true);
// model.result("dispplot").set("titleparamindicator", true);
// model.result("dispplot").run();
// model.result().export().create("img1", "dispplot", "Image");
// model.result().export("img1").set("size", "current");
// model.result().export("img1").set("unit", "px");
// model.result().export("img1").set("height", "600");
// model.result().export("img1").set("width", "800");
// model.result().export("img1").set("lockratio", "off");
// model.result().export("img1").set("resolution", "96");
// model.result().export("img1").set("antialias", "on");
// model.result().export("img1").set("zoomextents", "off");
// model.result().export("img1").set("fontsize", "9");
// model.result().export("img1").set("colortheme", "globaltheme");
// model.result().export("img1").set("customcolor", new double[]{1, 1, 1});
// model.result().export("img1").set("background", "color");
// model.result().export("img1").set("gltfincludelines", "on");
// model.result().export("img1").set("title1d", "on");
// model.result().export("img1").set("legend1d", "on");
// model.result().export("img1").set("logo1d", "on");
// model.result().export("img1").set("options1d", "on");
// model.result().export("img1").set("title2d", "on");
// model.result().export("img1").set("legend2d", "on");
// model.result().export("img1").set("logo2d", "on");
// model.result().export("img1").set("options2d", "off");
// model.result().export("img1").set("title3d", "on");
// model.result().export("img1").set("legend3d", "on");
// model.result().export("img1").set("logo3d", "on");
// model.result().export("img1").set("options3d", "off");
// model.result().export("img1").set("axisorientation", "on");
// model.result().export("img1").set("grid", "on");
// model.result().export("img1").set("axes1d", "on");
// model.result().export("img1").set("axes2d", "on");
// model.result().export("img1").set("showgrid", "on");
// model.result().export("img1").set("target", "file");
// model.result().export("img1").set("qualitylevel", "92");
// model.result().export("img1").set("qualityactive", "off");
// model.result().export("img1").set("imagetype", "png");
// model.result().export("img1").set("lockview", "off");
// model.result().export("img1").set("unit", "px");
// model.result().export("img1").set("lockratio", "off");
// model.result().export("img1").set("width", "800");
// model.result().export("img1").set("height", "600");
// model.result().export("img1").set("resolution", "96");
// model.result().export("img1").set("zoomextents", "off");
// model.result().export("img1").set("antialias", "on");
// model.result().export("img1").set("options1d", "on");
// model.result().export("img1").set("options2d", "off");
// model.result().export("img1").set("options3d", "off");
// model.result().export("img1").set("title1d", "on");
// model.result().export("img1").set("title2d", "on");
// model.result().export("img1").set("title3d", "on");
// model.result().export("img1").set("legend1d", "on");
// model.result().export("img1").set("legend2d", "on");
// model.result().export("img1").set("legend3d", "on");
// model.result().export("img1").set("axes1d", "on");
// model.result().export("img1").set("axes2d", "on");
// model.result().export("img1").set("logo1d", "on");
// model.result().export("img1").set("logo2d", "on");
// model.result().export("img1").set("logo3d", "on");
// model.result().export("img1").set("showgrid", "on");
// model.result().export("img1").set("axisorientation", "on");
// model.result().export("img1").set("grid", "on");
// model.result().export("img1").set("fontsize", "9");
// model.result().export("img1").set("colortheme", "globaltheme");
// model.result().export("img1").set("background", "color");
// model.result().export("img1").set("gltfincludelines", "on");
// model.result().export("img1").set("qualitylevel", "92");
// model.result().export("img1").set("qualityactive", "off");
// model.result().export("img1").set("imagetype", "png");
// model.result().export("img1").set("target", "file");
// model.result().export("img1").set("addsuffix", "off");
// model.result().export("img1").set("lockview", "off");
// model.result().export("img1").set("customcolor", new double[]{1, 1, 1});
// model.result().export("img1").set("size", "manualweb");
// model.result().export("img1").set("lockratio", true);
// model.result().export("img1").set("resolution", 150);model.result("dispplot").run();
// model.result("dispplot").run();
// model.view("view4").set("showgrid", false);
// model.result().export("img1").set("grid", false);
// model.result().export("img1").set("zoomextents", true);
// model.result().export("img1").run();

// model.result().export("img1").set("pngfilename", "D:\\chiac\\testcomsoljava\\disp.png");
// model.result().export("img1").set("options3d", true);
// model.result().export("img1").set("title3d", false);
// model.result().export("img1").set("title3d", true);
// model.result().export("img1").set("legend3d", false);
// model.result().export("img1").set("legend3d", true);
// model.result().export("img1").set("grid", false);
// model.result().export("img1").set("grid", true);
// model.result().export("img1").set("axisorientation", false);
// model.result().export("img1").set("axisorientation", true);
// model.result().export("img1").set("logo3d", false);
// model.result().export("img1").set("logo3d", true);
// model.result().export("img1").set("fontsize", 8);
// model.result().export("img1").set("colortheme", "automatic");
// model.result().export("img1").set("colortheme", "globaltheme");
// model.result().export("img1").set("background", "transparent");
// model.result().export("img1").set("background", "color");
// model.result().export("img1").set("background", "transparent");
// model.result().export("img1").run();

// old code for getting max using numerical().computeResult
// // get max disp
// String maxdispStr = "maxDisp";
// model.result().numerical().create(maxdispStr, "MaxVolume");
// model.result().numerical(maxdispStr).selection().named("sel_dom");
// model.result().numerical(maxdispStr)
//     .set("data", "pdset")
//     .setIndex("expr", "solid.disp", 0)
//     .setIndex("looplevelinput", "all", 1)
//     .setIndex("looplevelinput", "all", 0)
//     .set("tablecols", "inner"); // needed to cast into matrix form

// // returns double matrix
// // index: dispmax[kx_idx][freq_index]
// double[][] dispmax = model.result().numerical(maxdispStr).computeResult()[0];
// double dispmax02 = dispmax[0][2];
// System.out.println(dispmax02);

// // get max strain trace
// model.result().dataset().create("cpl1", "CutPlane");
// model.result().dataset("cpl1").set("data", "pdset_secZ");
// model.result().dataset("cpl1").set("planetype", "quick");
// model.result().dataset("cpl1").set("quickplane", "yz");
// model.result().dataset("cpl1").set("quickx", "a/2");
// model.result().dataset().create("max1", "Maximum");
// model.result().dataset("max1").set("data", "cpl1");
// model.result().numerical().create("gev2", "EvalGlobal");
// model.result().numerical("gev2").set("data", "max1");
// model.result().numerical("gev2").setIndex("looplevelinput", "all", 1);
// model.result().numerical("gev2").setIndex("looplevelinput", "all", 0);
// model.result().numerical("gev2").set("tablecols", "inner");
// model.result().numerical("gev2").setIndex("expr", "abs(solid.eXX+solid.eYY+solid.eZZ)", 0);

// double[][] strTmax = model.result().numerical("gev2").computeResult()[0];
// double strTmax02 = strTmax[0][2];
// System.out.println(strTmax02);
}

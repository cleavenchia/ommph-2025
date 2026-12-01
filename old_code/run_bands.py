# functions to run bands

from ast import mod
import mph
import numpy as np

# main function
def run_bands(P, datLoc):

    # init
    modelname = "model"

    client = mph.start()
    modelp = client.create(modelname)
    model = modelp.java
    # replace all modelj in ipynb to model in here

    # params - set all in model file
    # to further abstract
    geom_p = {"a": [5.58E-7, "Lattice const"],
            "w": [7.63E-7, "Width"],
            "th":[3.44E-7, "Thickness"],
            "hx":[1.9E-7, "Hole x-diameter"],
            "hy": [5.91E-7, "Hole y-diameter"],
            "stol":[1E-8, "Tolerance for selections"],
            "xsect": ["rect", "Cross-section geometry"],
            "ysym": [1, "Specify y-symmetry"],
            "zsym": [1, "Specify z-symmetry"]}
    set_params(model, geom_p)

    mat_p = {"rho_d": [3500, "Material density [kg m^-3]"],
            "D11": [1.1785E12, "Elasticity tensor, Voigt, 11-component [Pa]"],
            "D12": [2.25E10, "Elasticity tensor, Voigt, 12-component [Pa]"],
            "D13": [1.25E11, "Elasticity tensor, Voigt, 13-component [Pa]"],
            "D33": [1.076E12, "Elasticity tensor, Voigt, 33-component [Pa]"],
            "D44": [5.78E11, "Elasticity tensor, Voigt, 44-component [Pa]"],
            "D66": [4.755E11, "Elasticity tensor, Voigt, 66-component [Pa]"]}
    set_params(model, mat_p)
    
    solv_p = {"n_kpts": [10, "No. of k-points for band calc"],
            "shift": [0, "Freq shift [Hz]"],
            "neigs": [9, "No. of eigenmodes to solve for"],
            "kx": [0, "Floquet wavevector"]}
    set_params(model, solv_p)


    # create geometry
    create_unitcell_geom(model, zsym = True)
    # zsym_unitcell_geom(model)

    # selections
    create_selections(model)

    # add material
    add_material(model)

    # add physics
    add_physics_solidmech(model)

    # add mesh
    add_mesh(model, mesh_size=5)

    # run param sweep
    param_sweep(model)

    # plot results
    plot_results(model)

    


# sub-functions
def set_params(model, param_dict):
    mparam = model.param()
    for k, v in param_dict.items(): 
        mparam.set(k, str(v[0]), v[1])

def create_unitcell_geom(model):
    ysym_p = int(model.param().get("ysym"))
    zsym_p = int(model.param().get("zsym"))
    ysym = (abs(ysym_p) == 1)
    zsym = (abs(zsym_p) == 1)

    mcompt = model.component().create("mcompt", True)   # ln 40
    ucgeom = mcompt.geom().create("ucgeom", 3)          # ln 42

    ucgeom_wp = ucgeom.create("ucgeom_wp", "WorkPlane")           # ln 51
    ucgeom_wp.set("quickz", "-th/2")                         # ln 52

    ucgeom_wp_rect = ucgeom_wp.geom().create("ucgeom_wp_rect", "Rectangle")  # ln 53
    ucgeom_wp_rect.set("pos", ["0", "0"])                     # ln 54-55
    ucgeom_wp_rect.set("size", ["a", "w/2"])                  # ln 56-57

    ucgeom_wp_h1 = ucgeom_wp.geom().create("ucgeom_wp_h1", "Ellipse")    # ln 58-61
    ucgeom_wp_h1.set("pos", ["0", "0"])
    ucgeom_wp_h1.set("semiaxes", ["hx/2", "hy/2"])
    ucgeom_wp_h2 = ucgeom_wp.geom().create("ucgeom_wp_h2", "Ellipse")    # ln 62-66
    ucgeom_wp_h2.set("pos", ["a", "0"])
    ucgeom_wp_h2.set("semiaxes", ["hx/2", "hy/2"])

    # ln 67 - 69
    ucgeom_wp_comp_tags = [str(ucgeom_wp_rect.tag()), str(ucgeom_wp_h1.tag()), str(ucgeom_wp_h2.tag())]
    ucgeom_wp_comp_formula = " - ".join(ucgeom_wp_comp_tags)
    ucgeom_wp_comp = ucgeom_wp.geom().create("ucgeom_wp_comp", "Compose")
    ucgeom_wp_comp.set("formula", ucgeom_wp_comp_formula)
    ucgeom_wp_comp.selection("input").set(ucgeom_wp_comp_tags)      # ln 70-71
    ucgeom_wp.geom().run("ucgeom_wp_comp")

    ucgeom_ext = ucgeom.create("ucgeom_ext", "Extrude")           # ln 72
    # ucgeom_wp.tag()
    ucgeom_ext.setIndex("distance", "th", 0)                 # ln 73-74
    ucgeom_ext.selection("input").set(str(ucgeom_wp.tag()))
    ucgeom.run("ucgeom_ext")

    if zsym:
        ucgeom_zsymwp = ucgeom.create("ucgeom_zsymwp", "WorkPlane") 
        ucgeom_zsymwp.set("quickz", "-th/2")
        ucgeom_zsymwprect = ucgeom_zsymwp.geom().create("ucgeom_zsymwpwp_rect", "Rectangle")
        ucgeom_zsymwprect.set("pos", ["0", "0"])
        ucgeom_zsymwprect.set("size", ["a", "w/2"])

        ucgeom_zsymext = ucgeom.create("ucgeom_zsymext", "Extrude")
        ucgeom_zsymext.setIndex("distance", "th/2", 0)
        ucgeom_zsymext.selection("input").set(str(ucgeom_zsymwp.tag()))

        # final compose w symmetry - ln 84-85
        ucgeom_symcomp_tags = [str(ucgeom_ext.tag()), str(ucgeom_zsymext.tag())]
        ucgeom_symcomp_formula = " - ".join(ucgeom_symcomp_tags)
        ucgeom_symcomp = ucgeom.create("ucgeom_symcomp", "Compose")
        ucgeom_symcomp.set("formula", ucgeom_symcomp_formula)
    
    ucgeom.run("fin")

def create_selections(model):
    mcompt = model.component("mcompt")

    sel_zsym = mcompt.selection().create("sel_zsym", "Box")
    sel_zsym.set("entitydim", 2)
    sel_zsym.label("Z-symmetry plane")
    sel_zsym.set("xmin", "-stol")
    sel_zsym.set("xmax", "a+stol")
    sel_zsym.set("ymin", "-stol")
    sel_zsym.set("ymax", "w/2+stol")
    sel_zsym.set("zmin", "-stol")
    sel_zsym.set("zmax", "stol")
    sel_zsym.set("condition", "allvertices")

    sel_xsym = mcompt.selection().create("sel_xsym", "Box")
    sel_xsym.set("entitydim", 2)
    sel_xsym.label("X-symmetry plane")
    sel_xsym.set("xmin", "-stol")
    sel_xsym.set("xmax", "stol")
    sel_xsym.set("ymin", "-stol")
    sel_xsym.set("ymax", "w/2+stol")
    sel_xsym.set("zmin", "-stol")
    sel_xsym.set("zmax", "th/2+stol")
    sel_xsym.set("condition", "allvertices")

    sel_xend = mcompt.selection().create("sel_xend", "Box")
    sel_xend.set("entitydim", 2)
    sel_xend.label("X-end plane")
    sel_xend.set("xmin", "a-stol")
    sel_xend.set("xmax", "a+stol")
    sel_xend.set("ymin", "-stol")
    sel_xend.set("ymax", "w/2+stol")
    sel_xend.set("zmin", "-stol")
    sel_xend.set("zmax", "th/2+stol")
    sel_xend.set("condition", "allvertices")

    sel_ysym = mcompt.selection().create("sel_ysym", "Box")
    sel_ysym.set("entitydim", 2)
    sel_ysym.label("Y-symmetry plane")
    sel_ysym.set("xmin", "-stol")
    sel_ysym.set("xmax", "a+stol")
    sel_ysym.set("ymin", "-stol")
    sel_ysym.set("ymax", "stol")
    sel_ysym.set("zmin", "-stol")
    sel_ysym.set("zmax", "th/2+stol")
    sel_ysym.set("condition", "allvertices")

    sel_pbc = mcompt.selection().create("sel_pbc", "Union")
    sel_pbc.set("entitydim", 2)
    sel_pbc.label("Periodicity planes")
    sel_pbc.set("input", [str(sel_xend.tag()), str(sel_xsym.tag())])

    sel_syms = mcompt.selection().create("sel_syms", "Union")
    sel_syms.set("entitydim", 2)
    sel_syms.label("Symmetry planes")
    sel_syms.set("input", [str(sel_zsym.tag()), str(sel_ysym.tag())])

    sel_doms = mcompt.selection().create("sel_doms", "Explicit")
    sel_doms.all()

    sel_bnds = mcompt.selection().create("sel_bnds", "Adjacent")
    sel_bnds.set("input", [str(sel_doms.tag())])

def add_physics_solidmech(model):
    mcompt = model.component("mcompt")
    ucgeom = mcompt.geom("ucgeom")
    sel_doms = mcompt.selection("sel_doms")
    sel_pbc = mcompt.selection("sel_pbc")
    sel_syms = mcompt.selection("sel_syms")

    sme = mcompt.physics().create("smech", "SolidMechanics", str(ucgeom.tag()))
    sme.selection().named(str(sel_doms.tag()))

    sme_pbc = sme.create("perBCs", "PeriodicCondition", 2)
    sme_pbc.selection().named(str(sel_pbc.tag()))
    sme_pbc.set("PeriodicType", "Floquet")
    sme_pbc.set("kFloquet", ["kx", "0", "0"])

    sme_symbc = sme.create("sme_symbc", "SymmetrySolid", 2)
    sme_symbc.selection().named(str(sel_syms.tag()))

    sme_asymbc = sme.create("as1", "Antisymmetry", 2)

    sme_lem = sme.feature("lemm1")
    sme_lem.set("SolidModel", "Anisotropic")
    sme_lem.set("AnisotropicOption", "AnisotropicVo")
    sme_lem.set("AnisotropicMatrixOption", "Elasticity")
    sme_lem.set("DVo_mat", "from_mat")
    sme_lem.set("rho_mat", "from_mat")

def add_material(model):
    mcompt = model.component("mcompt")
    sel_doms = mcompt.selection("sel_doms")

    diamond = mcompt.material().create("diamond", "Common")
    diamond.label("diamond")
    diamond.selection().named(str(sel_doms.tag()))
    diamond.propertyGroup("def").set("density", "rho_d")

    dia_Enu = diamond.propertyGroup().create("Enu", "Young's_modulus_and_Poisson's_ratio")
    dia_Enu.set("E", "105e10")
    dia_Enu.set("nu", "0.1")

    dia_DVo = diamond.propertyGroup().create("AnisotropicVoGrp", "Anisotropic_Voigt_notation")
    dia_DVo.set("DVo", ["D11", "D12", "D13", "0",   "0",   "0", 
                        "D12", "D11", "D13", "0",   "0",   "0", 
                        "D13", "D13", "D33", "0",   "0",   "0", 
                        "0",   "0",   "0",   "D44", "0",   "0", 
                        "0",   "0",   "0",   "0",   "D44", "0", 
                        "0",   "0",   "0",   "0",   "0",   "D66"])

def add_mesh(model, mesh_size = 5):
    mcompt = model.component("mcompt")

    mmesh = mcompt.mesh().create("mesh1")

    # auto mode
    mmesh.automatic(True)
    mmesh.autoMeshSize(mesh_size)

    mmesh.run()

def param_sweep(model):
    # generate param values
    a = float(model.param().get("a"))
    n_kpts = int(model.param().get("n_kpts"))

    k_arr = np.arange(n_kpts)/n_kpts*np.pi/a

    k_listarr = ', '.join(str(x) for x in k_arr)
    k_param = [f'"kx", "{x}"' for x in k_arr]
    k_paramstr = ', '.join(kp for kp in k_param)

    study = model.study.create("study")
    std_param = study.create("std_param", "Parametric")
    std_param.set("pname", "kx")
    std_param.set("plistarr", k_listarr)
    std_param.set("punit", "")
    std_eigv = study.create("std_eigv","Eigenfrequency")
    std_eigv.set("neigsactive", True)
    std_eigv.set("neigs", "neigs")
    std_eigv.set("shiftactive", True)
    std_eigv.set("shift","0-1i*2*pi*shift")

    solv = model.sol.create("solv")
    solv.study("study")
    solv.attach("study")

    solv_stdstep = solv.create("solv_stdstep", "StudyStep")
    solv_stdstep.set("study","study") # KIV
    solv_stdstep.set("studystep","std_eigv") # KIV
    solv_vars = solv.create("solv_vars", "Variables")
    solv_vars.set("control","std_eigv") # KIV
    solv_eigv = solv.create("solv_eigv", "Eigenvalue")
    solv_eigv.set("transform", "eigenfrequency")
    solv_eigv.set("control","std_eigv") # KIV
    solv_eigv.set("eigref","0-1i*2*pi*shift")
    solv_eigv.set("neigs", "neigs")
    solv_eigv.set("shift","0-1i*2*pi*shift")

    solv_eigv.feature("dDef").set("linsolver", "spooles")
    solv_eigv.feature("dDef").set("thresh", 0.1)
    solv_eigv.feature("aDef").set("complexfun", "off")

    psolv = model.sol().create("psolv")
    psolv.study(str(study.tag()))

    pbatch = model.batch.create("pbatch", "Parametric")
    pbatch_solseq = pbatch.create("pbatch_solseq", "Solutionseq")
    pbatch.study("study")
    pbatch.attach("study")
    pbatch.set("pname", "kx")
    pbatch.set("plistarr", k_listarr)
    pbatch.set("punit", "")
    pbatch.set("err", True)
    pbatch.set("control", "std_param")
    pbatch_solseq.set("seq", "solv")
    pbatch_solseq.set("psol", "psolv")

    pbatch_solseq.set("param", k_paramstr)
    pbatch_solseq.set("keeprom", False)

    solv.runAll()
    pbatch.run()


def plot_results(model):
    ysym_p = int(model.param().get("ysym"))
    zsym_p = int(model.param().get("zsym"))

    # rename default datasets
    model.result.dataset("dset1").tag("dset")
    dset = model.result.dataset('dset')
    dset.set("solution", "solv")
    model.result.dataset("dset2").tag("pdset")
    pdset = model.result.dataset("pdset")
    pdset.set("solution", "psolv")

    # create sector dataset
    xysym_factor = 2**abs(ysym_p)
    zsym_factor = 2**abs(zsym_p)

    pdset_sec = model.result.dataset.create('pdset_sec', 'Sector3D')
    pdset_sec.label('M Sol Full Beam XY')
    pdset_sec.set('data', 'pdset')
    pdset_sec.set('method', 'twopoint')
    pdset_sec.set("genpoints", [[0, 0, 0], [0, 0, 1]])
    # pdset_sec.setIndex('genpoints', '0', 0, 0)
    # pdset_sec.setIndex('genpoints', '0', 0, 1)
    # pdset_sec.setIndex('genpoints', '0', 0, 2)
    # pdset_sec.setIndex('genpoints', '0', 1, 0)
    # pdset_sec.setIndex('genpoints', '0', 1, 1)
    # pdset_sec.setIndex('genpoints', '1', 1, 2)
    pdset_sec.set('sectors', 2)
    pdset_sec.set('trans', 'rotrefl')
    pdset_sec.set('reflaxis', [1, 0, 0])

    if ysym_p == -1:
        pdset_sec.set('rotinv', 'on')
        pdset_sec.set('reflinv', 'on')
    pdset_plot = pdset_sec
    
    if abs(zsym_p) == 1:
        pdset_secZ = model.result.dataset.create('pdset_secZ', 'Sector3D')
        pdset_secZ.label('M Sol Full Beam XYZ')
        pdset_secZ.set('data', 'pdset_sec')
        pdset_secZ.set('method', 'twopoint')
        pdset_secZ.set("genpoints", [[0, 0, 0], [1, 0, 0]])
        # pdset_secZ.setIndex('genpoints', '0', 0, 0)
        # pdset_secZ.setIndex('genpoints', '0', 0, 1)
        # pdset_secZ.setIndex('genpoints', '0', 0, 2)
        # pdset_secZ.setIndex('genpoints', '1', 1, 0)
        # pdset_secZ.setIndex('genpoints', '0', 1, 1)
        # pdset_secZ.setIndex('genpoints', '0', 1, 2)
        pdset_secZ.set('sectors', 2)
        pdset_secZ.set('trans', 'rotrefl')
        pdset_secZ.set('reflaxis', [0, 1, 0])

        if zsym_p == -1:
            pdset_secZ.set('rotinv', 'on')
            pdset_secZ.set('reflinv', 'on')
        pdset_plot = pdset_secZ
    
    # plot groups
    dispplot = model.result.create('dispplot', 'PlotGroup3D')
    dispplot.set('data', 'pdset_secZ')
    dispplot.set('solrepresentation', 'solutioninfo')
    dispplot.set('titletype', 'none')
    dispplot_vol = dispplot.create('dispplot_vol', 'Volume')
    dispplot_vol.set('rangedataactive', 'on')
    dispplot_vol.set('rangecoloractive', 'on')
    dispplot_vol.create('dispplot_def', 'Deform')
    dispplot_vol.set('data', 'parent')
    dispplot.run()

    strplot = model.result.create('strplot', 'PlotGroup3D')
    strplot.set('data', 'pdset_secZ')
    strplot.set('solrepresentation', 'solutioninfo')
    strplot.set('titletype', 'none')
    strplot_slc = strplot.create('strplot_slc', 'Slice')
    strplot_slc.set('planetype', 'quick')
    strplot_slc.set('quickxmethod', 'coord')
    strplot_slc.set('quickx', 2.79E-7)
    strplot_slc.set('rangedataactive', 'on')
    strplot_slc.set('rangecoloractive', 'on')
    strplot_slc.set('data', 'parent')
    strplot.run()

    # extract solution info
    # find java equivalents to mphsolutioninfo

    # save plots at G, X
    # dispplot.set('looplevel',{num2str(nb) num2str(ki+1)})
    # dispExpr = 'abs(solid.disp)'
    # dispMax = mphmax(model,dispExpr,'volume','Dataset','pdset',...
    #                     'solnum',nb,'outersolnum',ki+1);
    # ds.dispMax(ki+1,nb) = dispMax;
    # dispplot_vol.set('expr',dispExpr);
    # dispplot_vol.set('rangedatamin','0').set('rangedatamax',dispMax);
    # dispplot_vol.set('rangecolormin','0').set('rangecolormax',dispMax);
    # strExpr = 'ucell.solid.eXX+ucell.solid.eYY+ucell.solid.eZZ';
    # absStrExpr = ['abs(' strExpr ')'];
    # strMax = mphmax(model,absStrExpr,'volume','Dataset','pdset',...
    #                     'solnum',nb,'outersolnum',ki+1);
    # ds.strMax(ki+1,nb) = strMax;
    # %strplot.set('solnum', nb);
    # strplot.set('looplevel',{num2str(nb) num2str(ki+1)});
    # strplot_slc.set('expr', strExpr);
    # strplot_slc.set('rangedatamin', -strMax).set('rangedatamax', strMax);
    # strplot_slc.set('rangecolormin', -strMax).set('rangecolormax', strMax);
    # strplot_slc.set('colortable', 'WaveLight');
    


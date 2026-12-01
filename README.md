# ommph-2025

Java code that builds, solves and post-processes **optomechanical crystal (OMC)** models in [COMSOL Multiphysics](https://www.comsol.com/) through the COMSOL Java API.

An OMC is a nanostructured beam (for example silicon, diamond or CaWO4) patterned with holes. It confines light and mechanical vibrations at the same time. Designing one means solving many finite-element eigenproblems over different geometries, crystal orientations and symmetry sectors. OMMPH scripts this workflow. You describe a design as a map of named parameters. The code then creates the COMSOL model, applies symmetry boundary conditions, solves the optical and mechanical band structures, and saves results, logs and plots. Finished runs are detected and reused.

<!-- TODO: state what "OMMPH" stands for -->

## Features

- **Unit-cell band structures** for the mechanical (`smech`) and optical (`ewfd`) physics, with `RunUnitCell`.
- **Nanobeam eigenmode simulations** with `RunNanobeam`.
- **Two cross-sections:** rectangular (`rect`, parameter `th`) and triangular (`tri`, parameter `theta`).
- **Geometries:** waveguide-with-holes and block-tet (`geomType = "blocktet"`) unit cells, with tapered hole sizes (`tapern`, `ndef`, `ntot`, `holeatctr`).
- **Materials:** diamond, silicon, silicon (110), CaWO4, with anisotropic stiffness rotated by crystal-orientation parameters (`rxtal_deg`, optional `rxtalAlpha_deg` and `rxtalBeta_deg`).
- **Symmetry sweeps:** `RunUnitCellSweepSym` runs every parity combination (y and z for `rect`, y for `tri`).
- **Post-processing:** band-frequency CSVs, surface and deformation plots saved as images, and optomechanical-coupling (`calcGOM`) and silicon-vacancy strain-coupling (`calcSiV`) calculations.
- **Symbolic helpers** for tensors, Voigt notation and rotation matrices (`TensorOps`, `SymbMat`, `SymOps`).
- **Restartable runs:** each run writes `.mph`, `_solved.mph`, `_bands.csv` and `_log.txt` files, and it reloads them instead of recomputing.

## Prerequisites

| Requirement | Notes |
|---|---|
| COMSOL Multiphysics **6.2** | Developed against v6.2. `test63/` suggests some scripts were also used with 6.3. <!-- TODO: confirm which versions are supported --> |
| COMSOL licence with Java API access | The code calls `ModelUtil.initStandalone(false)`, so it runs COMSOL in standalone mode and needs no separate server. <!-- TODO: list the required licence and modules, e.g. for Electromagnetic Waves, Frequency Domain (ewfd) --> |
| JDK | <!-- TODO: JDK version used; not recorded in the repo --> |
| COMSOL API jars | The code needs the COMSOL `com.comsol.*` jars on the classpath. See below. |
| Windows | Paths in the scripts and VS Code settings are Windows-style (`D:\...`, `c:\code\comsoljar`). |

### COMSOL jars

`lib/` is empty and `*.jar` is git-ignored, so the jars are not in the repo. The VS Code configuration (`.vscode/settings.json`) expects them in `c:\code\comsoljar\`. That folder holds `com.comsol.*_1.0.0.jar` plus their dependencies, copied from your COMSOL installation. <!-- TODO: state which COMSOL folder the jars come from -->

### VS Code

`.vscode/` is git-ignored, so it is not part of the repo. The author's setup used the Java extension with these settings:

- `java.project.sourcePaths`: `test`, `src` and `scratch`.
- `java.project.outputPath`: `bin`.
- `java.project.referencedLibraries`: the jars in `c:\code\comsoljar\`.

## Build and run

There is no Maven or Gradle file. All classes are in the default package, with sources in `src/` and runnable entry points in `test/` and `test63/`. The commands below are derived from the VS Code configuration. They have not been run, so check them against your own setup. <!-- TODO: verify commands -->

```powershell
# Compile the library and one entry-point script into bin/
$jars = "C:\code\comsoljar\*"
javac -cp $jars -d bin src\*.java test63\SwpCaWO4WHUCRect20260315.java
```

```powershell
# Run it (the class name is the file name without .java)
java -cp "bin;$jars" SwpCaWO4WHUCRect20260315
```

Each entry-point script hard-codes an output folder, for example `D:\chiac\swpCaWO4WHUCRect20260315`. Change `basedir` to a folder that exists on your machine before running.

## Code layout

| Path | Contents |
|---|---|
| `src/` | The library (see the table below) |
| `test/` | Runnable scripts: single runs, sweeps and result checks, written against the older API |
| `test63/` | Newer runnable scripts, including CaWO4 parameter sweeps (names such as `SwpCaWO4WHUCTri20260326.java`) |
| `old_code/`, `old_models/`, `scratch/` | Archived and experimental material that is not maintained |

### Main classes in `src/`

| Class | Role |
|---|---|
| `Simulations` | Top-level drivers: `RunNanobeam`, `RunUnitCell` and `RunUnitCellSweepSym` |
| `DefaultParams` | Ready-made parameter maps: `rectOMCDefaultParams`, `triOMCDefaultParams`, `blockTetASN`, `blockTetDiaKK` |
| `DynamicTypeValue` and `*TypeValue` | Typed values (`Double`, `Integer`, `String`, `Boolean`, `IntArray`, `StrArray`) held in the parameter map |
| `Params` | Writes parameters into the COMSOL model: geometry, boundary conditions, number of eigenvalues, and material rotation |
| `GeomNB`, `GeomCalc`, `FullCompt` | Geometry creation, hole-position and taper calculations, and the full (non-symmetry-reduced) component |
| `Definitions` | Selections, operators and boundary-condition selections |
| `Material`, `Material20260106` | Material definitions, with CaWO4 anisotropic stiffness and rotated Voigt tensors; the second file is a newer variant |
| `SMech`, `Ewfd` | Add the mechanical and optical physics interfaces |
| `Mesh` | Mesh setup (`meshSize`) |
| `Study` | Eigenfrequency studies and parametric sweeps over k-points |
| `Calc`, `CalcBands`, `CalcSiV` | Derived quantities: band frequencies, optomechanical coupling and silicon-vacancy strain coupling |
| `Plot`, `Results` | Plot groups, image export and datasets |
| `ModelTools`, `Utils` | Create, load and save models, log writing and file-name helpers |
| `Matrix`, `SymbMat`, `SymbExp`, `SymOps`, `TensorOps` | Numeric and symbolic matrix and tensor utilities for symmetry sectors and Voigt notation |

### Simulation flow

`RunUnitCell` does the following:

1. Reads the parameter map and builds a run name and output folder from the key values (geometry, material, orientation, symmetry).
2. Reloads an existing solved model if one is found, otherwise creates a new one.
3. Sets the parameters and builds the symmetry-reduced and full geometries.
4. Adds the selections and operators, the material and the physics (`smech` and/or `ewfd`).
5. Meshes, then runs the eigenfrequency study over the k-points.
6. Saves the band CSV and the solved `.mph` model, then runs the optional coupling calculations and plots.

## Usage example

This is adapted from `test63/SwpCaWO4WHUCRect20260315.java`. It solves the mechanical bands of a rectangular-cross-section unit cell over all four y/z symmetry combinations.

```java
import java.util.HashMap;
import java.util.Map;

public class Example {
    public static void main(String[] args) {
        Map<String, DynamicTypeValue> p = new HashMap<>();

        // geometry (metres)
        p.put("a",  new DoubleTypeValue(114E-9));   // lattice constant
        p.put("w",  new DoubleTypeValue(114E-9));   // beam width
        p.put("hx", new DoubleTypeValue(23E-9));    // hole size along x
        p.put("hy", new DoubleTypeValue(92E-9));    // hole size along y
        p.put("th", new DoubleTypeValue(92E-9));    // beam thickness (rect)
        p.put("xsect",    new StringTypeValue("rect"));
        p.put("geomType", new StringTypeValue("elps"));
        p.put("ntot", new IntegerTypeValue(1));
        p.put("ndef", new IntegerTypeValue(0));
        p.put("holeatctr", new IntegerTypeValue(0));
        p.put("maxdef", new DoubleTypeValue(0.2044));
        p.put("oblong", new DoubleTypeValue(2.1528));
        p.put("tapern", new IntegerTypeValue(3));

        // material and crystal orientation
        p.put("materialName", new StringTypeValue("CaWO4"));
        p.put("rxtal_deg", new DoubleTypeValue(70.0));

        // simulation options
        p.put("meshSize", new IntegerTypeValue(5));
        p.put("nkpts",    new IntegerTypeValue(10));
        p.put("solveMec", new BooleanTypeValue(true));
        p.put("solveOpt", new BooleanTypeValue(false));
        p.put("plotMec",  new BooleanTypeValue(false));
        p.put("plotOpt",  new BooleanTypeValue(false));
        p.put("plotSiV",  new BooleanTypeValue(false));

        // mechanical settings
        p.put("mechFreq", new DoubleTypeValue(0.0));
        p.put("mecBCx", new IntegerTypeValue(9));
        p.put("mecBCy", new IntegerTypeValue(1));
        p.put("mecBCz", new IntegerTypeValue(1));
        p.put("neigs",  new IntegerTypeValue(10));
        p.put("mPltExprs", new StrArrayTypeValue(new String[] {}));

        // runs all y/z symmetry combinations; results go under basedir
        Simulations.RunUnitCellSweepSym(p, "D:\\chiac\\example");
        System.exit(0);
    }
}
```

`DefaultParams.rectOMCDefaultParams()` and `triOMCDefaultParams()` give a starting map for a rectangular or triangular design. Add `geomType`, `materialName` and `nkpts` yourself, because `RunUnitCell` reads them but the defaults don't set them.

### Key parameters

| Key | Meaning |
|---|---|
| `a`, `w`, `hx`, `hy` | Lattice constant, beam width, hole sizes (m) |
| `th` or `theta` | Thickness for `rect`, angle for `tri` |
| `xsect` | `rect` or `tri` |
| `materialName` | `CaWO4`, `CaWO4v0`, or a name containing `diamond` or `silicon` |
| `rxtal_deg` | Crystal rotation about z, in degrees |
| `solveMec`, `solveOpt` | Which physics to solve |
| `nkpts`, `neigs`, `neigsE` | Number of k-points, mechanical eigenvalues and optical eigenvalues |
| `mecBCy`, `mecBCz`, `optBCy`, `optBCz` | Symmetry or parity boundary conditions (±1; 0 where unused) |
| `calcGOM`, `calcSiV`, `plotMec`, `plotOpt`, `plotSiV` | Optional coupling calculations and plots |

### Output files

For each run, the output folder `basedir` contains files named from the parameters (the pattern is `bands<...>a<nm>_w<nm>_hx<nm>_hy<nm>_nt<n>_<symmetry>`):

- `*.mph`: the unsolved model.
- `*_solved.mph`: the solved model.
- `*_bands.csv`: the band frequencies.
- `*_log.txt`: the parameters and solver log.

## Citation

- C. Chia, "Quantum optomechanics with color centers in diamond," Doctoral dissertation, Harvard University (2021).

## License

<!-- TODO: add a LICENSE file and state the licence here; none was found in the repo -->
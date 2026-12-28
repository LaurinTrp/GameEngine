# GameEngine

Parent repository for the LWJGL game engine projects.

## Layout

| Folder | Role | Origin |
| --- | --- | --- |
| `LWJGL_GameEngine` | Engine / game code | [LaurinTrp/LWJGL_GameEngine](https://github.com/LaurinTrp/LWJGL_GameEngine) |
| `LWJGL_GameEngineResource` | Models, shaders, textures, audio | [LaurinTrp/LWJGL_GameEngineResource](https://github.com/LaurinTrp/LWJGL_GameEngineResource) |
| `LWJGUI` | UI toolkit used by the engine | Local Eclipse project `LWJGUI` |
| `GLM` | Java GLM math library | Local Eclipse project `GLM` |

`LWJGL_GameEngine` and `LWJGL_GameEngineResource` were added with `git subtree`, so their commit history is kept in this repository. `LWJGUI` and `GLM` are included as ordinary folders.

Large forest models in `LWJGL_GameEngineResource` are stored with Git LFS. After cloning, run:

```bash
git lfs install
git lfs pull
```

## Maven

The root `pom.xml` builds all four projects as one Maven multi-module build. Maven itself is not needed: the Maven Wrapper (`./mvnw`, or `mvnw.cmd` on Windows) downloads Maven 3.9.16 on first use. A **JDK 17 or newer** is required, picked up from `JAVA_HOME`.

```bash
./mvnw compile            # build everything
./mvnw compile exec:exec  # build and start the game (main.java.gui.Engine_Main)
```

- Dependencies (LWJGL 3.3.4, JOML, Commons IO) come from Maven Central, not from the `lib/` folders.
- The LWJGL natives for the current OS (Linux x64/arm64, macOS x64/arm64, Windows x64) are selected automatically by profiles in the root `pom.xml`. On macOS, `-XstartOnFirstThread` is added when running.
- Run the game through `compile exec:exec` from the root, not from a packaged JAR. `ResourceLoader` turns classpath URLs into `File`s, so the assets must be an unpacked directory on the classpath.
- Folder layouts are unchanged; each module's `pom.xml` points at its existing source folders. `LWJGL_GameEngine/test` is compiled as main code because the engine imports classes from it.
- Blender files (`*.blend`, `*.blend1`) and `*.zip` archives in `LWJGL_GameEngineResource` are not copied to the build output.

In Eclipse, Maven projects can be imported with **File → Import → Existing Maven Projects**. The Eclipse-only setup below still works too.

## Eclipse

Import these four folders as existing Eclipse projects:

- `LWJGL_GameEngine`
- `LWJGL_GameEngineResource`
- `LWJGUI`
- `GLM`

The engine project expects those exact project names. See `LWJGL_GameEngine/README.md` for run instructions.

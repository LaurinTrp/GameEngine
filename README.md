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

## Eclipse

Import these four folders as existing Eclipse projects:

- `LWJGL_GameEngine`
- `LWJGL_GameEngineResource`
- `LWJGUI`
- `GLM`

The engine project expects those exact project names. See `LWJGL_GameEngine/README.md` for run instructions.

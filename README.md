# Nomen Dubium: Primordial (Forge 1.20.1)

A modular Forge 1.20.1 addon for **Nomen Dubium (`1.0.7+`)** and **KnightLib (`2.0.2+`)** expanding the Chimera fossil roster by **15 prehistoric creatures (47 core fossils)** and **13 purely visual cosmetic fossils** (**60 total fossils**).

## Features
- **15 Prehistoric Creatures (47 Core Fossils):**
  - *Abyss & Swamp:* Mosasaurus, Megalodon, Elasmosaurus, Giant Diplocaulus, Deinosuchus
  - *Giants & Armored Herbivores:* Brachiosaurus (Set A Body, Set B Necked Body with `1.38x` dynamic part scaling, Neck & Skull, Standalone Skull, Shared Tail), Triceratops, Stegosaurus, Therizinosaurus
  - *Ice Age Megafauna:* Woolly Mammoth, Saber-Tooth Tiger, Woolly Rhinoceros (heavy launch knockback on every hit)
  - *Sky Rulers:* Quetzalcoatlus (gliding + wing-flap soar), Haast's Eagle (unrestricted cooldown-free flight), Tapejara (unrestricted cooldown-free flight)
- **13 Optional Cosmetic Fossils (7 Head, 5 Body/Back, 1 Tail):**
  - Attach to any placed Skeleton or directly onto a tamed living Chimera without affecting revival or stats.
  - Use **Shift + Shears** on a tamed Chimera to pop attached cosmetics back into your inventory.
- **Full Fruit of Life Support:** All 60 living textures map onto Nomen Dubium's 9-stop `normal.png` palette key while keeping eyes, teeth, horns, tusks, and claws in natural fixed colors.

## Building on GitHub Actions
Push the merged `Nomen-Dubium-Primordial` folder (Parts 1–6 extracted into the same root directory) to a GitHub repository. The included `.github/workflows/build.yml` compiles with JDK 17 + Gradle 8.5 and uploads `nd_primordial-forge-1.20.1-1.0.0.jar` under **Actions -> Artifacts**.

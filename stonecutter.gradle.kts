plugins {
    id("dev.kikugie.stonecutter")
}

stonecutter active "26.1.2-fabric"

stonecutter parameters {
    val (version, loader) = current.project.split('-', limit = 2)

    properties {
        tags(version, loader)
    }

    constants {
        match(loader, "fabric", "neoforge", "forge")
    }

    replacements.string(current.parsed < "1.21.11") {
        replace("Identifier", "ResourceLocation")
        replace("entity.animal.golem.AbstractGolem", "entity.animal.AbstractGolem")
        replace("entity.animal.sheep.Sheep", "entity.animal.Sheep")
        replace("entity.npc.villager.AbstractVillager", "entity.npc.AbstractVillager")
        replace("BlockTags.SUBSTRATE_OVERWORLD", "BlockTags.DIRT")
    }

    replacements.string(current.parsed < "1.20.5") {
        replace("PathType.", "BlockPathTypes.")
    }

    // 26.4: block sounds are registry keys and Mth.clamp moved to Math.clamp
    replacements.string(current.parsed >= "26.4") {
        replace("import net.minecraft.world.level.block.SoundType;", "import net.minecraft.resources.ResourceKey; import net.minecraft.world.level.block.sounds.BlockSoundSet; import net.minecraft.world.level.block.sounds.BlockSoundSets;")
        replace("SoundType.", "BlockSoundSets.")
        replace("SoundType sound", "ResourceKey<BlockSoundSet> sound")
        replace("Mth.clamp(", "Math.clamp(")
    }
}

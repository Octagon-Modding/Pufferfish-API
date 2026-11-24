package org.eu.awesomekalin.pufferfishapi.registry.datagen;

import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.tags.TagKey;
import net.minecraft.world.level.block.Block;
import org.eu.awesomekalin.pufferfishapi.holders.TagKeyHolder;
import org.eu.awesomekalin.pufferfishapi.util.datagen.tags.BlockTagRegisterHelper;
import org.eu.awesomekalin.pufferfishapi.util.datagen.tags.TagRegisterObject;

public class BlockTagRegistry {
    private String modId;

    public BlockTagRegistry(String modId) {
        this.modId = modId;
    }

    public TagKeyHolder createBlockTag(TagRegisterObject tagRegisterObject) {
        TagKeyHolder<Block> tagKeyHolder = new TagKeyHolder<>(TagKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(modId, tagRegisterObject.tagId())));

        BlockTagRegisterHelper.BLOCK_TAGS_TO_REGISTER.add(new TagRegisterObject(tagRegisterObject.objects(), modId, tagRegisterObject.tagId(), tagKeyHolder));

        return tagKeyHolder;
    }
}

package org.eu.awesomekalin.pufferfishapi.util.datagen.tags;

import it.unimi.dsi.fastutil.objects.ObjectArrayList;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.data.tags.TagAppender;
import net.minecraft.tags.TagKey;
import net.minecraft.world.level.block.Block;
import net.neoforged.neoforge.common.data.BlockTagsProvider;
import org.eu.awesomekalin.pufferfishapi.holders.BlockRegistryHolder;
import org.eu.awesomekalin.pufferfishapi.holders.BlocksHolder;

import java.util.concurrent.CompletableFuture;

public class BlockTagRegisterHelper extends BlockTagsProvider {
    public static final ObjectArrayList<TagRegisterObject> BLOCK_TAGS_TO_REGISTER = new ObjectArrayList<>();
    private final TagRegisterObject tagRegisterObject;

    public BlockTagRegisterHelper(PackOutput output, CompletableFuture<HolderLookup.Provider> lookupProvider, int arrayIndex) {
        this.tagRegisterObject = BLOCK_TAGS_TO_REGISTER.get(arrayIndex);
        super(output, lookupProvider, BLOCK_TAGS_TO_REGISTER.get(arrayIndex).modId());
    }

    @Override
    protected void addTags(HolderLookup.Provider provider) {
        TagAppender<Block> tagsProvider = this.tag((TagKey<Block>) tagRegisterObject.tagKeyHolder().tag());

        for (Object block: tagRegisterObject.objects()) {
            if (block instanceof BlocksHolder.VanillaBlocksHolder) {
                tagsProvider.add(((BlocksHolder.VanillaBlocksHolder) block).block());
            }

            if (block instanceof BlockRegistryHolder) {
                tagsProvider.add(((BlockRegistryHolder) block).data.key());
            }
        }
    }
}

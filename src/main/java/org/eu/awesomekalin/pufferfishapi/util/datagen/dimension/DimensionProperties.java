package org.eu.awesomekalin.pufferfishapi.util.datagen.dimension;

import org.eu.awesomekalin.pufferfishapi.registry.datagen.DimensionRegistry;

public class DimensionProperties {
    public boolean hasFixedTime;
    public boolean hasSkyLight;
    public boolean hasCeiling;
    public boolean hasEnderDragonFight;
    public double coordinateScale;
    public int minY;
    public int height;
    public int logicalHeight;
    public Object[] infiniburn;
    public float ambientLight;
    public int monsterSpawnLightTest;
    public int monsterSpawnBlockLightLimit;
    public DimensionRegistry.SkyboxHolder skybox;
    public DimensionRegistry.CardinalLightingType cardinalLightType;
    //public EnvironmentAttributeMap attributes;
    public Timeline timelines;

    /*HolderSet<Block> infiniburnBlocks() {
        HolderSet<Block> blockHolderSet;
        return blockHolderSet;
    }*/
}

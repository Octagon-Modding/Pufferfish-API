package org.eu.awesomekalin.pufferfishapi.registry.datagen;

import net.minecraft.core.RegistrySetBuilder;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.attribute.EnvironmentAttributeMap;
import net.minecraft.world.level.dimension.DimensionType;
import org.eu.awesomekalin.pufferfishapi.util.datagen.dimension.DimensionProperties;

public class DimensionRegistry {
    private final String modId;
    public final RegistrySetBuilder dimensions = new RegistrySetBuilder();

    public DimensionRegistry(String modId) {
        this.modId = modId;
    }

    public void registerDimension(String name, DimensionProperties properties) {
        ResourceKey<DimensionType> dimension = ResourceKey.create(Registries.DIMENSION_TYPE, Identifier.fromNamespaceAndPath(modId, name));

        EnvironmentAttributeMap.builder().build();
        /*dimensions.add(dimension, bootstrap -> {
            bootstrap.register(
                dimension, new DimensionType(
                    properties.hasFixedTime,
                    properties.hasSkyLight,
                    properties.hasCeiling,
                    properties.hasEnderDragonFight,
                    properties.coordinateScale,
                    properties.minY,
                    properties.height,
                    properties.logicalHeight
                )
            );
        });*/
    }

    public enum SkyboxHolder {
        NONE,
        OVERWORLD,
        END;
    }

    public enum CardinalLightingType {
        DEFAULT,
        NETHER;
    }
}

package org.eu.awesomekalin.pufferfishapi.util.datagen.dimension;

import com.google.common.collect.ImmutableList;
import net.minecraft.util.EasingType;
import net.minecraft.util.Keyframe;
import net.minecraft.util.KeyframeTrack;

public class KeyframeTrackBuilder<T> {
    private final ImmutableList.Builder<Keyframe<T>> keyframes = ImmutableList.builder();
    private EasingType easing;

    public KeyframeTrackBuilder() {
        this.easing = EasingType.LINEAR;
    }

    public KeyframeTrackBuilder<T> addKeyframe(int ticks, T value) {
        this.keyframes.add(new Keyframe<>(ticks, value));
        return this;
    }

    public KeyframeTrackBuilder<T> setEasing(EasingType easing) {
        this.easing = easing;
        return this;
    }

    KeyframeTrack.Builder<?> build() {
        KeyframeTrack.Builder<T> builder = new KeyframeTrack.Builder<>();
        builder.setEasing(easing);

        keyframes.build().forEach(keyframe -> {
            builder.addKeyframe(keyframe.ticks(),  keyframe.value());
        });

        return builder;
    }
}

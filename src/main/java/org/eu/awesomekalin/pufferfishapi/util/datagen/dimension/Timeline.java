package org.eu.awesomekalin.pufferfishapi.util.datagen.dimension;

import com.google.common.collect.ImmutableMap;
import net.minecraft.core.Holder;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.clock.ClockTimeMarkers;
import net.minecraft.world.clock.WorldClock;

import java.util.Optional;

public class Timeline {
    final net.minecraft.world.timeline.Timeline timeline;

    public Timeline(net.minecraft.world.timeline.Timeline timeline) {
        this.timeline = timeline;
    }

    public static class Builder {
        private final Holder<WorldClock> clock;
        private Optional<Integer> periodTicks = Optional.empty();
        private final ImmutableMap.Builder<ClockTimeMarker, TimeMarkerInfo> timeMarkers = ImmutableMap.builder();
        private final ImmutableMap.Builder<EnvironmentAttribute<?>, KeyframeTrackBuilder<?>> tracks = ImmutableMap.builder();

        public Builder() {
            this.clock = Holder.direct(new WorldClock());
        }

        public Builder setPeriodTicks(int periodTicks) {
            this.periodTicks = Optional.of(periodTicks);
            return this;
        }

        public Builder addTimeMarker(ClockTimeMarker timeMarker, int ticks, boolean showInCommands) {
            this.timeMarkers.put(timeMarker, new TimeMarkerInfo(ticks, showInCommands));
            return this;
        }

        public <T> Builder addTrack(EnvironmentAttribute<T> attribute, KeyframeTrackBuilder<T> keyframeTrackBuilder) {
            tracks.put(attribute, keyframeTrackBuilder);
            return this;
        }

        public Timeline build() {
            net.minecraft.world.timeline.Timeline.Builder builder = net.minecraft.world.timeline.Timeline.builder(this.clock);
            this.periodTicks.ifPresent(builder::setPeriodTicks);

            timeMarkers.build().forEach((marker, markerInfo) -> {
                builder.addTimeMarker(ClockTimeMarker.getVanillaClockTimeMarker(marker), markerInfo.ticks, markerInfo.showInCommands);
            });

            tracks.build().forEach((attribute, track) -> {
                builder.addTrack(attribute.attribute(), tracks -> track.build());
            });

            return new Timeline(builder.build());
        }

        private record TimeMarkerInfo(int ticks, boolean showInCommands) {}
    }

    public enum ClockTimeMarker {
        DAY,
        NOON,
        NIGHT,
        MIDNIGHT,
        WAKE_UP_FROM_SLEEP,
        ROLL_VILLAGE_SIEGE;

        static ResourceKey<net.minecraft.world.clock.ClockTimeMarker> getVanillaClockTimeMarker(ClockTimeMarker clockTimeMarker) {
            switch (clockTimeMarker) {
                case DAY -> {
                    return ClockTimeMarkers.DAY;
                }
                case NOON -> {
                    return ClockTimeMarkers.NOON;
                }
                case NIGHT -> {
                    return ClockTimeMarkers.NIGHT;
                }
                case MIDNIGHT -> {
                    return ClockTimeMarkers.MIDNIGHT;
                }
                case WAKE_UP_FROM_SLEEP -> {
                    return ClockTimeMarkers.WAKE_UP_FROM_SLEEP;
                }
                case ROLL_VILLAGE_SIEGE -> {
                    return ClockTimeMarkers.ROLL_VILLAGE_SIEGE;
                }
                default -> {
                    throw new IllegalStateException("Unknown ClockTimeMarker " + clockTimeMarker);
                }
            }
        }
    }
}

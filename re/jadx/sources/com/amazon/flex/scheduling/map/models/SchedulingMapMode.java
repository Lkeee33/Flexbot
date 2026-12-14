package com.amazon.flex.scheduling.map.models;

import androidx.compose.runtime.internal.StabilityInferred;
import kotlin.Metadata;

/* JADX INFO: compiled from: SchedulingMapMode.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0002\u0002\u0003\u0082\u0001\u0002\u0004\u0005¨\u0006\u0006À\u0006\u0003"}, d2 = {"Lcom/amazon/flex/scheduling/map/models/SchedulingMapMode;", "", "StaticMap", "DefaultMap", "Lcom/amazon/flex/scheduling/map/models/SchedulingMapMode$DefaultMap;", "Lcom/amazon/flex/scheduling/map/models/SchedulingMapMode$StaticMap;", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface SchedulingMapMode {

    /* JADX INFO: compiled from: SchedulingMapMode.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/flex/scheduling/map/models/SchedulingMapMode$DefaultMap;", "Lcom/amazon/flex/scheduling/map/models/SchedulingMapMode;", "<init>", "()V", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class DefaultMap implements SchedulingMapMode {
        public static final int $stable = 0;
        public static final DefaultMap INSTANCE = new DefaultMap();

        private DefaultMap() {
        }
    }

    /* JADX INFO: compiled from: SchedulingMapMode.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/flex/scheduling/map/models/SchedulingMapMode$StaticMap;", "Lcom/amazon/flex/scheduling/map/models/SchedulingMapMode;", "<init>", "()V", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class StaticMap implements SchedulingMapMode {
        public static final int $stable = 0;
        public static final StaticMap INSTANCE = new StaticMap();

        private StaticMap() {
        }
    }
}

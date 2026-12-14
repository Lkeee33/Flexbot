package com.amazon.rabbit.android.map.brics;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: MapRouter.kt */
/* JADX INFO: loaded from: classes28.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0001\u0004B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0001\u0005¨\u0006\u0006"}, d2 = {"Lcom/amazon/rabbit/android/map/brics/MapAreaClickEvent;", "", "<init>", "()V", "MapAreaClicked", "Lcom/amazon/rabbit/android/map/brics/MapAreaClickEvent$MapAreaClicked;", "RabbitMappingComponentsAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class MapAreaClickEvent {

    /* JADX INFO: compiled from: MapRouter.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/map/brics/MapAreaClickEvent$MapAreaClicked;", "Lcom/amazon/rabbit/android/map/brics/MapAreaClickEvent;", "<init>", "()V", "RabbitMappingComponentsAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class MapAreaClicked extends MapAreaClickEvent {
        public static final MapAreaClicked INSTANCE = new MapAreaClicked();

        private MapAreaClicked() {
            super(null);
        }
    }

    private MapAreaClickEvent() {
    }

    public /* synthetic */ MapAreaClickEvent(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}

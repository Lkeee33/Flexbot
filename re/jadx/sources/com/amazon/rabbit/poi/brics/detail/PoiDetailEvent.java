package com.amazon.rabbit.poi.brics.detail;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: PoiDetailInteractor.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, d2 = {"Lcom/amazon/rabbit/poi/brics/detail/PoiDetailEvent;", "", "<init>", "()V", "ScreenLaunched", "PoiSelected", "Lcom/amazon/rabbit/poi/brics/detail/PoiDetailEvent$PoiSelected;", "Lcom/amazon/rabbit/poi/brics/detail/PoiDetailEvent$ScreenLaunched;", "RabbitPOI-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class PoiDetailEvent {

    /* JADX INFO: compiled from: PoiDetailInteractor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/poi/brics/detail/PoiDetailEvent$PoiSelected;", "Lcom/amazon/rabbit/poi/brics/detail/PoiDetailEvent;", "<init>", "()V", "RabbitPOI-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class PoiSelected extends PoiDetailEvent {
        public static final PoiSelected INSTANCE = new PoiSelected();

        private PoiSelected() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: PoiDetailInteractor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/poi/brics/detail/PoiDetailEvent$ScreenLaunched;", "Lcom/amazon/rabbit/poi/brics/detail/PoiDetailEvent;", "<init>", "()V", "RabbitPOI-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class ScreenLaunched extends PoiDetailEvent {
        public static final ScreenLaunched INSTANCE = new ScreenLaunched();

        private ScreenLaunched() {
            super(null);
        }
    }

    private PoiDetailEvent() {
    }

    public /* synthetic */ PoiDetailEvent(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}

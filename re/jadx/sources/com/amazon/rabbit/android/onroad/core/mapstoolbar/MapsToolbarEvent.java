package com.amazon.rabbit.android.onroad.core.mapstoolbar;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: MapsToolbarInteractor.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, d2 = {"Lcom/amazon/rabbit/android/onroad/core/mapstoolbar/MapsToolbarEvent;", "", "<init>", "()V", "ToolbarLaunched", "MapButtonClicked", "Lcom/amazon/rabbit/android/onroad/core/mapstoolbar/MapsToolbarEvent$MapButtonClicked;", "Lcom/amazon/rabbit/android/onroad/core/mapstoolbar/MapsToolbarEvent$ToolbarLaunched;", "RabbitAndroidOnRoadCore_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class MapsToolbarEvent {

    /* JADX INFO: compiled from: MapsToolbarInteractor.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, d2 = {"Lcom/amazon/rabbit/android/onroad/core/mapstoolbar/MapsToolbarEvent$MapButtonClicked;", "Lcom/amazon/rabbit/android/onroad/core/mapstoolbar/MapsToolbarEvent;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitAndroidOnRoadCore_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class MapButtonClicked extends MapsToolbarEvent {
        public static final MapButtonClicked INSTANCE = new MapButtonClicked();

        private MapButtonClicked() {
            super(null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof MapButtonClicked);
        }

        public int hashCode() {
            return -532938639;
        }

        public String toString() {
            return "MapButtonClicked";
        }
    }

    /* JADX INFO: compiled from: MapsToolbarInteractor.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, d2 = {"Lcom/amazon/rabbit/android/onroad/core/mapstoolbar/MapsToolbarEvent$ToolbarLaunched;", "Lcom/amazon/rabbit/android/onroad/core/mapstoolbar/MapsToolbarEvent;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitAndroidOnRoadCore_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class ToolbarLaunched extends MapsToolbarEvent {
        public static final ToolbarLaunched INSTANCE = new ToolbarLaunched();

        private ToolbarLaunched() {
            super(null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof ToolbarLaunched);
        }

        public int hashCode() {
            return 204242261;
        }

        public String toString() {
            return "ToolbarLaunched";
        }
    }

    private MapsToolbarEvent() {
    }

    public /* synthetic */ MapsToolbarEvent(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}

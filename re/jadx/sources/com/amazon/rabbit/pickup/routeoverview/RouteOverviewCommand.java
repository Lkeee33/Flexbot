package com.amazon.rabbit.pickup.routeoverview;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.android.map.brics.MapLayer;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RouteOverviewInteractor.kt */
/* JADX INFO: loaded from: classes16.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t¨\u0006\n"}, d2 = {"Lcom/amazon/rabbit/pickup/routeoverview/RouteOverviewCommand;", "", "<init>", "()V", "AddLayer", "DeclineRoute", "Continue", "Lcom/amazon/rabbit/pickup/routeoverview/RouteOverviewCommand$AddLayer;", "Lcom/amazon/rabbit/pickup/routeoverview/RouteOverviewCommand$Continue;", "Lcom/amazon/rabbit/pickup/routeoverview/RouteOverviewCommand$DeclineRoute;", "RabbitPickup-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class RouteOverviewCommand {

    /* JADX INFO: compiled from: RouteOverviewInteractor.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0083\u0004J\n\u0010\u0013\u001a\u00020\u0014HÖ\u0081\u0004J\n\u0010\u0015\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/amazon/rabbit/pickup/routeoverview/RouteOverviewCommand$AddLayer;", "Lcom/amazon/rabbit/pickup/routeoverview/RouteOverviewCommand;", "tag", "", "mapLayer", "Lcom/amazon/rabbit/android/map/brics/MapLayer;", "<init>", "(Ljava/lang/String;Lcom/amazon/rabbit/android/map/brics/MapLayer;)V", "getTag", "()Ljava/lang/String;", "getMapLayer", "()Lcom/amazon/rabbit/android/map/brics/MapLayer;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "RabbitPickup-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class AddLayer extends RouteOverviewCommand {
        private final MapLayer mapLayer;
        private final String tag;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AddLayer(String tag, MapLayer mapLayer) {
            super(null);
            Intrinsics.checkNotNullParameter(tag, "tag");
            Intrinsics.checkNotNullParameter(mapLayer, "mapLayer");
            this.tag = tag;
            this.mapLayer = mapLayer;
        }

        public static /* synthetic */ AddLayer copy$default(AddLayer addLayer, String str, MapLayer mapLayer, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = addLayer.tag;
            }
            if ((i2 & 2) != 0) {
                mapLayer = addLayer.mapLayer;
            }
            return addLayer.copy(str, mapLayer);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getTag() {
            return this.tag;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final MapLayer getMapLayer() {
            return this.mapLayer;
        }

        public final AddLayer copy(String tag, MapLayer mapLayer) {
            Intrinsics.checkNotNullParameter(tag, "tag");
            Intrinsics.checkNotNullParameter(mapLayer, "mapLayer");
            return new AddLayer(tag, mapLayer);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof AddLayer)) {
                return false;
            }
            AddLayer addLayer = (AddLayer) other;
            return Intrinsics.areEqual(this.tag, addLayer.tag) && Intrinsics.areEqual(this.mapLayer, addLayer.mapLayer);
        }

        public final MapLayer getMapLayer() {
            return this.mapLayer;
        }

        public final String getTag() {
            return this.tag;
        }

        public int hashCode() {
            return this.mapLayer.hashCode() + (this.tag.hashCode() * 31);
        }

        public String toString() {
            return "AddLayer(tag=" + this.tag + ", mapLayer=" + this.mapLayer + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: RouteOverviewInteractor.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, d2 = {"Lcom/amazon/rabbit/pickup/routeoverview/RouteOverviewCommand$Continue;", "Lcom/amazon/rabbit/pickup/routeoverview/RouteOverviewCommand;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitPickup-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Continue extends RouteOverviewCommand {
        public static final Continue INSTANCE = new Continue();

        private Continue() {
            super(null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof Continue);
        }

        public int hashCode() {
            return -814557691;
        }

        public String toString() {
            return "Continue";
        }
    }

    /* JADX INFO: compiled from: RouteOverviewInteractor.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, d2 = {"Lcom/amazon/rabbit/pickup/routeoverview/RouteOverviewCommand$DeclineRoute;", "Lcom/amazon/rabbit/pickup/routeoverview/RouteOverviewCommand;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitPickup-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class DeclineRoute extends RouteOverviewCommand {
        public static final DeclineRoute INSTANCE = new DeclineRoute();

        private DeclineRoute() {
            super(null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof DeclineRoute);
        }

        public int hashCode() {
            return -2018471087;
        }

        public String toString() {
            return "DeclineRoute";
        }
    }

    private RouteOverviewCommand() {
    }

    public /* synthetic */ RouteOverviewCommand(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}

package com.amazon.rabbit.pickup.routeoverview;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: RouteOverviewInteractor.kt */
/* JADX INFO: loaded from: classes16.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0004\u0004\u0005\u0006\u0007B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0004\b\t\n\u000b¨\u0006\f"}, d2 = {"Lcom/amazon/rabbit/pickup/routeoverview/RouteOverviewEvent;", "", "<init>", "()V", "MapLoaded", "ReportProblemClick", "ContinueClick", "RouteDataLoaded", "Lcom/amazon/rabbit/pickup/routeoverview/RouteOverviewEvent$ContinueClick;", "Lcom/amazon/rabbit/pickup/routeoverview/RouteOverviewEvent$MapLoaded;", "Lcom/amazon/rabbit/pickup/routeoverview/RouteOverviewEvent$ReportProblemClick;", "Lcom/amazon/rabbit/pickup/routeoverview/RouteOverviewEvent$RouteDataLoaded;", "RabbitPickup-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class RouteOverviewEvent {

    /* JADX INFO: compiled from: RouteOverviewInteractor.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, d2 = {"Lcom/amazon/rabbit/pickup/routeoverview/RouteOverviewEvent$ContinueClick;", "Lcom/amazon/rabbit/pickup/routeoverview/RouteOverviewEvent;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitPickup-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class ContinueClick extends RouteOverviewEvent {
        public static final ContinueClick INSTANCE = new ContinueClick();

        private ContinueClick() {
            super(null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof ContinueClick);
        }

        public int hashCode() {
            return -1591112494;
        }

        public String toString() {
            return "ContinueClick";
        }
    }

    /* JADX INFO: compiled from: RouteOverviewInteractor.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, d2 = {"Lcom/amazon/rabbit/pickup/routeoverview/RouteOverviewEvent$MapLoaded;", "Lcom/amazon/rabbit/pickup/routeoverview/RouteOverviewEvent;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitPickup-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class MapLoaded extends RouteOverviewEvent {
        public static final MapLoaded INSTANCE = new MapLoaded();

        private MapLoaded() {
            super(null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof MapLoaded);
        }

        public int hashCode() {
            return 1367597234;
        }

        public String toString() {
            return "MapLoaded";
        }
    }

    /* JADX INFO: compiled from: RouteOverviewInteractor.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, d2 = {"Lcom/amazon/rabbit/pickup/routeoverview/RouteOverviewEvent$ReportProblemClick;", "Lcom/amazon/rabbit/pickup/routeoverview/RouteOverviewEvent;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitPickup-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class ReportProblemClick extends RouteOverviewEvent {
        public static final ReportProblemClick INSTANCE = new ReportProblemClick();

        private ReportProblemClick() {
            super(null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof ReportProblemClick);
        }

        public int hashCode() {
            return 847899756;
        }

        public String toString() {
            return "ReportProblemClick";
        }
    }

    /* JADX INFO: compiled from: RouteOverviewInteractor.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, d2 = {"Lcom/amazon/rabbit/pickup/routeoverview/RouteOverviewEvent$RouteDataLoaded;", "Lcom/amazon/rabbit/pickup/routeoverview/RouteOverviewEvent;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitPickup-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class RouteDataLoaded extends RouteOverviewEvent {
        public static final RouteDataLoaded INSTANCE = new RouteDataLoaded();

        private RouteDataLoaded() {
            super(null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof RouteDataLoaded);
        }

        public int hashCode() {
            return -598272279;
        }

        public String toString() {
            return "RouteDataLoaded";
        }
    }

    private RouteOverviewEvent() {
    }

    public /* synthetic */ RouteOverviewEvent(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}

package com.amazon.rabbit.unifiedautoassign.routeready;

import androidx.compose.runtime.internal.StabilityInferred;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: RouteReadyInteractor.kt */
/* JADX INFO: loaded from: classes17.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, d2 = {"Lcom/amazon/rabbit/unifiedautoassign/routeready/RouteReadyEvent;", "", "<init>", "()V", "ViewLoaded", "ContinueClicked", "Lcom/amazon/rabbit/unifiedautoassign/routeready/RouteReadyEvent$ContinueClicked;", "Lcom/amazon/rabbit/unifiedautoassign/routeready/RouteReadyEvent$ViewLoaded;", "RabbitRouteAssignment-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class RouteReadyEvent {
    public static final int $stable = 0;

    /* JADX INFO: compiled from: RouteReadyInteractor.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/unifiedautoassign/routeready/RouteReadyEvent$ContinueClicked;", "Lcom/amazon/rabbit/unifiedautoassign/routeready/RouteReadyEvent;", "<init>", "()V", "RabbitRouteAssignment-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class ContinueClicked extends RouteReadyEvent {
        public static final int $stable = 0;
        public static final ContinueClicked INSTANCE = new ContinueClicked();

        private ContinueClicked() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: RouteReadyInteractor.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, d2 = {"Lcom/amazon/rabbit/unifiedautoassign/routeready/RouteReadyEvent$ViewLoaded;", "Lcom/amazon/rabbit/unifiedautoassign/routeready/RouteReadyEvent;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitRouteAssignment-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class ViewLoaded extends RouteReadyEvent {
        public static final int $stable = 0;
        public static final ViewLoaded INSTANCE = new ViewLoaded();

        private ViewLoaded() {
            super(null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof ViewLoaded);
        }

        public int hashCode() {
            return 430347575;
        }

        public String toString() {
            return "ViewLoaded";
        }
    }

    private RouteReadyEvent() {
    }

    public /* synthetic */ RouteReadyEvent(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}

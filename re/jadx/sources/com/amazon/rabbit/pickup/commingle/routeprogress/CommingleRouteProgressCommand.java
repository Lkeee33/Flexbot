package com.amazon.rabbit.pickup.commingle.routeprogress;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: RouteProgressInteractor.kt */
/* JADX INFO: loaded from: classes16.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0005\u0004\u0005\u0006\u0007\bB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0005\t\n\u000b\f\r¨\u0006\u000e"}, d2 = {"Lcom/amazon/rabbit/pickup/commingle/routeprogress/CommingleRouteProgressCommand;", "", "<init>", "()V", "OnSSDGuidanceComplete", "OnSSDLoadingComplete", "OnGroceryGuidanceComplete", "OnGroceryLoadingComplete", "OnViewItineraryButtonClicked", "Lcom/amazon/rabbit/pickup/commingle/routeprogress/CommingleRouteProgressCommand$OnGroceryGuidanceComplete;", "Lcom/amazon/rabbit/pickup/commingle/routeprogress/CommingleRouteProgressCommand$OnGroceryLoadingComplete;", "Lcom/amazon/rabbit/pickup/commingle/routeprogress/CommingleRouteProgressCommand$OnSSDGuidanceComplete;", "Lcom/amazon/rabbit/pickup/commingle/routeprogress/CommingleRouteProgressCommand$OnSSDLoadingComplete;", "Lcom/amazon/rabbit/pickup/commingle/routeprogress/CommingleRouteProgressCommand$OnViewItineraryButtonClicked;", "RabbitPickup-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class CommingleRouteProgressCommand {

    /* JADX INFO: compiled from: RouteProgressInteractor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/pickup/commingle/routeprogress/CommingleRouteProgressCommand$OnGroceryGuidanceComplete;", "Lcom/amazon/rabbit/pickup/commingle/routeprogress/CommingleRouteProgressCommand;", "<init>", "()V", "RabbitPickup-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class OnGroceryGuidanceComplete extends CommingleRouteProgressCommand {
        public static final OnGroceryGuidanceComplete INSTANCE = new OnGroceryGuidanceComplete();

        private OnGroceryGuidanceComplete() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: RouteProgressInteractor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/pickup/commingle/routeprogress/CommingleRouteProgressCommand$OnGroceryLoadingComplete;", "Lcom/amazon/rabbit/pickup/commingle/routeprogress/CommingleRouteProgressCommand;", "<init>", "()V", "RabbitPickup-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class OnGroceryLoadingComplete extends CommingleRouteProgressCommand {
        public static final OnGroceryLoadingComplete INSTANCE = new OnGroceryLoadingComplete();

        private OnGroceryLoadingComplete() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: RouteProgressInteractor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/pickup/commingle/routeprogress/CommingleRouteProgressCommand$OnSSDGuidanceComplete;", "Lcom/amazon/rabbit/pickup/commingle/routeprogress/CommingleRouteProgressCommand;", "<init>", "()V", "RabbitPickup-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class OnSSDGuidanceComplete extends CommingleRouteProgressCommand {
        public static final OnSSDGuidanceComplete INSTANCE = new OnSSDGuidanceComplete();

        private OnSSDGuidanceComplete() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: RouteProgressInteractor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/pickup/commingle/routeprogress/CommingleRouteProgressCommand$OnSSDLoadingComplete;", "Lcom/amazon/rabbit/pickup/commingle/routeprogress/CommingleRouteProgressCommand;", "<init>", "()V", "RabbitPickup-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class OnSSDLoadingComplete extends CommingleRouteProgressCommand {
        public static final OnSSDLoadingComplete INSTANCE = new OnSSDLoadingComplete();

        private OnSSDLoadingComplete() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: RouteProgressInteractor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/pickup/commingle/routeprogress/CommingleRouteProgressCommand$OnViewItineraryButtonClicked;", "Lcom/amazon/rabbit/pickup/commingle/routeprogress/CommingleRouteProgressCommand;", "<init>", "()V", "RabbitPickup-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class OnViewItineraryButtonClicked extends CommingleRouteProgressCommand {
        public static final OnViewItineraryButtonClicked INSTANCE = new OnViewItineraryButtonClicked();

        private OnViewItineraryButtonClicked() {
            super(null);
        }
    }

    private CommingleRouteProgressCommand() {
    }

    public /* synthetic */ CommingleRouteProgressCommand(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}

package com.amazon.rabbit.pickup.commingle.grocerypickupinstruction;

import com.amazon.rabbit.business.metrics.PickupPreReqMetricsDelegateImpl;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: GroceryPickupInstructionInteractor.kt */
/* JADX INFO: loaded from: classes16.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, d2 = {"Lcom/amazon/rabbit/pickup/commingle/grocerypickupinstruction/GroceryPickupInstructionEvent;", "", "<init>", "()V", PickupPreReqMetricsDelegateImpl.FINISH, "OnContinueClicked", "Lcom/amazon/rabbit/pickup/commingle/grocerypickupinstruction/GroceryPickupInstructionEvent$Finish;", "Lcom/amazon/rabbit/pickup/commingle/grocerypickupinstruction/GroceryPickupInstructionEvent$OnContinueClicked;", "RabbitPickup-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class GroceryPickupInstructionEvent {

    /* JADX INFO: compiled from: GroceryPickupInstructionInteractor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/pickup/commingle/grocerypickupinstruction/GroceryPickupInstructionEvent$Finish;", "Lcom/amazon/rabbit/pickup/commingle/grocerypickupinstruction/GroceryPickupInstructionEvent;", "<init>", "()V", "RabbitPickup-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Finish extends GroceryPickupInstructionEvent {
        public static final Finish INSTANCE = new Finish();

        private Finish() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: GroceryPickupInstructionInteractor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/pickup/commingle/grocerypickupinstruction/GroceryPickupInstructionEvent$OnContinueClicked;", "Lcom/amazon/rabbit/pickup/commingle/grocerypickupinstruction/GroceryPickupInstructionEvent;", "<init>", "()V", "RabbitPickup-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class OnContinueClicked extends GroceryPickupInstructionEvent {
        public static final OnContinueClicked INSTANCE = new OnContinueClicked();

        private OnContinueClicked() {
            super(null);
        }
    }

    private GroceryPickupInstructionEvent() {
    }

    public /* synthetic */ GroceryPickupInstructionEvent(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}

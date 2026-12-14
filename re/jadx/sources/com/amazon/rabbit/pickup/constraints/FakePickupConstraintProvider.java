package com.amazon.rabbit.pickup.constraints;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PickupConstraintProvider.kt */
/* JADX INFO: loaded from: classes16.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\u0006\u001a\u00020\u0003H\u0096@¢\u0006\u0002\u0010\u0007J\u0016\u0010\b\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\nH\u0096@¢\u0006\u0002\u0010\u000bJ\b\u0010\f\u001a\u00020\u0003H\u0016J\u0010\u0010\r\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\nH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/amazon/rabbit/pickup/constraints/FakePickupConstraintProvider;", "Lcom/amazon/rabbit/pickup/constraints/PickupConstraintProvider;", "defaultConstraints", "Lcom/amazon/rabbit/pickup/constraints/PickupConstraints;", "<init>", "(Lcom/amazon/rabbit/pickup/constraints/PickupConstraints;)V", "getConstraintsForNextPickupStop", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getConstraints", "stopId", "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getConstraintsForNextPickupStopSync", "getConstraintsSync", "RabbitPickup-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class FakePickupConstraintProvider implements PickupConstraintProvider {
    private final PickupConstraints defaultConstraints;

    /* JADX WARN: Multi-variable type inference failed */
    public FakePickupConstraintProvider() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    public FakePickupConstraintProvider(PickupConstraints defaultConstraints) {
        Intrinsics.checkNotNullParameter(defaultConstraints, "defaultConstraints");
        this.defaultConstraints = defaultConstraints;
    }

    public /* synthetic */ FakePickupConstraintProvider(PickupConstraints pickupConstraints, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? new PickupConstraints(null, null, null, null, null, null, 63, null) : pickupConstraints);
    }

    @Override // com.amazon.rabbit.pickup.constraints.PickupConstraintProvider
    public Object getConstraints(String str, Continuation<? super PickupConstraints> continuation) {
        return this.defaultConstraints;
    }

    @Override // com.amazon.rabbit.pickup.constraints.PickupConstraintProvider
    public Object getConstraintsForNextPickupStop(Continuation<? super PickupConstraints> continuation) {
        return this.defaultConstraints;
    }

    @Override // com.amazon.rabbit.pickup.constraints.PickupConstraintProvider
    /* JADX INFO: renamed from: getConstraintsForNextPickupStopSync, reason: from getter */
    public PickupConstraints getDefaultConstraints() {
        return this.defaultConstraints;
    }

    @Override // com.amazon.rabbit.pickup.constraints.PickupConstraintProvider
    public PickupConstraints getConstraintsSync(String stopId) {
        Intrinsics.checkNotNullParameter(stopId, "stopId");
        return this.defaultConstraints;
    }
}

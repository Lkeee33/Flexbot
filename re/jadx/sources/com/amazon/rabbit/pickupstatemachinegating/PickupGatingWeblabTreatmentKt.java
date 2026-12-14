package com.amazon.rabbit.pickupstatemachinegating;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PickupGatingWeblabTreatment.kt */
/* JADX INFO: loaded from: classes16.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0000\u001a\n\u0010\u0000\u001a\u00020\u0001*\u00020\u0002¨\u0006\u0003"}, d2 = {"isTreatment", "", "Lcom/amazon/rabbit/pickupstatemachinegating/PickupGatingWeblabTreatment;", "RabbitUTRGating-Kotlin_release"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class PickupGatingWeblabTreatmentKt {
    public static final boolean isTreatment(PickupGatingWeblabTreatment pickupGatingWeblabTreatment) {
        Intrinsics.checkNotNullParameter(pickupGatingWeblabTreatment, "<this>");
        return pickupGatingWeblabTreatment != PickupGatingWeblabTreatment.C;
    }
}

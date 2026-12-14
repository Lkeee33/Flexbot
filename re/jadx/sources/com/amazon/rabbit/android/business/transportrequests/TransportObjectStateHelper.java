package com.amazon.rabbit.android.business.transportrequests;

import com.amazon.rabbit.itinerarycontract.tr.TransportObjectState;
import kotlin.Metadata;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TransportObjectStateExtensions.kt */
/* JADX INFO: loaded from: classes28.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0013\"\u0015\u0010\u0000\u001a\u00020\u0001*\u00020\u00028F¢\u0006\u0006\u001a\u0004\b\u0000\u0010\u0003\"\u0015\u0010\u0004\u001a\u00020\u0001*\u00020\u00028F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0003\"\u0015\u0010\u0005\u001a\u00020\u0001*\u00020\u00028F¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0003\"\u0015\u0010\u0006\u001a\u00020\u0001*\u00020\u00028F¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0003\"\u0015\u0010\u0007\u001a\u00020\u0001*\u00020\u00028F¢\u0006\u0006\u001a\u0004\b\u0007\u0010\u0003\"\u0015\u0010\b\u001a\u00020\u0001*\u00020\u00028F¢\u0006\u0006\u001a\u0004\b\b\u0010\u0003\"\u0015\u0010\t\u001a\u00020\u0001*\u00020\u00028F¢\u0006\u0006\u001a\u0004\b\t\u0010\u0003\"\u0015\u0010\n\u001a\u00020\u0001*\u00020\u00028F¢\u0006\u0006\u001a\u0004\b\n\u0010\u0003\"\u0015\u0010\u000b\u001a\u00020\u0001*\u00020\u00028F¢\u0006\u0006\u001a\u0004\b\u000b\u0010\u0003\"\u0015\u0010\f\u001a\u00020\u0001*\u00020\u00028F¢\u0006\u0006\u001a\u0004\b\f\u0010\u0003\"\u0015\u0010\r\u001a\u00020\u0001*\u00020\u00028F¢\u0006\u0006\u001a\u0004\b\r\u0010\u0003\"\u0015\u0010\u000e\u001a\u00020\u0001*\u00020\u00028F¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u0003\"\u0015\u0010\u000f\u001a\u00020\u0001*\u00020\u00028F¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0003\"\u0015\u0010\u0010\u001a\u00020\u0001*\u00020\u00028F¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0003\"\u0015\u0010\u0011\u001a\u00020\u0001*\u00020\u00028F¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0003\"\u0015\u0010\u0012\u001a\u00020\u0001*\u00020\u00028F¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0003\"\u0015\u0010\u0013\u001a\u00020\u0001*\u00020\u00028F¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0003\"\u0015\u0010\u0014\u001a\u00020\u0001*\u00020\u00028F¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0003¨\u0006\u0015"}, d2 = {"isReadyForPickup", "", "Lcom/amazon/rabbit/itinerarycontract/tr/TransportObjectState;", "(Lcom/amazon/rabbit/itinerarycontract/tr/TransportObjectState;)Z", "isPendingDelivery", "isUndeliverable", "isCompleted", "isDivertCompleted", "isReattemptableDelivery", "isNotYetPickedUp", "isDeliverable", "isPendingPickup", "isSuccessfulPickup", "isFailedPickup", "isSuccessful", "isEligibleForAssignedUserPickup", "isFailed", "isTerminalFailure", "isEligibleForCompletion", "isEligibleForCancellation", "isAttempted", "public_release"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class TransportObjectStateHelper {
    public static final boolean isAttempted(TransportObjectState transportObjectState) {
        Intrinsics.checkNotNullParameter(transportObjectState, "<this>");
        return !SetsKt__SetsKt.setOf((Object[]) new TransportObjectState[]{TransportObjectState.PENDING_PICKUP, TransportObjectState.PICKED_UP, TransportObjectState.PREPARING, TransportObjectState.YOU_ARE_NEXT}).contains(transportObjectState);
    }

    public static final boolean isCompleted(TransportObjectState transportObjectState) {
        Intrinsics.checkNotNullParameter(transportObjectState, "<this>");
        return SetsKt__SetsKt.setOf((Object[]) new TransportObjectState[]{TransportObjectState.REJECTED, TransportObjectState.PARTIALLY_DELIVERED, TransportObjectState.DELIVERED, TransportObjectState.BACK_TO_ORIGIN, TransportObjectState.DIVERTED, TransportObjectState.DIVERT_FAILED, TransportObjectState.NOT_DELIVERED}).contains(transportObjectState);
    }

    public static final boolean isDeliverable(TransportObjectState transportObjectState) {
        Intrinsics.checkNotNullParameter(transportObjectState, "<this>");
        return isPendingDelivery(transportObjectState) || isReattemptableDelivery(transportObjectState);
    }

    public static final boolean isDivertCompleted(TransportObjectState transportObjectState) {
        Intrinsics.checkNotNullParameter(transportObjectState, "<this>");
        return SetsKt__SetsKt.setOf((Object[]) new TransportObjectState[]{TransportObjectState.REJECTED, TransportObjectState.PARTIALLY_DELIVERED, TransportObjectState.DELIVERED, TransportObjectState.BACK_TO_ORIGIN, TransportObjectState.DIVERTED, TransportObjectState.DIVERT_FAILED}).contains(transportObjectState);
    }

    public static final boolean isEligibleForAssignedUserPickup(TransportObjectState transportObjectState) {
        Intrinsics.checkNotNullParameter(transportObjectState, "<this>");
        return SetsKt__SetsKt.setOf((Object[]) new TransportObjectState[]{TransportObjectState.PENDING_PICKUP, TransportObjectState.PREPARING, TransportObjectState.NOT_READY, TransportObjectState.PICKUP_FAILED}).contains(transportObjectState);
    }

    public static final boolean isEligibleForCancellation(TransportObjectState transportObjectState) {
        Intrinsics.checkNotNullParameter(transportObjectState, "<this>");
        return SetsKt__SetsKt.setOf((Object[]) new TransportObjectState[]{TransportObjectState.PLACEHOLDER, TransportObjectState.PENDING_PICKUP, TransportObjectState.PREPARING, TransportObjectState.PICKED_UP, TransportObjectState.YOU_ARE_NEXT}).contains(transportObjectState);
    }

    public static final boolean isEligibleForCompletion(TransportObjectState transportObjectState) {
        Intrinsics.checkNotNullParameter(transportObjectState, "<this>");
        return transportObjectState == TransportObjectState.DELIVERED;
    }

    public static final boolean isFailed(TransportObjectState transportObjectState) {
        Intrinsics.checkNotNullParameter(transportObjectState, "<this>");
        return SetsKt__SetsKt.setOf((Object[]) new TransportObjectState[]{TransportObjectState.REJECTED, TransportObjectState.NOT_DELIVERED, TransportObjectState.DELIVERY_ATTEMPTED, TransportObjectState.DIVERT_FAILED}).contains(transportObjectState);
    }

    public static final boolean isFailedPickup(TransportObjectState transportObjectState) {
        Intrinsics.checkNotNullParameter(transportObjectState, "<this>");
        return transportObjectState == TransportObjectState.PICKUP_FAILED;
    }

    public static final boolean isNotYetPickedUp(TransportObjectState transportObjectState) {
        Intrinsics.checkNotNullParameter(transportObjectState, "<this>");
        return SetsKt__SetsKt.setOf((Object[]) new TransportObjectState[]{TransportObjectState.PENDING_PICKUP, TransportObjectState.PREPARING, TransportObjectState.PICKUP_FAILED}).contains(transportObjectState);
    }

    public static final boolean isPendingDelivery(TransportObjectState transportObjectState) {
        Intrinsics.checkNotNullParameter(transportObjectState, "<this>");
        return SetsKt__SetsKt.setOf((Object[]) new TransportObjectState[]{TransportObjectState.PICKED_UP, TransportObjectState.YOU_ARE_NEXT}).contains(transportObjectState);
    }

    public static final boolean isPendingPickup(TransportObjectState transportObjectState) {
        Intrinsics.checkNotNullParameter(transportObjectState, "<this>");
        return SetsKt__SetsKt.setOf((Object[]) new TransportObjectState[]{TransportObjectState.PENDING_PICKUP, TransportObjectState.PREPARING, TransportObjectState.YOU_ARE_NEXT, TransportObjectState.NOT_READY}).contains(transportObjectState);
    }

    public static final boolean isReadyForPickup(TransportObjectState transportObjectState) {
        Intrinsics.checkNotNullParameter(transportObjectState, "<this>");
        return SetsKt__SetsKt.setOf((Object[]) new TransportObjectState[]{TransportObjectState.PLACEHOLDER, TransportObjectState.PENDING_PICKUP, TransportObjectState.PREPARING}).contains(transportObjectState);
    }

    public static final boolean isReattemptableDelivery(TransportObjectState transportObjectState) {
        Intrinsics.checkNotNullParameter(transportObjectState, "<this>");
        return transportObjectState == TransportObjectState.DELIVERY_ATTEMPTED;
    }

    public static final boolean isSuccessful(TransportObjectState transportObjectState) {
        Intrinsics.checkNotNullParameter(transportObjectState, "<this>");
        return SetsKt__SetsKt.setOf((Object[]) new TransportObjectState[]{TransportObjectState.DELIVERED, TransportObjectState.PARTIALLY_DELIVERED, TransportObjectState.DIVERTED}).contains(transportObjectState);
    }

    public static final boolean isSuccessfulPickup(TransportObjectState transportObjectState) {
        Intrinsics.checkNotNullParameter(transportObjectState, "<this>");
        return transportObjectState == TransportObjectState.PICKED_UP;
    }

    public static final boolean isTerminalFailure(TransportObjectState transportObjectState) {
        Intrinsics.checkNotNullParameter(transportObjectState, "<this>");
        return SetsKt__SetsKt.setOf((Object[]) new TransportObjectState[]{TransportObjectState.REJECTED, TransportObjectState.NOT_DELIVERED, TransportObjectState.DIVERT_FAILED}).contains(transportObjectState);
    }

    public static final boolean isUndeliverable(TransportObjectState transportObjectState) {
        Intrinsics.checkNotNullParameter(transportObjectState, "<this>");
        return SetsKt__SetsKt.setOf((Object[]) new TransportObjectState[]{TransportObjectState.PICKUP_FAILED, TransportObjectState.DELIVERY_ATTEMPTED}).contains(transportObjectState);
    }
}

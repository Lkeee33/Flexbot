package com.amazon.rabbit.android.util;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.itinerarycontract.tr.TransportObjectReason;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TransportObjectReasonHelper.kt */
/* JADX INFO: loaded from: classes12.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0017\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\u000e\u0010\b\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\u0010\u0010\t\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\u0010\u0010\n\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016¨\u0006\u000b"}, d2 = {"Lcom/amazon/rabbit/android/util/TransportObjectReasonHelper;", "", "<init>", "()V", "isCallPopupReasonCode", "", "reasonCode", "Lcom/amazon/rabbit/itinerarycontract/tr/TransportObjectReason;", "isUnsafeDueToDogReasonCode", "isAccessInformationPopupV2ReasonCode", "isAccessInformationPopupReasonCode", "RabbitAndroidFramework_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public class TransportObjectReasonHelper {
    public static final int $stable = 0;

    @Inject
    public TransportObjectReasonHelper() {
    }

    public boolean isAccessInformationPopupReasonCode(TransportObjectReason reasonCode) {
        Intrinsics.checkNotNullParameter(reasonCode, "reasonCode");
        return SetsKt__SetsKt.setOf((Object[]) new TransportObjectReason[]{TransportObjectReason.INACCESSIBLE_DELIVERY_LOCATION, TransportObjectReason.MISSING_OR_INCORRECT_ACCESS_CODE}).contains(reasonCode);
    }

    public boolean isAccessInformationPopupV2ReasonCode(TransportObjectReason reasonCode) {
        Intrinsics.checkNotNullParameter(reasonCode, "reasonCode");
        return SetsKt__SetsKt.setOf((Object[]) new TransportObjectReason[]{TransportObjectReason.INACCESSIBLE_DELIVERY_LOCATION, TransportObjectReason.NO_SECURE_LOCATION, TransportObjectReason.BUSINESS_CLOSED, TransportObjectReason.MISSING_OR_INCORRECT_ACCESS_CODE}).contains(reasonCode);
    }

    public final boolean isCallPopupReasonCode(TransportObjectReason reasonCode) {
        Intrinsics.checkNotNullParameter(reasonCode, "reasonCode");
        return SetsKt__SetsKt.setOf((Object[]) new TransportObjectReason[]{TransportObjectReason.NO_SECURE_LOCATION, TransportObjectReason.ADDRESS_NOT_FOUND, TransportObjectReason.INACCESSIBLE_DELIVERY_LOCATION, TransportObjectReason.MISSING_OR_INCORRECT_ACCESS_CODE, TransportObjectReason.CUSTOMER_UNAVAILABLE, TransportObjectReason.UNSAFE_DUE_TO_DOG}).contains(reasonCode);
    }

    public final boolean isUnsafeDueToDogReasonCode(TransportObjectReason reasonCode) {
        Intrinsics.checkNotNullParameter(reasonCode, "reasonCode");
        return reasonCode == TransportObjectReason.UNSAFE_DUE_TO_DOG;
    }
}

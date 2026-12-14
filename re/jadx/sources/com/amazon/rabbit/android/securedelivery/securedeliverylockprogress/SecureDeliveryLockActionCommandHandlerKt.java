package com.amazon.rabbit.android.securedelivery.securedeliverylockprogress;

import com.amazon.ags.APStateEnum;
import com.amazon.nebulasdk.gateways.model.ActionStatus;
import com.amazon.nebulasdk.utils.FallbackReason;
import kotlin.Metadata;
import kotlin.Triple;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SecureDeliveryLockActionCommandHandler.kt */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000\"\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\"\u0010\u0007\u001a\u00020\u0002*\u0018\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00030\u0005j\u0002`\bH\u0000\u001a\"\u0010\t\u001a\u00020\u0006*\u0018\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00030\u0005j\u0002`\bH\u0000\u001a\"\u0010\n\u001a\u00020\u0003*\u0018\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00030\u0005j\u0002`\bH\u0000*$\b\u0000\u0010\u0000\"\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001*0\b\u0000\u0010\u0004\"\u0014\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00030\u00052\u0014\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00030\u0005¨\u0006\u000b"}, d2 = {"LockOperationManagerResult", "Landroidx/core/util/Pair;", "Lcom/amazon/nebulasdk/gateways/model/ActionStatus;", "Lcom/amazon/ags/APStateEnum;", "LockActionResult", "Lkotlin/Triple;", "Lcom/amazon/nebulasdk/utils/FallbackReason;", "status", "Lcom/amazon/rabbit/android/securedelivery/securedeliverylockprogress/LockActionResult;", "fallbackReason", "initialAccessPointState", "RabbitAndroidSecureDelivery_release"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class SecureDeliveryLockActionCommandHandlerKt {
    public static final FallbackReason fallbackReason(Triple<? extends ActionStatus, FallbackReason, ? extends APStateEnum> triple) {
        Intrinsics.checkNotNullParameter(triple, "<this>");
        return triple.second;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final APStateEnum initialAccessPointState(Triple<? extends ActionStatus, FallbackReason, ? extends APStateEnum> triple) {
        Intrinsics.checkNotNullParameter(triple, "<this>");
        return (APStateEnum) triple.third;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final ActionStatus status(Triple<? extends ActionStatus, FallbackReason, ? extends APStateEnum> triple) {
        Intrinsics.checkNotNullParameter(triple, "<this>");
        return (ActionStatus) triple.first;
    }
}

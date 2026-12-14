package com.amazon.rabbit.android.securedelivery.performlockoperation;

import androidx.core.util.Pair;
import com.amazon.nebulasdk.gateways.model.ActionStatus;
import com.amazon.nebulasdk.utils.FallbackReason;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PerformLockOperationCommandHandler.kt */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a$\u0010\u0004\u001a\n \u0005*\u0004\u0018\u00010\u00020\u0002*\u0012\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001j\u0002`\u0006H\u0000\u001a$\u0010\u0007\u001a\n \u0005*\u0004\u0018\u00010\u00030\u0003*\u0012\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001j\u0002`\u0006H\u0000*$\b\u0000\u0010\u0000\"\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001¨\u0006\b"}, d2 = {"LockActionResult", "Landroidx/core/util/Pair;", "Lcom/amazon/nebulasdk/gateways/model/ActionStatus;", "Lcom/amazon/nebulasdk/utils/FallbackReason;", "status", "kotlin.jvm.PlatformType", "Lcom/amazon/rabbit/android/securedelivery/performlockoperation/LockActionResult;", "fallbackReason", "RabbitAndroidSecureDelivery_release"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class PerformLockOperationCommandHandlerKt {
    public static final FallbackReason fallbackReason(Pair<ActionStatus, FallbackReason> pair) {
        Intrinsics.checkNotNullParameter(pair, "<this>");
        return pair.second;
    }

    public static final ActionStatus status(Pair<ActionStatus, FallbackReason> pair) {
        Intrinsics.checkNotNullParameter(pair, "<this>");
        return pair.first;
    }
}

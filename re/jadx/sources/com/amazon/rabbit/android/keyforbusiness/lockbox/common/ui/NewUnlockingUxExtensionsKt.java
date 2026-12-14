package com.amazon.rabbit.android.keyforbusiness.lockbox.common.ui;

import com.amazon.rabbit.android.business.weblabs.Weblab;
import com.amazon.rabbit.android.business.weblabs.WeblabManager;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: NewUnlockingUxExtensions.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\"\u0018\u0010\u0000\u001a\u00020\u0001*\u00020\u00028@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0000\u0010\u0003¨\u0006\u0004"}, d2 = {"isNewUnlockingUxEnabled", "", "Lcom/amazon/rabbit/android/business/weblabs/WeblabManager;", "(Lcom/amazon/rabbit/android/business/weblabs/WeblabManager;)Z", "RabbitSecureAccessLockbox-Android_release"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class NewUnlockingUxExtensionsKt {
    public static final boolean isNewUnlockingUxEnabled(WeblabManager weblabManager) {
        Intrinsics.checkNotNullParameter(weblabManager, "<this>");
        return weblabManager.isTreatment(Weblab.AMAZON_ACCESS_LOCKBOX_NEW_UNLOCK_UX, "C");
    }
}

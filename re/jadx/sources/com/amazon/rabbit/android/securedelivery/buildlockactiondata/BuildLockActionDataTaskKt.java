package com.amazon.rabbit.android.securedelivery.buildlockactiondata;

import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.SetsKt__SetsKt;

/* JADX INFO: compiled from: BuildLockActionDataTask.kt */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\"\n\u0000\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u0014\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00010\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0005"}, d2 = {"RESOURCE_TYPE_UNLOCK", "", "RESOURCE_TYPE_LOCK", "DOORSTEP_FALLBACK_REASON_CODES", "", "RabbitAndroidSecureDelivery_release"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class BuildLockActionDataTaskKt {
    private static final Set<String> DOORSTEP_FALLBACK_REASON_CODES = SetsKt__SetsKt.setOf((Object[]) new String[]{"USER_CANT_ACCESS_AP", "PETS_MAY_ESCAPE", "ALARM_IN_PROGRESS", "UNABLE_TO_UNLOCK"});
    private static final String RESOURCE_TYPE_LOCK = "LOCK";
    private static final String RESOURCE_TYPE_UNLOCK = "UNLOCK";
}

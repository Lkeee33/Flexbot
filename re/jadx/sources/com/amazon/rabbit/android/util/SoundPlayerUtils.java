package com.amazon.rabbit.android.util;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.business.weblabs.Weblab;
import com.amazon.rabbit.android.business.weblabs.WeblabManager;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SoundPlayerUtils.kt */
/* JADX INFO: loaded from: classes12.dex */
@StabilityInferred(parameters = 0)
@Singleton
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0006\u0010\u0006\u001a\u00020\u0007R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\b"}, d2 = {"Lcom/amazon/rabbit/android/util/SoundPlayerUtils;", "", "webManager", "Lcom/amazon/rabbit/android/business/weblabs/WeblabManager;", "<init>", "(Lcom/amazon/rabbit/android/business/weblabs/WeblabManager;)V", "isSoundPoolBeepPlayerEnabled", "", "RabbitAndroidFramework_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class SoundPlayerUtils {
    public static final int $stable = 8;
    private final WeblabManager webManager;

    @Inject
    public SoundPlayerUtils(WeblabManager webManager) {
        Intrinsics.checkNotNullParameter(webManager, "webManager");
        this.webManager = webManager;
    }

    public final boolean isSoundPoolBeepPlayerEnabled() {
        return this.webManager.isTreatment(Weblab.RABBIT_AOS_BEEP_MANAGER_TO_SOUND_POOL_BEEP_PLAYER_MIGRATION, "T1");
    }
}

package com.amazon.rabbit.android.onroad.core.lasthundredyards;

import com.amazon.rabbit.android.business.weblabs.WeblabManager;
import com.amazon.rabbit.android.onroad.core.weblab.OnRoadCoreWeblabs;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LHYScreenInflationHelper.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0007¨\u0006\b"}, d2 = {"Lcom/amazon/rabbit/android/onroad/core/lasthundredyards/LHYScreenInflationHelper;", "", "<init>", "()V", "shouldDefer", "", "weblabManager", "Lcom/amazon/rabbit/android/business/weblabs/WeblabManager;", "RabbitAndroidOnRoadCore_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class LHYScreenInflationHelper {
    public static final LHYScreenInflationHelper INSTANCE = new LHYScreenInflationHelper();

    private LHYScreenInflationHelper() {
    }

    @JvmStatic
    public static final boolean shouldDefer(WeblabManager weblabManager) {
        Intrinsics.checkNotNullParameter(weblabManager, "weblabManager");
        return weblabManager.isTreatment(OnRoadCoreWeblabs.DEFER_SCREEN_INFLATION, "T1");
    }
}

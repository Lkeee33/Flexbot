package com.amazon.rabbit.homescreen;

import com.amazon.rabbit.android.business.weblabs.WeblabManager;
import com.amazon.rabbit.weblab.UTRGatingWeblabs;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: HomeScreenAnrFixesGatingManager.kt */
/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\u0006\u001a\u00020\u0007H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\b"}, d2 = {"Lcom/amazon/rabbit/homescreen/HomeScreenAnrFixesGatingManagerImpl;", "Lcom/amazon/rabbit/homescreen/HomeScreenAnrFixesGatingManager;", "weblabManager", "Lcom/amazon/rabbit/android/business/weblabs/WeblabManager;", "<init>", "(Lcom/amazon/rabbit/android/business/weblabs/WeblabManager;)V", "isHomeScreenAnrFixEnabled", "", "RabbitUTRGating-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class HomeScreenAnrFixesGatingManagerImpl implements HomeScreenAnrFixesGatingManager {
    private final WeblabManager weblabManager;

    @Inject
    public HomeScreenAnrFixesGatingManagerImpl(WeblabManager weblabManager) {
        Intrinsics.checkNotNullParameter(weblabManager, "weblabManager");
        this.weblabManager = weblabManager;
    }

    @Override // com.amazon.rabbit.homescreen.HomeScreenAnrFixesGatingManager
    public boolean isHomeScreenAnrFixEnabled() {
        return this.weblabManager.isTreatment(UTRGatingWeblabs.RABBIT_AOS_HOMESCREEN_ANR_FIXES, "T1");
    }
}

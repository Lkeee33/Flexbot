package com.amazon.rabbit.android.dvic.dagger;

import dagger.internal.ModuleAdapter;

/* JADX INFO: loaded from: classes4.dex */
public final class DvicDaggerInteropComponent$DaggerModule$$ModuleAdapter extends ModuleAdapter<DvicDaggerInteropComponent.DaggerModule> {
    private static final String[] INJECTS = {"members/com.amazon.rabbit.android.dvic.util.FirstTimeDialogStore", "com.amazon.rabbit.android.dvic.business.SessionProvider", "com.amazon.rabbit.android.dvic.util.NetworkStateProvider", "com.amazon.rabbit.android.log.metrics.mobileanalytics.MobileAnalyticsHelper"};
    private static final Class<?>[] STATIC_INJECTIONS = new Class[0];
    private static final Class<?>[] INCLUDES = new Class[0];

    public DvicDaggerInteropComponent$DaggerModule$$ModuleAdapter() {
        super(DvicDaggerInteropComponent.DaggerModule.class, INJECTS, STATIC_INJECTIONS, false, INCLUDES, false, true);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.ModuleAdapter
    public DvicDaggerInteropComponent.DaggerModule newModule() {
        return new DvicDaggerInteropComponent.DaggerModule();
    }
}

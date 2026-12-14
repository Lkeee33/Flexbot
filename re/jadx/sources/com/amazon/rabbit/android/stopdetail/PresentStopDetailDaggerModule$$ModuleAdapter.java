package com.amazon.rabbit.android.stopdetail;

import dagger.internal.ModuleAdapter;

/* JADX INFO: loaded from: classes11.dex */
public final class PresentStopDetailDaggerModule$$ModuleAdapter extends ModuleAdapter<PresentStopDetailDaggerModule> {
    private static final String[] INJECTS = {"members/com.amazon.rabbit.android.stopdetail.header.PresentStopDetailHeaderBuilder"};
    private static final Class<?>[] STATIC_INJECTIONS = new Class[0];
    private static final Class<?>[] INCLUDES = new Class[0];

    public PresentStopDetailDaggerModule$$ModuleAdapter() {
        super(PresentStopDetailDaggerModule.class, INJECTS, STATIC_INJECTIONS, false, INCLUDES, false, true);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.ModuleAdapter
    public PresentStopDetailDaggerModule newModule() {
        return new PresentStopDetailDaggerModule();
    }
}

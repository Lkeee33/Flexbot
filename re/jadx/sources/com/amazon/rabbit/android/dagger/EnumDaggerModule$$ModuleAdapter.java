package com.amazon.rabbit.android.dagger;

import dagger.internal.ModuleAdapter;

/* JADX INFO: loaded from: classes3.dex */
public final class EnumDaggerModule$$ModuleAdapter extends ModuleAdapter<EnumDaggerModule> {
    private static final String[] INJECTS = {"members/com.amazon.rabbit.android.metrics.EnumMetricsUtil"};
    private static final Class<?>[] STATIC_INJECTIONS = new Class[0];
    private static final Class<?>[] INCLUDES = new Class[0];

    public EnumDaggerModule$$ModuleAdapter() {
        super(EnumDaggerModule.class, INJECTS, STATIC_INJECTIONS, false, INCLUDES, false, true);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.ModuleAdapter
    public EnumDaggerModule newModule() {
        return new EnumDaggerModule();
    }
}

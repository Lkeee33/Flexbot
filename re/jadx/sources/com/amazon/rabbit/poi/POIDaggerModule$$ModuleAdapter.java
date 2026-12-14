package com.amazon.rabbit.poi;

import dagger.internal.ModuleAdapter;

/* JADX INFO: loaded from: classes26.dex */
public final class POIDaggerModule$$ModuleAdapter extends ModuleAdapter<POIDaggerModule> {
    private static final String[] INJECTS = {"members/com.amazon.rabbit.poi.brics.poiexecutor.PoiExecutorBuilder"};
    private static final Class<?>[] STATIC_INJECTIONS = new Class[0];
    private static final Class<?>[] INCLUDES = new Class[0];

    public POIDaggerModule$$ModuleAdapter() {
        super(POIDaggerModule.class, INJECTS, STATIC_INJECTIONS, false, INCLUDES, false, true);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.ModuleAdapter
    public POIDaggerModule newModule() {
        return new POIDaggerModule();
    }
}

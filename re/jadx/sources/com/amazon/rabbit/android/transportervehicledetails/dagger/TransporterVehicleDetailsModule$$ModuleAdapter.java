package com.amazon.rabbit.android.transportervehicledetails.dagger;

import dagger.internal.ModuleAdapter;

/* JADX INFO: loaded from: classes12.dex */
public final class TransporterVehicleDetailsModule$$ModuleAdapter extends ModuleAdapter<TransporterVehicleDetailsModule> {
    private static final String[] INJECTS = {"members/com.amazon.rabbit.android.transportervehicledetails.presentation.TransporterVehicleDetailsBuilder"};
    private static final Class<?>[] STATIC_INJECTIONS = new Class[0];
    private static final Class<?>[] INCLUDES = new Class[0];

    public TransporterVehicleDetailsModule$$ModuleAdapter() {
        super(TransporterVehicleDetailsModule.class, INJECTS, STATIC_INJECTIONS, false, INCLUDES, false, true);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.ModuleAdapter
    public TransporterVehicleDetailsModule newModule() {
        return new TransporterVehicleDetailsModule();
    }
}

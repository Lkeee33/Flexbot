package com.amazon.flex.scheduling.validation.dagger;

import dagger.internal.ModuleAdapter;

/* JADX INFO: loaded from: classes24.dex */
public final class FlexSchedulingValidationModule$$ModuleAdapter extends ModuleAdapter<FlexSchedulingValidationModule> {
    private static final String[] INJECTS = {"members/com.amazon.flex.scheduling.validation.presentation.ValidationActivity"};
    private static final Class<?>[] STATIC_INJECTIONS = new Class[0];
    private static final Class<?>[] INCLUDES = new Class[0];

    public FlexSchedulingValidationModule$$ModuleAdapter() {
        super(FlexSchedulingValidationModule.class, INJECTS, STATIC_INJECTIONS, false, INCLUDES, false, true);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.ModuleAdapter
    public FlexSchedulingValidationModule newModule() {
        return new FlexSchedulingValidationModule();
    }
}

package com.amazon.rabbit.android.util;

import dagger.internal.Binding;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes12.dex */
public final class RabbitBuildPropertiesImpl$$InjectAdapter extends Binding<RabbitBuildPropertiesImpl> implements Provider<RabbitBuildPropertiesImpl> {
    public RabbitBuildPropertiesImpl$$InjectAdapter() {
        super("com.amazon.rabbit.android.util.RabbitBuildPropertiesImpl", "members/com.amazon.rabbit.android.util.RabbitBuildPropertiesImpl", false, RabbitBuildPropertiesImpl.class);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public RabbitBuildPropertiesImpl get() {
        return new RabbitBuildPropertiesImpl();
    }
}

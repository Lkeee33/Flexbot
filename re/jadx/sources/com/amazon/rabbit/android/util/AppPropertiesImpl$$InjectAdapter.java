package com.amazon.rabbit.android.util;

import dagger.internal.Binding;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes12.dex */
public final class AppPropertiesImpl$$InjectAdapter extends Binding<AppPropertiesImpl> implements Provider<AppPropertiesImpl> {
    public AppPropertiesImpl$$InjectAdapter() {
        super("com.amazon.rabbit.android.util.AppPropertiesImpl", "members/com.amazon.rabbit.android.util.AppPropertiesImpl", false, AppPropertiesImpl.class);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public AppPropertiesImpl get() {
        return new AppPropertiesImpl();
    }
}

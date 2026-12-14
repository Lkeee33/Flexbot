package com.amazon.rabbit.android.util;

import android.util.TypedValue;
import com.amazon.rabbit.android.darkmode.business.RabbitDarkModeManager;
import dagger.internal.Binding;
import dagger.internal.Linker;
import java.util.Set;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes12.dex */
public final class ApplicationResourceProviderImpl$$InjectAdapter extends Binding<ApplicationResourceProviderImpl> implements Provider<ApplicationResourceProviderImpl> {
    private Binding<RabbitDarkModeManager> mThemeManager;
    private Binding<TypedValue> typedValue;

    public ApplicationResourceProviderImpl$$InjectAdapter() {
        super("com.amazon.rabbit.android.util.ApplicationResourceProviderImpl", "members/com.amazon.rabbit.android.util.ApplicationResourceProviderImpl", false, ApplicationResourceProviderImpl.class);
    }

    @Override // dagger.internal.Binding
    public void attach(Linker linker) {
        this.mThemeManager = linker.requestBinding("com.amazon.rabbit.android.darkmode.business.RabbitDarkModeManager", ApplicationResourceProviderImpl.class, ApplicationResourceProviderImpl$$InjectAdapter.class.getClassLoader());
        this.typedValue = linker.requestBinding("android.util.TypedValue", ApplicationResourceProviderImpl.class, ApplicationResourceProviderImpl$$InjectAdapter.class.getClassLoader());
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public ApplicationResourceProviderImpl get() {
        return new ApplicationResourceProviderImpl(this.mThemeManager.get(), this.typedValue.get());
    }

    @Override // dagger.internal.Binding
    public void getDependencies(Set<Binding<?>> set, Set<Binding<?>> set2) {
        set.add(this.mThemeManager);
        set.add(this.typedValue);
    }
}

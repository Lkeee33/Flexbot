package com.amazon.rabbit.android.flavor;

import android.app.Application;
import com.amazon.rabbit.platform.properties.AppProperties;
import dagger.internal.Binding;
import dagger.internal.Linker;
import java.util.Set;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes4.dex */
public final class AppFlavorImpl$$InjectAdapter extends Binding<AppFlavorImpl> implements Provider<AppFlavorImpl> {
    private Binding<AppProperties> appProperties;
    private Binding<Application> application;

    public AppFlavorImpl$$InjectAdapter() {
        super("com.amazon.rabbit.android.flavor.AppFlavorImpl", "members/com.amazon.rabbit.android.flavor.AppFlavorImpl", true, AppFlavorImpl.class);
    }

    @Override // dagger.internal.Binding
    public void attach(Linker linker) {
        this.application = linker.requestBinding("android.app.Application", AppFlavorImpl.class, AppFlavorImpl$$InjectAdapter.class.getClassLoader());
        this.appProperties = linker.requestBinding("com.amazon.rabbit.platform.properties.AppProperties", AppFlavorImpl.class, AppFlavorImpl$$InjectAdapter.class.getClassLoader());
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public AppFlavorImpl get() {
        return new AppFlavorImpl(this.application.get(), this.appProperties.get());
    }

    @Override // dagger.internal.Binding
    public void getDependencies(Set<Binding<?>> set, Set<Binding<?>> set2) {
        set.add(this.application);
        set.add(this.appProperties);
    }
}

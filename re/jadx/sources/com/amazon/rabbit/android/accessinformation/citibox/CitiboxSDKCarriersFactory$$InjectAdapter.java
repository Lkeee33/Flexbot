package com.amazon.rabbit.android.accessinformation.citibox;

import android.app.Application;
import com.amazon.rabbit.android.flavor.AppFlavor;
import dagger.internal.Binding;
import dagger.internal.Linker;
import java.util.Set;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes27.dex */
public final class CitiboxSDKCarriersFactory$$InjectAdapter extends Binding<CitiboxSDKCarriersFactory> implements Provider<CitiboxSDKCarriersFactory> {
    private Binding<AppFlavor> appFlavor;
    private Binding<Application> application;

    public CitiboxSDKCarriersFactory$$InjectAdapter() {
        super("com.amazon.rabbit.android.accessinformation.citibox.CitiboxSDKCarriersFactory", "members/com.amazon.rabbit.android.accessinformation.citibox.CitiboxSDKCarriersFactory", false, CitiboxSDKCarriersFactory.class);
    }

    @Override // dagger.internal.Binding
    public void attach(Linker linker) {
        this.application = linker.requestBinding("android.app.Application", CitiboxSDKCarriersFactory.class, CitiboxSDKCarriersFactory$$InjectAdapter.class.getClassLoader());
        this.appFlavor = linker.requestBinding("com.amazon.rabbit.android.flavor.AppFlavor", CitiboxSDKCarriersFactory.class, CitiboxSDKCarriersFactory$$InjectAdapter.class.getClassLoader());
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public CitiboxSDKCarriersFactory get() {
        return new CitiboxSDKCarriersFactory(this.application.get(), this.appFlavor.get());
    }

    @Override // dagger.internal.Binding
    public void getDependencies(Set<Binding<?>> set, Set<Binding<?>> set2) {
        set.add(this.application);
        set.add(this.appFlavor);
    }
}

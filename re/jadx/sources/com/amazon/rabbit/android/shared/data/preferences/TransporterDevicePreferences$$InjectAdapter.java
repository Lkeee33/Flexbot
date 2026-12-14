package com.amazon.rabbit.android.shared.data.preferences;

import android.content.Context;
import com.amazon.rabbit.android.business.authentication.Authenticator;
import dagger.internal.Binding;
import dagger.internal.Linker;
import java.util.Set;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes11.dex */
public final class TransporterDevicePreferences$$InjectAdapter extends Binding<TransporterDevicePreferences> implements Provider<TransporterDevicePreferences> {
    private Binding<Authenticator> authenticator;
    private Binding<Context> context;

    public TransporterDevicePreferences$$InjectAdapter() {
        super("com.amazon.rabbit.android.shared.data.preferences.TransporterDevicePreferences", "members/com.amazon.rabbit.android.shared.data.preferences.TransporterDevicePreferences", false, TransporterDevicePreferences.class);
    }

    @Override // dagger.internal.Binding
    public void attach(Linker linker) {
        this.authenticator = linker.requestBinding("com.amazon.rabbit.android.business.authentication.Authenticator", TransporterDevicePreferences.class, TransporterDevicePreferences$$InjectAdapter.class.getClassLoader());
        this.context = linker.requestBinding("android.content.Context", TransporterDevicePreferences.class, TransporterDevicePreferences$$InjectAdapter.class.getClassLoader());
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public TransporterDevicePreferences get() {
        return new TransporterDevicePreferences(this.authenticator.get(), this.context.get());
    }

    @Override // dagger.internal.Binding
    public void getDependencies(Set<Binding<?>> set, Set<Binding<?>> set2) {
        set.add(this.authenticator);
        set.add(this.context);
    }
}

package com.amazon.rabbit.android.data.scancompliance;

import android.telephony.TelephonyManager;
import dagger.internal.Binding;
import dagger.internal.Linker;
import java.util.Set;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class PhoneStateLifecycleObserver$$InjectAdapter extends Binding<PhoneStateLifecycleObserver> implements Provider<PhoneStateLifecycleObserver> {
    private Binding<RabbitPhoneStateDispatcher> phoneStateListener;
    private Binding<TelephonyManager> telephonyManager;

    public PhoneStateLifecycleObserver$$InjectAdapter() {
        super("com.amazon.rabbit.android.data.scancompliance.PhoneStateLifecycleObserver", "members/com.amazon.rabbit.android.data.scancompliance.PhoneStateLifecycleObserver", false, PhoneStateLifecycleObserver.class);
    }

    @Override // dagger.internal.Binding
    public void attach(Linker linker) {
        this.telephonyManager = linker.requestBinding("android.telephony.TelephonyManager", PhoneStateLifecycleObserver.class, PhoneStateLifecycleObserver$$InjectAdapter.class.getClassLoader());
        this.phoneStateListener = linker.requestBinding("com.amazon.rabbit.android.data.scancompliance.RabbitPhoneStateDispatcher", PhoneStateLifecycleObserver.class, PhoneStateLifecycleObserver$$InjectAdapter.class.getClassLoader());
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public PhoneStateLifecycleObserver get() {
        return new PhoneStateLifecycleObserver(this.telephonyManager.get(), this.phoneStateListener.get());
    }

    @Override // dagger.internal.Binding
    public void getDependencies(Set<Binding<?>> set, Set<Binding<?>> set2) {
        set.add(this.telephonyManager);
        set.add(this.phoneStateListener);
    }
}

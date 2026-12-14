package com.amazon.rabbit.android.chrome.observers;

import com.amazon.rabbit.chrome.contracts.ChromeNotificationManager;
import dagger.internal.Binding;
import dagger.internal.Linker;
import java.util.Set;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes28.dex */
public final class NotificationObserver$$InjectAdapter extends Binding<NotificationObserver> implements Provider<NotificationObserver> {
    private Binding<ChromeNotificationManager> chromeNotificationManager;

    public NotificationObserver$$InjectAdapter() {
        super("com.amazon.rabbit.android.chrome.observers.NotificationObserver", "members/com.amazon.rabbit.android.chrome.observers.NotificationObserver", false, NotificationObserver.class);
    }

    @Override // dagger.internal.Binding
    public void attach(Linker linker) {
        this.chromeNotificationManager = linker.requestBinding("com.amazon.rabbit.chrome.contracts.ChromeNotificationManager", NotificationObserver.class, NotificationObserver$$InjectAdapter.class.getClassLoader());
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public NotificationObserver get() {
        return new NotificationObserver(this.chromeNotificationManager.get());
    }

    @Override // dagger.internal.Binding
    public void getDependencies(Set<Binding<?>> set, Set<Binding<?>> set2) {
        set.add(this.chromeNotificationManager);
    }
}

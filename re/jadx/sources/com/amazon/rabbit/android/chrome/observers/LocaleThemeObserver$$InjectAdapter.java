package com.amazon.rabbit.android.chrome.observers;

import com.amazon.rabbit.chrome.contracts.ChromeLocaleProvider;
import dagger.internal.Binding;
import dagger.internal.Linker;
import java.util.Set;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes28.dex */
public final class LocaleThemeObserver$$InjectAdapter extends Binding<LocaleThemeObserver> implements Provider<LocaleThemeObserver> {
    private Binding<ChromeLocaleProvider> chromeLocaleProvider;

    public LocaleThemeObserver$$InjectAdapter() {
        super("com.amazon.rabbit.android.chrome.observers.LocaleThemeObserver", "members/com.amazon.rabbit.android.chrome.observers.LocaleThemeObserver", false, LocaleThemeObserver.class);
    }

    @Override // dagger.internal.Binding
    public void attach(Linker linker) {
        this.chromeLocaleProvider = linker.requestBinding("com.amazon.rabbit.chrome.contracts.ChromeLocaleProvider", LocaleThemeObserver.class, LocaleThemeObserver$$InjectAdapter.class.getClassLoader());
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public LocaleThemeObserver get() {
        return new LocaleThemeObserver(this.chromeLocaleProvider.get());
    }

    @Override // dagger.internal.Binding
    public void getDependencies(Set<Binding<?>> set, Set<Binding<?>> set2) {
        set.add(this.chromeLocaleProvider);
    }
}

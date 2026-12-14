package com.amazon.rabbit.android.presentation.stops.delegate;

import dagger.internal.Binding;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes9.dex */
public final class NavigationLauncherImpl$$InjectAdapter extends Binding<NavigationLauncherImpl> implements Provider<NavigationLauncherImpl> {
    public NavigationLauncherImpl$$InjectAdapter() {
        super("com.amazon.rabbit.android.presentation.stops.delegate.NavigationLauncherImpl", "members/com.amazon.rabbit.android.presentation.stops.delegate.NavigationLauncherImpl", false, NavigationLauncherImpl.class);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public NavigationLauncherImpl get() {
        return new NavigationLauncherImpl();
    }
}

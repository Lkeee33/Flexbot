package com.amazon.rabbit.android.onroad.presentation.gotolocation;

import com.amazon.rabbit.android.shared.resources.Clipboard;
import dagger.internal.Binding;
import dagger.internal.Linker;
import java.util.Set;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes8.dex */
public final class GoToLocationCopyAddressHandler$$InjectAdapter extends Binding<GoToLocationCopyAddressHandler> implements Provider<GoToLocationCopyAddressHandler> {
    private Binding<Clipboard> clipboard;

    public GoToLocationCopyAddressHandler$$InjectAdapter() {
        super("com.amazon.rabbit.android.onroad.presentation.gotolocation.GoToLocationCopyAddressHandler", "members/com.amazon.rabbit.android.onroad.presentation.gotolocation.GoToLocationCopyAddressHandler", false, GoToLocationCopyAddressHandler.class);
    }

    @Override // dagger.internal.Binding
    public void attach(Linker linker) {
        this.clipboard = linker.requestBinding("com.amazon.rabbit.android.shared.resources.Clipboard", GoToLocationCopyAddressHandler.class, GoToLocationCopyAddressHandler$$InjectAdapter.class.getClassLoader());
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public GoToLocationCopyAddressHandler get() {
        return new GoToLocationCopyAddressHandler(this.clipboard.get());
    }

    @Override // dagger.internal.Binding
    public void getDependencies(Set<Binding<?>> set, Set<Binding<?>> set2) {
        set.add(this.clipboard);
    }
}

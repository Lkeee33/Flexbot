package com.amazon.rabbit.android.presentation.delivery;

import android.content.Context;
import dagger.internal.Binding;
import dagger.internal.Linker;
import java.util.Set;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes9.dex */
public final class OtpFtuxAttributeStore$$InjectAdapter extends Binding<OtpFtuxAttributeStore> implements Provider<OtpFtuxAttributeStore> {
    private Binding<Context> context;

    public OtpFtuxAttributeStore$$InjectAdapter() {
        super("com.amazon.rabbit.android.presentation.delivery.OtpFtuxAttributeStore", "members/com.amazon.rabbit.android.presentation.delivery.OtpFtuxAttributeStore", true, OtpFtuxAttributeStore.class);
    }

    @Override // dagger.internal.Binding
    public void attach(Linker linker) {
        this.context = linker.requestBinding("android.content.Context", OtpFtuxAttributeStore.class, OtpFtuxAttributeStore$$InjectAdapter.class.getClassLoader());
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public OtpFtuxAttributeStore get() {
        return new OtpFtuxAttributeStore(this.context.get());
    }

    @Override // dagger.internal.Binding
    public void getDependencies(Set<Binding<?>> set, Set<Binding<?>> set2) {
        set.add(this.context);
    }
}

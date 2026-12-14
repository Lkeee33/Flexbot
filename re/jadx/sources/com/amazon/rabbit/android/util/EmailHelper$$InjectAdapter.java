package com.amazon.rabbit.android.util;

import android.content.Context;
import dagger.internal.Binding;
import dagger.internal.Linker;
import java.util.Set;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes12.dex */
public final class EmailHelper$$InjectAdapter extends Binding<EmailHelper> implements Provider<EmailHelper> {
    private Binding<Context> mContext;

    public EmailHelper$$InjectAdapter() {
        super("com.amazon.rabbit.android.util.EmailHelper", "members/com.amazon.rabbit.android.util.EmailHelper", true, EmailHelper.class);
    }

    @Override // dagger.internal.Binding
    public void attach(Linker linker) {
        this.mContext = linker.requestBinding("android.content.Context", EmailHelper.class, EmailHelper$$InjectAdapter.class.getClassLoader());
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public EmailHelper get() {
        return new EmailHelper(this.mContext.get());
    }

    @Override // dagger.internal.Binding
    public void getDependencies(Set<Binding<?>> set, Set<Binding<?>> set2) {
        set.add(this.mContext);
    }
}

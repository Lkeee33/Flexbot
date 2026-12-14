package com.amazon.rabbit.android.stopdetail.handler;

import dagger.internal.Binding;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes11.dex */
public final class SubstopSelectionsHelper$$InjectAdapter extends Binding<SubstopSelectionsHelper> implements Provider<SubstopSelectionsHelper> {
    public SubstopSelectionsHelper$$InjectAdapter() {
        super("com.amazon.rabbit.android.stopdetail.handler.SubstopSelectionsHelper", "members/com.amazon.rabbit.android.stopdetail.handler.SubstopSelectionsHelper", false, SubstopSelectionsHelper.class);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public SubstopSelectionsHelper get() {
        return new SubstopSelectionsHelper();
    }
}

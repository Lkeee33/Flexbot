package com.amazon.rabbit.returns.business.revy.adolselection.data;

import dagger.internal.Binding;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes17.dex */
public final class ReturnReasonMapper$$InjectAdapter extends Binding<ReturnReasonMapper> implements Provider<ReturnReasonMapper> {
    public ReturnReasonMapper$$InjectAdapter() {
        super("com.amazon.rabbit.returns.business.revy.adolselection.data.ReturnReasonMapper", "members/com.amazon.rabbit.returns.business.revy.adolselection.data.ReturnReasonMapper", false, ReturnReasonMapper.class);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public ReturnReasonMapper get() {
        return new ReturnReasonMapper();
    }
}

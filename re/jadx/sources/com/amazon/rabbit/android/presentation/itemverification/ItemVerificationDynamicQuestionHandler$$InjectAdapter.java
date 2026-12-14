package com.amazon.rabbit.android.presentation.itemverification;

import dagger.internal.Binding;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes9.dex */
public final class ItemVerificationDynamicQuestionHandler$$InjectAdapter extends Binding<ItemVerificationDynamicQuestionHandler> implements Provider<ItemVerificationDynamicQuestionHandler> {
    public ItemVerificationDynamicQuestionHandler$$InjectAdapter() {
        super("com.amazon.rabbit.android.presentation.itemverification.ItemVerificationDynamicQuestionHandler", "members/com.amazon.rabbit.android.presentation.itemverification.ItemVerificationDynamicQuestionHandler", false, ItemVerificationDynamicQuestionHandler.class);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public ItemVerificationDynamicQuestionHandler get() {
        return new ItemVerificationDynamicQuestionHandler();
    }
}

package com.amazon.rabbit.returns.business.dialog;

import dagger.internal.Binding;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes17.dex */
public final class ReturnsMultipleTimesDialogStore$$InjectAdapter extends Binding<ReturnsMultipleTimesDialogStore> implements Provider<ReturnsMultipleTimesDialogStore> {
    public ReturnsMultipleTimesDialogStore$$InjectAdapter() {
        super("com.amazon.rabbit.returns.business.dialog.ReturnsMultipleTimesDialogStore", "members/com.amazon.rabbit.returns.business.dialog.ReturnsMultipleTimesDialogStore", true, ReturnsMultipleTimesDialogStore.class);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public ReturnsMultipleTimesDialogStore get() {
        return new ReturnsMultipleTimesDialogStore();
    }
}

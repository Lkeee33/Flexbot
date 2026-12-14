package com.amazon.rabbit.android.accessinformation.accessdialog;

import dagger.internal.Binding;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes27.dex */
public final class LockActionTaskStatusEventTranslator$$InjectAdapter extends Binding<LockActionTaskStatusEventTranslator> implements Provider<LockActionTaskStatusEventTranslator> {
    public LockActionTaskStatusEventTranslator$$InjectAdapter() {
        super("com.amazon.rabbit.android.accessinformation.accessdialog.LockActionTaskStatusEventTranslator", "members/com.amazon.rabbit.android.accessinformation.accessdialog.LockActionTaskStatusEventTranslator", true, LockActionTaskStatusEventTranslator.class);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public LockActionTaskStatusEventTranslator get() {
        return new LockActionTaskStatusEventTranslator();
    }
}

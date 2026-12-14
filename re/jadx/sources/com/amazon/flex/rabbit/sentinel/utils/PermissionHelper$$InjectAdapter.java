package com.amazon.flex.rabbit.sentinel.utils;

import dagger.internal.Binding;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes23.dex */
public final class PermissionHelper$$InjectAdapter extends Binding<PermissionHelper> implements Provider<PermissionHelper> {
    public PermissionHelper$$InjectAdapter() {
        super("com.amazon.flex.rabbit.sentinel.utils.PermissionHelper", "members/com.amazon.flex.rabbit.sentinel.utils.PermissionHelper", false, PermissionHelper.class);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public PermissionHelper get() {
        return new PermissionHelper();
    }
}

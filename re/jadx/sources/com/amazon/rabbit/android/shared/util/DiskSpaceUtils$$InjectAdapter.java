package com.amazon.rabbit.android.shared.util;

import dagger.internal.Binding;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes11.dex */
public final class DiskSpaceUtils$$InjectAdapter extends Binding<DiskSpaceUtils> implements Provider<DiskSpaceUtils> {
    public DiskSpaceUtils$$InjectAdapter() {
        super("com.amazon.rabbit.android.shared.util.DiskSpaceUtils", "members/com.amazon.rabbit.android.shared.util.DiskSpaceUtils", true, DiskSpaceUtils.class);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public DiskSpaceUtils get() {
        return new DiskSpaceUtils();
    }
}

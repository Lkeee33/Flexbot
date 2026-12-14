package com.amazon.rabbit.android.accessinformation.mapper;

import dagger.internal.Binding;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes27.dex */
public final class AccessPointInfoMapperImpl$$InjectAdapter extends Binding<AccessPointInfoMapperImpl> implements Provider<AccessPointInfoMapperImpl> {
    public AccessPointInfoMapperImpl$$InjectAdapter() {
        super("com.amazon.rabbit.android.accessinformation.mapper.AccessPointInfoMapperImpl", "members/com.amazon.rabbit.android.accessinformation.mapper.AccessPointInfoMapperImpl", false, AccessPointInfoMapperImpl.class);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public AccessPointInfoMapperImpl get() {
        return new AccessPointInfoMapperImpl();
    }
}

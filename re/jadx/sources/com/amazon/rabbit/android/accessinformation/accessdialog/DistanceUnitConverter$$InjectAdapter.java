package com.amazon.rabbit.android.accessinformation.accessdialog;

import dagger.internal.Binding;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes27.dex */
public final class DistanceUnitConverter$$InjectAdapter extends Binding<DistanceUnitConverter> implements Provider<DistanceUnitConverter> {
    public DistanceUnitConverter$$InjectAdapter() {
        super("com.amazon.rabbit.android.accessinformation.accessdialog.DistanceUnitConverter", "members/com.amazon.rabbit.android.accessinformation.accessdialog.DistanceUnitConverter", false, DistanceUnitConverter.class);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public DistanceUnitConverter get() {
        return new DistanceUnitConverter();
    }
}

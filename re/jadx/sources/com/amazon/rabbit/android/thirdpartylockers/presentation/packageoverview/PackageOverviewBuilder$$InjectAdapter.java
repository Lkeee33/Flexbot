package com.amazon.rabbit.android.thirdpartylockers.presentation.packageoverview;

import dagger.internal.Binding;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes12.dex */
public final class PackageOverviewBuilder$$InjectAdapter extends Binding<PackageOverviewBuilder> implements Provider<PackageOverviewBuilder> {
    public PackageOverviewBuilder$$InjectAdapter() {
        super("com.amazon.rabbit.android.thirdpartylockers.presentation.packageoverview.PackageOverviewBuilder", "members/com.amazon.rabbit.android.thirdpartylockers.presentation.packageoverview.PackageOverviewBuilder", false, PackageOverviewBuilder.class);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public PackageOverviewBuilder get() {
        return new PackageOverviewBuilder();
    }
}

package com.amazon.rabbit.android.amxl.onroad.unifieddeliveryservices.wasteservices.scancontainer;

import dagger.internal.Binding;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes27.dex */
public final class ScanContainerBuilder$$InjectAdapter extends Binding<ScanContainerBuilder> implements Provider<ScanContainerBuilder> {
    public ScanContainerBuilder$$InjectAdapter() {
        super("com.amazon.rabbit.android.amxl.onroad.unifieddeliveryservices.wasteservices.scancontainer.ScanContainerBuilder", "members/com.amazon.rabbit.android.amxl.onroad.unifieddeliveryservices.wasteservices.scancontainer.ScanContainerBuilder", false, ScanContainerBuilder.class);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public ScanContainerBuilder get() {
        return new ScanContainerBuilder();
    }
}

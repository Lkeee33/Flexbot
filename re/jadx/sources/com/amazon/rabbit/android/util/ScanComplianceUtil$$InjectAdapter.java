package com.amazon.rabbit.android.util;

import dagger.internal.Binding;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes12.dex */
public final class ScanComplianceUtil$$InjectAdapter extends Binding<ScanComplianceUtil> implements Provider<ScanComplianceUtil> {
    public ScanComplianceUtil$$InjectAdapter() {
        super("com.amazon.rabbit.android.util.ScanComplianceUtil", "members/com.amazon.rabbit.android.util.ScanComplianceUtil", true, ScanComplianceUtil.class);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public ScanComplianceUtil get() {
        return new ScanComplianceUtil();
    }
}

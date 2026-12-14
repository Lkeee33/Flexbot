package com.amazon.rabbit.android.accessinformation.accessdialog.unlock;

import dagger.internal.Binding;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes27.dex */
public final class BusinessHoursCache$$InjectAdapter extends Binding<BusinessHoursCache> implements Provider<BusinessHoursCache> {
    public BusinessHoursCache$$InjectAdapter() {
        super("com.amazon.rabbit.android.accessinformation.accessdialog.unlock.BusinessHoursCache", "members/com.amazon.rabbit.android.accessinformation.accessdialog.unlock.BusinessHoursCache", true, BusinessHoursCache.class);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public BusinessHoursCache get() {
        return new BusinessHoursCache();
    }
}

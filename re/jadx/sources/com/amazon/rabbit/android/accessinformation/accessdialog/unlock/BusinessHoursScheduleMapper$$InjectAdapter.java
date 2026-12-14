package com.amazon.rabbit.android.accessinformation.accessdialog.unlock;

import dagger.internal.Binding;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes27.dex */
public final class BusinessHoursScheduleMapper$$InjectAdapter extends Binding<BusinessHoursScheduleMapper> implements Provider<BusinessHoursScheduleMapper> {
    public BusinessHoursScheduleMapper$$InjectAdapter() {
        super("com.amazon.rabbit.android.accessinformation.accessdialog.unlock.BusinessHoursScheduleMapper", "members/com.amazon.rabbit.android.accessinformation.accessdialog.unlock.BusinessHoursScheduleMapper", false, BusinessHoursScheduleMapper.class);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public BusinessHoursScheduleMapper get() {
        return new BusinessHoursScheduleMapper();
    }
}

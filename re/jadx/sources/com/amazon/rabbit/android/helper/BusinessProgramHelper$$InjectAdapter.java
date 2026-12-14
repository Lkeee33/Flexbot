package com.amazon.rabbit.android.helper;

import dagger.internal.Binding;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes5.dex */
public final class BusinessProgramHelper$$InjectAdapter extends Binding<BusinessProgramHelper> implements Provider<BusinessProgramHelper> {
    public BusinessProgramHelper$$InjectAdapter() {
        super("com.amazon.rabbit.android.helper.BusinessProgramHelper", "members/com.amazon.rabbit.android.helper.BusinessProgramHelper", true, BusinessProgramHelper.class);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public BusinessProgramHelper get() {
        return new BusinessProgramHelper();
    }
}

package com.amazon.rabbit.android.business.weblabs;

import com.amazon.rabbit.lmp.earnings.presentation.common.model.config.constants.TenantSpecificationWidgetConstants;
import kotlin.Metadata;

/* JADX INFO: compiled from: OnDutyScopedWeblabStore.kt */
/* JADX INFO: loaded from: classes28.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005H&J\u0012\u0010\u0007\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0004\u001a\u00020\u0005H&J\b\u0010\b\u001a\u00020\u0003H&¨\u0006\tÀ\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/android/business/weblabs/OnDutyScopedWeblabStore;", "", "storeTreatment", "", "name", "", TenantSpecificationWidgetConstants.ADDITIONAL_LOOKUP_KEY_TREATMENT, "fetchTreatment", "clear", "RabbitAndroidFramework_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface OnDutyScopedWeblabStore {
    void clear();

    String fetchTreatment(String name);

    void storeTreatment(String name, String treatment);
}

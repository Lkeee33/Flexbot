package com.amazon.rabbit.gating;

import com.amazon.rabbit.android.business.weblabs.Weblab;
import com.amazon.rabbit.android.business.weblabs.WeblabId;
import kotlin.Metadata;

/* JADX INFO: compiled from: WeblabMinimumTreatmentValidator.kt */
/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u0007H&¨\u0006\tÀ\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/gating/WeblabMinimumTreatmentValidator;", "", "weblabIsTreatmentOrGreater", "", "weblabFlag", "Lcom/amazon/rabbit/android/business/weblabs/WeblabId;", "minimumTreatment", "", "Lcom/amazon/rabbit/android/business/weblabs/Weblab;", "RabbitUTRGating-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface WeblabMinimumTreatmentValidator {
    boolean weblabIsTreatmentOrGreater(Weblab weblabFlag, String minimumTreatment);

    boolean weblabIsTreatmentOrGreater(WeblabId weblabFlag, String minimumTreatment);
}

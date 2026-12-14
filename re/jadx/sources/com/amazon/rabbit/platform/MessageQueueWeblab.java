package com.amazon.rabbit.platform;

import com.amazon.rabbit.lmp.earnings.presentation.common.model.config.constants.TenantSpecificationWidgetConstants;
import kotlin.Metadata;

/* JADX INFO: compiled from: MessageQueueWeblab.kt */
/* JADX INFO: loaded from: classes16.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u001c\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005H&¨\u0006\u0007À\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/platform/MessageQueueWeblab;", "", "isTreatment", "", "weblabName", "", TenantSpecificationWidgetConstants.ADDITIONAL_LOOKUP_KEY_TREATMENT, "MessageQueue-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface MessageQueueWeblab {

    /* JADX INFO: compiled from: MessageQueueWeblab.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class DefaultImpls {
    }

    static /* synthetic */ boolean isTreatment$default(MessageQueueWeblab messageQueueWeblab, String str, String str2, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: isTreatment");
        }
        if ((i2 & 2) != 0) {
            str2 = null;
        }
        return messageQueueWeblab.isTreatment(str, str2);
    }

    boolean isTreatment(String weblabName, String treatment);
}

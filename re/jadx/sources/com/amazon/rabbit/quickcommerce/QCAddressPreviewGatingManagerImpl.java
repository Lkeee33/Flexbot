package com.amazon.rabbit.quickcommerce;

import com.amazon.rabbit.gating.WeblabMinimumTreatmentValidator;
import com.amazon.rabbit.weblab.UTRGatingWeblabs;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: QCAddressPreviewGatingManager.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\b\u001a\u00020\tH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/amazon/rabbit/quickcommerce/QCAddressPreviewGatingManagerImpl;", "Lcom/amazon/rabbit/quickcommerce/QCAddressPreviewGatingManager;", "minimumTreatmentValidator", "Lcom/amazon/rabbit/gating/WeblabMinimumTreatmentValidator;", "<init>", "(Lcom/amazon/rabbit/gating/WeblabMinimumTreatmentValidator;)V", "qcAddressPreviewWeblab", "Lcom/amazon/rabbit/weblab/UTRGatingWeblabs;", "isQCAddressPreviewEnabled", "", "RabbitUTRGating-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class QCAddressPreviewGatingManagerImpl implements QCAddressPreviewGatingManager {
    private final WeblabMinimumTreatmentValidator minimumTreatmentValidator;
    private final UTRGatingWeblabs qcAddressPreviewWeblab;

    @Inject
    public QCAddressPreviewGatingManagerImpl(WeblabMinimumTreatmentValidator minimumTreatmentValidator) {
        Intrinsics.checkNotNullParameter(minimumTreatmentValidator, "minimumTreatmentValidator");
        this.minimumTreatmentValidator = minimumTreatmentValidator;
        this.qcAddressPreviewWeblab = UTRGatingWeblabs.RABBIT_AOS_QC_ADDRESS_PREVIEW;
    }

    @Override // com.amazon.rabbit.quickcommerce.QCAddressPreviewGatingManager
    public boolean isQCAddressPreviewEnabled() {
        return this.minimumTreatmentValidator.weblabIsTreatmentOrGreater(this.qcAddressPreviewWeblab, "T1");
    }
}

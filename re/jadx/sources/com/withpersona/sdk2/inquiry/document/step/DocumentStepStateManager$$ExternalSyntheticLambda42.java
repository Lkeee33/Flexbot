package com.withpersona.sdk2.inquiry.document.step;

import com.amazon.nebulasdk.core.services.deviceaction.SecureDeliveryDeviceActionService;
import com.amazon.rabbit.android.data.gateway.GatewayException;
import com.withpersona.sdk2.inquiry.steps.ui.components.UiComponent;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes19.dex */
public final /* synthetic */ class DocumentStepStateManager$$ExternalSyntheticLambda42 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;

    public /* synthetic */ DocumentStepStateManager$$ExternalSyntheticLambda42(Object obj, int i2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.$r8$classId;
        Object obj2 = this.f$0;
        switch (i2) {
            case 0:
                return DocumentStepStateManager.componentNamesToActions$lambda$37((DocumentStepStateManager) obj2, (UiComponent) obj);
            default:
                return Boolean.valueOf(SecureDeliveryDeviceActionService.pollActionStatus$lambda$1((SecureDeliveryDeviceActionService) obj2, (GatewayException) obj));
        }
    }
}

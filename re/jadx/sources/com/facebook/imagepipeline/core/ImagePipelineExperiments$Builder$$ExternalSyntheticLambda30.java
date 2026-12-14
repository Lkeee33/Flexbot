package com.facebook.imagepipeline.core;

import com.amazon.rabbit.android.accessinformation.accessdialog.modal.BusinessHoursGuardrailRdsModalFactoryImpl;
import com.amazon.rabbit.android.accessinformation.accessdialog.unlock.BusinessHoursGuardrailContract;
import com.amazon.rabbit.android.accessinformation.accessdialog.unlock.BusinessHoursGuardrailRdsModalListener;
import com.facebook.common.internal.Supplier;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class ImagePipelineExperiments$Builder$$ExternalSyntheticLambda30 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;
    public final /* synthetic */ Object f$1;

    public /* synthetic */ ImagePipelineExperiments$Builder$$ExternalSyntheticLambda30(int i2, Object obj, Object obj2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
        this.f$1 = obj2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case 0:
                return ImagePipelineExperiments.Builder.setLazyDataSource$lambda$17((ImagePipelineExperiments.Builder) this.f$0, (Supplier) this.f$1);
            default:
                return BusinessHoursGuardrailRdsModalFactoryImpl.create$lambda$0$0((BusinessHoursGuardrailRdsModalListener) this.f$0, (BusinessHoursGuardrailContract) this.f$1);
        }
    }
}

package com.withpersona.sdk2.inquiry.governmentid.cameraScreen;

import com.withpersona.sdk2.camera.CameraProperties;
import com.withpersona.sdk2.jsonlogic.operations.numeric.compare.LessThanOrEqualTo;
import java.util.List;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes19.dex */
public final /* synthetic */ class CameraScreenFactory$$ExternalSyntheticLambda0 implements Function2 {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ CameraScreenFactory$$ExternalSyntheticLambda0(int i2) {
        this.$r8$classId = i2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.$r8$classId) {
            case 0:
                return CameraScreenFactory.newCameraScreen$lambda$0((List) obj, (CameraProperties) obj2);
            default:
                return Boolean.valueOf(LessThanOrEqualTo.evaluateLogic$lambda$0(((Integer) obj).intValue(), ((Integer) obj2).intValue()));
        }
    }
}

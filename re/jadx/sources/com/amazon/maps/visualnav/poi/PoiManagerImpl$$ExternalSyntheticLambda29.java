package com.amazon.maps.visualnav.poi;

import aws.smithy.kotlin.runtime.http.operation.SdkOperationExecutionKt;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes26.dex */
public final /* synthetic */ class PoiManagerImpl$$ExternalSyntheticLambda29 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ String f$0;

    public /* synthetic */ PoiManagerImpl$$ExternalSyntheticLambda29(String str, int i2) {
        this.$r8$classId = i2;
        this.f$0 = str;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.$r8$classId;
        String str = this.f$0;
        switch (i2) {
            case 0:
                return PoiManagerImpl.selectPoi$lambda$2(str);
            default:
                return SdkOperationExecutionKt.httpTraceMiddleware$lambda$0(str);
        }
    }
}

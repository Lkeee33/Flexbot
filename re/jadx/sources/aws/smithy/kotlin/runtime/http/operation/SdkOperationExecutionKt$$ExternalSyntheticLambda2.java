package aws.smithy.kotlin.runtime.http.operation;

import com.amazon.rabbit.android.app.platform.InjectRabbitAppComponent;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Ref$ObjectRef;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes22.dex */
public final /* synthetic */ class SdkOperationExecutionKt$$ExternalSyntheticLambda2 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Ref$ObjectRef f$0;

    public /* synthetic */ SdkOperationExecutionKt$$ExternalSyntheticLambda2(Ref$ObjectRef ref$ObjectRef, int i2) {
        this.$r8$classId = i2;
        this.f$0 = ref$ObjectRef;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.$r8$classId;
        Ref$ObjectRef ref$ObjectRef = this.f$0;
        switch (i2) {
            case 0:
                return SdkOperationExecutionKt.httpTraceMiddleware$lambda$2(ref$ObjectRef);
            default:
                return InjectRabbitAppComponent._get_connectedDevicesController_$lambda$0$0$2$2$0$0(ref$ObjectRef);
        }
    }
}

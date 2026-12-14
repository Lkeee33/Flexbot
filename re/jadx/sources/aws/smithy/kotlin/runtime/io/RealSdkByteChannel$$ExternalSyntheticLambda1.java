package aws.smithy.kotlin.runtime.io;

import androidx.compose.ui.tooling.preview.datasource.LoremIpsum;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Ref$IntRef;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes22.dex */
public final /* synthetic */ class RealSdkByteChannel$$ExternalSyntheticLambda1 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;
    public final /* synthetic */ int f$1;

    public /* synthetic */ RealSdkByteChannel$$ExternalSyntheticLambda1(Object obj, int i2, int i3) {
        this.$r8$classId = i3;
        this.f$0 = obj;
        this.f$1 = i2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case 0:
                return Boolean.valueOf(RealSdkByteChannel.awaitBytesToRead$lambda$1((RealSdkByteChannel) this.f$0, this.f$1));
            default:
                return LoremIpsum.generateLoremIpsum$lambda$0((Ref$IntRef) this.f$0, this.f$1);
        }
    }
}

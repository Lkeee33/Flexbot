package aws.smithy.kotlin.runtime.util;

import androidx.compose.runtime.composer.gapbuffer.changelist.Operations;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes22.dex */
public final /* synthetic */ class DslBuilderProperty$$ExternalSyntheticLambda2 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;
    public final /* synthetic */ Object f$1;

    public /* synthetic */ DslBuilderProperty$$ExternalSyntheticLambda2(int i2, Object obj, Object obj2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
        this.f$1 = obj2;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                return DslBuilderProperty.dsl$lambda$8((Function1) this.f$0, (Function1) this.f$1, obj);
            default:
                return Operations.toCollectionString$lambda$0((Operations) this.f$0, (String) this.f$1, obj);
        }
    }
}

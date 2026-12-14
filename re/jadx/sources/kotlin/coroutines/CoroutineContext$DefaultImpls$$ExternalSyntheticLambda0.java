package kotlin.coroutines;

import androidx.compose.runtime.Composer;
import com.amazon.rabbit.smartpackage.ui.ComposableSingletons$InstructionsContentKt;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes20.dex */
public final /* synthetic */ class CoroutineContext$DefaultImpls$$ExternalSyntheticLambda0 implements Function2 {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ CoroutineContext$DefaultImpls$$ExternalSyntheticLambda0(int i2) {
        this.$r8$classId = i2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.$r8$classId) {
            case 0:
                return CoroutineContext.DefaultImpls.plus$lambda$0((CoroutineContext) obj, (CoroutineContext.Element) obj2);
            default:
                return ComposableSingletons$InstructionsContentKt.lambda_1106836547$lambda$0((Composer) obj, ((Integer) obj2).intValue());
        }
    }
}

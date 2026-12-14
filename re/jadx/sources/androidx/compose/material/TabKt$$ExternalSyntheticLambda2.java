package androidx.compose.material;

import androidx.compose.runtime.Composer;
import androidx.navigation3.scene.DialogScene;
import com.amazon.flex.rabbit.sentinel.biometricVerification.livenessTask.LivenessTaskFragment;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class TabKt$$ExternalSyntheticLambda2 implements Function2 {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;

    public /* synthetic */ TabKt$$ExternalSyntheticLambda2(Object obj, int i2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i2 = this.$r8$classId;
        Object obj3 = this.f$0;
        switch (i2) {
            case 0:
                return TabKt.Tab_0nD_MI0$lambda$0$0((Function2) obj3, (Composer) obj, ((Integer) obj2).intValue());
            case 1:
                return DialogScene.content$lambda$0((DialogScene) obj3, (Composer) obj, ((Integer) obj2).intValue());
            default:
                return LivenessTaskFragment.onViewCreated$lambda$0((LivenessTaskFragment) obj3, (Composer) obj, ((Integer) obj2).intValue());
        }
    }
}

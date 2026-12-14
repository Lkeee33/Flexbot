package androidx.compose.material3;

import androidx.compose.animation.core.AnimationScope;
import androidx.compose.animation.core.SuspendAnimationKt;
import androidx.compose.animation.core.TwoWayConverter;
import java.util.List;
import kotlin.Function;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.ranges.ClosedFloatingPointRange;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes13.dex */
public final /* synthetic */ class SliderState$Companion$$ExternalSyntheticLambda1 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Function f$0;
    public final /* synthetic */ Object f$1;

    public /* synthetic */ SliderState$Companion$$ExternalSyntheticLambda1(int i2, Object obj, Function function) {
        this.$r8$classId = i2;
        this.f$0 = function;
        this.f$1 = obj;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                return SliderState.Companion.Saver$lambda$1((Function0) this.f$0, (ClosedFloatingPointRange) this.f$1, (List) obj);
            default:
                return SuspendAnimationKt.animate$lambda$1((Function2) this.f$0, (TwoWayConverter) this.f$1, (AnimationScope) obj);
        }
    }
}

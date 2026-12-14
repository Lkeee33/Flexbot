package androidx.compose.foundation.gestures;

import com.amazon.geo.routingv2.elcamino.modeoftransport.ModeOfTransportListenerContainer;
import com.amazon.geo.routingv2.elcamino.modeoftransport.ModeOfTransportManagerImpl;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref$IntRef;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class UpdatableAnimationState$$ExternalSyntheticLambda1 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;
    public final /* synthetic */ Object f$1;

    public /* synthetic */ UpdatableAnimationState$$ExternalSyntheticLambda1(int i2, Object obj, Object obj2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
        this.f$1 = obj2;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                return UpdatableAnimationState.animateToZero$lambda$2((UpdatableAnimationState) this.f$0, (Function1) this.f$1, ((Long) obj).longValue());
            default:
                return Boolean.valueOf(ModeOfTransportManagerImpl.compactListeners$lambda$0((Ref$IntRef) this.f$0, (ModeOfTransportManagerImpl) this.f$1, (ModeOfTransportListenerContainer) obj));
        }
    }
}

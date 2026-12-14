package androidx.compose.runtime;

import androidx.compose.material3.WideNavigationRailKt;
import androidx.compose.ui.semantics.SemanticsPropertyReceiver;
import com.amazon.rabbit.platform.messagebus.SynchronizedMessageBusQueueServiceManagerInternal;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.Job;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes13.dex */
public final /* synthetic */ class Recomposer$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;
    public final /* synthetic */ Object f$1;

    public /* synthetic */ Recomposer$$ExternalSyntheticLambda0(int i2, Object obj, Object obj2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
        this.f$1 = obj2;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                return Recomposer.effectJob$lambda$0$0$0$0((Recomposer) this.f$0, (Throwable) this.f$1, (Throwable) obj);
            case 1:
                return WideNavigationRailKt.Scrim_3J_VO9M$lambda$33$lambda$32((String) this.f$0, (MutableState) this.f$1, (SemanticsPropertyReceiver) obj);
            default:
                return SynchronizedMessageBusQueueServiceManagerInternal.synchronizedStart$lambda$2((SynchronizedMessageBusQueueServiceManagerInternal) this.f$0, (Job) this.f$1, (Throwable) obj);
        }
    }
}

package androidx.compose.foundation.lazy.staggeredgrid;

import androidx.compose.runtime.saveable.SaverScope;
import com.amazon.lastmile.mobile.services.rpc.RpcChannel;
import com.amazon.lastmile.vehicletelemetryservice.TedpIgnitionStateServiceDefinitionKt;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class LazyStaggeredGridState$$ExternalSyntheticLambda0 implements Function2 {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ LazyStaggeredGridState$$ExternalSyntheticLambda0(int i2) {
        this.$r8$classId = i2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.$r8$classId) {
            case 0:
                return LazyStaggeredGridState.Saver$lambda$0((SaverScope) obj, (LazyStaggeredGridState) obj2);
            default:
                return TedpIgnitionStateServiceDefinitionKt.TedpIgnitionStateServiceDefinition$lambda$0((RpcChannel) obj, (Integer) obj2);
        }
    }
}

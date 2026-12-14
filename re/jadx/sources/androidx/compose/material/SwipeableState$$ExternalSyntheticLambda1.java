package androidx.compose.material;

import androidx.compose.material3.BottomAppBarState;
import androidx.compose.runtime.saveable.SaverScope;
import com.amazon.lastmile.mobile.services.rpc.RpcChannel;
import com.amazon.lastmile.vehicletelemetryservice.TedpGearPositionServiceDefinitionKt;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class SwipeableState$$ExternalSyntheticLambda1 implements Function2 {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ SwipeableState$$ExternalSyntheticLambda1(int i2) {
        this.$r8$classId = i2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.$r8$classId) {
            case 0:
                return Float.valueOf(SwipeableState.thresholds_delegate$lambda$0(((Float) obj).floatValue(), ((Float) obj2).floatValue()));
            case 1:
                return BottomAppBarState.Companion.Saver$lambda$0((SaverScope) obj, (BottomAppBarState) obj2);
            default:
                return TedpGearPositionServiceDefinitionKt.TedpGearPositionServiceDefinition$lambda$0((RpcChannel) obj, (Integer) obj2);
        }
    }
}

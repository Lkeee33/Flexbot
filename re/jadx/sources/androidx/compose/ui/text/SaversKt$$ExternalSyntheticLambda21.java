package androidx.compose.ui.text;

import androidx.core.util.Pair;
import com.amazon.nebulasdk.gateways.online.YatagarasuKeyGatewayServiceGatewayImpl;
import com.amazon.rabbit.android.presentation.returns.revy.ADOLMapControllerImpl;
import com.amazon.rabbit.asl.interpreter.internal.AslIntrinsicFunctionEvaluator;
import com.amazon.rabbit.itinerarycontract.tr.TransportObjectState;
import com.amazon.rabbit.returns.business.filtering.ZazuSelfServiceEligibilityStrategy;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes13.dex */
public final /* synthetic */ class SaversKt$$ExternalSyntheticLambda21 implements Function1 {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ SaversKt$$ExternalSyntheticLambda21(int i2) {
        this.$r8$classId = i2;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                return SaversKt.BaselineShiftSaver$lambda$1(obj);
            case 1:
                return YatagarasuKeyGatewayServiceGatewayImpl.getDeviceSession$lambda$0((Pair) obj);
            case 2:
                return ADOLMapControllerImpl.onLocationSelected$lambda$0((String) obj);
            case 3:
                return Boolean.valueOf(AslIntrinsicFunctionEvaluator.intrinsic$lambda$0(((Character) obj).charValue()));
            default:
                return ZazuSelfServiceEligibilityStrategy.validatePackageReturnTypeThresholdExceeded$lambda$3$0$1$0((TransportObjectState) obj);
        }
    }
}

package androidx.compose.material;

import androidx.compose.foundation.text.TextLinkScope;
import androidx.compose.ui.semantics.SemanticsPropertyReceiver;
import androidx.core.util.Pair;
import com.amazon.nebulasdk.gateways.online.KeyGatewayServiceGatewayImpl;
import com.amazon.rabbit.asl.interpreter.internal.AslIntrinsicFunctionEvaluator;
import com.amazon.rabbit.itinerarycontract.tr.TransportObjectState;
import com.amazon.rabbit.returns.business.filtering.ZazuSelfServiceEligibilityStrategy;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ModalBottomSheetKt$$ExternalSyntheticLambda4 implements Function1 {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ ModalBottomSheetKt$$ExternalSyntheticLambda4(int i2) {
        this.$r8$classId = i2;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                return Boolean.valueOf(ModalBottomSheetKt.rememberModalBottomSheetState$lambda$0$0((ModalBottomSheetValue) obj));
            case 1:
                return TextLinkScope.LinksComposables$lambda$0$1$0((SemanticsPropertyReceiver) obj);
            case 2:
                return KeyGatewayServiceGatewayImpl.getDeviceSession$lambda$0((Pair) obj);
            case 3:
                return Boolean.valueOf(AslIntrinsicFunctionEvaluator.string$lambda$0(((Character) obj).charValue()));
            default:
                return ZazuSelfServiceEligibilityStrategy.validatePackageCountThresholdExceeded$lambda$1$1$0((TransportObjectState) obj);
        }
    }
}

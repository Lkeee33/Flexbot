package androidx.compose.material3.internal;

import androidx.compose.ui.node.TraversableNode;
import com.amazon.rabbit.android.deeplink.handler.DeepLinkHandler;
import com.amazon.rabbit.android.scanner.gating.ARScannerRemoteConfig;
import com.amazon.rabbit.platform.attestation.RabbitAttestationMetricsManager;
import com.amazon.rabbitjj.featureconfigs.deviceeligibility.DeviceEligibilityConfigManagerImpl;
import kotlin.Result;
import kotlin.jvm.functions.Function1;
import kotlinx.serialization.json.JsonBuilder;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes13.dex */
public final /* synthetic */ class ChildSemanticsNode$$ExternalSyntheticLambda1 implements Function1 {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ ChildSemanticsNode$$ExternalSyntheticLambda1(int i2) {
        this.$r8$classId = i2;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                return Boolean.valueOf(ChildSemanticsNode.onDetach$lambda$2((TraversableNode) obj));
            case 1:
                return DeepLinkHandler.handle$lambda$0((Result) obj);
            case 2:
                return ARScannerRemoteConfig.json$lambda$0((JsonBuilder) obj);
            case 3:
                return RabbitAttestationMetricsManager.platformErrorCode$lambda$0((Throwable) obj);
            default:
                return DeviceEligibilityConfigManagerImpl.jsonParser$lambda$0((JsonBuilder) obj);
        }
    }
}

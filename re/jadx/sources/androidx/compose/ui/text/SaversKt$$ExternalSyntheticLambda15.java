package androidx.compose.ui.text;

import com.amazon.nebulasdk.core.services.devicesecrets.SecureDeliveryDeviceSecretsService;
import com.amazon.rabbit.android.accessinformation.accessdialog.AccessPointUnlockInfo;
import com.amazon.rabbit.android.accessinformation.accessdialog.AccessRow;
import com.amazon.rabbit.lmp.earnings.utils.UrlLogSanitizer;
import java.util.Map;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes13.dex */
public final /* synthetic */ class SaversKt$$ExternalSyntheticLambda15 implements Function1 {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ SaversKt$$ExternalSyntheticLambda15(int i2) {
        this.$r8$classId = i2;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                return SaversKt.TextGeometricTransformSaver$lambda$1(obj);
            case 1:
                return SecureDeliveryDeviceSecretsService.syncSecretsBatch$lambda$2((Map.Entry) obj);
            case 2:
                return AccessRow.AmazonAccessInfo.toString$lambda$0((AccessPointUnlockInfo) obj);
            default:
                return UrlLogSanitizer.redactQuery$lambda$0((String) obj);
        }
    }
}

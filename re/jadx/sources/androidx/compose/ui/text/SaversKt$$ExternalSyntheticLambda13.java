package androidx.compose.ui.text;

import androidx.compose.foundation.gestures.AnchoredDraggableState;
import aws.sdk.kotlin.services.comprehend.ComprehendClient;
import aws.sdk.kotlin.services.comprehend.model.ListEntityRecognizersRequest;
import com.amazon.nebulasdk.core.operations.devicesecrets.SecureAccessSecretsSyncOperation;
import java.util.Map;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes13.dex */
public final /* synthetic */ class SaversKt$$ExternalSyntheticLambda13 implements Function1 {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ SaversKt$$ExternalSyntheticLambda13(int i2) {
        this.$r8$classId = i2;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                return SaversKt.TextDecorationSaver$lambda$1(obj);
            case 1:
                return AnchoredDraggableState.Companion.Saver$lambda$1(obj);
            case 2:
                return ComprehendClient.listEntityRecognizers$lambda$9((ListEntityRecognizersRequest.Builder) obj);
            default:
                return SecureAccessSecretsSyncOperation.syncSecretsBatch$lambda$3((Map.Entry) obj);
        }
    }
}

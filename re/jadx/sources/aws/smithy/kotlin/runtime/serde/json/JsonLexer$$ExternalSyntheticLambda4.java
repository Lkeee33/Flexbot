package aws.smithy.kotlin.runtime.serde.json;

import androidx.compose.foundation.gestures.AnchoredDraggableState;
import aws.sdk.kotlin.services.comprehend.ComprehendClient;
import aws.sdk.kotlin.services.comprehend.model.ListEndpointsRequest;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes22.dex */
public final /* synthetic */ class JsonLexer$$ExternalSyntheticLambda4 implements Function1 {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ JsonLexer$$ExternalSyntheticLambda4(int i2) {
        this.$r8$classId = i2;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                return JsonLexer.stateObjectFieldValue$lambda$1((List) obj);
            case 1:
                return Boolean.valueOf(AnchoredDraggableState.confirmValueChange$lambda$0(obj));
            default:
                return ComprehendClient.listEndpoints$lambda$6((ListEndpointsRequest.Builder) obj);
        }
    }
}

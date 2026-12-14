package aws.smithy.kotlin.runtime.serde.json;

import aws.sdk.kotlin.services.comprehend.ComprehendClient;
import aws.sdk.kotlin.services.comprehend.model.ListEntitiesDetectionJobsRequest;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes22.dex */
public final /* synthetic */ class JsonLexer$$ExternalSyntheticLambda5 implements Function1 {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ JsonLexer$$ExternalSyntheticLambda5(int i2) {
        this.$r8$classId = i2;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                return JsonLexer.endArray$lambda$8((List) obj);
            default:
                return ComprehendClient.listEntitiesDetectionJobs$lambda$7((ListEntitiesDetectionJobsRequest.Builder) obj);
        }
    }
}

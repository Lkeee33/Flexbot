package aws.smithy.kotlin.runtime.serde.json;

import aws.sdk.kotlin.services.comprehend.ComprehendClient;
import aws.sdk.kotlin.services.comprehend.model.ListTopicsDetectionJobsRequest;
import com.amazon.rabbitkirchhoff.database.InferredLocationDao;
import com.squareup.workflow1.WorkflowAction;
import com.withpersona.sdk2.inquiry.selfie.SelfieWorkflow;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes22.dex */
public final /* synthetic */ class JsonLexer$$ExternalSyntheticLambda1 implements Function1 {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ JsonLexer$$ExternalSyntheticLambda1(int i2) {
        this.$r8$classId = i2;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                return JsonLexer.startObject$lambda$3((List) obj);
            case 1:
                return ComprehendClient.listTopicsDetectionJobs$lambda$16((ListTopicsDetectionJobsRequest.Builder) obj);
            case 2:
                return InferredLocationDao.deleteRecords$lambda$0$1((String) obj);
            default:
                return SelfieWorkflow.renderAcquireNextPose$lambda$19$lambda$18((WorkflowAction.Updater) obj);
        }
    }
}

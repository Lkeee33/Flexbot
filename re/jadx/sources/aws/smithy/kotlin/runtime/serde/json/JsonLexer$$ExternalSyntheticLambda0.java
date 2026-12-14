package aws.smithy.kotlin.runtime.serde.json;

import aws.sdk.kotlin.services.comprehend.ComprehendClient;
import aws.sdk.kotlin.services.comprehend.model.ListEntityRecognizerSummariesRequest;
import com.amazon.rabbit.android.presentation.biometrics.sentinel.riseControlled.SentinelLegacyRouter;
import com.amazon.rabbit.remoteconfig.evaluator.parser.AppConfigCloudParser;
import com.amazon.rabbitkirchhoff.consumers.rapidclassification.preprocessor.SensorRingBuffer;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.text.MatchResult;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes22.dex */
public final /* synthetic */ class JsonLexer$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ JsonLexer$$ExternalSyntheticLambda0(int i2) {
        this.$r8$classId = i2;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                return JsonLexer.startArray$lambda$6((List) obj);
            case 1:
                return ComprehendClient.listEntityRecognizerSummaries$lambda$8((ListEntityRecognizerSummariesRequest.Builder) obj);
            case 2:
                return SentinelLegacyRouter.onAttach$lambda$0((Unit) obj);
            case 3:
                return AppConfigCloudParser.parseListLiteral$lambda$0((MatchResult) obj);
            default:
                return SensorRingBuffer._init_$lambda$1((float[]) obj);
        }
    }
}

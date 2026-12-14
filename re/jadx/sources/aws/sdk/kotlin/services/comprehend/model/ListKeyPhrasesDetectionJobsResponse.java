package aws.sdk.kotlin.services.comprehend.model;

import androidx.compose.runtime.ProduceFrameSignal$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.caverock.androidsvg.SVGParser$$ExternalSyntheticOutline0;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* JADX INFO: compiled from: ListKeyPhrasesDetectionJobsResponse.kt */
/* JADX INFO: loaded from: classes22.dex */
public final class ListKeyPhrasesDetectionJobsResponse {
    public static final Companion Companion = new Companion(0);
    public final ArrayList keyPhrasesDetectionJobPropertiesList;
    public final String nextToken;

    /* JADX INFO: compiled from: ListKeyPhrasesDetectionJobsResponse.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0011¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Laws/sdk/kotlin/services/comprehend/model/ListKeyPhrasesDetectionJobsResponse$Builder;", "", "<init>", "()V", "comprehend"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Builder {
        public ArrayList keyPhrasesDetectionJobPropertiesList;
        public String nextToken;
    }

    /* JADX INFO: compiled from: ListKeyPhrasesDetectionJobsResponse.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Laws/sdk/kotlin/services/comprehend/model/ListKeyPhrasesDetectionJobsResponse$Companion;", "", "<init>", "()V", "comprehend"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(int i2) {
            this();
        }
    }

    public ListKeyPhrasesDetectionJobsResponse(Builder builder) {
        this.keyPhrasesDetectionJobPropertiesList = builder.keyPhrasesDetectionJobPropertiesList;
        this.nextToken = builder.nextToken;
    }

    public static ListKeyPhrasesDetectionJobsResponse copy$default(ListKeyPhrasesDetectionJobsResponse x2, Function1 block, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            block = new Function1<Builder, Unit>() { // from class: aws.sdk.kotlin.services.comprehend.model.ListKeyPhrasesDetectionJobsResponse$copy$1
                @Override // kotlin.jvm.functions.Function1
                public final Unit invoke(ListKeyPhrasesDetectionJobsResponse.Builder builder) {
                    Intrinsics.checkNotNullParameter(builder, "<this>");
                    return Unit.INSTANCE;
                }
            };
        }
        Intrinsics.checkNotNullParameter(block, "block");
        Intrinsics.checkNotNullParameter(x2, "x");
        Builder builder = new Builder();
        builder.keyPhrasesDetectionJobPropertiesList = x2.keyPhrasesDetectionJobPropertiesList;
        builder.nextToken = x2.nextToken;
        block.invoke(builder);
        return new ListKeyPhrasesDetectionJobsResponse(builder);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || ListKeyPhrasesDetectionJobsResponse.class != obj.getClass()) {
            return false;
        }
        ListKeyPhrasesDetectionJobsResponse listKeyPhrasesDetectionJobsResponse = (ListKeyPhrasesDetectionJobsResponse) obj;
        return Intrinsics.areEqual(this.keyPhrasesDetectionJobPropertiesList, listKeyPhrasesDetectionJobsResponse.keyPhrasesDetectionJobPropertiesList) && Intrinsics.areEqual(this.nextToken, listKeyPhrasesDetectionJobsResponse.nextToken);
    }

    public final int hashCode() {
        ArrayList arrayList = this.keyPhrasesDetectionJobPropertiesList;
        int iHashCode = (arrayList != null ? arrayList.hashCode() : 0) * 31;
        String str = this.nextToken;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ListKeyPhrasesDetectionJobsResponse(");
        return SVGParser$$ExternalSyntheticOutline0.m(ProduceFrameSignal$$ExternalSyntheticOutline0.m(new StringBuilder("keyPhrasesDetectionJobPropertiesList="), this.keyPhrasesDetectionJobPropertiesList, AbstractJsonLexerKt.COMMA, sb, "nextToken="), this.nextToken, sb, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}

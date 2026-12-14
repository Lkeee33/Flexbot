package aws.sdk.kotlin.services.rekognition.model;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.caverock.androidsvg.SVGParser$$ExternalSyntheticOutline0;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* JADX INFO: compiled from: ListMediaAnalysisJobsResponse.kt */
/* JADX INFO: loaded from: classes22.dex */
public final class ListMediaAnalysisJobsResponse {
    public static final Companion Companion = new Companion(0);
    public final List<MediaAnalysisJobDescription> mediaAnalysisJobs;
    public final String nextToken;

    /* JADX INFO: compiled from: ListMediaAnalysisJobsResponse.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0011¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Laws/sdk/kotlin/services/rekognition/model/ListMediaAnalysisJobsResponse$Builder;", "", "<init>", "()V", "rekognition"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Builder {
        public List<MediaAnalysisJobDescription> mediaAnalysisJobs;
        public String nextToken;
    }

    /* JADX INFO: compiled from: ListMediaAnalysisJobsResponse.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Laws/sdk/kotlin/services/rekognition/model/ListMediaAnalysisJobsResponse$Companion;", "", "<init>", "()V", "rekognition"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(int i2) {
            this();
        }
    }

    public ListMediaAnalysisJobsResponse(Builder builder) {
        List<MediaAnalysisJobDescription> list = builder.mediaAnalysisJobs;
        if (list == null) {
            throw new IllegalArgumentException("A non-null value must be provided for mediaAnalysisJobs");
        }
        this.mediaAnalysisJobs = list;
        this.nextToken = builder.nextToken;
    }

    public static ListMediaAnalysisJobsResponse copy$default(ListMediaAnalysisJobsResponse x2, Function1 block, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            block = new Function1<Builder, Unit>() { // from class: aws.sdk.kotlin.services.rekognition.model.ListMediaAnalysisJobsResponse$copy$1
                @Override // kotlin.jvm.functions.Function1
                public final Unit invoke(ListMediaAnalysisJobsResponse.Builder builder) {
                    Intrinsics.checkNotNullParameter(builder, "<this>");
                    return Unit.INSTANCE;
                }
            };
        }
        Intrinsics.checkNotNullParameter(block, "block");
        Intrinsics.checkNotNullParameter(x2, "x");
        Builder builder = new Builder();
        builder.mediaAnalysisJobs = x2.mediaAnalysisJobs;
        builder.nextToken = x2.nextToken;
        block.invoke(builder);
        return new ListMediaAnalysisJobsResponse(builder);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || ListMediaAnalysisJobsResponse.class != obj.getClass()) {
            return false;
        }
        ListMediaAnalysisJobsResponse listMediaAnalysisJobsResponse = (ListMediaAnalysisJobsResponse) obj;
        return Intrinsics.areEqual(this.mediaAnalysisJobs, listMediaAnalysisJobsResponse.mediaAnalysisJobs) && Intrinsics.areEqual(this.nextToken, listMediaAnalysisJobsResponse.nextToken);
    }

    public final int hashCode() {
        int iHashCode = this.mediaAnalysisJobs.hashCode() * 31;
        String str = this.nextToken;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ListMediaAnalysisJobsResponse(");
        sb.append("mediaAnalysisJobs=" + this.mediaAnalysisJobs + AbstractJsonLexerKt.COMMA);
        return SVGParser$$ExternalSyntheticOutline0.m(new StringBuilder("nextToken="), this.nextToken, sb, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}

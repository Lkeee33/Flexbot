package aws.sdk.kotlin.services.rekognition.model;

import androidx.media3.common.util.Util$$ExternalSyntheticOutline0;
import aws.sdk.kotlin.services.comprehend.model.DocumentReaderConfig$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* JADX INFO: compiled from: DescribeProjectsResponse.kt */
/* JADX INFO: loaded from: classes22.dex */
public final class DescribeProjectsResponse {
    public static final Companion Companion = new Companion(0);
    public final String nextToken;
    public final ArrayList projectDescriptions;

    /* JADX INFO: compiled from: DescribeProjectsResponse.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0011¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Laws/sdk/kotlin/services/rekognition/model/DescribeProjectsResponse$Builder;", "", "<init>", "()V", "rekognition"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Builder {
        public String nextToken;
        public ArrayList projectDescriptions;
    }

    /* JADX INFO: compiled from: DescribeProjectsResponse.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Laws/sdk/kotlin/services/rekognition/model/DescribeProjectsResponse$Companion;", "", "<init>", "()V", "rekognition"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(int i2) {
            this();
        }
    }

    public DescribeProjectsResponse(Builder builder) {
        this.nextToken = builder.nextToken;
        this.projectDescriptions = builder.projectDescriptions;
    }

    public static DescribeProjectsResponse copy$default(DescribeProjectsResponse x2, Function1 block, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            block = new Function1<Builder, Unit>() { // from class: aws.sdk.kotlin.services.rekognition.model.DescribeProjectsResponse$copy$1
                @Override // kotlin.jvm.functions.Function1
                public final Unit invoke(DescribeProjectsResponse.Builder builder) {
                    Intrinsics.checkNotNullParameter(builder, "<this>");
                    return Unit.INSTANCE;
                }
            };
        }
        Intrinsics.checkNotNullParameter(block, "block");
        Intrinsics.checkNotNullParameter(x2, "x");
        Builder builder = new Builder();
        builder.nextToken = x2.nextToken;
        builder.projectDescriptions = x2.projectDescriptions;
        block.invoke(builder);
        return new DescribeProjectsResponse(builder);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || DescribeProjectsResponse.class != obj.getClass()) {
            return false;
        }
        DescribeProjectsResponse describeProjectsResponse = (DescribeProjectsResponse) obj;
        return Intrinsics.areEqual(this.nextToken, describeProjectsResponse.nextToken) && Intrinsics.areEqual(this.projectDescriptions, describeProjectsResponse.projectDescriptions);
    }

    public final int hashCode() {
        String str = this.nextToken;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        ArrayList arrayList = this.projectDescriptions;
        return iHashCode + (arrayList != null ? arrayList.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("DescribeProjectsResponse(");
        return DocumentReaderConfig$$ExternalSyntheticOutline0.m(Util$$ExternalSyntheticOutline0.m(new StringBuilder("nextToken="), this.nextToken, AbstractJsonLexerKt.COMMA, sb, "projectDescriptions="), this.projectDescriptions, sb, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}

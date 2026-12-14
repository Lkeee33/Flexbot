package aws.sdk.kotlin.services.comprehend.model;

import androidx.media3.common.util.Util$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.caverock.androidsvg.SVGParser$$ExternalSyntheticOutline0;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* JADX INFO: compiled from: DocumentClassifierOutputDataConfig.kt */
/* JADX INFO: loaded from: classes22.dex */
public final class DocumentClassifierOutputDataConfig {
    public static final Companion Companion = new Companion(0);
    public final String flywheelStatsS3Prefix;
    public final String kmsKeyId;
    public final String s3Uri;

    /* JADX INFO: compiled from: DocumentClassifierOutputDataConfig.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0011¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Laws/sdk/kotlin/services/comprehend/model/DocumentClassifierOutputDataConfig$Builder;", "", "<init>", "()V", "comprehend"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Builder {
        public String flywheelStatsS3Prefix;
        public String kmsKeyId;
        public String s3Uri;
    }

    /* JADX INFO: compiled from: DocumentClassifierOutputDataConfig.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Laws/sdk/kotlin/services/comprehend/model/DocumentClassifierOutputDataConfig$Companion;", "", "<init>", "()V", "comprehend"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(int i2) {
            this();
        }
    }

    public DocumentClassifierOutputDataConfig(Builder builder) {
        this.flywheelStatsS3Prefix = builder.flywheelStatsS3Prefix;
        this.kmsKeyId = builder.kmsKeyId;
        this.s3Uri = builder.s3Uri;
    }

    public static DocumentClassifierOutputDataConfig copy$default(DocumentClassifierOutputDataConfig x2, Function1 block, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            block = new Function1<Builder, Unit>() { // from class: aws.sdk.kotlin.services.comprehend.model.DocumentClassifierOutputDataConfig$copy$1
                @Override // kotlin.jvm.functions.Function1
                public final Unit invoke(DocumentClassifierOutputDataConfig.Builder builder) {
                    Intrinsics.checkNotNullParameter(builder, "<this>");
                    return Unit.INSTANCE;
                }
            };
        }
        Intrinsics.checkNotNullParameter(block, "block");
        Intrinsics.checkNotNullParameter(x2, "x");
        Builder builder = new Builder();
        builder.flywheelStatsS3Prefix = x2.flywheelStatsS3Prefix;
        builder.kmsKeyId = x2.kmsKeyId;
        builder.s3Uri = x2.s3Uri;
        block.invoke(builder);
        return new DocumentClassifierOutputDataConfig(builder);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || DocumentClassifierOutputDataConfig.class != obj.getClass()) {
            return false;
        }
        DocumentClassifierOutputDataConfig documentClassifierOutputDataConfig = (DocumentClassifierOutputDataConfig) obj;
        return Intrinsics.areEqual(this.flywheelStatsS3Prefix, documentClassifierOutputDataConfig.flywheelStatsS3Prefix) && Intrinsics.areEqual(this.kmsKeyId, documentClassifierOutputDataConfig.kmsKeyId) && Intrinsics.areEqual(this.s3Uri, documentClassifierOutputDataConfig.s3Uri);
    }

    public final int hashCode() {
        String str = this.flywheelStatsS3Prefix;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.kmsKeyId;
        int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.s3Uri;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("DocumentClassifierOutputDataConfig(");
        return SVGParser$$ExternalSyntheticOutline0.m(Util$$ExternalSyntheticOutline0.m(Util$$ExternalSyntheticOutline0.m(new StringBuilder("flywheelStatsS3Prefix="), this.flywheelStatsS3Prefix, AbstractJsonLexerKt.COMMA, sb, "kmsKeyId="), this.kmsKeyId, AbstractJsonLexerKt.COMMA, sb, "s3Uri="), this.s3Uri, sb, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}

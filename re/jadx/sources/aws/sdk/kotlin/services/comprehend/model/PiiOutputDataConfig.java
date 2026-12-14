package aws.sdk.kotlin.services.comprehend.model;

import androidx.media3.common.util.Util$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.caverock.androidsvg.SVGParser$$ExternalSyntheticOutline0;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* JADX INFO: compiled from: PiiOutputDataConfig.kt */
/* JADX INFO: loaded from: classes22.dex */
public final class PiiOutputDataConfig {
    public static final Companion Companion = new Companion(0);
    public final String kmsKeyId;
    public final String s3Uri;

    /* JADX INFO: compiled from: PiiOutputDataConfig.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0011¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Laws/sdk/kotlin/services/comprehend/model/PiiOutputDataConfig$Builder;", "", "<init>", "()V", "comprehend"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Builder {
        public String kmsKeyId;
        public String s3Uri;
    }

    /* JADX INFO: compiled from: PiiOutputDataConfig.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Laws/sdk/kotlin/services/comprehend/model/PiiOutputDataConfig$Companion;", "", "<init>", "()V", "comprehend"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(int i2) {
            this();
        }
    }

    public PiiOutputDataConfig(Builder builder) {
        this.kmsKeyId = builder.kmsKeyId;
        String str = builder.s3Uri;
        if (str == null) {
            throw new IllegalArgumentException("A non-null value must be provided for s3Uri");
        }
        this.s3Uri = str;
    }

    public static PiiOutputDataConfig copy$default(PiiOutputDataConfig x2, Function1 block, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            block = new Function1<Builder, Unit>() { // from class: aws.sdk.kotlin.services.comprehend.model.PiiOutputDataConfig$copy$1
                @Override // kotlin.jvm.functions.Function1
                public final Unit invoke(PiiOutputDataConfig.Builder builder) {
                    Intrinsics.checkNotNullParameter(builder, "<this>");
                    return Unit.INSTANCE;
                }
            };
        }
        Intrinsics.checkNotNullParameter(block, "block");
        Intrinsics.checkNotNullParameter(x2, "x");
        Builder builder = new Builder();
        builder.kmsKeyId = x2.kmsKeyId;
        builder.s3Uri = x2.s3Uri;
        block.invoke(builder);
        return new PiiOutputDataConfig(builder);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || PiiOutputDataConfig.class != obj.getClass()) {
            return false;
        }
        PiiOutputDataConfig piiOutputDataConfig = (PiiOutputDataConfig) obj;
        return Intrinsics.areEqual(this.kmsKeyId, piiOutputDataConfig.kmsKeyId) && Intrinsics.areEqual(this.s3Uri, piiOutputDataConfig.s3Uri);
    }

    public final int hashCode() {
        String str = this.kmsKeyId;
        return this.s3Uri.hashCode() + ((str != null ? str.hashCode() : 0) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("PiiOutputDataConfig(");
        return SVGParser$$ExternalSyntheticOutline0.m(Util$$ExternalSyntheticOutline0.m(new StringBuilder("kmsKeyId="), this.kmsKeyId, AbstractJsonLexerKt.COMMA, sb, "s3Uri="), this.s3Uri, sb, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}

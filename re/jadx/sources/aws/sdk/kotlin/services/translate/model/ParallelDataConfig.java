package aws.sdk.kotlin.services.translate.model;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.caverock.androidsvg.SVGParser$$ExternalSyntheticOutline0;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* JADX INFO: compiled from: ParallelDataConfig.kt */
/* JADX INFO: loaded from: classes22.dex */
public final class ParallelDataConfig {
    public static final Companion Companion = new Companion(0);
    public final ParallelDataFormat format;
    public final String s3Uri;

    /* JADX INFO: compiled from: ParallelDataConfig.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0011¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Laws/sdk/kotlin/services/translate/model/ParallelDataConfig$Builder;", "", "<init>", "()V", "translate"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Builder {
        public ParallelDataFormat format;
        public String s3Uri;
    }

    /* JADX INFO: compiled from: ParallelDataConfig.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Laws/sdk/kotlin/services/translate/model/ParallelDataConfig$Companion;", "", "<init>", "()V", "translate"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(int i2) {
            this();
        }
    }

    public ParallelDataConfig(Builder builder) {
        this.format = builder.format;
        this.s3Uri = builder.s3Uri;
    }

    public static ParallelDataConfig copy$default(ParallelDataConfig x2, Function1 block, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            block = new Function1<Builder, Unit>() { // from class: aws.sdk.kotlin.services.translate.model.ParallelDataConfig$copy$1
                @Override // kotlin.jvm.functions.Function1
                public final Unit invoke(ParallelDataConfig.Builder builder) {
                    Intrinsics.checkNotNullParameter(builder, "<this>");
                    return Unit.INSTANCE;
                }
            };
        }
        Intrinsics.checkNotNullParameter(block, "block");
        Intrinsics.checkNotNullParameter(x2, "x");
        Builder builder = new Builder();
        builder.format = x2.format;
        builder.s3Uri = x2.s3Uri;
        block.invoke(builder);
        return new ParallelDataConfig(builder);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || ParallelDataConfig.class != obj.getClass()) {
            return false;
        }
        ParallelDataConfig parallelDataConfig = (ParallelDataConfig) obj;
        return Intrinsics.areEqual(this.format, parallelDataConfig.format) && Intrinsics.areEqual(this.s3Uri, parallelDataConfig.s3Uri);
    }

    public final int hashCode() {
        ParallelDataFormat parallelDataFormat = this.format;
        int iHashCode = (parallelDataFormat != null ? parallelDataFormat.hashCode() : 0) * 31;
        String str = this.s3Uri;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ParallelDataConfig(");
        sb.append("format=" + this.format + AbstractJsonLexerKt.COMMA);
        return SVGParser$$ExternalSyntheticOutline0.m(new StringBuilder("s3Uri="), this.s3Uri, sb, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}

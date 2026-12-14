package aws.sdk.kotlin.services.comprehend.model;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* JADX INFO: compiled from: DetectKeyPhrasesRequest.kt */
/* JADX INFO: loaded from: classes22.dex */
public final class DetectKeyPhrasesRequest {
    public static final Companion Companion = new Companion(0);
    public final LanguageCode languageCode;
    public final String text;

    /* JADX INFO: compiled from: DetectKeyPhrasesRequest.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0011¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Laws/sdk/kotlin/services/comprehend/model/DetectKeyPhrasesRequest$Builder;", "", "<init>", "()V", "comprehend"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Builder {
        public LanguageCode languageCode;
        public String text;
    }

    /* JADX INFO: compiled from: DetectKeyPhrasesRequest.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Laws/sdk/kotlin/services/comprehend/model/DetectKeyPhrasesRequest$Companion;", "", "<init>", "()V", "comprehend"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(int i2) {
            this();
        }
    }

    public DetectKeyPhrasesRequest(Builder builder) {
        this.languageCode = builder.languageCode;
        this.text = builder.text;
    }

    public static DetectKeyPhrasesRequest copy$default(DetectKeyPhrasesRequest x2, Function1 block, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            block = new Function1<Builder, Unit>() { // from class: aws.sdk.kotlin.services.comprehend.model.DetectKeyPhrasesRequest$copy$1
                @Override // kotlin.jvm.functions.Function1
                public final Unit invoke(DetectKeyPhrasesRequest.Builder builder) {
                    Intrinsics.checkNotNullParameter(builder, "<this>");
                    return Unit.INSTANCE;
                }
            };
        }
        Intrinsics.checkNotNullParameter(block, "block");
        Intrinsics.checkNotNullParameter(x2, "x");
        Builder builder = new Builder();
        builder.languageCode = x2.languageCode;
        builder.text = x2.text;
        block.invoke(builder);
        return new DetectKeyPhrasesRequest(builder);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || DetectKeyPhrasesRequest.class != obj.getClass()) {
            return false;
        }
        DetectKeyPhrasesRequest detectKeyPhrasesRequest = (DetectKeyPhrasesRequest) obj;
        return Intrinsics.areEqual(this.languageCode, detectKeyPhrasesRequest.languageCode) && Intrinsics.areEqual(this.text, detectKeyPhrasesRequest.text);
    }

    public final int hashCode() {
        LanguageCode languageCode = this.languageCode;
        int iHashCode = (languageCode != null ? languageCode.hashCode() : 0) * 31;
        String str = this.text;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("DetectKeyPhrasesRequest(");
        sb.append("languageCode=" + this.languageCode + AbstractJsonLexerKt.COMMA);
        sb.append("text=*** Sensitive Data Redacted ***)");
        return sb.toString();
    }
}

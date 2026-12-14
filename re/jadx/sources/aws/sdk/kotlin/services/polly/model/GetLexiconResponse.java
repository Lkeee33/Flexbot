package aws.sdk.kotlin.services.polly.model;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* JADX INFO: compiled from: GetLexiconResponse.kt */
/* JADX INFO: loaded from: classes22.dex */
public final class GetLexiconResponse {
    public static final Companion Companion = new Companion(0);
    public final Lexicon lexicon;
    public final LexiconAttributes lexiconAttributes;

    /* JADX INFO: compiled from: GetLexiconResponse.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0011¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Laws/sdk/kotlin/services/polly/model/GetLexiconResponse$Builder;", "", "<init>", "()V", "polly"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Builder {
        public Lexicon lexicon;
        public LexiconAttributes lexiconAttributes;
    }

    /* JADX INFO: compiled from: GetLexiconResponse.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Laws/sdk/kotlin/services/polly/model/GetLexiconResponse$Companion;", "", "<init>", "()V", "polly"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(int i2) {
            this();
        }
    }

    public GetLexiconResponse(Builder builder) {
        this.lexicon = builder.lexicon;
        this.lexiconAttributes = builder.lexiconAttributes;
    }

    public static GetLexiconResponse copy$default(GetLexiconResponse x2, Function1 block, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            block = new Function1<Builder, Unit>() { // from class: aws.sdk.kotlin.services.polly.model.GetLexiconResponse$copy$1
                @Override // kotlin.jvm.functions.Function1
                public final Unit invoke(GetLexiconResponse.Builder builder) {
                    Intrinsics.checkNotNullParameter(builder, "<this>");
                    return Unit.INSTANCE;
                }
            };
        }
        Intrinsics.checkNotNullParameter(block, "block");
        Intrinsics.checkNotNullParameter(x2, "x");
        Builder builder = new Builder();
        builder.lexicon = x2.lexicon;
        builder.lexiconAttributes = x2.lexiconAttributes;
        block.invoke(builder);
        return new GetLexiconResponse(builder);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || GetLexiconResponse.class != obj.getClass()) {
            return false;
        }
        GetLexiconResponse getLexiconResponse = (GetLexiconResponse) obj;
        return Intrinsics.areEqual(this.lexicon, getLexiconResponse.lexicon) && Intrinsics.areEqual(this.lexiconAttributes, getLexiconResponse.lexiconAttributes);
    }

    public final int hashCode() {
        Lexicon lexicon = this.lexicon;
        int iHashCode = (lexicon != null ? lexicon.hashCode() : 0) * 31;
        LexiconAttributes lexiconAttributes = this.lexiconAttributes;
        return iHashCode + (lexiconAttributes != null ? lexiconAttributes.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("GetLexiconResponse(");
        sb.append("lexicon=" + this.lexicon + AbstractJsonLexerKt.COMMA);
        StringBuilder sb2 = new StringBuilder("lexiconAttributes=");
        sb2.append(this.lexiconAttributes);
        sb.append(sb2.toString());
        sb.append(CrashDetailKeys.CLOSED_PARENTHESIS);
        return sb.toString();
    }
}

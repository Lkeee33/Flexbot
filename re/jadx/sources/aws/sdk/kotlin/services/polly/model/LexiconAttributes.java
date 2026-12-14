package aws.sdk.kotlin.services.polly.model;

import androidx.core.content.LocusIdCompat$$ExternalSyntheticOutline0;
import androidx.media3.common.util.Util$$ExternalSyntheticOutline0;
import aws.smithy.kotlin.runtime.time.Instant;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* JADX INFO: compiled from: LexiconAttributes.kt */
/* JADX INFO: loaded from: classes22.dex */
public final class LexiconAttributes {
    public static final Companion Companion = new Companion(0);
    public final String alphabet;
    public final LanguageCode languageCode;
    public final Instant lastModified;
    public final int lexemesCount;
    public final String lexiconArn;
    public final int size;

    /* JADX INFO: compiled from: LexiconAttributes.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0011¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Laws/sdk/kotlin/services/polly/model/LexiconAttributes$Builder;", "", "<init>", "()V", "polly"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Builder {
        public String alphabet;
        public LanguageCode languageCode;
        public Instant lastModified;
        public int lexemesCount;
        public String lexiconArn;
        public int size;
    }

    /* JADX INFO: compiled from: LexiconAttributes.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Laws/sdk/kotlin/services/polly/model/LexiconAttributes$Companion;", "", "<init>", "()V", "polly"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(int i2) {
            this();
        }
    }

    public LexiconAttributes(Builder builder) {
        this.alphabet = builder.alphabet;
        this.languageCode = builder.languageCode;
        this.lastModified = builder.lastModified;
        this.lexemesCount = builder.lexemesCount;
        this.lexiconArn = builder.lexiconArn;
        this.size = builder.size;
    }

    public static LexiconAttributes copy$default(LexiconAttributes x2, Function1 block, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            block = new Function1<Builder, Unit>() { // from class: aws.sdk.kotlin.services.polly.model.LexiconAttributes$copy$1
                @Override // kotlin.jvm.functions.Function1
                public final Unit invoke(LexiconAttributes.Builder builder) {
                    Intrinsics.checkNotNullParameter(builder, "<this>");
                    return Unit.INSTANCE;
                }
            };
        }
        Intrinsics.checkNotNullParameter(block, "block");
        Intrinsics.checkNotNullParameter(x2, "x");
        Builder builder = new Builder();
        builder.alphabet = x2.alphabet;
        builder.languageCode = x2.languageCode;
        builder.lastModified = x2.lastModified;
        builder.lexemesCount = x2.lexemesCount;
        builder.lexiconArn = x2.lexiconArn;
        builder.size = x2.size;
        block.invoke(builder);
        return new LexiconAttributes(builder);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || LexiconAttributes.class != obj.getClass()) {
            return false;
        }
        LexiconAttributes lexiconAttributes = (LexiconAttributes) obj;
        return Intrinsics.areEqual(this.alphabet, lexiconAttributes.alphabet) && Intrinsics.areEqual(this.languageCode, lexiconAttributes.languageCode) && Intrinsics.areEqual(this.lastModified, lexiconAttributes.lastModified) && this.lexemesCount == lexiconAttributes.lexemesCount && Intrinsics.areEqual(this.lexiconArn, lexiconAttributes.lexiconArn) && this.size == lexiconAttributes.size;
    }

    public final int hashCode() {
        String str = this.alphabet;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        LanguageCode languageCode = this.languageCode;
        int iHashCode2 = (iHashCode + (languageCode != null ? languageCode.hashCode() : 0)) * 31;
        Instant instant = this.lastModified;
        int iHashCode3 = (((iHashCode2 + (instant != null ? instant.value.hashCode() : 0)) * 31) + this.lexemesCount) * 31;
        String str2 = this.lexiconArn;
        return ((iHashCode3 + (str2 != null ? str2.hashCode() : 0)) * 31) + this.size;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("LexiconAttributes(");
        StringBuilder sbM = Util$$ExternalSyntheticOutline0.m(new StringBuilder("alphabet="), this.alphabet, AbstractJsonLexerKt.COMMA, sb, "languageCode=");
        sbM.append(this.languageCode);
        sbM.append(AbstractJsonLexerKt.COMMA);
        sb.append(sbM.toString());
        StringBuilder sbM2 = LocusIdCompat$$ExternalSyntheticOutline0.m(new StringBuilder("lastModified="), this.lastModified, AbstractJsonLexerKt.COMMA, sb, "lexemesCount=");
        sbM2.append(this.lexemesCount);
        sbM2.append(AbstractJsonLexerKt.COMMA);
        sb.append(sbM2.toString());
        StringBuilder sbM3 = Util$$ExternalSyntheticOutline0.m(new StringBuilder("lexiconArn="), this.lexiconArn, AbstractJsonLexerKt.COMMA, sb, "size=");
        sbM3.append(this.size);
        sb.append(sbM3.toString());
        sb.append(CrashDetailKeys.CLOSED_PARENTHESIS);
        return sb.toString();
    }
}

package aws.sdk.kotlin.services.comprehend.model;

import androidx.constraintlayout.motion.widget.MotionLayout$$ExternalSyntheticOutline0;
import androidx.media3.common.util.Util$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* JADX INFO: compiled from: SyntaxToken.kt */
/* JADX INFO: loaded from: classes22.dex */
public final class SyntaxToken {
    public static final Companion Companion = new Companion(0);
    public final Integer beginOffset;
    public final Integer endOffset;
    public final PartOfSpeechTag partOfSpeech;
    public final String text;
    public final Integer tokenId;

    /* JADX INFO: compiled from: SyntaxToken.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0011¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Laws/sdk/kotlin/services/comprehend/model/SyntaxToken$Builder;", "", "<init>", "()V", "comprehend"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Builder {
        public Integer beginOffset;
        public Integer endOffset;
        public PartOfSpeechTag partOfSpeech;
        public String text;
        public Integer tokenId;
    }

    /* JADX INFO: compiled from: SyntaxToken.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Laws/sdk/kotlin/services/comprehend/model/SyntaxToken$Companion;", "", "<init>", "()V", "comprehend"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(int i2) {
            this();
        }
    }

    public SyntaxToken(Builder builder) {
        this.beginOffset = builder.beginOffset;
        this.endOffset = builder.endOffset;
        this.partOfSpeech = builder.partOfSpeech;
        this.text = builder.text;
        this.tokenId = builder.tokenId;
    }

    public static SyntaxToken copy$default(SyntaxToken x2, Function1 block, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            block = new Function1<Builder, Unit>() { // from class: aws.sdk.kotlin.services.comprehend.model.SyntaxToken$copy$1
                @Override // kotlin.jvm.functions.Function1
                public final Unit invoke(SyntaxToken.Builder builder) {
                    Intrinsics.checkNotNullParameter(builder, "<this>");
                    return Unit.INSTANCE;
                }
            };
        }
        Intrinsics.checkNotNullParameter(block, "block");
        Intrinsics.checkNotNullParameter(x2, "x");
        Builder builder = new Builder();
        builder.beginOffset = x2.beginOffset;
        builder.endOffset = x2.endOffset;
        builder.partOfSpeech = x2.partOfSpeech;
        builder.text = x2.text;
        builder.tokenId = x2.tokenId;
        block.invoke(builder);
        return new SyntaxToken(builder);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || SyntaxToken.class != obj.getClass()) {
            return false;
        }
        SyntaxToken syntaxToken = (SyntaxToken) obj;
        return Intrinsics.areEqual(this.beginOffset, syntaxToken.beginOffset) && Intrinsics.areEqual(this.endOffset, syntaxToken.endOffset) && Intrinsics.areEqual(this.partOfSpeech, syntaxToken.partOfSpeech) && Intrinsics.areEqual(this.text, syntaxToken.text) && Intrinsics.areEqual(this.tokenId, syntaxToken.tokenId);
    }

    public final int hashCode() {
        Integer num = this.beginOffset;
        int iIntValue = (num != null ? num.intValue() : 0) * 31;
        Integer num2 = this.endOffset;
        int iIntValue2 = (iIntValue + (num2 != null ? num2.intValue() : 0)) * 31;
        PartOfSpeechTag partOfSpeechTag = this.partOfSpeech;
        int iHashCode = (iIntValue2 + (partOfSpeechTag != null ? partOfSpeechTag.hashCode() : 0)) * 31;
        String str = this.text;
        int iHashCode2 = (iHashCode + (str != null ? str.hashCode() : 0)) * 31;
        Integer num3 = this.tokenId;
        return iHashCode2 + (num3 != null ? num3.intValue() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SyntaxToken(");
        StringBuilder sbM = MotionLayout$$ExternalSyntheticOutline0.m(MotionLayout$$ExternalSyntheticOutline0.m(new StringBuilder("beginOffset="), this.beginOffset, AbstractJsonLexerKt.COMMA, sb, "endOffset="), this.endOffset, AbstractJsonLexerKt.COMMA, sb, "partOfSpeech=");
        sbM.append(this.partOfSpeech);
        sbM.append(AbstractJsonLexerKt.COMMA);
        sb.append(sbM.toString());
        StringBuilder sbM2 = Util$$ExternalSyntheticOutline0.m(new StringBuilder("text="), this.text, AbstractJsonLexerKt.COMMA, sb, "tokenId=");
        sbM2.append(this.tokenId);
        sb.append(sbM2.toString());
        sb.append(CrashDetailKeys.CLOSED_PARENTHESIS);
        return sb.toString();
    }
}

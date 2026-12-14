package aws.sdk.kotlin.services.translate.model;

import androidx.media3.common.util.Util$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.caverock.androidsvg.SVGParser$$ExternalSyntheticOutline0;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* JADX INFO: compiled from: TranslateTextRequest.kt */
/* JADX INFO: loaded from: classes22.dex */
public final class TranslateTextRequest {
    public static final Companion Companion = new Companion(0);
    public final String sourceLanguageCode;
    public final String targetLanguageCode;
    public final String text;

    /* JADX INFO: compiled from: TranslateTextRequest.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0011¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Laws/sdk/kotlin/services/translate/model/TranslateTextRequest$Builder;", "", "<init>", "()V", "translate"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Builder {
        public String sourceLanguageCode;
        public String targetLanguageCode;
        public String text;
    }

    /* JADX INFO: compiled from: TranslateTextRequest.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Laws/sdk/kotlin/services/translate/model/TranslateTextRequest$Companion;", "", "<init>", "()V", "translate"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(int i2) {
            this();
        }
    }

    public TranslateTextRequest(Builder builder) {
        this.sourceLanguageCode = builder.sourceLanguageCode;
        this.targetLanguageCode = builder.targetLanguageCode;
        this.text = builder.text;
    }

    public static TranslateTextRequest copy$default(TranslateTextRequest x2, Function1 block, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            block = new Function1<Builder, Unit>() { // from class: aws.sdk.kotlin.services.translate.model.TranslateTextRequest$copy$1
                @Override // kotlin.jvm.functions.Function1
                public final Unit invoke(TranslateTextRequest.Builder builder) {
                    Intrinsics.checkNotNullParameter(builder, "<this>");
                    return Unit.INSTANCE;
                }
            };
        }
        Intrinsics.checkNotNullParameter(block, "block");
        Intrinsics.checkNotNullParameter(x2, "x");
        Builder builder = new Builder();
        x2.getClass();
        builder.sourceLanguageCode = x2.sourceLanguageCode;
        builder.targetLanguageCode = x2.targetLanguageCode;
        builder.text = x2.text;
        block.invoke(builder);
        return new TranslateTextRequest(builder);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || TranslateTextRequest.class != obj.getClass()) {
            return false;
        }
        TranslateTextRequest translateTextRequest = (TranslateTextRequest) obj;
        return Intrinsics.areEqual((Object) null, (Object) null) && Intrinsics.areEqual(this.sourceLanguageCode, translateTextRequest.sourceLanguageCode) && Intrinsics.areEqual(this.targetLanguageCode, translateTextRequest.targetLanguageCode) && Intrinsics.areEqual((Object) null, (Object) null) && Intrinsics.areEqual(this.text, translateTextRequest.text);
    }

    public final int hashCode() {
        String str = this.sourceLanguageCode;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.targetLanguageCode;
        int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 961;
        String str3 = this.text;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("TranslateTextRequest(settings=null,");
        StringBuilder sbM = Util$$ExternalSyntheticOutline0.m(new StringBuilder("sourceLanguageCode="), this.sourceLanguageCode, AbstractJsonLexerKt.COMMA, sb, "targetLanguageCode=");
        sbM.append(this.targetLanguageCode);
        sbM.append(AbstractJsonLexerKt.COMMA);
        sb.append(sbM.toString());
        sb.append("terminologyNames=null,");
        return SVGParser$$ExternalSyntheticOutline0.m(new StringBuilder("text="), this.text, sb, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}

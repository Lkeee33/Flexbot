package aws.sdk.kotlin.services.translate.model;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* JADX INFO: compiled from: TranslationSettings.kt */
/* JADX INFO: loaded from: classes22.dex */
public final class TranslationSettings {
    public static final Companion Companion = new Companion(0);
    public final Brevity brevity;
    public final Formality formality;
    public final Profanity profanity;

    /* JADX INFO: compiled from: TranslationSettings.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0011¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Laws/sdk/kotlin/services/translate/model/TranslationSettings$Builder;", "", "<init>", "()V", "translate"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Builder {
        public Brevity brevity;
        public Formality formality;
        public Profanity profanity;
    }

    /* JADX INFO: compiled from: TranslationSettings.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Laws/sdk/kotlin/services/translate/model/TranslationSettings$Companion;", "", "<init>", "()V", "translate"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(int i2) {
            this();
        }
    }

    public TranslationSettings(Builder builder) {
        this.brevity = builder.brevity;
        this.formality = builder.formality;
        this.profanity = builder.profanity;
    }

    public static TranslationSettings copy$default(TranslationSettings x2, Function1 block, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            block = new Function1<Builder, Unit>() { // from class: aws.sdk.kotlin.services.translate.model.TranslationSettings$copy$1
                @Override // kotlin.jvm.functions.Function1
                public final Unit invoke(TranslationSettings.Builder builder) {
                    Intrinsics.checkNotNullParameter(builder, "<this>");
                    return Unit.INSTANCE;
                }
            };
        }
        Intrinsics.checkNotNullParameter(block, "block");
        Intrinsics.checkNotNullParameter(x2, "x");
        Builder builder = new Builder();
        builder.brevity = x2.brevity;
        builder.formality = x2.formality;
        builder.profanity = x2.profanity;
        block.invoke(builder);
        return new TranslationSettings(builder);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || TranslationSettings.class != obj.getClass()) {
            return false;
        }
        TranslationSettings translationSettings = (TranslationSettings) obj;
        return Intrinsics.areEqual(this.brevity, translationSettings.brevity) && Intrinsics.areEqual(this.formality, translationSettings.formality) && Intrinsics.areEqual(this.profanity, translationSettings.profanity);
    }

    public final int hashCode() {
        Brevity brevity = this.brevity;
        int iHashCode = (brevity != null ? brevity.hashCode() : 0) * 31;
        Formality formality = this.formality;
        int iHashCode2 = (iHashCode + (formality != null ? formality.hashCode() : 0)) * 31;
        Profanity profanity = this.profanity;
        return iHashCode2 + (profanity != null ? profanity.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("TranslationSettings(");
        sb.append("brevity=" + this.brevity + AbstractJsonLexerKt.COMMA);
        sb.append("formality=" + this.formality + AbstractJsonLexerKt.COMMA);
        StringBuilder sb2 = new StringBuilder("profanity=");
        sb2.append(this.profanity);
        sb.append(sb2.toString());
        sb.append(CrashDetailKeys.CLOSED_PARENTHESIS);
        return sb.toString();
    }
}

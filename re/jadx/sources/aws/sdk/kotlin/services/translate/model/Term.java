package aws.sdk.kotlin.services.translate.model;

import androidx.media3.common.util.Util$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.caverock.androidsvg.SVGParser$$ExternalSyntheticOutline0;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* JADX INFO: compiled from: Term.kt */
/* JADX INFO: loaded from: classes22.dex */
public final class Term {
    public static final Companion Companion = new Companion(0);
    public final String sourceText;
    public final String targetText;

    /* JADX INFO: compiled from: Term.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0011¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Laws/sdk/kotlin/services/translate/model/Term$Builder;", "", "<init>", "()V", "translate"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Builder {
        public String sourceText;
        public String targetText;
    }

    /* JADX INFO: compiled from: Term.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Laws/sdk/kotlin/services/translate/model/Term$Companion;", "", "<init>", "()V", "translate"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(int i2) {
            this();
        }
    }

    public Term(Builder builder) {
        this.sourceText = builder.sourceText;
        this.targetText = builder.targetText;
    }

    public static Term copy$default(Term x2, Function1 block, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            block = new Function1<Builder, Unit>() { // from class: aws.sdk.kotlin.services.translate.model.Term$copy$1
                @Override // kotlin.jvm.functions.Function1
                public final Unit invoke(Term.Builder builder) {
                    Intrinsics.checkNotNullParameter(builder, "<this>");
                    return Unit.INSTANCE;
                }
            };
        }
        Intrinsics.checkNotNullParameter(block, "block");
        Intrinsics.checkNotNullParameter(x2, "x");
        Builder builder = new Builder();
        builder.sourceText = x2.sourceText;
        builder.targetText = x2.targetText;
        block.invoke(builder);
        return new Term(builder);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || Term.class != obj.getClass()) {
            return false;
        }
        Term term = (Term) obj;
        return Intrinsics.areEqual(this.sourceText, term.sourceText) && Intrinsics.areEqual(this.targetText, term.targetText);
    }

    public final int hashCode() {
        String str = this.sourceText;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.targetText;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Term(");
        return SVGParser$$ExternalSyntheticOutline0.m(Util$$ExternalSyntheticOutline0.m(new StringBuilder("sourceText="), this.sourceText, AbstractJsonLexerKt.COMMA, sb, "targetText="), this.targetText, sb, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}

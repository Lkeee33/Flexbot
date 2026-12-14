package aws.sdk.kotlin.services.comprehend.model;

import androidx.media3.common.util.Util$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* JADX INFO: compiled from: DominantLanguage.kt */
/* JADX INFO: loaded from: classes22.dex */
public final class DominantLanguage {
    public static final Companion Companion = new Companion(0);
    public final String languageCode;
    public final Float score;

    /* JADX INFO: compiled from: DominantLanguage.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0011¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Laws/sdk/kotlin/services/comprehend/model/DominantLanguage$Builder;", "", "<init>", "()V", "comprehend"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Builder {
        public String languageCode;
        public Float score;
    }

    /* JADX INFO: compiled from: DominantLanguage.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Laws/sdk/kotlin/services/comprehend/model/DominantLanguage$Companion;", "", "<init>", "()V", "comprehend"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(int i2) {
            this();
        }
    }

    public DominantLanguage(Builder builder) {
        this.languageCode = builder.languageCode;
        this.score = builder.score;
    }

    public static DominantLanguage copy$default(DominantLanguage x2, Function1 block, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            block = new Function1<Builder, Unit>() { // from class: aws.sdk.kotlin.services.comprehend.model.DominantLanguage$copy$1
                @Override // kotlin.jvm.functions.Function1
                public final Unit invoke(DominantLanguage.Builder builder) {
                    Intrinsics.checkNotNullParameter(builder, "<this>");
                    return Unit.INSTANCE;
                }
            };
        }
        Intrinsics.checkNotNullParameter(block, "block");
        Intrinsics.checkNotNullParameter(x2, "x");
        Builder builder = new Builder();
        builder.languageCode = x2.languageCode;
        builder.score = x2.score;
        block.invoke(builder);
        return new DominantLanguage(builder);
    }

    public final boolean equals(Object obj) {
        boolean zEquals;
        if (this == obj) {
            return true;
        }
        if (obj == null || DominantLanguage.class != obj.getClass()) {
            return false;
        }
        DominantLanguage dominantLanguage = (DominantLanguage) obj;
        Float f2 = dominantLanguage.score;
        if (!Intrinsics.areEqual(this.languageCode, dominantLanguage.languageCode)) {
            return false;
        }
        Float f3 = this.score;
        if (f3 != null) {
            zEquals = f3.equals(f2);
        } else {
            zEquals = f2 == null;
        }
        return zEquals;
    }

    public final int hashCode() {
        String str = this.languageCode;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        Float f2 = this.score;
        return iHashCode + (f2 != null ? f2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("DominantLanguage(");
        StringBuilder sbM = Util$$ExternalSyntheticOutline0.m(new StringBuilder("languageCode="), this.languageCode, AbstractJsonLexerKt.COMMA, sb, "score=");
        sbM.append(this.score);
        sb.append(sbM.toString());
        sb.append(CrashDetailKeys.CLOSED_PARENTHESIS);
        return sb.toString();
    }
}

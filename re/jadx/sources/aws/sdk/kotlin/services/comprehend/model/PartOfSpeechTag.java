package aws.sdk.kotlin.services.comprehend.model;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* JADX INFO: compiled from: PartOfSpeechTag.kt */
/* JADX INFO: loaded from: classes22.dex */
public final class PartOfSpeechTag {
    public static final Companion Companion = new Companion(0);
    public final Float score;
    public final PartOfSpeechTagType tag;

    /* JADX INFO: compiled from: PartOfSpeechTag.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0011¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Laws/sdk/kotlin/services/comprehend/model/PartOfSpeechTag$Builder;", "", "<init>", "()V", "comprehend"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Builder {
        public Float score;
        public PartOfSpeechTagType tag;
    }

    /* JADX INFO: compiled from: PartOfSpeechTag.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Laws/sdk/kotlin/services/comprehend/model/PartOfSpeechTag$Companion;", "", "<init>", "()V", "comprehend"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(int i2) {
            this();
        }
    }

    public PartOfSpeechTag(Builder builder) {
        this.score = builder.score;
        this.tag = builder.tag;
    }

    public static PartOfSpeechTag copy$default(PartOfSpeechTag x2, Function1 block, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            block = new Function1<Builder, Unit>() { // from class: aws.sdk.kotlin.services.comprehend.model.PartOfSpeechTag$copy$1
                @Override // kotlin.jvm.functions.Function1
                public final Unit invoke(PartOfSpeechTag.Builder builder) {
                    Intrinsics.checkNotNullParameter(builder, "<this>");
                    return Unit.INSTANCE;
                }
            };
        }
        Intrinsics.checkNotNullParameter(block, "block");
        Intrinsics.checkNotNullParameter(x2, "x");
        Builder builder = new Builder();
        builder.score = x2.score;
        builder.tag = x2.tag;
        block.invoke(builder);
        return new PartOfSpeechTag(builder);
    }

    public final boolean equals(Object obj) {
        boolean zEquals;
        if (this == obj) {
            return true;
        }
        if (obj == null || PartOfSpeechTag.class != obj.getClass()) {
            return false;
        }
        PartOfSpeechTag partOfSpeechTag = (PartOfSpeechTag) obj;
        Float f2 = partOfSpeechTag.score;
        Float f3 = this.score;
        if (f3 != null) {
            zEquals = f3.equals(f2);
        } else {
            zEquals = f2 == null;
        }
        return zEquals && Intrinsics.areEqual(this.tag, partOfSpeechTag.tag);
    }

    public final int hashCode() {
        Float f2 = this.score;
        int iHashCode = (f2 != null ? f2.hashCode() : 0) * 31;
        PartOfSpeechTagType partOfSpeechTagType = this.tag;
        return iHashCode + (partOfSpeechTagType != null ? partOfSpeechTagType.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("PartOfSpeechTag(");
        StringBuilder sbM = BoundingBox$$ExternalSyntheticOutline0.m(new StringBuilder("score="), this.score, AbstractJsonLexerKt.COMMA, sb, "tag=");
        sbM.append(this.tag);
        sb.append(sbM.toString());
        sb.append(CrashDetailKeys.CLOSED_PARENTHESIS);
        return sb.toString();
    }
}

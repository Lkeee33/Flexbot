package aws.sdk.kotlin.services.rekognition.model;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* JADX INFO: compiled from: FaceMatch.kt */
/* JADX INFO: loaded from: classes22.dex */
public final class FaceMatch {
    public static final Companion Companion = new Companion(0);
    public final Face face;
    public final Float similarity;

    /* JADX INFO: compiled from: FaceMatch.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0011¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Laws/sdk/kotlin/services/rekognition/model/FaceMatch$Builder;", "", "<init>", "()V", "rekognition"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Builder {
        public Face face;
        public Float similarity;
    }

    /* JADX INFO: compiled from: FaceMatch.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Laws/sdk/kotlin/services/rekognition/model/FaceMatch$Companion;", "", "<init>", "()V", "rekognition"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(int i2) {
            this();
        }
    }

    public FaceMatch(Builder builder) {
        this.face = builder.face;
        this.similarity = builder.similarity;
    }

    public static FaceMatch copy$default(FaceMatch x2, Function1 block, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            block = new Function1<Builder, Unit>() { // from class: aws.sdk.kotlin.services.rekognition.model.FaceMatch$copy$1
                @Override // kotlin.jvm.functions.Function1
                public final Unit invoke(FaceMatch.Builder builder) {
                    Intrinsics.checkNotNullParameter(builder, "<this>");
                    return Unit.INSTANCE;
                }
            };
        }
        Intrinsics.checkNotNullParameter(block, "block");
        Intrinsics.checkNotNullParameter(x2, "x");
        Builder builder = new Builder();
        builder.face = x2.face;
        builder.similarity = x2.similarity;
        block.invoke(builder);
        return new FaceMatch(builder);
    }

    public final boolean equals(Object obj) {
        boolean zEquals;
        if (this == obj) {
            return true;
        }
        if (obj == null || FaceMatch.class != obj.getClass()) {
            return false;
        }
        FaceMatch faceMatch = (FaceMatch) obj;
        Float f2 = faceMatch.similarity;
        if (!Intrinsics.areEqual(this.face, faceMatch.face)) {
            return false;
        }
        Float f3 = this.similarity;
        if (f3 != null) {
            zEquals = f3.equals(f2);
        } else {
            zEquals = f2 == null;
        }
        return zEquals;
    }

    public final int hashCode() {
        Face face = this.face;
        int iHashCode = (face != null ? face.hashCode() : 0) * 31;
        Float f2 = this.similarity;
        return iHashCode + (f2 != null ? f2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("FaceMatch(");
        sb.append("face=" + this.face + AbstractJsonLexerKt.COMMA);
        StringBuilder sb2 = new StringBuilder("similarity=");
        sb2.append(this.similarity);
        sb.append(sb2.toString());
        sb.append(CrashDetailKeys.CLOSED_PARENTHESIS);
        return sb.toString();
    }
}

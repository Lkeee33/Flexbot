package aws.sdk.kotlin.services.rekognition.model;

import androidx.media3.common.util.Util$$ExternalSyntheticOutline0;
import aws.sdk.kotlin.services.comprehend.model.BoundingBox$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* JADX INFO: compiled from: ModerationLabel.kt */
/* JADX INFO: loaded from: classes22.dex */
public final class ModerationLabel {
    public static final Companion Companion = new Companion(0);
    public final Float confidence;
    public final String name;
    public final String parentName;
    public final Integer taxonomyLevel;

    /* JADX INFO: compiled from: ModerationLabel.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0011¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Laws/sdk/kotlin/services/rekognition/model/ModerationLabel$Builder;", "", "<init>", "()V", "rekognition"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Builder {
        public Float confidence;
        public String name;
        public String parentName;
        public Integer taxonomyLevel;
    }

    /* JADX INFO: compiled from: ModerationLabel.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Laws/sdk/kotlin/services/rekognition/model/ModerationLabel$Companion;", "", "<init>", "()V", "rekognition"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(int i2) {
            this();
        }
    }

    public ModerationLabel(Builder builder) {
        this.confidence = builder.confidence;
        this.name = builder.name;
        this.parentName = builder.parentName;
        this.taxonomyLevel = builder.taxonomyLevel;
    }

    public static ModerationLabel copy$default(ModerationLabel x2, Function1 block, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            block = new Function1<Builder, Unit>() { // from class: aws.sdk.kotlin.services.rekognition.model.ModerationLabel$copy$1
                @Override // kotlin.jvm.functions.Function1
                public final Unit invoke(ModerationLabel.Builder builder) {
                    Intrinsics.checkNotNullParameter(builder, "<this>");
                    return Unit.INSTANCE;
                }
            };
        }
        Intrinsics.checkNotNullParameter(block, "block");
        Intrinsics.checkNotNullParameter(x2, "x");
        Builder builder = new Builder();
        builder.confidence = x2.confidence;
        builder.name = x2.name;
        builder.parentName = x2.parentName;
        builder.taxonomyLevel = x2.taxonomyLevel;
        block.invoke(builder);
        return new ModerationLabel(builder);
    }

    public final boolean equals(Object obj) {
        boolean zEquals;
        if (this == obj) {
            return true;
        }
        if (obj == null || ModerationLabel.class != obj.getClass()) {
            return false;
        }
        ModerationLabel moderationLabel = (ModerationLabel) obj;
        Float f2 = moderationLabel.confidence;
        Float f3 = this.confidence;
        if (f3 != null) {
            zEquals = f3.equals(f2);
        } else {
            zEquals = f2 == null;
        }
        return zEquals && Intrinsics.areEqual(this.name, moderationLabel.name) && Intrinsics.areEqual(this.parentName, moderationLabel.parentName) && Intrinsics.areEqual(this.taxonomyLevel, moderationLabel.taxonomyLevel);
    }

    public final int hashCode() {
        Float f2 = this.confidence;
        int iHashCode = (f2 != null ? f2.hashCode() : 0) * 31;
        String str = this.name;
        int iHashCode2 = (iHashCode + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.parentName;
        int iHashCode3 = (iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31;
        Integer num = this.taxonomyLevel;
        return iHashCode3 + (num != null ? num.intValue() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ModerationLabel(");
        StringBuilder sbM = Util$$ExternalSyntheticOutline0.m(Util$$ExternalSyntheticOutline0.m(BoundingBox$$ExternalSyntheticOutline0.m(new StringBuilder("confidence="), this.confidence, AbstractJsonLexerKt.COMMA, sb, "name="), this.name, AbstractJsonLexerKt.COMMA, sb, "parentName="), this.parentName, AbstractJsonLexerKt.COMMA, sb, "taxonomyLevel=");
        sbM.append(this.taxonomyLevel);
        sb.append(sbM.toString());
        sb.append(CrashDetailKeys.CLOSED_PARENTHESIS);
        return sb.toString();
    }
}

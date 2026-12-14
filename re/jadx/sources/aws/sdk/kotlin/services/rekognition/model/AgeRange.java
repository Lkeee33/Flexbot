package aws.sdk.kotlin.services.rekognition.model;

import androidx.constraintlayout.motion.widget.MotionLayout$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* JADX INFO: compiled from: AgeRange.kt */
/* JADX INFO: loaded from: classes22.dex */
public final class AgeRange {
    public static final Companion Companion = new Companion(0);
    public final Integer high;
    public final Integer low;

    /* JADX INFO: compiled from: AgeRange.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0011¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Laws/sdk/kotlin/services/rekognition/model/AgeRange$Builder;", "", "<init>", "()V", "rekognition"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Builder {
        public Integer high;
        public Integer low;
    }

    /* JADX INFO: compiled from: AgeRange.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Laws/sdk/kotlin/services/rekognition/model/AgeRange$Companion;", "", "<init>", "()V", "rekognition"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(int i2) {
            this();
        }
    }

    public AgeRange(Builder builder) {
        this.high = builder.high;
        this.low = builder.low;
    }

    public static AgeRange copy$default(AgeRange x2, Function1 block, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            block = new Function1<Builder, Unit>() { // from class: aws.sdk.kotlin.services.rekognition.model.AgeRange$copy$1
                @Override // kotlin.jvm.functions.Function1
                public final Unit invoke(AgeRange.Builder builder) {
                    Intrinsics.checkNotNullParameter(builder, "<this>");
                    return Unit.INSTANCE;
                }
            };
        }
        Intrinsics.checkNotNullParameter(block, "block");
        Intrinsics.checkNotNullParameter(x2, "x");
        Builder builder = new Builder();
        builder.high = x2.high;
        builder.low = x2.low;
        block.invoke(builder);
        return new AgeRange(builder);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || AgeRange.class != obj.getClass()) {
            return false;
        }
        AgeRange ageRange = (AgeRange) obj;
        return Intrinsics.areEqual(this.high, ageRange.high) && Intrinsics.areEqual(this.low, ageRange.low);
    }

    public final int hashCode() {
        Integer num = this.high;
        int iIntValue = (num != null ? num.intValue() : 0) * 31;
        Integer num2 = this.low;
        return iIntValue + (num2 != null ? num2.intValue() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("AgeRange(");
        StringBuilder sbM = MotionLayout$$ExternalSyntheticOutline0.m(new StringBuilder("high="), this.high, AbstractJsonLexerKt.COMMA, sb, "low=");
        sbM.append(this.low);
        sb.append(sbM.toString());
        sb.append(CrashDetailKeys.CLOSED_PARENTHESIS);
        return sb.toString();
    }
}

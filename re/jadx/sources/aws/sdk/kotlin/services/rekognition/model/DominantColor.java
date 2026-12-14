package aws.sdk.kotlin.services.rekognition.model;

import androidx.constraintlayout.motion.widget.MotionLayout$$ExternalSyntheticOutline0;
import androidx.media3.common.util.Util$$ExternalSyntheticOutline0;
import aws.sdk.kotlin.services.comprehend.model.BoundingBox$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.caverock.androidsvg.SVGParser$$ExternalSyntheticOutline0;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* JADX INFO: compiled from: DominantColor.kt */
/* JADX INFO: loaded from: classes22.dex */
public final class DominantColor {
    public static final Companion Companion = new Companion(0);
    public final Integer blue;
    public final String cssColor;
    public final Integer green;
    public final String hexCode;
    public final Float pixelPercent;
    public final Integer red;
    public final String simplifiedColor;

    /* JADX INFO: compiled from: DominantColor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0011¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Laws/sdk/kotlin/services/rekognition/model/DominantColor$Builder;", "", "<init>", "()V", "rekognition"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Builder {
        public Integer blue;
        public String cssColor;
        public Integer green;
        public String hexCode;
        public Float pixelPercent;
        public Integer red;
        public String simplifiedColor;
    }

    /* JADX INFO: compiled from: DominantColor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Laws/sdk/kotlin/services/rekognition/model/DominantColor$Companion;", "", "<init>", "()V", "rekognition"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(int i2) {
            this();
        }
    }

    public DominantColor(Builder builder) {
        this.blue = builder.blue;
        this.cssColor = builder.cssColor;
        this.green = builder.green;
        this.hexCode = builder.hexCode;
        this.pixelPercent = builder.pixelPercent;
        this.red = builder.red;
        this.simplifiedColor = builder.simplifiedColor;
    }

    public static DominantColor copy$default(DominantColor x2, Function1 block, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            block = new Function1<Builder, Unit>() { // from class: aws.sdk.kotlin.services.rekognition.model.DominantColor$copy$1
                @Override // kotlin.jvm.functions.Function1
                public final Unit invoke(DominantColor.Builder builder) {
                    Intrinsics.checkNotNullParameter(builder, "<this>");
                    return Unit.INSTANCE;
                }
            };
        }
        Intrinsics.checkNotNullParameter(block, "block");
        Intrinsics.checkNotNullParameter(x2, "x");
        Builder builder = new Builder();
        builder.blue = x2.blue;
        builder.cssColor = x2.cssColor;
        builder.green = x2.green;
        builder.hexCode = x2.hexCode;
        builder.pixelPercent = x2.pixelPercent;
        builder.red = x2.red;
        builder.simplifiedColor = x2.simplifiedColor;
        block.invoke(builder);
        return new DominantColor(builder);
    }

    public final boolean equals(Object obj) {
        boolean zEquals;
        if (this == obj) {
            return true;
        }
        if (obj == null || DominantColor.class != obj.getClass()) {
            return false;
        }
        DominantColor dominantColor = (DominantColor) obj;
        Float f2 = dominantColor.pixelPercent;
        if (!Intrinsics.areEqual(this.blue, dominantColor.blue) || !Intrinsics.areEqual(this.cssColor, dominantColor.cssColor) || !Intrinsics.areEqual(this.green, dominantColor.green) || !Intrinsics.areEqual(this.hexCode, dominantColor.hexCode)) {
            return false;
        }
        Float f3 = this.pixelPercent;
        if (f3 != null) {
            zEquals = f3.equals(f2);
        } else {
            zEquals = f2 == null;
        }
        return zEquals && Intrinsics.areEqual(this.red, dominantColor.red) && Intrinsics.areEqual(this.simplifiedColor, dominantColor.simplifiedColor);
    }

    public final int hashCode() {
        Integer num = this.blue;
        int iIntValue = (num != null ? num.intValue() : 0) * 31;
        String str = this.cssColor;
        int iHashCode = (iIntValue + (str != null ? str.hashCode() : 0)) * 31;
        Integer num2 = this.green;
        int iIntValue2 = (iHashCode + (num2 != null ? num2.intValue() : 0)) * 31;
        String str2 = this.hexCode;
        int iHashCode2 = (iIntValue2 + (str2 != null ? str2.hashCode() : 0)) * 31;
        Float f2 = this.pixelPercent;
        int iHashCode3 = (iHashCode2 + (f2 != null ? f2.hashCode() : 0)) * 31;
        Integer num3 = this.red;
        int iIntValue3 = (iHashCode3 + (num3 != null ? num3.intValue() : 0)) * 31;
        String str3 = this.simplifiedColor;
        return iIntValue3 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("DominantColor(");
        return SVGParser$$ExternalSyntheticOutline0.m(MotionLayout$$ExternalSyntheticOutline0.m(BoundingBox$$ExternalSyntheticOutline0.m(Util$$ExternalSyntheticOutline0.m(MotionLayout$$ExternalSyntheticOutline0.m(Util$$ExternalSyntheticOutline0.m(MotionLayout$$ExternalSyntheticOutline0.m(new StringBuilder("blue="), this.blue, AbstractJsonLexerKt.COMMA, sb, "cssColor="), this.cssColor, AbstractJsonLexerKt.COMMA, sb, "green="), this.green, AbstractJsonLexerKt.COMMA, sb, "hexCode="), this.hexCode, AbstractJsonLexerKt.COMMA, sb, "pixelPercent="), this.pixelPercent, AbstractJsonLexerKt.COMMA, sb, "red="), this.red, AbstractJsonLexerKt.COMMA, sb, "simplifiedColor="), this.simplifiedColor, sb, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}

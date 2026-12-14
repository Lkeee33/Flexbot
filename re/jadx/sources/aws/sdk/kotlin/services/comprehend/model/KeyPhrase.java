package aws.sdk.kotlin.services.comprehend.model;

import androidx.constraintlayout.motion.widget.MotionLayout$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.caverock.androidsvg.SVGParser$$ExternalSyntheticOutline0;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* JADX INFO: compiled from: KeyPhrase.kt */
/* JADX INFO: loaded from: classes22.dex */
public final class KeyPhrase {
    public static final Companion Companion = new Companion(0);
    public final Integer beginOffset;
    public final Integer endOffset;
    public final Float score;
    public final String text;

    /* JADX INFO: compiled from: KeyPhrase.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0011¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Laws/sdk/kotlin/services/comprehend/model/KeyPhrase$Builder;", "", "<init>", "()V", "comprehend"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Builder {
        public Integer beginOffset;
        public Integer endOffset;
        public Float score;
        public String text;
    }

    /* JADX INFO: compiled from: KeyPhrase.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Laws/sdk/kotlin/services/comprehend/model/KeyPhrase$Companion;", "", "<init>", "()V", "comprehend"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(int i2) {
            this();
        }
    }

    public KeyPhrase(Builder builder) {
        this.beginOffset = builder.beginOffset;
        this.endOffset = builder.endOffset;
        this.score = builder.score;
        this.text = builder.text;
    }

    public static KeyPhrase copy$default(KeyPhrase x2, Function1 block, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            block = new Function1<Builder, Unit>() { // from class: aws.sdk.kotlin.services.comprehend.model.KeyPhrase$copy$1
                @Override // kotlin.jvm.functions.Function1
                public final Unit invoke(KeyPhrase.Builder builder) {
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
        builder.score = x2.score;
        builder.text = x2.text;
        block.invoke(builder);
        return new KeyPhrase(builder);
    }

    public final boolean equals(Object obj) {
        boolean zEquals;
        if (this == obj) {
            return true;
        }
        if (obj == null || KeyPhrase.class != obj.getClass()) {
            return false;
        }
        KeyPhrase keyPhrase = (KeyPhrase) obj;
        Float f2 = keyPhrase.score;
        if (!Intrinsics.areEqual(this.beginOffset, keyPhrase.beginOffset) || !Intrinsics.areEqual(this.endOffset, keyPhrase.endOffset)) {
            return false;
        }
        Float f3 = this.score;
        if (f3 != null) {
            zEquals = f3.equals(f2);
        } else {
            zEquals = f2 == null;
        }
        return zEquals && Intrinsics.areEqual(this.text, keyPhrase.text);
    }

    public final int hashCode() {
        Integer num = this.beginOffset;
        int iIntValue = (num != null ? num.intValue() : 0) * 31;
        Integer num2 = this.endOffset;
        int iIntValue2 = (iIntValue + (num2 != null ? num2.intValue() : 0)) * 31;
        Float f2 = this.score;
        int iHashCode = (iIntValue2 + (f2 != null ? f2.hashCode() : 0)) * 31;
        String str = this.text;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("KeyPhrase(");
        return SVGParser$$ExternalSyntheticOutline0.m(BoundingBox$$ExternalSyntheticOutline0.m(MotionLayout$$ExternalSyntheticOutline0.m(MotionLayout$$ExternalSyntheticOutline0.m(new StringBuilder("beginOffset="), this.beginOffset, AbstractJsonLexerKt.COMMA, sb, "endOffset="), this.endOffset, AbstractJsonLexerKt.COMMA, sb, "score="), this.score, AbstractJsonLexerKt.COMMA, sb, "text="), this.text, sb, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}

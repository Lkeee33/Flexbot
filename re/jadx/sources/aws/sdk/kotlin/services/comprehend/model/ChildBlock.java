package aws.sdk.kotlin.services.comprehend.model;

import androidx.constraintlayout.motion.widget.MotionLayout$$ExternalSyntheticOutline0;
import androidx.media3.common.util.Util$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* JADX INFO: compiled from: ChildBlock.kt */
/* JADX INFO: loaded from: classes22.dex */
public final class ChildBlock {
    public static final Companion Companion = new Companion(0);
    public final Integer beginOffset;
    public final String childBlockId;
    public final Integer endOffset;

    /* JADX INFO: compiled from: ChildBlock.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0011¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Laws/sdk/kotlin/services/comprehend/model/ChildBlock$Builder;", "", "<init>", "()V", "comprehend"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Builder {
        public Integer beginOffset;
        public String childBlockId;
        public Integer endOffset;
    }

    /* JADX INFO: compiled from: ChildBlock.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Laws/sdk/kotlin/services/comprehend/model/ChildBlock$Companion;", "", "<init>", "()V", "comprehend"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(int i2) {
            this();
        }
    }

    public ChildBlock(Builder builder) {
        this.beginOffset = builder.beginOffset;
        this.childBlockId = builder.childBlockId;
        this.endOffset = builder.endOffset;
    }

    public static ChildBlock copy$default(ChildBlock x2, Function1 block, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            block = new Function1<Builder, Unit>() { // from class: aws.sdk.kotlin.services.comprehend.model.ChildBlock$copy$1
                @Override // kotlin.jvm.functions.Function1
                public final Unit invoke(ChildBlock.Builder builder) {
                    Intrinsics.checkNotNullParameter(builder, "<this>");
                    return Unit.INSTANCE;
                }
            };
        }
        Intrinsics.checkNotNullParameter(block, "block");
        Intrinsics.checkNotNullParameter(x2, "x");
        Builder builder = new Builder();
        builder.beginOffset = x2.beginOffset;
        builder.childBlockId = x2.childBlockId;
        builder.endOffset = x2.endOffset;
        block.invoke(builder);
        return new ChildBlock(builder);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || ChildBlock.class != obj.getClass()) {
            return false;
        }
        ChildBlock childBlock = (ChildBlock) obj;
        return Intrinsics.areEqual(this.beginOffset, childBlock.beginOffset) && Intrinsics.areEqual(this.childBlockId, childBlock.childBlockId) && Intrinsics.areEqual(this.endOffset, childBlock.endOffset);
    }

    public final int hashCode() {
        Integer num = this.beginOffset;
        int iIntValue = (num != null ? num.intValue() : 0) * 31;
        String str = this.childBlockId;
        int iHashCode = (iIntValue + (str != null ? str.hashCode() : 0)) * 31;
        Integer num2 = this.endOffset;
        return iHashCode + (num2 != null ? num2.intValue() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ChildBlock(");
        StringBuilder sbM = Util$$ExternalSyntheticOutline0.m(MotionLayout$$ExternalSyntheticOutline0.m(new StringBuilder("beginOffset="), this.beginOffset, AbstractJsonLexerKt.COMMA, sb, "childBlockId="), this.childBlockId, AbstractJsonLexerKt.COMMA, sb, "endOffset=");
        sbM.append(this.endOffset);
        sb.append(sbM.toString());
        sb.append(CrashDetailKeys.CLOSED_PARENTHESIS);
        return sb.toString();
    }
}

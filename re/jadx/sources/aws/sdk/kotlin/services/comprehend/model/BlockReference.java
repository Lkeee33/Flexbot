package aws.sdk.kotlin.services.comprehend.model;

import androidx.compose.runtime.ProduceFrameSignal$$ExternalSyntheticOutline0;
import androidx.constraintlayout.motion.widget.MotionLayout$$ExternalSyntheticOutline0;
import androidx.media3.common.util.Util$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* JADX INFO: compiled from: BlockReference.kt */
/* JADX INFO: loaded from: classes22.dex */
public final class BlockReference {
    public static final Companion Companion = new Companion(0);
    public final Integer beginOffset;
    public final String blockId;
    public final ArrayList childBlocks;
    public final Integer endOffset;

    /* JADX INFO: compiled from: BlockReference.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0011¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Laws/sdk/kotlin/services/comprehend/model/BlockReference$Builder;", "", "<init>", "()V", "comprehend"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Builder {
        public Integer beginOffset;
        public String blockId;
        public ArrayList childBlocks;
        public Integer endOffset;
    }

    /* JADX INFO: compiled from: BlockReference.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Laws/sdk/kotlin/services/comprehend/model/BlockReference$Companion;", "", "<init>", "()V", "comprehend"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(int i2) {
            this();
        }
    }

    public BlockReference(Builder builder) {
        this.beginOffset = builder.beginOffset;
        this.blockId = builder.blockId;
        this.childBlocks = builder.childBlocks;
        this.endOffset = builder.endOffset;
    }

    public static BlockReference copy$default(BlockReference x2, Function1 block, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            block = new Function1<Builder, Unit>() { // from class: aws.sdk.kotlin.services.comprehend.model.BlockReference$copy$1
                @Override // kotlin.jvm.functions.Function1
                public final Unit invoke(BlockReference.Builder builder) {
                    Intrinsics.checkNotNullParameter(builder, "<this>");
                    return Unit.INSTANCE;
                }
            };
        }
        Intrinsics.checkNotNullParameter(block, "block");
        Intrinsics.checkNotNullParameter(x2, "x");
        Builder builder = new Builder();
        builder.beginOffset = x2.beginOffset;
        builder.blockId = x2.blockId;
        builder.childBlocks = x2.childBlocks;
        builder.endOffset = x2.endOffset;
        block.invoke(builder);
        return new BlockReference(builder);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || BlockReference.class != obj.getClass()) {
            return false;
        }
        BlockReference blockReference = (BlockReference) obj;
        return Intrinsics.areEqual(this.beginOffset, blockReference.beginOffset) && Intrinsics.areEqual(this.blockId, blockReference.blockId) && Intrinsics.areEqual(this.childBlocks, blockReference.childBlocks) && Intrinsics.areEqual(this.endOffset, blockReference.endOffset);
    }

    public final int hashCode() {
        Integer num = this.beginOffset;
        int iIntValue = (num != null ? num.intValue() : 0) * 31;
        String str = this.blockId;
        int iHashCode = (iIntValue + (str != null ? str.hashCode() : 0)) * 31;
        ArrayList arrayList = this.childBlocks;
        int iHashCode2 = (iHashCode + (arrayList != null ? arrayList.hashCode() : 0)) * 31;
        Integer num2 = this.endOffset;
        return iHashCode2 + (num2 != null ? num2.intValue() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("BlockReference(");
        StringBuilder sbM = ProduceFrameSignal$$ExternalSyntheticOutline0.m(Util$$ExternalSyntheticOutline0.m(MotionLayout$$ExternalSyntheticOutline0.m(new StringBuilder("beginOffset="), this.beginOffset, AbstractJsonLexerKt.COMMA, sb, "blockId="), this.blockId, AbstractJsonLexerKt.COMMA, sb, "childBlocks="), this.childBlocks, AbstractJsonLexerKt.COMMA, sb, "endOffset=");
        sbM.append(this.endOffset);
        sb.append(sbM.toString());
        sb.append(CrashDetailKeys.CLOSED_PARENTHESIS);
        return sb.toString();
    }
}

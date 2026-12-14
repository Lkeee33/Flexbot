package aws.sdk.kotlin.services.comprehend.model;

import androidx.constraintlayout.motion.widget.MotionLayout$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* JADX INFO: compiled from: ExtractedCharactersListItem.kt */
/* JADX INFO: loaded from: classes22.dex */
public final class ExtractedCharactersListItem {
    public static final Companion Companion = new Companion(0);
    public final Integer count;
    public final Integer page;

    /* JADX INFO: compiled from: ExtractedCharactersListItem.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0011¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Laws/sdk/kotlin/services/comprehend/model/ExtractedCharactersListItem$Builder;", "", "<init>", "()V", "comprehend"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Builder {
        public Integer count;
        public Integer page;
    }

    /* JADX INFO: compiled from: ExtractedCharactersListItem.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Laws/sdk/kotlin/services/comprehend/model/ExtractedCharactersListItem$Companion;", "", "<init>", "()V", "comprehend"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(int i2) {
            this();
        }
    }

    public ExtractedCharactersListItem(Builder builder) {
        this.count = builder.count;
        this.page = builder.page;
    }

    public static ExtractedCharactersListItem copy$default(ExtractedCharactersListItem x2, Function1 block, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            block = new Function1<Builder, Unit>() { // from class: aws.sdk.kotlin.services.comprehend.model.ExtractedCharactersListItem$copy$1
                @Override // kotlin.jvm.functions.Function1
                public final Unit invoke(ExtractedCharactersListItem.Builder builder) {
                    Intrinsics.checkNotNullParameter(builder, "<this>");
                    return Unit.INSTANCE;
                }
            };
        }
        Intrinsics.checkNotNullParameter(block, "block");
        Intrinsics.checkNotNullParameter(x2, "x");
        Builder builder = new Builder();
        builder.count = x2.count;
        builder.page = x2.page;
        block.invoke(builder);
        return new ExtractedCharactersListItem(builder);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || ExtractedCharactersListItem.class != obj.getClass()) {
            return false;
        }
        ExtractedCharactersListItem extractedCharactersListItem = (ExtractedCharactersListItem) obj;
        return Intrinsics.areEqual(this.count, extractedCharactersListItem.count) && Intrinsics.areEqual(this.page, extractedCharactersListItem.page);
    }

    public final int hashCode() {
        Integer num = this.count;
        int iIntValue = (num != null ? num.intValue() : 0) * 31;
        Integer num2 = this.page;
        return iIntValue + (num2 != null ? num2.intValue() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ExtractedCharactersListItem(");
        StringBuilder sbM = MotionLayout$$ExternalSyntheticOutline0.m(new StringBuilder("count="), this.count, AbstractJsonLexerKt.COMMA, sb, "page=");
        sbM.append(this.page);
        sb.append(sbM.toString());
        sb.append(CrashDetailKeys.CLOSED_PARENTHESIS);
        return sb.toString();
    }
}

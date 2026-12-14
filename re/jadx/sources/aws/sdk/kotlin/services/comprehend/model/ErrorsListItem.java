package aws.sdk.kotlin.services.comprehend.model;

import androidx.media3.common.util.Util$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* JADX INFO: compiled from: ErrorsListItem.kt */
/* JADX INFO: loaded from: classes22.dex */
public final class ErrorsListItem {
    public static final Companion Companion = new Companion(0);
    public final PageBasedErrorCode errorCode;
    public final String errorMessage;
    public final Integer page;

    /* JADX INFO: compiled from: ErrorsListItem.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0011¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Laws/sdk/kotlin/services/comprehend/model/ErrorsListItem$Builder;", "", "<init>", "()V", "comprehend"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Builder {
        public PageBasedErrorCode errorCode;
        public String errorMessage;
        public Integer page;
    }

    /* JADX INFO: compiled from: ErrorsListItem.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Laws/sdk/kotlin/services/comprehend/model/ErrorsListItem$Companion;", "", "<init>", "()V", "comprehend"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(int i2) {
            this();
        }
    }

    public ErrorsListItem(Builder builder) {
        this.errorCode = builder.errorCode;
        this.errorMessage = builder.errorMessage;
        this.page = builder.page;
    }

    public static ErrorsListItem copy$default(ErrorsListItem x2, Function1 block, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            block = new Function1<Builder, Unit>() { // from class: aws.sdk.kotlin.services.comprehend.model.ErrorsListItem$copy$1
                @Override // kotlin.jvm.functions.Function1
                public final Unit invoke(ErrorsListItem.Builder builder) {
                    Intrinsics.checkNotNullParameter(builder, "<this>");
                    return Unit.INSTANCE;
                }
            };
        }
        Intrinsics.checkNotNullParameter(block, "block");
        Intrinsics.checkNotNullParameter(x2, "x");
        Builder builder = new Builder();
        builder.errorCode = x2.errorCode;
        builder.errorMessage = x2.errorMessage;
        builder.page = x2.page;
        block.invoke(builder);
        return new ErrorsListItem(builder);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || ErrorsListItem.class != obj.getClass()) {
            return false;
        }
        ErrorsListItem errorsListItem = (ErrorsListItem) obj;
        return Intrinsics.areEqual(this.errorCode, errorsListItem.errorCode) && Intrinsics.areEqual(this.errorMessage, errorsListItem.errorMessage) && Intrinsics.areEqual(this.page, errorsListItem.page);
    }

    public final int hashCode() {
        PageBasedErrorCode pageBasedErrorCode = this.errorCode;
        int iHashCode = (pageBasedErrorCode != null ? pageBasedErrorCode.hashCode() : 0) * 31;
        String str = this.errorMessage;
        int iHashCode2 = (iHashCode + (str != null ? str.hashCode() : 0)) * 31;
        Integer num = this.page;
        return iHashCode2 + (num != null ? num.intValue() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ErrorsListItem(");
        sb.append("errorCode=" + this.errorCode + AbstractJsonLexerKt.COMMA);
        StringBuilder sbM = Util$$ExternalSyntheticOutline0.m(new StringBuilder("errorMessage="), this.errorMessage, AbstractJsonLexerKt.COMMA, sb, "page=");
        sbM.append(this.page);
        sb.append(sbM.toString());
        sb.append(CrashDetailKeys.CLOSED_PARENTHESIS);
        return sb.toString();
    }
}

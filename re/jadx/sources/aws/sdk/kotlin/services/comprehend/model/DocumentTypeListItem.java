package aws.sdk.kotlin.services.comprehend.model;

import androidx.constraintlayout.motion.widget.MotionLayout$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* JADX INFO: compiled from: DocumentTypeListItem.kt */
/* JADX INFO: loaded from: classes22.dex */
public final class DocumentTypeListItem {
    public static final Companion Companion = new Companion(0);
    public final Integer page;
    public final DocumentType type;

    /* JADX INFO: compiled from: DocumentTypeListItem.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0011¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Laws/sdk/kotlin/services/comprehend/model/DocumentTypeListItem$Builder;", "", "<init>", "()V", "comprehend"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Builder {
        public Integer page;
        public DocumentType type;
    }

    /* JADX INFO: compiled from: DocumentTypeListItem.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Laws/sdk/kotlin/services/comprehend/model/DocumentTypeListItem$Companion;", "", "<init>", "()V", "comprehend"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(int i2) {
            this();
        }
    }

    public DocumentTypeListItem(Builder builder) {
        this.page = builder.page;
        this.type = builder.type;
    }

    public static DocumentTypeListItem copy$default(DocumentTypeListItem x2, Function1 block, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            block = new Function1<Builder, Unit>() { // from class: aws.sdk.kotlin.services.comprehend.model.DocumentTypeListItem$copy$1
                @Override // kotlin.jvm.functions.Function1
                public final Unit invoke(DocumentTypeListItem.Builder builder) {
                    Intrinsics.checkNotNullParameter(builder, "<this>");
                    return Unit.INSTANCE;
                }
            };
        }
        Intrinsics.checkNotNullParameter(block, "block");
        Intrinsics.checkNotNullParameter(x2, "x");
        Builder builder = new Builder();
        builder.page = x2.page;
        builder.type = x2.type;
        block.invoke(builder);
        return new DocumentTypeListItem(builder);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || DocumentTypeListItem.class != obj.getClass()) {
            return false;
        }
        DocumentTypeListItem documentTypeListItem = (DocumentTypeListItem) obj;
        return Intrinsics.areEqual(this.page, documentTypeListItem.page) && Intrinsics.areEqual(this.type, documentTypeListItem.type);
    }

    public final int hashCode() {
        Integer num = this.page;
        int iIntValue = (num != null ? num.intValue() : 0) * 31;
        DocumentType documentType = this.type;
        return iIntValue + (documentType != null ? documentType.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("DocumentTypeListItem(");
        StringBuilder sbM = MotionLayout$$ExternalSyntheticOutline0.m(new StringBuilder("page="), this.page, AbstractJsonLexerKt.COMMA, sb, "type=");
        sbM.append(this.type);
        sb.append(sbM.toString());
        sb.append(CrashDetailKeys.CLOSED_PARENTHESIS);
        return sb.toString();
    }
}

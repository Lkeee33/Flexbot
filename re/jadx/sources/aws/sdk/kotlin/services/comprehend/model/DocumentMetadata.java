package aws.sdk.kotlin.services.comprehend.model;

import androidx.compose.runtime.ProduceFrameSignal$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* JADX INFO: compiled from: DocumentMetadata.kt */
/* JADX INFO: loaded from: classes22.dex */
public final class DocumentMetadata {
    public static final Companion Companion = new Companion(0);
    public final ArrayList extractedCharacters;
    public final Integer pages;

    /* JADX INFO: compiled from: DocumentMetadata.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0011¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Laws/sdk/kotlin/services/comprehend/model/DocumentMetadata$Builder;", "", "<init>", "()V", "comprehend"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Builder {
        public ArrayList extractedCharacters;
        public Integer pages;
    }

    /* JADX INFO: compiled from: DocumentMetadata.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Laws/sdk/kotlin/services/comprehend/model/DocumentMetadata$Companion;", "", "<init>", "()V", "comprehend"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(int i2) {
            this();
        }
    }

    public DocumentMetadata(Builder builder) {
        this.extractedCharacters = builder.extractedCharacters;
        this.pages = builder.pages;
    }

    public static DocumentMetadata copy$default(DocumentMetadata x2, Function1 block, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            block = new Function1<Builder, Unit>() { // from class: aws.sdk.kotlin.services.comprehend.model.DocumentMetadata$copy$1
                @Override // kotlin.jvm.functions.Function1
                public final Unit invoke(DocumentMetadata.Builder builder) {
                    Intrinsics.checkNotNullParameter(builder, "<this>");
                    return Unit.INSTANCE;
                }
            };
        }
        Intrinsics.checkNotNullParameter(block, "block");
        Intrinsics.checkNotNullParameter(x2, "x");
        Builder builder = new Builder();
        builder.extractedCharacters = x2.extractedCharacters;
        builder.pages = x2.pages;
        block.invoke(builder);
        return new DocumentMetadata(builder);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || DocumentMetadata.class != obj.getClass()) {
            return false;
        }
        DocumentMetadata documentMetadata = (DocumentMetadata) obj;
        return Intrinsics.areEqual(this.extractedCharacters, documentMetadata.extractedCharacters) && Intrinsics.areEqual(this.pages, documentMetadata.pages);
    }

    public final int hashCode() {
        ArrayList arrayList = this.extractedCharacters;
        int iHashCode = (arrayList != null ? arrayList.hashCode() : 0) * 31;
        Integer num = this.pages;
        return iHashCode + (num != null ? num.intValue() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("DocumentMetadata(");
        StringBuilder sbM = ProduceFrameSignal$$ExternalSyntheticOutline0.m(new StringBuilder("extractedCharacters="), this.extractedCharacters, AbstractJsonLexerKt.COMMA, sb, "pages=");
        sbM.append(this.pages);
        sb.append(sbM.toString());
        sb.append(CrashDetailKeys.CLOSED_PARENTHESIS);
        return sb.toString();
    }
}

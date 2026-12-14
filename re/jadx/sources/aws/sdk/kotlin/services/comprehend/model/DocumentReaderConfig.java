package aws.sdk.kotlin.services.comprehend.model;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* JADX INFO: compiled from: DocumentReaderConfig.kt */
/* JADX INFO: loaded from: classes22.dex */
public final class DocumentReaderConfig {
    public static final Companion Companion = new Companion(0);
    public final DocumentReadAction documentReadAction;
    public final DocumentReadMode documentReadMode;
    public final ArrayList featureTypes;

    /* JADX INFO: compiled from: DocumentReaderConfig.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0011¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Laws/sdk/kotlin/services/comprehend/model/DocumentReaderConfig$Builder;", "", "<init>", "()V", "comprehend"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Builder {
        public DocumentReadAction documentReadAction;
        public DocumentReadMode documentReadMode;
        public ArrayList featureTypes;
    }

    /* JADX INFO: compiled from: DocumentReaderConfig.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Laws/sdk/kotlin/services/comprehend/model/DocumentReaderConfig$Companion;", "", "<init>", "()V", "comprehend"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(int i2) {
            this();
        }
    }

    public DocumentReaderConfig(Builder builder) {
        DocumentReadAction documentReadAction = builder.documentReadAction;
        if (documentReadAction == null) {
            throw new IllegalArgumentException("A non-null value must be provided for documentReadAction");
        }
        this.documentReadAction = documentReadAction;
        this.documentReadMode = builder.documentReadMode;
        this.featureTypes = builder.featureTypes;
    }

    public static DocumentReaderConfig copy$default(DocumentReaderConfig x2, Function1 block, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            block = new Function1<Builder, Unit>() { // from class: aws.sdk.kotlin.services.comprehend.model.DocumentReaderConfig$copy$1
                @Override // kotlin.jvm.functions.Function1
                public final Unit invoke(DocumentReaderConfig.Builder builder) {
                    Intrinsics.checkNotNullParameter(builder, "<this>");
                    return Unit.INSTANCE;
                }
            };
        }
        Intrinsics.checkNotNullParameter(block, "block");
        Intrinsics.checkNotNullParameter(x2, "x");
        Builder builder = new Builder();
        builder.documentReadAction = x2.documentReadAction;
        builder.documentReadMode = x2.documentReadMode;
        builder.featureTypes = x2.featureTypes;
        block.invoke(builder);
        return new DocumentReaderConfig(builder);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || DocumentReaderConfig.class != obj.getClass()) {
            return false;
        }
        DocumentReaderConfig documentReaderConfig = (DocumentReaderConfig) obj;
        return Intrinsics.areEqual(this.documentReadAction, documentReaderConfig.documentReadAction) && Intrinsics.areEqual(this.documentReadMode, documentReaderConfig.documentReadMode) && Intrinsics.areEqual(this.featureTypes, documentReaderConfig.featureTypes);
    }

    public final int hashCode() {
        int iHashCode = this.documentReadAction.hashCode() * 31;
        DocumentReadMode documentReadMode = this.documentReadMode;
        int iHashCode2 = (iHashCode + (documentReadMode != null ? documentReadMode.hashCode() : 0)) * 31;
        ArrayList arrayList = this.featureTypes;
        return iHashCode2 + (arrayList != null ? arrayList.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("DocumentReaderConfig(");
        sb.append("documentReadAction=" + this.documentReadAction + AbstractJsonLexerKt.COMMA);
        sb.append("documentReadMode=" + this.documentReadMode + AbstractJsonLexerKt.COMMA);
        return DocumentReaderConfig$$ExternalSyntheticOutline0.m(new StringBuilder("featureTypes="), this.featureTypes, sb, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}

package aws.sdk.kotlin.services.textract.model;

import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* JADX INFO: compiled from: AnalyzeDocumentRequest.kt */
/* JADX INFO: loaded from: classes22.dex */
public final class AnalyzeDocumentRequest {
    public static final Companion Companion = new Companion(0);
    public final Document document;
    public final ArrayList featureTypes;

    /* JADX INFO: compiled from: AnalyzeDocumentRequest.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0011¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Laws/sdk/kotlin/services/textract/model/AnalyzeDocumentRequest$Builder;", "", "<init>", "()V", "textract"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Builder {
        public Document document;
        public ArrayList featureTypes;
    }

    /* JADX INFO: compiled from: AnalyzeDocumentRequest.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Laws/sdk/kotlin/services/textract/model/AnalyzeDocumentRequest$Companion;", "", "<init>", "()V", "textract"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(int i2) {
            this();
        }
    }

    public AnalyzeDocumentRequest(Builder builder) {
        this.document = builder.document;
        this.featureTypes = builder.featureTypes;
    }

    public static AnalyzeDocumentRequest copy$default(AnalyzeDocumentRequest x2, Function1 block, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            block = new Function1<Builder, Unit>() { // from class: aws.sdk.kotlin.services.textract.model.AnalyzeDocumentRequest$copy$1
                @Override // kotlin.jvm.functions.Function1
                public final Unit invoke(AnalyzeDocumentRequest.Builder builder) {
                    Intrinsics.checkNotNullParameter(builder, "<this>");
                    return Unit.INSTANCE;
                }
            };
        }
        Intrinsics.checkNotNullParameter(block, "block");
        Intrinsics.checkNotNullParameter(x2, "x");
        Builder builder = new Builder();
        x2.getClass();
        builder.document = x2.document;
        builder.featureTypes = x2.featureTypes;
        block.invoke(builder);
        return new AnalyzeDocumentRequest(builder);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || AnalyzeDocumentRequest.class != obj.getClass()) {
            return false;
        }
        AnalyzeDocumentRequest analyzeDocumentRequest = (AnalyzeDocumentRequest) obj;
        return Intrinsics.areEqual((Object) null, (Object) null) && Intrinsics.areEqual(this.document, analyzeDocumentRequest.document) && Intrinsics.areEqual(this.featureTypes, analyzeDocumentRequest.featureTypes) && Intrinsics.areEqual((Object) null, (Object) null) && Intrinsics.areEqual((Object) null, (Object) null);
    }

    public final int hashCode() {
        Document document = this.document;
        int iHashCode = (document != null ? document.hashCode() : 0) * 31;
        ArrayList arrayList = this.featureTypes;
        return (iHashCode + (arrayList != null ? arrayList.hashCode() : 0)) * 961;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("AnalyzeDocumentRequest(adaptersConfig=null,");
        sb.append("document=" + this.document + AbstractJsonLexerKt.COMMA);
        sb.append("featureTypes=" + this.featureTypes + AbstractJsonLexerKt.COMMA);
        sb.append("humanLoopConfig=null,queriesConfig=null)");
        return sb.toString();
    }
}

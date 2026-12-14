package aws.sdk.kotlin.services.comprehend.model;

import androidx.compose.runtime.ProduceFrameSignal$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.caverock.androidsvg.SVGParser$$ExternalSyntheticOutline0;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* JADX INFO: compiled from: ListDocumentClassifierSummariesResponse.kt */
/* JADX INFO: loaded from: classes22.dex */
public final class ListDocumentClassifierSummariesResponse {
    public static final Companion Companion = new Companion(0);
    public final ArrayList documentClassifierSummariesList;
    public final String nextToken;

    /* JADX INFO: compiled from: ListDocumentClassifierSummariesResponse.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0011¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Laws/sdk/kotlin/services/comprehend/model/ListDocumentClassifierSummariesResponse$Builder;", "", "<init>", "()V", "comprehend"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Builder {
        public ArrayList documentClassifierSummariesList;
        public String nextToken;
    }

    /* JADX INFO: compiled from: ListDocumentClassifierSummariesResponse.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Laws/sdk/kotlin/services/comprehend/model/ListDocumentClassifierSummariesResponse$Companion;", "", "<init>", "()V", "comprehend"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(int i2) {
            this();
        }
    }

    public ListDocumentClassifierSummariesResponse(Builder builder) {
        this.documentClassifierSummariesList = builder.documentClassifierSummariesList;
        this.nextToken = builder.nextToken;
    }

    public static ListDocumentClassifierSummariesResponse copy$default(ListDocumentClassifierSummariesResponse x2, Function1 block, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            block = new Function1<Builder, Unit>() { // from class: aws.sdk.kotlin.services.comprehend.model.ListDocumentClassifierSummariesResponse$copy$1
                @Override // kotlin.jvm.functions.Function1
                public final Unit invoke(ListDocumentClassifierSummariesResponse.Builder builder) {
                    Intrinsics.checkNotNullParameter(builder, "<this>");
                    return Unit.INSTANCE;
                }
            };
        }
        Intrinsics.checkNotNullParameter(block, "block");
        Intrinsics.checkNotNullParameter(x2, "x");
        Builder builder = new Builder();
        builder.documentClassifierSummariesList = x2.documentClassifierSummariesList;
        builder.nextToken = x2.nextToken;
        block.invoke(builder);
        return new ListDocumentClassifierSummariesResponse(builder);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || ListDocumentClassifierSummariesResponse.class != obj.getClass()) {
            return false;
        }
        ListDocumentClassifierSummariesResponse listDocumentClassifierSummariesResponse = (ListDocumentClassifierSummariesResponse) obj;
        return Intrinsics.areEqual(this.documentClassifierSummariesList, listDocumentClassifierSummariesResponse.documentClassifierSummariesList) && Intrinsics.areEqual(this.nextToken, listDocumentClassifierSummariesResponse.nextToken);
    }

    public final int hashCode() {
        ArrayList arrayList = this.documentClassifierSummariesList;
        int iHashCode = (arrayList != null ? arrayList.hashCode() : 0) * 31;
        String str = this.nextToken;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ListDocumentClassifierSummariesResponse(");
        return SVGParser$$ExternalSyntheticOutline0.m(ProduceFrameSignal$$ExternalSyntheticOutline0.m(new StringBuilder("documentClassifierSummariesList="), this.documentClassifierSummariesList, AbstractJsonLexerKt.COMMA, sb, "nextToken="), this.nextToken, sb, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}

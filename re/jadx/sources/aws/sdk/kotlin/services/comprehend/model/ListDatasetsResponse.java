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

/* JADX INFO: compiled from: ListDatasetsResponse.kt */
/* JADX INFO: loaded from: classes22.dex */
public final class ListDatasetsResponse {
    public static final Companion Companion = new Companion(0);
    public final ArrayList datasetPropertiesList;
    public final String nextToken;

    /* JADX INFO: compiled from: ListDatasetsResponse.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0011¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Laws/sdk/kotlin/services/comprehend/model/ListDatasetsResponse$Builder;", "", "<init>", "()V", "comprehend"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Builder {
        public ArrayList datasetPropertiesList;
        public String nextToken;
    }

    /* JADX INFO: compiled from: ListDatasetsResponse.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Laws/sdk/kotlin/services/comprehend/model/ListDatasetsResponse$Companion;", "", "<init>", "()V", "comprehend"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(int i2) {
            this();
        }
    }

    public ListDatasetsResponse(Builder builder) {
        this.datasetPropertiesList = builder.datasetPropertiesList;
        this.nextToken = builder.nextToken;
    }

    public static ListDatasetsResponse copy$default(ListDatasetsResponse x2, Function1 block, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            block = new Function1<Builder, Unit>() { // from class: aws.sdk.kotlin.services.comprehend.model.ListDatasetsResponse$copy$1
                @Override // kotlin.jvm.functions.Function1
                public final Unit invoke(ListDatasetsResponse.Builder builder) {
                    Intrinsics.checkNotNullParameter(builder, "<this>");
                    return Unit.INSTANCE;
                }
            };
        }
        Intrinsics.checkNotNullParameter(block, "block");
        Intrinsics.checkNotNullParameter(x2, "x");
        Builder builder = new Builder();
        builder.datasetPropertiesList = x2.datasetPropertiesList;
        builder.nextToken = x2.nextToken;
        block.invoke(builder);
        return new ListDatasetsResponse(builder);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || ListDatasetsResponse.class != obj.getClass()) {
            return false;
        }
        ListDatasetsResponse listDatasetsResponse = (ListDatasetsResponse) obj;
        return Intrinsics.areEqual(this.datasetPropertiesList, listDatasetsResponse.datasetPropertiesList) && Intrinsics.areEqual(this.nextToken, listDatasetsResponse.nextToken);
    }

    public final int hashCode() {
        ArrayList arrayList = this.datasetPropertiesList;
        int iHashCode = (arrayList != null ? arrayList.hashCode() : 0) * 31;
        String str = this.nextToken;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ListDatasetsResponse(");
        return SVGParser$$ExternalSyntheticOutline0.m(ProduceFrameSignal$$ExternalSyntheticOutline0.m(new StringBuilder("datasetPropertiesList="), this.datasetPropertiesList, AbstractJsonLexerKt.COMMA, sb, "nextToken="), this.nextToken, sb, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}

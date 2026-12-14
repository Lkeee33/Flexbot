package aws.sdk.kotlin.services.translate.model;

import androidx.media3.common.util.Util$$ExternalSyntheticOutline0;
import aws.sdk.kotlin.services.comprehend.model.DocumentReaderConfig$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* JADX INFO: compiled from: ListParallelDataResponse.kt */
/* JADX INFO: loaded from: classes22.dex */
public final class ListParallelDataResponse {
    public static final Companion Companion = new Companion(0);
    public final String nextToken;
    public final ArrayList parallelDataPropertiesList;

    /* JADX INFO: compiled from: ListParallelDataResponse.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0011¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Laws/sdk/kotlin/services/translate/model/ListParallelDataResponse$Builder;", "", "<init>", "()V", "translate"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Builder {
        public String nextToken;
        public ArrayList parallelDataPropertiesList;
    }

    /* JADX INFO: compiled from: ListParallelDataResponse.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Laws/sdk/kotlin/services/translate/model/ListParallelDataResponse$Companion;", "", "<init>", "()V", "translate"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(int i2) {
            this();
        }
    }

    public ListParallelDataResponse(Builder builder) {
        this.nextToken = builder.nextToken;
        this.parallelDataPropertiesList = builder.parallelDataPropertiesList;
    }

    public static ListParallelDataResponse copy$default(ListParallelDataResponse x2, Function1 block, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            block = new Function1<Builder, Unit>() { // from class: aws.sdk.kotlin.services.translate.model.ListParallelDataResponse$copy$1
                @Override // kotlin.jvm.functions.Function1
                public final Unit invoke(ListParallelDataResponse.Builder builder) {
                    Intrinsics.checkNotNullParameter(builder, "<this>");
                    return Unit.INSTANCE;
                }
            };
        }
        Intrinsics.checkNotNullParameter(block, "block");
        Intrinsics.checkNotNullParameter(x2, "x");
        Builder builder = new Builder();
        builder.nextToken = x2.nextToken;
        builder.parallelDataPropertiesList = x2.parallelDataPropertiesList;
        block.invoke(builder);
        return new ListParallelDataResponse(builder);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || ListParallelDataResponse.class != obj.getClass()) {
            return false;
        }
        ListParallelDataResponse listParallelDataResponse = (ListParallelDataResponse) obj;
        return Intrinsics.areEqual(this.nextToken, listParallelDataResponse.nextToken) && Intrinsics.areEqual(this.parallelDataPropertiesList, listParallelDataResponse.parallelDataPropertiesList);
    }

    public final int hashCode() {
        String str = this.nextToken;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        ArrayList arrayList = this.parallelDataPropertiesList;
        return iHashCode + (arrayList != null ? arrayList.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ListParallelDataResponse(");
        return DocumentReaderConfig$$ExternalSyntheticOutline0.m(Util$$ExternalSyntheticOutline0.m(new StringBuilder("nextToken="), this.nextToken, AbstractJsonLexerKt.COMMA, sb, "parallelDataPropertiesList="), this.parallelDataPropertiesList, sb, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}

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

/* JADX INFO: compiled from: ListTextTranslationJobsResponse.kt */
/* JADX INFO: loaded from: classes22.dex */
public final class ListTextTranslationJobsResponse {
    public static final Companion Companion = new Companion(0);
    public final String nextToken;
    public final ArrayList textTranslationJobPropertiesList;

    /* JADX INFO: compiled from: ListTextTranslationJobsResponse.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0011¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Laws/sdk/kotlin/services/translate/model/ListTextTranslationJobsResponse$Builder;", "", "<init>", "()V", "translate"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Builder {
        public String nextToken;
        public ArrayList textTranslationJobPropertiesList;
    }

    /* JADX INFO: compiled from: ListTextTranslationJobsResponse.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Laws/sdk/kotlin/services/translate/model/ListTextTranslationJobsResponse$Companion;", "", "<init>", "()V", "translate"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(int i2) {
            this();
        }
    }

    public ListTextTranslationJobsResponse(Builder builder) {
        this.nextToken = builder.nextToken;
        this.textTranslationJobPropertiesList = builder.textTranslationJobPropertiesList;
    }

    public static ListTextTranslationJobsResponse copy$default(ListTextTranslationJobsResponse x2, Function1 block, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            block = new Function1<Builder, Unit>() { // from class: aws.sdk.kotlin.services.translate.model.ListTextTranslationJobsResponse$copy$1
                @Override // kotlin.jvm.functions.Function1
                public final Unit invoke(ListTextTranslationJobsResponse.Builder builder) {
                    Intrinsics.checkNotNullParameter(builder, "<this>");
                    return Unit.INSTANCE;
                }
            };
        }
        Intrinsics.checkNotNullParameter(block, "block");
        Intrinsics.checkNotNullParameter(x2, "x");
        Builder builder = new Builder();
        builder.nextToken = x2.nextToken;
        builder.textTranslationJobPropertiesList = x2.textTranslationJobPropertiesList;
        block.invoke(builder);
        return new ListTextTranslationJobsResponse(builder);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || ListTextTranslationJobsResponse.class != obj.getClass()) {
            return false;
        }
        ListTextTranslationJobsResponse listTextTranslationJobsResponse = (ListTextTranslationJobsResponse) obj;
        return Intrinsics.areEqual(this.nextToken, listTextTranslationJobsResponse.nextToken) && Intrinsics.areEqual(this.textTranslationJobPropertiesList, listTextTranslationJobsResponse.textTranslationJobPropertiesList);
    }

    public final int hashCode() {
        String str = this.nextToken;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        ArrayList arrayList = this.textTranslationJobPropertiesList;
        return iHashCode + (arrayList != null ? arrayList.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ListTextTranslationJobsResponse(");
        return DocumentReaderConfig$$ExternalSyntheticOutline0.m(Util$$ExternalSyntheticOutline0.m(new StringBuilder("nextToken="), this.nextToken, AbstractJsonLexerKt.COMMA, sb, "textTranslationJobPropertiesList="), this.textTranslationJobPropertiesList, sb, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}

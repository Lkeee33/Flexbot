package aws.sdk.kotlin.services.comprehend.model;

import androidx.media3.common.util.Util$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* JADX INFO: compiled from: ListPiiEntitiesDetectionJobsResponse.kt */
/* JADX INFO: loaded from: classes22.dex */
public final class ListPiiEntitiesDetectionJobsResponse {
    public static final Companion Companion = new Companion(0);
    public final String nextToken;
    public final ArrayList piiEntitiesDetectionJobPropertiesList;

    /* JADX INFO: compiled from: ListPiiEntitiesDetectionJobsResponse.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0011¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Laws/sdk/kotlin/services/comprehend/model/ListPiiEntitiesDetectionJobsResponse$Builder;", "", "<init>", "()V", "comprehend"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Builder {
        public String nextToken;
        public ArrayList piiEntitiesDetectionJobPropertiesList;
    }

    /* JADX INFO: compiled from: ListPiiEntitiesDetectionJobsResponse.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Laws/sdk/kotlin/services/comprehend/model/ListPiiEntitiesDetectionJobsResponse$Companion;", "", "<init>", "()V", "comprehend"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(int i2) {
            this();
        }
    }

    public ListPiiEntitiesDetectionJobsResponse(Builder builder) {
        this.nextToken = builder.nextToken;
        this.piiEntitiesDetectionJobPropertiesList = builder.piiEntitiesDetectionJobPropertiesList;
    }

    public static ListPiiEntitiesDetectionJobsResponse copy$default(ListPiiEntitiesDetectionJobsResponse x2, Function1 block, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            block = new Function1<Builder, Unit>() { // from class: aws.sdk.kotlin.services.comprehend.model.ListPiiEntitiesDetectionJobsResponse$copy$1
                @Override // kotlin.jvm.functions.Function1
                public final Unit invoke(ListPiiEntitiesDetectionJobsResponse.Builder builder) {
                    Intrinsics.checkNotNullParameter(builder, "<this>");
                    return Unit.INSTANCE;
                }
            };
        }
        Intrinsics.checkNotNullParameter(block, "block");
        Intrinsics.checkNotNullParameter(x2, "x");
        Builder builder = new Builder();
        builder.nextToken = x2.nextToken;
        builder.piiEntitiesDetectionJobPropertiesList = x2.piiEntitiesDetectionJobPropertiesList;
        block.invoke(builder);
        return new ListPiiEntitiesDetectionJobsResponse(builder);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || ListPiiEntitiesDetectionJobsResponse.class != obj.getClass()) {
            return false;
        }
        ListPiiEntitiesDetectionJobsResponse listPiiEntitiesDetectionJobsResponse = (ListPiiEntitiesDetectionJobsResponse) obj;
        return Intrinsics.areEqual(this.nextToken, listPiiEntitiesDetectionJobsResponse.nextToken) && Intrinsics.areEqual(this.piiEntitiesDetectionJobPropertiesList, listPiiEntitiesDetectionJobsResponse.piiEntitiesDetectionJobPropertiesList);
    }

    public final int hashCode() {
        String str = this.nextToken;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        ArrayList arrayList = this.piiEntitiesDetectionJobPropertiesList;
        return iHashCode + (arrayList != null ? arrayList.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ListPiiEntitiesDetectionJobsResponse(");
        return DocumentReaderConfig$$ExternalSyntheticOutline0.m(Util$$ExternalSyntheticOutline0.m(new StringBuilder("nextToken="), this.nextToken, AbstractJsonLexerKt.COMMA, sb, "piiEntitiesDetectionJobPropertiesList="), this.piiEntitiesDetectionJobPropertiesList, sb, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}

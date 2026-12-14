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

/* JADX INFO: compiled from: ListEntitiesDetectionJobsResponse.kt */
/* JADX INFO: loaded from: classes22.dex */
public final class ListEntitiesDetectionJobsResponse {
    public static final Companion Companion = new Companion(0);
    public final ArrayList entitiesDetectionJobPropertiesList;
    public final String nextToken;

    /* JADX INFO: compiled from: ListEntitiesDetectionJobsResponse.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0011¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Laws/sdk/kotlin/services/comprehend/model/ListEntitiesDetectionJobsResponse$Builder;", "", "<init>", "()V", "comprehend"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Builder {
        public ArrayList entitiesDetectionJobPropertiesList;
        public String nextToken;
    }

    /* JADX INFO: compiled from: ListEntitiesDetectionJobsResponse.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Laws/sdk/kotlin/services/comprehend/model/ListEntitiesDetectionJobsResponse$Companion;", "", "<init>", "()V", "comprehend"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(int i2) {
            this();
        }
    }

    public ListEntitiesDetectionJobsResponse(Builder builder) {
        this.entitiesDetectionJobPropertiesList = builder.entitiesDetectionJobPropertiesList;
        this.nextToken = builder.nextToken;
    }

    public static ListEntitiesDetectionJobsResponse copy$default(ListEntitiesDetectionJobsResponse x2, Function1 block, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            block = new Function1<Builder, Unit>() { // from class: aws.sdk.kotlin.services.comprehend.model.ListEntitiesDetectionJobsResponse$copy$1
                @Override // kotlin.jvm.functions.Function1
                public final Unit invoke(ListEntitiesDetectionJobsResponse.Builder builder) {
                    Intrinsics.checkNotNullParameter(builder, "<this>");
                    return Unit.INSTANCE;
                }
            };
        }
        Intrinsics.checkNotNullParameter(block, "block");
        Intrinsics.checkNotNullParameter(x2, "x");
        Builder builder = new Builder();
        builder.entitiesDetectionJobPropertiesList = x2.entitiesDetectionJobPropertiesList;
        builder.nextToken = x2.nextToken;
        block.invoke(builder);
        return new ListEntitiesDetectionJobsResponse(builder);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || ListEntitiesDetectionJobsResponse.class != obj.getClass()) {
            return false;
        }
        ListEntitiesDetectionJobsResponse listEntitiesDetectionJobsResponse = (ListEntitiesDetectionJobsResponse) obj;
        return Intrinsics.areEqual(this.entitiesDetectionJobPropertiesList, listEntitiesDetectionJobsResponse.entitiesDetectionJobPropertiesList) && Intrinsics.areEqual(this.nextToken, listEntitiesDetectionJobsResponse.nextToken);
    }

    public final int hashCode() {
        ArrayList arrayList = this.entitiesDetectionJobPropertiesList;
        int iHashCode = (arrayList != null ? arrayList.hashCode() : 0) * 31;
        String str = this.nextToken;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ListEntitiesDetectionJobsResponse(");
        return SVGParser$$ExternalSyntheticOutline0.m(ProduceFrameSignal$$ExternalSyntheticOutline0.m(new StringBuilder("entitiesDetectionJobPropertiesList="), this.entitiesDetectionJobPropertiesList, AbstractJsonLexerKt.COMMA, sb, "nextToken="), this.nextToken, sb, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}

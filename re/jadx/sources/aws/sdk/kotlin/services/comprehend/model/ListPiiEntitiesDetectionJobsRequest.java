package aws.sdk.kotlin.services.comprehend.model;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ListPiiEntitiesDetectionJobsRequest.kt */
/* JADX INFO: loaded from: classes22.dex */
public final class ListPiiEntitiesDetectionJobsRequest {
    public static final Companion Companion = new Companion(0);

    /* JADX INFO: compiled from: ListPiiEntitiesDetectionJobsRequest.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0011¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Laws/sdk/kotlin/services/comprehend/model/ListPiiEntitiesDetectionJobsRequest$Builder;", "", "<init>", "()V", "comprehend"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Builder {
    }

    /* JADX INFO: compiled from: ListPiiEntitiesDetectionJobsRequest.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Laws/sdk/kotlin/services/comprehend/model/ListPiiEntitiesDetectionJobsRequest$Companion;", "", "<init>", "()V", "comprehend"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(int i2) {
            this();
        }
    }

    public static ListPiiEntitiesDetectionJobsRequest copy$default(ListPiiEntitiesDetectionJobsRequest x2, Function1 block, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            block = new Function1<Builder, Unit>() { // from class: aws.sdk.kotlin.services.comprehend.model.ListPiiEntitiesDetectionJobsRequest$copy$1
                @Override // kotlin.jvm.functions.Function1
                public final Unit invoke(ListPiiEntitiesDetectionJobsRequest.Builder builder) {
                    Intrinsics.checkNotNullParameter(builder, "<this>");
                    return Unit.INSTANCE;
                }
            };
        }
        Intrinsics.checkNotNullParameter(block, "block");
        Intrinsics.checkNotNullParameter(x2, "x");
        Builder builder = new Builder();
        x2.getClass();
        block.invoke(builder);
        return new ListPiiEntitiesDetectionJobsRequest();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || ListPiiEntitiesDetectionJobsRequest.class != obj.getClass()) {
            return false;
        }
        return Intrinsics.areEqual((Object) null, (Object) null) && Intrinsics.areEqual((Object) null, (Object) null) && Intrinsics.areEqual((Object) null, (Object) null);
    }

    public final int hashCode() {
        return 0;
    }

    public final String toString() {
        return "ListPiiEntitiesDetectionJobsRequest(filter=null,maxResults=null,nextToken=null)";
    }
}

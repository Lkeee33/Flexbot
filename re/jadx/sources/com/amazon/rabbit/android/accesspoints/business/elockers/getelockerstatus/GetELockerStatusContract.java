package com.amazon.rabbit.android.accesspoints.business.elockers.getelockerstatus;

import com.amazon.accesspointdxcore.model.common.enums.PackagePurpose;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: GetELockerStatusContract.kt */
/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\b\u001a\u00020\u0003HÀ\u0003¢\u0006\u0002\b\tJ\u0013\u0010\n\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/amazon/rabbit/android/accesspoints/business/elockers/getelockerstatus/GetELockerStatusContract;", "", "activityType", "Lcom/amazon/accesspointdxcore/model/common/enums/PackagePurpose;", "<init>", "(Lcom/amazon/accesspointdxcore/model/common/enums/PackagePurpose;)V", "getActivityType$RabbitAndroidAccessPoints_release", "()Lcom/amazon/accesspointdxcore/model/common/enums/PackagePurpose;", "component1", "component1$RabbitAndroidAccessPoints_release", "copy", "equals", "", "other", "hashCode", "", "toString", "", "RabbitAndroidAccessPoints_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class GetELockerStatusContract {
    private final PackagePurpose activityType;

    public GetELockerStatusContract(PackagePurpose activityType) {
        Intrinsics.checkNotNullParameter(activityType, "activityType");
        this.activityType = activityType;
    }

    public static /* synthetic */ GetELockerStatusContract copy$default(GetELockerStatusContract getELockerStatusContract, PackagePurpose packagePurpose, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            packagePurpose = getELockerStatusContract.activityType;
        }
        return getELockerStatusContract.copy(packagePurpose);
    }

    /* JADX INFO: renamed from: component1$RabbitAndroidAccessPoints_release, reason: from getter */
    public final PackagePurpose getActivityType() {
        return this.activityType;
    }

    public final GetELockerStatusContract copy(PackagePurpose activityType) {
        Intrinsics.checkNotNullParameter(activityType, "activityType");
        return new GetELockerStatusContract(activityType);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof GetELockerStatusContract) && this.activityType == ((GetELockerStatusContract) other).activityType;
    }

    public final PackagePurpose getActivityType$RabbitAndroidAccessPoints_release() {
        return this.activityType;
    }

    public int hashCode() {
        return this.activityType.hashCode();
    }

    public String toString() {
        return "GetELockerStatusContract(activityType=" + this.activityType + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}

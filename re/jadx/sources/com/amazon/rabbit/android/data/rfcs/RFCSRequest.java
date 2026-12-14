package com.amazon.rabbit.android.data.rfcs;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.business.swa.containers.controllers.ShipperContainerMessagePayload;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RFCSModel.kt */
/* JADX INFO: loaded from: classes3.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0012\u001a\u00020\u0013HÖ\u0081\u0004J\n\u0010\u0014\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/amazon/rabbit/android/data/rfcs/RFCSRequest;", "", ShipperContainerMessagePayload.SERVICE_AREA_ID, "", "Context", "Lcom/amazon/rabbit/android/data/rfcs/Context;", "<init>", "(Ljava/lang/String;Lcom/amazon/rabbit/android/data/rfcs/Context;)V", "getServiceAreaId", "()Ljava/lang/String;", "getContext", "()Lcom/amazon/rabbit/android/data/rfcs/Context;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "RabbitAndroidFramework_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class RFCSRequest {
    public static final int $stable = 0;
    private final Context Context;
    private final String serviceAreaId;

    public RFCSRequest(String serviceAreaId, Context Context) {
        Intrinsics.checkNotNullParameter(serviceAreaId, "serviceAreaId");
        Intrinsics.checkNotNullParameter(Context, "Context");
        this.serviceAreaId = serviceAreaId;
        this.Context = Context;
    }

    public static /* synthetic */ RFCSRequest copy$default(RFCSRequest rFCSRequest, String str, Context context, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = rFCSRequest.serviceAreaId;
        }
        if ((i2 & 2) != 0) {
            context = rFCSRequest.Context;
        }
        return rFCSRequest.copy(str, context);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getServiceAreaId() {
        return this.serviceAreaId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Context getContext() {
        return this.Context;
    }

    public final RFCSRequest copy(String serviceAreaId, Context Context) {
        Intrinsics.checkNotNullParameter(serviceAreaId, "serviceAreaId");
        Intrinsics.checkNotNullParameter(Context, "Context");
        return new RFCSRequest(serviceAreaId, Context);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RFCSRequest)) {
            return false;
        }
        RFCSRequest rFCSRequest = (RFCSRequest) other;
        return Intrinsics.areEqual(this.serviceAreaId, rFCSRequest.serviceAreaId) && Intrinsics.areEqual(this.Context, rFCSRequest.Context);
    }

    public final Context getContext() {
        return this.Context;
    }

    public final String getServiceAreaId() {
        return this.serviceAreaId;
    }

    public int hashCode() {
        return this.Context.hashCode() + (this.serviceAreaId.hashCode() * 31);
    }

    public String toString() {
        return "RFCSRequest(serviceAreaId=" + this.serviceAreaId + ", Context=" + this.Context + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}

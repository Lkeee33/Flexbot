package com.amazon.nebulasdk.gateways.model;

import com.amazon.rabbit.android.presentation.reason.FallbackReasonCode;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FallbackReason.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0010\u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u000fR\u0011\u0010\u0012\u001a\u00020\u00138F¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"Lcom/amazon/nebulasdk/gateways/model/FallbackReason;", "", "location", "Lcom/amazon/nebulasdk/gateways/model/Location;", "fallbackReasonCode", "Lcom/amazon/rabbit/android/presentation/reason/FallbackReasonCode;", "failureReason", "", "<init>", "(Lcom/amazon/nebulasdk/gateways/model/Location;Lcom/amazon/rabbit/android/presentation/reason/FallbackReasonCode;Ljava/lang/String;)V", "getLocation", "()Lcom/amazon/nebulasdk/gateways/model/Location;", "getFallbackReasonCode", "()Lcom/amazon/rabbit/android/presentation/reason/FallbackReasonCode;", "getFailureReason", "()Ljava/lang/String;", "locationId", "getLocationId", "locationType", "Lcom/amazon/nebulasdk/gateways/model/LocationType;", "getLocationType", "()Lcom/amazon/nebulasdk/gateways/model/LocationType;", "NebulaSDKApi_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class FallbackReason {
    private final String failureReason;
    private final FallbackReasonCode fallbackReasonCode;
    private final Location location;

    public FallbackReason(Location location, FallbackReasonCode fallbackReasonCode, String failureReason) {
        Intrinsics.checkNotNullParameter(location, "location");
        Intrinsics.checkNotNullParameter(fallbackReasonCode, "fallbackReasonCode");
        Intrinsics.checkNotNullParameter(failureReason, "failureReason");
        this.location = location;
        this.fallbackReasonCode = fallbackReasonCode;
        this.failureReason = failureReason;
    }

    public final String getFailureReason() {
        return this.failureReason;
    }

    public final FallbackReasonCode getFallbackReasonCode() {
        return this.fallbackReasonCode;
    }

    public final Location getLocation() {
        return this.location;
    }

    public final String getLocationId() {
        return this.location.id;
    }

    public final LocationType getLocationType() {
        return this.location.type;
    }
}

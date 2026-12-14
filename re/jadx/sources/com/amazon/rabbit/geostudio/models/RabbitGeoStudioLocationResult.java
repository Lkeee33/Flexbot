package com.amazon.rabbit.geostudio.models;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RabbitGeoStudioLocation.kt */
/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t¨\u0006\n"}, d2 = {"Lcom/amazon/rabbit/geostudio/models/RabbitGeoStudioLocationResult;", "", "<init>", "()V", "Available", "PermissionDenied", "Unavailable", "Lcom/amazon/rabbit/geostudio/models/RabbitGeoStudioLocationResult$Available;", "Lcom/amazon/rabbit/geostudio/models/RabbitGeoStudioLocationResult$PermissionDenied;", "Lcom/amazon/rabbit/geostudio/models/RabbitGeoStudioLocationResult$Unavailable;", "RabbitGeoStudioIntegrationAndroidSDK_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class RabbitGeoStudioLocationResult {

    /* JADX INFO: compiled from: RabbitGeoStudioLocation.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/amazon/rabbit/geostudio/models/RabbitGeoStudioLocationResult$Available;", "Lcom/amazon/rabbit/geostudio/models/RabbitGeoStudioLocationResult;", "location", "Lcom/amazon/rabbit/geostudio/models/RabbitGeoStudioLocation;", "<init>", "(Lcom/amazon/rabbit/geostudio/models/RabbitGeoStudioLocation;)V", "getLocation", "()Lcom/amazon/rabbit/geostudio/models/RabbitGeoStudioLocation;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitGeoStudioIntegrationAndroidSDK_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Available extends RabbitGeoStudioLocationResult {
        private final RabbitGeoStudioLocation location;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Available(RabbitGeoStudioLocation location) {
            super(null);
            Intrinsics.checkNotNullParameter(location, "location");
            this.location = location;
        }

        public static /* synthetic */ Available copy$default(Available available, RabbitGeoStudioLocation rabbitGeoStudioLocation, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                rabbitGeoStudioLocation = available.location;
            }
            return available.copy(rabbitGeoStudioLocation);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final RabbitGeoStudioLocation getLocation() {
            return this.location;
        }

        public final Available copy(RabbitGeoStudioLocation location) {
            Intrinsics.checkNotNullParameter(location, "location");
            return new Available(location);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Available) && Intrinsics.areEqual(this.location, ((Available) other).location);
        }

        public final RabbitGeoStudioLocation getLocation() {
            return this.location;
        }

        public int hashCode() {
            return this.location.hashCode();
        }

        public String toString() {
            return "Available(location=" + this.location + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: RabbitGeoStudioLocation.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/geostudio/models/RabbitGeoStudioLocationResult$PermissionDenied;", "Lcom/amazon/rabbit/geostudio/models/RabbitGeoStudioLocationResult;", "<init>", "()V", "RabbitGeoStudioIntegrationAndroidSDK_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class PermissionDenied extends RabbitGeoStudioLocationResult {
        public static final PermissionDenied INSTANCE = new PermissionDenied();

        private PermissionDenied() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: RabbitGeoStudioLocation.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/geostudio/models/RabbitGeoStudioLocationResult$Unavailable;", "Lcom/amazon/rabbit/geostudio/models/RabbitGeoStudioLocationResult;", "<init>", "()V", "RabbitGeoStudioIntegrationAndroidSDK_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Unavailable extends RabbitGeoStudioLocationResult {
        public static final Unavailable INSTANCE = new Unavailable();

        private Unavailable() {
            super(null);
        }
    }

    private RabbitGeoStudioLocationResult() {
    }

    public /* synthetic */ RabbitGeoStudioLocationResult(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}

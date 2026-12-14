package com.amazon.nebulasdk.core.services.attributes;

import a.F$$ExternalSyntheticOutline2;
import com.amazon.identity.auth.device.token.j$a$$ExternalSyntheticOutline1;
import com.amazon.nebulasdk.gateways.model.DeviceAttributes;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.switchyard.mads.sdk.MadsConstants;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DeviceAttributesService.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0003\u0002\u0003\u0004\u0082\u0001\u0003\u0005\u0006\u0007¨\u0006\bÀ\u0006\u0003"}, d2 = {"Lcom/amazon/nebulasdk/core/services/attributes/DeviceAttributesListResult;", "", "Found", "NotFound", "Failure", "Lcom/amazon/nebulasdk/core/services/attributes/DeviceAttributesListResult$Failure;", "Lcom/amazon/nebulasdk/core/services/attributes/DeviceAttributesListResult$Found;", "Lcom/amazon/nebulasdk/core/services/attributes/DeviceAttributesListResult$NotFound;", "NebulaSDKApi_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface DeviceAttributesListResult {

    /* JADX INFO: compiled from: DeviceAttributesService.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/amazon/nebulasdk/core/services/attributes/DeviceAttributesListResult$Failure;", "Lcom/amazon/nebulasdk/core/services/attributes/DeviceAttributesListResult;", "cause", "", "<init>", "(Ljava/lang/Throwable;)V", "getCause", "()Ljava/lang/Throwable;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "NebulaSDKApi_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Failure implements DeviceAttributesListResult {
        private final Throwable cause;

        public Failure(Throwable cause) {
            Intrinsics.checkNotNullParameter(cause, "cause");
            this.cause = cause;
        }

        public static /* synthetic */ Failure copy$default(Failure failure, Throwable th, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                th = failure.cause;
            }
            return failure.copy(th);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final Throwable getCause() {
            return this.cause;
        }

        public final Failure copy(Throwable cause) {
            Intrinsics.checkNotNullParameter(cause, "cause");
            return new Failure(cause);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Failure) && Intrinsics.areEqual(this.cause, ((Failure) other).cause);
        }

        public final Throwable getCause() {
            return this.cause;
        }

        public int hashCode() {
            return this.cause.hashCode();
        }

        public String toString() {
            return F$$ExternalSyntheticOutline2.m("Failure(cause=", this.cause, CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    /* JADX INFO: compiled from: DeviceAttributesService.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u0019\u0010\n\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0014\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eHÖ\u0083\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004J\n\u0010\u0011\u001a\u00020\u0012HÖ\u0081\u0004R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/amazon/nebulasdk/core/services/attributes/DeviceAttributesListResult$Found;", "Lcom/amazon/nebulasdk/core/services/attributes/DeviceAttributesListResult;", MadsConstants.JSON_DEVICE_ATTRIBUTES, "", "Lcom/amazon/nebulasdk/gateways/model/DeviceAttributes;", "<init>", "(Ljava/util/List;)V", "getDeviceAttributes", "()Ljava/util/List;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "NebulaSDKApi_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Found implements DeviceAttributesListResult {
        private final List<DeviceAttributes> deviceAttributes;

        public Found(List<DeviceAttributes> deviceAttributes) {
            Intrinsics.checkNotNullParameter(deviceAttributes, "deviceAttributes");
            this.deviceAttributes = deviceAttributes;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Found copy$default(Found found, List list, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                list = found.deviceAttributes;
            }
            return found.copy(list);
        }

        public final List<DeviceAttributes> component1() {
            return this.deviceAttributes;
        }

        public final Found copy(List<DeviceAttributes> deviceAttributes) {
            Intrinsics.checkNotNullParameter(deviceAttributes, "deviceAttributes");
            return new Found(deviceAttributes);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Found) && Intrinsics.areEqual(this.deviceAttributes, ((Found) other).deviceAttributes);
        }

        public final List<DeviceAttributes> getDeviceAttributes() {
            return this.deviceAttributes;
        }

        public int hashCode() {
            return this.deviceAttributes.hashCode();
        }

        public String toString() {
            return j$a$$ExternalSyntheticOutline1.m("Found(deviceAttributes=", CrashDetailKeys.CLOSED_PARENTHESIS, this.deviceAttributes);
        }
    }

    /* JADX INFO: compiled from: DeviceAttributesService.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, d2 = {"Lcom/amazon/nebulasdk/core/services/attributes/DeviceAttributesListResult$NotFound;", "Lcom/amazon/nebulasdk/core/services/attributes/DeviceAttributesListResult;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "NebulaSDKApi_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class NotFound implements DeviceAttributesListResult {
        public static final NotFound INSTANCE = new NotFound();

        private NotFound() {
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof NotFound);
        }

        public int hashCode() {
            return -1275226065;
        }

        public String toString() {
            return "NotFound";
        }
    }
}

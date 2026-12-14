package com.amazon.nebulasdk.operationmanagers;

import a.C0742g$$ExternalSyntheticOutline0;
import a.c$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.accessinformation.sync.SecureAccessSynchronizerImpl;
import com.amazon.rabbit.android.data.cosmos.SecureDeliverySyncManager;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AccessPointOperationModels.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0002\u000e\u000fR\u0014\u0010\u0002\u001a\u0004\u0018\u00010\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0014\u0010\u0006\u001a\u0004\u0018\u00010\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\u0005R\u0014\u0010\b\u001a\u0004\u0018\u00010\tX¦\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u0004\u0018\u00010\tX¦\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u000b\u0082\u0001\u0002\u0010\u0011¨\u0006\u0012À\u0006\u0003"}, d2 = {"Lcom/amazon/nebulasdk/operationmanagers/AccessPointOperationDeviceAttributes;", "", "accessPointLatitude", "", "getAccessPointLatitude", "()Ljava/lang/Double;", "accessPointLongitude", "getAccessPointLongitude", "accessPointType", "", "getAccessPointType", "()Ljava/lang/String;", "vendorName", "getVendorName", SecureAccessSynchronizerImpl.SECURE_ACCESS_SYNC, SecureDeliverySyncManager.SECURE_DELIVERY_SYNC, "Lcom/amazon/nebulasdk/operationmanagers/AccessPointOperationDeviceAttributes$SecureAccess;", "Lcom/amazon/nebulasdk/operationmanagers/AccessPointOperationDeviceAttributes$SecureDelivery;", "NebulaSDKApi_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface AccessPointOperationDeviceAttributes {

    /* JADX INFO: compiled from: AccessPointOperationModels.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000bJ\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000bJ\t\u0010\u0013\u001a\u00020\u0006HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0006HÆ\u0003J<\u0010\u0015\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006HÆ\u0001¢\u0006\u0002\u0010\u0016J\u0014\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aHÖ\u0083\u0004J\n\u0010\u001b\u001a\u00020\u001cHÖ\u0081\u0004J\n\u0010\u001d\u001a\u00020\u0006HÖ\u0081\u0004R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\n\u0010\u000bR\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\r\u0010\u000bR\u0014\u0010\u0005\u001a\u00020\u0006X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0016\u0010\u0007\u001a\u0004\u0018\u00010\u0006X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000f¨\u0006\u001e"}, d2 = {"Lcom/amazon/nebulasdk/operationmanagers/AccessPointOperationDeviceAttributes$SecureAccess;", "Lcom/amazon/nebulasdk/operationmanagers/AccessPointOperationDeviceAttributes;", "accessPointLatitude", "", "accessPointLongitude", "accessPointType", "", "vendorName", "<init>", "(Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/String;Ljava/lang/String;)V", "getAccessPointLatitude", "()Ljava/lang/Double;", "Ljava/lang/Double;", "getAccessPointLongitude", "getAccessPointType", "()Ljava/lang/String;", "getVendorName", "component1", "component2", "component3", "component4", "copy", "(Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/String;Ljava/lang/String;)Lcom/amazon/nebulasdk/operationmanagers/AccessPointOperationDeviceAttributes$SecureAccess;", "equals", "", "other", "", "hashCode", "", "toString", "NebulaSDKApi_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class SecureAccess implements AccessPointOperationDeviceAttributes {
        private final Double accessPointLatitude;
        private final Double accessPointLongitude;
        private final String accessPointType;
        private final String vendorName;

        public SecureAccess(Double d2, Double d3, String accessPointType, String str) {
            Intrinsics.checkNotNullParameter(accessPointType, "accessPointType");
            this.accessPointLatitude = d2;
            this.accessPointLongitude = d3;
            this.accessPointType = accessPointType;
            this.vendorName = str;
        }

        public /* synthetic */ SecureAccess(Double d2, Double d3, String str, String str2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(d2, d3, str, (i2 & 8) != 0 ? null : str2);
        }

        public static /* synthetic */ SecureAccess copy$default(SecureAccess secureAccess, Double d2, Double d3, String str, String str2, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                d2 = secureAccess.accessPointLatitude;
            }
            if ((i2 & 2) != 0) {
                d3 = secureAccess.accessPointLongitude;
            }
            if ((i2 & 4) != 0) {
                str = secureAccess.accessPointType;
            }
            if ((i2 & 8) != 0) {
                str2 = secureAccess.vendorName;
            }
            return secureAccess.copy(d2, d3, str, str2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final Double getAccessPointLatitude() {
            return this.accessPointLatitude;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final Double getAccessPointLongitude() {
            return this.accessPointLongitude;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getAccessPointType() {
            return this.accessPointType;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getVendorName() {
            return this.vendorName;
        }

        public final SecureAccess copy(Double accessPointLatitude, Double accessPointLongitude, String accessPointType, String vendorName) {
            Intrinsics.checkNotNullParameter(accessPointType, "accessPointType");
            return new SecureAccess(accessPointLatitude, accessPointLongitude, accessPointType, vendorName);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof SecureAccess)) {
                return false;
            }
            SecureAccess secureAccess = (SecureAccess) other;
            return Intrinsics.areEqual((Object) this.accessPointLatitude, (Object) secureAccess.accessPointLatitude) && Intrinsics.areEqual((Object) this.accessPointLongitude, (Object) secureAccess.accessPointLongitude) && Intrinsics.areEqual(this.accessPointType, secureAccess.accessPointType) && Intrinsics.areEqual(this.vendorName, secureAccess.vendorName);
        }

        @Override // com.amazon.nebulasdk.operationmanagers.AccessPointOperationDeviceAttributes
        public Double getAccessPointLatitude() {
            return this.accessPointLatitude;
        }

        @Override // com.amazon.nebulasdk.operationmanagers.AccessPointOperationDeviceAttributes
        public Double getAccessPointLongitude() {
            return this.accessPointLongitude;
        }

        @Override // com.amazon.nebulasdk.operationmanagers.AccessPointOperationDeviceAttributes
        public String getAccessPointType() {
            return this.accessPointType;
        }

        @Override // com.amazon.nebulasdk.operationmanagers.AccessPointOperationDeviceAttributes
        public String getVendorName() {
            return this.vendorName;
        }

        public int hashCode() {
            Double d2 = this.accessPointLatitude;
            int iHashCode = (d2 == null ? 0 : d2.hashCode()) * 31;
            Double d3 = this.accessPointLongitude;
            int iM = c$$ExternalSyntheticOutline0.m((iHashCode + (d3 == null ? 0 : d3.hashCode())) * 31, 31, this.accessPointType);
            String str = this.vendorName;
            return iM + (str != null ? str.hashCode() : 0);
        }

        public String toString() {
            Double d2 = this.accessPointLatitude;
            Double d3 = this.accessPointLongitude;
            String str = this.accessPointType;
            String str2 = this.vendorName;
            StringBuilder sb = new StringBuilder("SecureAccess(accessPointLatitude=");
            sb.append(d2);
            sb.append(", accessPointLongitude=");
            sb.append(d3);
            sb.append(", accessPointType=");
            return C0742g$$ExternalSyntheticOutline0.m(sb, str, ", vendorName=", str2, CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    /* JADX INFO: compiled from: AccessPointOperationModels.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014HÖ\u0083\u0004J\n\u0010\u0015\u001a\u00020\u0016HÖ\u0081\u0004J\n\u0010\u0017\u001a\u00020\fHÖ\u0081\u0004R\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0096\u0004¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\u0006\u0010\u0007R\u0018\u0010\t\u001a\u0004\u0018\u00010\u0005X\u0096\u0004¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\n\u0010\u0007R\u0016\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0016\u0010\u000f\u001a\u0004\u0018\u00010\fX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000e¨\u0006\u0018"}, d2 = {"Lcom/amazon/nebulasdk/operationmanagers/AccessPointOperationDeviceAttributes$SecureDelivery;", "Lcom/amazon/nebulasdk/operationmanagers/AccessPointOperationDeviceAttributes;", "<init>", "()V", "accessPointLatitude", "", "getAccessPointLatitude", "()Ljava/lang/Double;", "Ljava/lang/Double;", "accessPointLongitude", "getAccessPointLongitude", "accessPointType", "", "getAccessPointType", "()Ljava/lang/String;", "vendorName", "getVendorName", "equals", "", "other", "", "hashCode", "", "toString", "NebulaSDKApi_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class SecureDelivery implements AccessPointOperationDeviceAttributes {
        public static final SecureDelivery INSTANCE = new SecureDelivery();
        private static final Double accessPointLatitude = null;
        private static final Double accessPointLongitude = null;
        private static final String accessPointType = null;
        private static final String vendorName = null;

        private SecureDelivery() {
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof SecureDelivery);
        }

        @Override // com.amazon.nebulasdk.operationmanagers.AccessPointOperationDeviceAttributes
        public Double getAccessPointLatitude() {
            return accessPointLatitude;
        }

        @Override // com.amazon.nebulasdk.operationmanagers.AccessPointOperationDeviceAttributes
        public Double getAccessPointLongitude() {
            return accessPointLongitude;
        }

        @Override // com.amazon.nebulasdk.operationmanagers.AccessPointOperationDeviceAttributes
        public String getAccessPointType() {
            return accessPointType;
        }

        @Override // com.amazon.nebulasdk.operationmanagers.AccessPointOperationDeviceAttributes
        public String getVendorName() {
            return vendorName;
        }

        public int hashCode() {
            return 513532416;
        }

        public String toString() {
            return SecureDeliverySyncManager.SECURE_DELIVERY_SYNC;
        }
    }

    Double getAccessPointLatitude();

    Double getAccessPointLongitude();

    String getAccessPointType();

    String getVendorName();
}

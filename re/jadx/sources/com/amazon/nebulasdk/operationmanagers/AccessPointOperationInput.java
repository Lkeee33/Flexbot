package com.amazon.nebulasdk.operationmanagers;

import a.G$$ExternalSyntheticOutline0;
import a.c$$ExternalSyntheticOutline0;
import com.amazon.nebulasdk.gateways.online.GatewayServiceSyncManager;
import com.amazon.rabbit.android.accessinformation.sync.SecureAccessSynchronizerImpl;
import com.amazon.rabbit.android.data.cosmos.SecureDeliverySyncManager;
import com.amazon.rabbit.android.data.deg.PlaceEnrichmentDaoImpl;
import com.amazon.rabbit.android.keyforbusiness.lockbox.common.HandleDeliveryExceptionTask;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.texmexconfig.models.Constants;
import defpackage.GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import defpackage.MetricSchema$$ExternalSyntheticOutline3;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AccessPointOperationModels.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0002\u0012\u0013R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0014\u0010\u0006\u001a\u0004\u0018\u00010\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\u0005R\u0014\u0010\b\u001a\u0004\u0018\u00010\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\u0005R\u0014\u0010\n\u001a\u0004\u0018\u00010\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\u0005R\u0012\u0010\f\u001a\u00020\rX¦\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0010\u001a\u0004\u0018\u00010\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0005\u0082\u0001\u0002\u0014\u0015¨\u0006\u0016À\u0006\u0003"}, d2 = {"Lcom/amazon/nebulasdk/operationmanagers/AccessPointOperationInput;", "", HandleDeliveryExceptionTask.KEY_ACCESS_POINT_ID, "", "getAccessPointId", "()Ljava/lang/String;", "actionUuid", "getActionUuid", PlaceEnrichmentDaoImpl.COL_PLACE_ID, "getPlaceId", "unitNumber", "getUnitNumber", Constants.TEXMEX_ENDPOINT_KEY_PREFIX, "Lcom/amazon/nebulasdk/gateways/online/GatewayServiceSyncManager$GatewayServiceEndpoint;", "getEndpoint", "()Lcom/amazon/nebulasdk/gateways/online/GatewayServiceSyncManager$GatewayServiceEndpoint;", "stopId", "getStopId", SecureAccessSynchronizerImpl.SECURE_ACCESS_SYNC, SecureDeliverySyncManager.SECURE_DELIVERY_SYNC, "Lcom/amazon/nebulasdk/operationmanagers/AccessPointOperationInput$SecureAccess;", "Lcom/amazon/nebulasdk/operationmanagers/AccessPointOperationInput$SecureDelivery;", "NebulaSDKApi_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface AccessPointOperationInput {

    /* JADX INFO: compiled from: AccessPointOperationModels.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BQ\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0003HÆ\u0003JW\u0010\u001f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0014\u0010 \u001a\u00020!2\b\u0010\"\u001a\u0004\u0018\u00010#HÖ\u0083\u0004J\n\u0010$\u001a\u00020%HÖ\u0081\u0004J\n\u0010&\u001a\u00020\u0003HÖ\u0081\u0004R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0014\u0010\u0004\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0014\u0010\u0005\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\rR\u0016\u0010\u0006\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\rR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\rR\u0016\u0010\b\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\rR\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\rR\u0014\u0010\u0014\u001a\u00020\u0015X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017¨\u0006'"}, d2 = {"Lcom/amazon/nebulasdk/operationmanagers/AccessPointOperationInput$SecureAccess;", "Lcom/amazon/nebulasdk/operationmanagers/AccessPointOperationInput;", HandleDeliveryExceptionTask.KEY_ACCESS_POINT_ID, "", PlaceEnrichmentDaoImpl.COL_PLACE_ID, "actionUuid", "unitNumber", "additionalPlaceId", "stopId", "businessHoursStatus", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getAccessPointId", "()Ljava/lang/String;", "getPlaceId", "getActionUuid", "getUnitNumber", "getAdditionalPlaceId", "getStopId", "getBusinessHoursStatus", Constants.TEXMEX_ENDPOINT_KEY_PREFIX, "Lcom/amazon/nebulasdk/gateways/online/GatewayServiceSyncManager$GatewayServiceEndpoint;", "getEndpoint", "()Lcom/amazon/nebulasdk/gateways/online/GatewayServiceSyncManager$GatewayServiceEndpoint;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", "other", "", "hashCode", "", "toString", "NebulaSDKApi_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class SecureAccess implements AccessPointOperationInput {
        private final String accessPointId;
        private final String actionUuid;
        private final String additionalPlaceId;
        private final String businessHoursStatus;
        private final GatewayServiceSyncManager.GatewayServiceEndpoint endpoint;
        private final String placeId;
        private final String stopId;
        private final String unitNumber;

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public SecureAccess(String accessPointId, String placeId, String actionUuid) {
            this(accessPointId, placeId, actionUuid, null, null, null, null, 120, null);
            Intrinsics.checkNotNullParameter(accessPointId, "accessPointId");
            Intrinsics.checkNotNullParameter(placeId, "placeId");
            Intrinsics.checkNotNullParameter(actionUuid, "actionUuid");
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public SecureAccess(String accessPointId, String placeId, String actionUuid, String str) {
            this(accessPointId, placeId, actionUuid, str, null, null, null, 112, null);
            Intrinsics.checkNotNullParameter(accessPointId, "accessPointId");
            Intrinsics.checkNotNullParameter(placeId, "placeId");
            Intrinsics.checkNotNullParameter(actionUuid, "actionUuid");
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public SecureAccess(String accessPointId, String placeId, String actionUuid, String str, String str2) {
            this(accessPointId, placeId, actionUuid, str, str2, null, null, 96, null);
            Intrinsics.checkNotNullParameter(accessPointId, "accessPointId");
            Intrinsics.checkNotNullParameter(placeId, "placeId");
            Intrinsics.checkNotNullParameter(actionUuid, "actionUuid");
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public SecureAccess(String accessPointId, String placeId, String actionUuid, String str, String str2, String str3) {
            this(accessPointId, placeId, actionUuid, str, str2, str3, null, 64, null);
            Intrinsics.checkNotNullParameter(accessPointId, "accessPointId");
            Intrinsics.checkNotNullParameter(placeId, "placeId");
            Intrinsics.checkNotNullParameter(actionUuid, "actionUuid");
        }

        public SecureAccess(String accessPointId, String placeId, String actionUuid, String str, String str2, String str3, String str4) {
            Intrinsics.checkNotNullParameter(accessPointId, "accessPointId");
            Intrinsics.checkNotNullParameter(placeId, "placeId");
            Intrinsics.checkNotNullParameter(actionUuid, "actionUuid");
            this.accessPointId = accessPointId;
            this.placeId = placeId;
            this.actionUuid = actionUuid;
            this.unitNumber = str;
            this.additionalPlaceId = str2;
            this.stopId = str3;
            this.businessHoursStatus = str4;
            this.endpoint = GatewayServiceSyncManager.GatewayServiceEndpoint.KGS;
        }

        public /* synthetic */ SecureAccess(String str, String str2, String str3, String str4, String str5, String str6, String str7, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, str2, str3, (i2 & 8) != 0 ? null : str4, (i2 & 16) != 0 ? null : str5, (i2 & 32) != 0 ? null : str6, (i2 & 64) != 0 ? null : str7);
        }

        public static /* synthetic */ SecureAccess copy$default(SecureAccess secureAccess, String str, String str2, String str3, String str4, String str5, String str6, String str7, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = secureAccess.accessPointId;
            }
            if ((i2 & 2) != 0) {
                str2 = secureAccess.placeId;
            }
            if ((i2 & 4) != 0) {
                str3 = secureAccess.actionUuid;
            }
            if ((i2 & 8) != 0) {
                str4 = secureAccess.unitNumber;
            }
            if ((i2 & 16) != 0) {
                str5 = secureAccess.additionalPlaceId;
            }
            if ((i2 & 32) != 0) {
                str6 = secureAccess.stopId;
            }
            if ((i2 & 64) != 0) {
                str7 = secureAccess.businessHoursStatus;
            }
            String str8 = str6;
            String str9 = str7;
            String str10 = str5;
            String str11 = str3;
            return secureAccess.copy(str, str2, str11, str4, str10, str8, str9);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getAccessPointId() {
            return this.accessPointId;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getPlaceId() {
            return this.placeId;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getActionUuid() {
            return this.actionUuid;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getUnitNumber() {
            return this.unitNumber;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final String getAdditionalPlaceId() {
            return this.additionalPlaceId;
        }

        /* JADX INFO: renamed from: component6, reason: from getter */
        public final String getStopId() {
            return this.stopId;
        }

        /* JADX INFO: renamed from: component7, reason: from getter */
        public final String getBusinessHoursStatus() {
            return this.businessHoursStatus;
        }

        public final SecureAccess copy(String accessPointId, String placeId, String actionUuid, String unitNumber, String additionalPlaceId, String stopId, String businessHoursStatus) {
            Intrinsics.checkNotNullParameter(accessPointId, "accessPointId");
            Intrinsics.checkNotNullParameter(placeId, "placeId");
            Intrinsics.checkNotNullParameter(actionUuid, "actionUuid");
            return new SecureAccess(accessPointId, placeId, actionUuid, unitNumber, additionalPlaceId, stopId, businessHoursStatus);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof SecureAccess)) {
                return false;
            }
            SecureAccess secureAccess = (SecureAccess) other;
            return Intrinsics.areEqual(this.accessPointId, secureAccess.accessPointId) && Intrinsics.areEqual(this.placeId, secureAccess.placeId) && Intrinsics.areEqual(this.actionUuid, secureAccess.actionUuid) && Intrinsics.areEqual(this.unitNumber, secureAccess.unitNumber) && Intrinsics.areEqual(this.additionalPlaceId, secureAccess.additionalPlaceId) && Intrinsics.areEqual(this.stopId, secureAccess.stopId) && Intrinsics.areEqual(this.businessHoursStatus, secureAccess.businessHoursStatus);
        }

        @Override // com.amazon.nebulasdk.operationmanagers.AccessPointOperationInput
        public String getAccessPointId() {
            return this.accessPointId;
        }

        @Override // com.amazon.nebulasdk.operationmanagers.AccessPointOperationInput
        public String getActionUuid() {
            return this.actionUuid;
        }

        public final String getAdditionalPlaceId() {
            return this.additionalPlaceId;
        }

        public final String getBusinessHoursStatus() {
            return this.businessHoursStatus;
        }

        @Override // com.amazon.nebulasdk.operationmanagers.AccessPointOperationInput
        public GatewayServiceSyncManager.GatewayServiceEndpoint getEndpoint() {
            return this.endpoint;
        }

        @Override // com.amazon.nebulasdk.operationmanagers.AccessPointOperationInput
        public String getPlaceId() {
            return this.placeId;
        }

        @Override // com.amazon.nebulasdk.operationmanagers.AccessPointOperationInput
        public String getStopId() {
            return this.stopId;
        }

        @Override // com.amazon.nebulasdk.operationmanagers.AccessPointOperationInput
        public String getUnitNumber() {
            return this.unitNumber;
        }

        public int hashCode() {
            int iM = c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(this.accessPointId.hashCode() * 31, 31, this.placeId), 31, this.actionUuid);
            String str = this.unitNumber;
            int iHashCode = (iM + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.additionalPlaceId;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.stopId;
            int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
            String str4 = this.businessHoursStatus;
            return iHashCode3 + (str4 != null ? str4.hashCode() : 0);
        }

        public String toString() {
            String str = this.accessPointId;
            String str2 = this.placeId;
            String str3 = this.actionUuid;
            String str4 = this.unitNumber;
            String str5 = this.additionalPlaceId;
            String str6 = this.stopId;
            String str7 = this.businessHoursStatus;
            StringBuilder sbM = MetricSchema$$ExternalSyntheticOutline2.m("SecureAccess(accessPointId=", str, ", placeId=", str2, ", actionUuid=");
            MetricSchema$$ExternalSyntheticOutline3.m(sbM, str3, ", unitNumber=", str4, ", additionalPlaceId=");
            MetricSchema$$ExternalSyntheticOutline3.m(sbM, str5, ", stopId=", str6, ", businessHoursStatus=");
            return G$$ExternalSyntheticOutline0.m(sbM, str7, CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    /* JADX INFO: compiled from: AccessPointOperationModels.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019HÖ\u0083\u0004J\n\u0010\u001a\u001a\u00020\u001bHÖ\u0081\u0004J\n\u0010\u001c\u001a\u00020\u0003HÖ\u0081\u0004R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\tX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0016\u0010\f\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u0007R\u0016\u0010\u000e\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0007R\u0016\u0010\u0010\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0007R\u0016\u0010\u0012\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0007¨\u0006\u001d"}, d2 = {"Lcom/amazon/nebulasdk/operationmanagers/AccessPointOperationInput$SecureDelivery;", "Lcom/amazon/nebulasdk/operationmanagers/AccessPointOperationInput;", HandleDeliveryExceptionTask.KEY_ACCESS_POINT_ID, "", "<init>", "(Ljava/lang/String;)V", "getAccessPointId", "()Ljava/lang/String;", Constants.TEXMEX_ENDPOINT_KEY_PREFIX, "Lcom/amazon/nebulasdk/gateways/online/GatewayServiceSyncManager$GatewayServiceEndpoint;", "getEndpoint", "()Lcom/amazon/nebulasdk/gateways/online/GatewayServiceSyncManager$GatewayServiceEndpoint;", "actionUuid", "getActionUuid", PlaceEnrichmentDaoImpl.COL_PLACE_ID, "getPlaceId", "unitNumber", "getUnitNumber", "stopId", "getStopId", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "NebulaSDKApi_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class SecureDelivery implements AccessPointOperationInput {
        private final String accessPointId;
        private final String actionUuid;
        private final GatewayServiceSyncManager.GatewayServiceEndpoint endpoint;
        private final String placeId;
        private final String stopId;
        private final String unitNumber;

        public SecureDelivery(String accessPointId) {
            Intrinsics.checkNotNullParameter(accessPointId, "accessPointId");
            this.accessPointId = accessPointId;
            this.endpoint = GatewayServiceSyncManager.GatewayServiceEndpoint.AGS;
        }

        public static /* synthetic */ SecureDelivery copy$default(SecureDelivery secureDelivery, String str, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = secureDelivery.accessPointId;
            }
            return secureDelivery.copy(str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getAccessPointId() {
            return this.accessPointId;
        }

        public final SecureDelivery copy(String accessPointId) {
            Intrinsics.checkNotNullParameter(accessPointId, "accessPointId");
            return new SecureDelivery(accessPointId);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof SecureDelivery) && Intrinsics.areEqual(this.accessPointId, ((SecureDelivery) other).accessPointId);
        }

        @Override // com.amazon.nebulasdk.operationmanagers.AccessPointOperationInput
        public String getAccessPointId() {
            return this.accessPointId;
        }

        @Override // com.amazon.nebulasdk.operationmanagers.AccessPointOperationInput
        public String getActionUuid() {
            return this.actionUuid;
        }

        @Override // com.amazon.nebulasdk.operationmanagers.AccessPointOperationInput
        public GatewayServiceSyncManager.GatewayServiceEndpoint getEndpoint() {
            return this.endpoint;
        }

        @Override // com.amazon.nebulasdk.operationmanagers.AccessPointOperationInput
        public String getPlaceId() {
            return this.placeId;
        }

        @Override // com.amazon.nebulasdk.operationmanagers.AccessPointOperationInput
        public String getStopId() {
            return this.stopId;
        }

        @Override // com.amazon.nebulasdk.operationmanagers.AccessPointOperationInput
        public String getUnitNumber() {
            return this.unitNumber;
        }

        public int hashCode() {
            return this.accessPointId.hashCode();
        }

        public String toString() {
            return GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0.m("SecureDelivery(accessPointId=", this.accessPointId, CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    String getAccessPointId();

    String getActionUuid();

    GatewayServiceSyncManager.GatewayServiceEndpoint getEndpoint();

    String getPlaceId();

    String getStopId();

    String getUnitNumber();
}

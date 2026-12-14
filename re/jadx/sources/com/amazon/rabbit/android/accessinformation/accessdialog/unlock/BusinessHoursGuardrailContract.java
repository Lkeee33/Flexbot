package com.amazon.rabbit.android.accessinformation.accessdialog.unlock;

import a.B$$ExternalSyntheticOutline0;
import a.D$$ExternalSyntheticOutline1;
import a.F$$ExternalSyntheticOutline0;
import a.F$$ExternalSyntheticOutline3;
import a.G$$ExternalSyntheticOutline0;
import a.c$$ExternalSyntheticOutline0;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline0;
import com.amazon.keygatewayservice.constants.AccessPointType;
import com.amazon.rabbit.android.keyforbusiness.lockbox.common.HandleDeliveryExceptionTask;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.android.presentation.LaunchSecureDeliveryWorkflowStateMachineActivity;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: BusinessHoursGuardrailContract.kt */
/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bp\u0018\u00002\u00020\u0001:\u0002\u0012\u0013R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0012\u0010\u0006\u001a\u00020\u0007X¦\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\tR\u0012\u0010\n\u001a\u00020\u0007X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\tR\u0018\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00070\rX¦\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0010\u001a\u0004\u0018\u00010\u0007X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\t\u0082\u0001\u0002\u0014\u0015¨\u0006\u0016À\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/android/accessinformation/accessdialog/unlock/BusinessHoursGuardrailContract;", "", "accessPointType", "Lcom/amazon/keygatewayservice/constants/AccessPointType;", "getAccessPointType", "()Lcom/amazon/keygatewayservice/constants/AccessPointType;", HandleDeliveryExceptionTask.KEY_ACCESS_POINT_ID, "", "getAccessPointId", "()Ljava/lang/String;", "stopId", "getStopId", LaunchSecureDeliveryWorkflowStateMachineActivity.TR_IDS_EXTRA, "", "getTrIds", "()Ljava/util/List;", HandleDeliveryExceptionTask.KEY_INGRESS_POINT, "getIngressPoint", "ClosedAllDay", "OutsideHours", "Lcom/amazon/rabbit/android/accessinformation/accessdialog/unlock/BusinessHoursGuardrailContract$ClosedAllDay;", "Lcom/amazon/rabbit/android/accessinformation/accessdialog/unlock/BusinessHoursGuardrailContract$OutsideHours;", "RabbitAndroidAccessInformation_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface BusinessHoursGuardrailContract {

    /* JADX INFO: compiled from: BusinessHoursGuardrailContract.kt */
    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00050\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0005HÆ\u0003J\u000f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00050\bHÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0005HÆ\u0003JC\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00050\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0014\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001dHÖ\u0083\u0004J\n\u0010\u001e\u001a\u00020\u001fHÖ\u0081\u0004J\n\u0010 \u001a\u00020\u0005HÖ\u0081\u0004R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0006\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u001a\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00050\bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0016\u0010\t\u001a\u0004\u0018\u00010\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000f¨\u0006!"}, d2 = {"Lcom/amazon/rabbit/android/accessinformation/accessdialog/unlock/BusinessHoursGuardrailContract$ClosedAllDay;", "Lcom/amazon/rabbit/android/accessinformation/accessdialog/unlock/BusinessHoursGuardrailContract;", "accessPointType", "Lcom/amazon/keygatewayservice/constants/AccessPointType;", HandleDeliveryExceptionTask.KEY_ACCESS_POINT_ID, "", "stopId", LaunchSecureDeliveryWorkflowStateMachineActivity.TR_IDS_EXTRA, "", HandleDeliveryExceptionTask.KEY_INGRESS_POINT, "<init>", "(Lcom/amazon/keygatewayservice/constants/AccessPointType;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;)V", "getAccessPointType", "()Lcom/amazon/keygatewayservice/constants/AccessPointType;", "getAccessPointId", "()Ljava/lang/String;", "getStopId", "getTrIds", "()Ljava/util/List;", "getIngressPoint", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "", "hashCode", "", "toString", "RabbitAndroidAccessInformation_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class ClosedAllDay implements BusinessHoursGuardrailContract {
        public static final int $stable = 8;
        private final String accessPointId;
        private final AccessPointType accessPointType;
        private final String ingressPoint;
        private final String stopId;
        private final List<String> trIds;

        public ClosedAllDay(AccessPointType accessPointType, String accessPointId, String stopId, List<String> trIds, String str) {
            Intrinsics.checkNotNullParameter(accessPointType, "accessPointType");
            Intrinsics.checkNotNullParameter(accessPointId, "accessPointId");
            Intrinsics.checkNotNullParameter(stopId, "stopId");
            Intrinsics.checkNotNullParameter(trIds, "trIds");
            this.accessPointType = accessPointType;
            this.accessPointId = accessPointId;
            this.stopId = stopId;
            this.trIds = trIds;
            this.ingressPoint = str;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ ClosedAllDay copy$default(ClosedAllDay closedAllDay, AccessPointType accessPointType, String str, String str2, List list, String str3, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                accessPointType = closedAllDay.accessPointType;
            }
            if ((i2 & 2) != 0) {
                str = closedAllDay.accessPointId;
            }
            if ((i2 & 4) != 0) {
                str2 = closedAllDay.stopId;
            }
            if ((i2 & 8) != 0) {
                list = closedAllDay.trIds;
            }
            if ((i2 & 16) != 0) {
                str3 = closedAllDay.ingressPoint;
            }
            String str4 = str3;
            String str5 = str2;
            return closedAllDay.copy(accessPointType, str, str5, list, str4);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final AccessPointType getAccessPointType() {
            return this.accessPointType;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getAccessPointId() {
            return this.accessPointId;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getStopId() {
            return this.stopId;
        }

        public final List<String> component4() {
            return this.trIds;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final String getIngressPoint() {
            return this.ingressPoint;
        }

        public final ClosedAllDay copy(AccessPointType accessPointType, String accessPointId, String stopId, List<String> trIds, String ingressPoint) {
            Intrinsics.checkNotNullParameter(accessPointType, "accessPointType");
            Intrinsics.checkNotNullParameter(accessPointId, "accessPointId");
            Intrinsics.checkNotNullParameter(stopId, "stopId");
            Intrinsics.checkNotNullParameter(trIds, "trIds");
            return new ClosedAllDay(accessPointType, accessPointId, stopId, trIds, ingressPoint);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ClosedAllDay)) {
                return false;
            }
            ClosedAllDay closedAllDay = (ClosedAllDay) other;
            return this.accessPointType == closedAllDay.accessPointType && Intrinsics.areEqual(this.accessPointId, closedAllDay.accessPointId) && Intrinsics.areEqual(this.stopId, closedAllDay.stopId) && Intrinsics.areEqual(this.trIds, closedAllDay.trIds) && Intrinsics.areEqual(this.ingressPoint, closedAllDay.ingressPoint);
        }

        @Override // com.amazon.rabbit.android.accessinformation.accessdialog.unlock.BusinessHoursGuardrailContract
        public String getAccessPointId() {
            return this.accessPointId;
        }

        @Override // com.amazon.rabbit.android.accessinformation.accessdialog.unlock.BusinessHoursGuardrailContract
        public AccessPointType getAccessPointType() {
            return this.accessPointType;
        }

        @Override // com.amazon.rabbit.android.accessinformation.accessdialog.unlock.BusinessHoursGuardrailContract
        public String getIngressPoint() {
            return this.ingressPoint;
        }

        @Override // com.amazon.rabbit.android.accessinformation.accessdialog.unlock.BusinessHoursGuardrailContract
        public String getStopId() {
            return this.stopId;
        }

        @Override // com.amazon.rabbit.android.accessinformation.accessdialog.unlock.BusinessHoursGuardrailContract
        public List<String> getTrIds() {
            return this.trIds;
        }

        public int hashCode() {
            int iM = B$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(this.accessPointType.hashCode() * 31, 31, this.accessPointId), 31, this.stopId), 31, this.trIds);
            String str = this.ingressPoint;
            return iM + (str == null ? 0 : str.hashCode());
        }

        public String toString() {
            AccessPointType accessPointType = this.accessPointType;
            String str = this.accessPointId;
            String str2 = this.stopId;
            List<String> list = this.trIds;
            String str3 = this.ingressPoint;
            StringBuilder sb = new StringBuilder("ClosedAllDay(accessPointType=");
            sb.append(accessPointType);
            sb.append(", accessPointId=");
            sb.append(str);
            sb.append(", stopId=");
            D$$ExternalSyntheticOutline1.m(str2, ", trIds=", ", ingressPoint=", sb, list);
            return G$$ExternalSyntheticOutline0.m(sb, str3, CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    /* JADX INFO: compiled from: BusinessHoursGuardrailContract.kt */
    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0017\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001BG\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00050\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0005HÆ\u0003J\u000f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00050\bHÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010\u001f\u001a\u00020\u000bHÆ\u0003J\t\u0010 \u001a\u00020\u000bHÆ\u0003JW\u0010!\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00050\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\u000bHÆ\u0001J\u0014\u0010\"\u001a\u00020#2\b\u0010$\u001a\u0004\u0018\u00010%HÖ\u0083\u0004J\n\u0010&\u001a\u00020\u000bHÖ\u0081\u0004J\n\u0010'\u001a\u00020\u0005HÖ\u0081\u0004R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0006\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012R\u001a\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00050\bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0016\u0010\t\u001a\u0004\u0018\u00010\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0012R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\f\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0018¨\u0006("}, d2 = {"Lcom/amazon/rabbit/android/accessinformation/accessdialog/unlock/BusinessHoursGuardrailContract$OutsideHours;", "Lcom/amazon/rabbit/android/accessinformation/accessdialog/unlock/BusinessHoursGuardrailContract;", "accessPointType", "Lcom/amazon/keygatewayservice/constants/AccessPointType;", HandleDeliveryExceptionTask.KEY_ACCESS_POINT_ID, "", "stopId", LaunchSecureDeliveryWorkflowStateMachineActivity.TR_IDS_EXTRA, "", HandleDeliveryExceptionTask.KEY_INGRESS_POINT, "openMinuteOfDay", "", "closeMinuteOfDay", "<init>", "(Lcom/amazon/keygatewayservice/constants/AccessPointType;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;II)V", "getAccessPointType", "()Lcom/amazon/keygatewayservice/constants/AccessPointType;", "getAccessPointId", "()Ljava/lang/String;", "getStopId", "getTrIds", "()Ljava/util/List;", "getIngressPoint", "getOpenMinuteOfDay", "()I", "getCloseMinuteOfDay", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", "other", "", "hashCode", "toString", "RabbitAndroidAccessInformation_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class OutsideHours implements BusinessHoursGuardrailContract {
        public static final int $stable = 8;
        private final String accessPointId;
        private final AccessPointType accessPointType;
        private final int closeMinuteOfDay;
        private final String ingressPoint;
        private final int openMinuteOfDay;
        private final String stopId;
        private final List<String> trIds;

        public OutsideHours(AccessPointType accessPointType, String accessPointId, String stopId, List<String> trIds, String str, int i2, int i3) {
            Intrinsics.checkNotNullParameter(accessPointType, "accessPointType");
            Intrinsics.checkNotNullParameter(accessPointId, "accessPointId");
            Intrinsics.checkNotNullParameter(stopId, "stopId");
            Intrinsics.checkNotNullParameter(trIds, "trIds");
            this.accessPointType = accessPointType;
            this.accessPointId = accessPointId;
            this.stopId = stopId;
            this.trIds = trIds;
            this.ingressPoint = str;
            this.openMinuteOfDay = i2;
            this.closeMinuteOfDay = i3;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ OutsideHours copy$default(OutsideHours outsideHours, AccessPointType accessPointType, String str, String str2, List list, String str3, int i2, int i3, int i4, Object obj) {
            if ((i4 & 1) != 0) {
                accessPointType = outsideHours.accessPointType;
            }
            if ((i4 & 2) != 0) {
                str = outsideHours.accessPointId;
            }
            if ((i4 & 4) != 0) {
                str2 = outsideHours.stopId;
            }
            if ((i4 & 8) != 0) {
                list = outsideHours.trIds;
            }
            if ((i4 & 16) != 0) {
                str3 = outsideHours.ingressPoint;
            }
            if ((i4 & 32) != 0) {
                i2 = outsideHours.openMinuteOfDay;
            }
            if ((i4 & 64) != 0) {
                i3 = outsideHours.closeMinuteOfDay;
            }
            int i5 = i2;
            int i6 = i3;
            String str4 = str3;
            String str5 = str2;
            return outsideHours.copy(accessPointType, str, str5, list, str4, i5, i6);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final AccessPointType getAccessPointType() {
            return this.accessPointType;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getAccessPointId() {
            return this.accessPointId;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getStopId() {
            return this.stopId;
        }

        public final List<String> component4() {
            return this.trIds;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final String getIngressPoint() {
            return this.ingressPoint;
        }

        /* JADX INFO: renamed from: component6, reason: from getter */
        public final int getOpenMinuteOfDay() {
            return this.openMinuteOfDay;
        }

        /* JADX INFO: renamed from: component7, reason: from getter */
        public final int getCloseMinuteOfDay() {
            return this.closeMinuteOfDay;
        }

        public final OutsideHours copy(AccessPointType accessPointType, String accessPointId, String stopId, List<String> trIds, String ingressPoint, int openMinuteOfDay, int closeMinuteOfDay) {
            Intrinsics.checkNotNullParameter(accessPointType, "accessPointType");
            Intrinsics.checkNotNullParameter(accessPointId, "accessPointId");
            Intrinsics.checkNotNullParameter(stopId, "stopId");
            Intrinsics.checkNotNullParameter(trIds, "trIds");
            return new OutsideHours(accessPointType, accessPointId, stopId, trIds, ingressPoint, openMinuteOfDay, closeMinuteOfDay);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OutsideHours)) {
                return false;
            }
            OutsideHours outsideHours = (OutsideHours) other;
            return this.accessPointType == outsideHours.accessPointType && Intrinsics.areEqual(this.accessPointId, outsideHours.accessPointId) && Intrinsics.areEqual(this.stopId, outsideHours.stopId) && Intrinsics.areEqual(this.trIds, outsideHours.trIds) && Intrinsics.areEqual(this.ingressPoint, outsideHours.ingressPoint) && this.openMinuteOfDay == outsideHours.openMinuteOfDay && this.closeMinuteOfDay == outsideHours.closeMinuteOfDay;
        }

        @Override // com.amazon.rabbit.android.accessinformation.accessdialog.unlock.BusinessHoursGuardrailContract
        public String getAccessPointId() {
            return this.accessPointId;
        }

        @Override // com.amazon.rabbit.android.accessinformation.accessdialog.unlock.BusinessHoursGuardrailContract
        public AccessPointType getAccessPointType() {
            return this.accessPointType;
        }

        public final int getCloseMinuteOfDay() {
            return this.closeMinuteOfDay;
        }

        @Override // com.amazon.rabbit.android.accessinformation.accessdialog.unlock.BusinessHoursGuardrailContract
        public String getIngressPoint() {
            return this.ingressPoint;
        }

        public final int getOpenMinuteOfDay() {
            return this.openMinuteOfDay;
        }

        @Override // com.amazon.rabbit.android.accessinformation.accessdialog.unlock.BusinessHoursGuardrailContract
        public String getStopId() {
            return this.stopId;
        }

        @Override // com.amazon.rabbit.android.accessinformation.accessdialog.unlock.BusinessHoursGuardrailContract
        public List<String> getTrIds() {
            return this.trIds;
        }

        public int hashCode() {
            int iM = B$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(this.accessPointType.hashCode() * 31, 31, this.accessPointId), 31, this.stopId), 31, this.trIds);
            String str = this.ingressPoint;
            return Integer.hashCode(this.closeMinuteOfDay) + F$$ExternalSyntheticOutline0.m(this.openMinuteOfDay, (iM + (str == null ? 0 : str.hashCode())) * 31, 31);
        }

        public String toString() {
            AccessPointType accessPointType = this.accessPointType;
            String str = this.accessPointId;
            String str2 = this.stopId;
            List<String> list = this.trIds;
            String str3 = this.ingressPoint;
            int i2 = this.openMinuteOfDay;
            int i3 = this.closeMinuteOfDay;
            StringBuilder sb = new StringBuilder("OutsideHours(accessPointType=");
            sb.append(accessPointType);
            sb.append(", accessPointId=");
            sb.append(str);
            sb.append(", stopId=");
            D$$ExternalSyntheticOutline1.m(str2, ", trIds=", ", ingressPoint=", sb, list);
            F$$ExternalSyntheticOutline3.m(i2, str3, ", openMinuteOfDay=", ", closeMinuteOfDay=", sb);
            return ExifInterface$$ExternalSyntheticOutline0.m(CrashDetailKeys.CLOSED_PARENTHESIS, i3, sb);
        }
    }

    String getAccessPointId();

    AccessPointType getAccessPointType();

    String getIngressPoint();

    String getStopId();

    List<String> getTrIds();
}

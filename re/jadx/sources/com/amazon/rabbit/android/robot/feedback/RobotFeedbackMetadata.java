package com.amazon.rabbit.android.robot.feedback;

import a.B$$ExternalSyntheticOutline0;
import a.D$$ExternalSyntheticOutline0;
import a.D$$ExternalSyntheticOutline1;
import a.c$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.ees.dao.ExecutionEventDaoConstants;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.android.motivation.utils.QueryValidator;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RobotFeedbackMetadata.kt */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B=\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007¢\u0006\u0004\b\t\u0010\nJ\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007HÆ\u0003J\u000f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007HÆ\u0003JI\u0010\u0017\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u00072\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007HÆ\u0001J\u0014\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001b\u001a\u00020\u001cHÖ\u0081\u0004J\n\u0010\u001d\u001a\u00020\u0003HÖ\u0081\u0004R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\fR\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010¨\u0006\u001e"}, d2 = {"Lcom/amazon/rabbit/android/robot/feedback/RobotFeedbackMetadata;", "", "robotId", "", "stopId", "addressId", QueryValidator.TR_ID_PARAM, "", ExecutionEventDaoConstants.COLUMN_RELEVANT_SCANNABLE_IDS, "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;)V", "getRobotId", "()Ljava/lang/String;", "getStopId", "getAddressId", "getTransportRequestIds", "()Ljava/util/List;", "getScannableIds", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "RabbitRobotDelivery-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class RobotFeedbackMetadata {
    private final String addressId;
    private final String robotId;
    private final List<String> scannableIds;
    private final String stopId;
    private final List<String> transportRequestIds;

    public RobotFeedbackMetadata(String str, String stopId, String addressId, List<String> transportRequestIds, List<String> scannableIds) {
        Intrinsics.checkNotNullParameter(stopId, "stopId");
        Intrinsics.checkNotNullParameter(addressId, "addressId");
        Intrinsics.checkNotNullParameter(transportRequestIds, "transportRequestIds");
        Intrinsics.checkNotNullParameter(scannableIds, "scannableIds");
        this.robotId = str;
        this.stopId = stopId;
        this.addressId = addressId;
        this.transportRequestIds = transportRequestIds;
        this.scannableIds = scannableIds;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ RobotFeedbackMetadata copy$default(RobotFeedbackMetadata robotFeedbackMetadata, String str, String str2, String str3, List list, List list2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = robotFeedbackMetadata.robotId;
        }
        if ((i2 & 2) != 0) {
            str2 = robotFeedbackMetadata.stopId;
        }
        if ((i2 & 4) != 0) {
            str3 = robotFeedbackMetadata.addressId;
        }
        if ((i2 & 8) != 0) {
            list = robotFeedbackMetadata.transportRequestIds;
        }
        if ((i2 & 16) != 0) {
            list2 = robotFeedbackMetadata.scannableIds;
        }
        List list3 = list2;
        String str4 = str3;
        return robotFeedbackMetadata.copy(str, str2, str4, list, list3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getRobotId() {
        return this.robotId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getStopId() {
        return this.stopId;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getAddressId() {
        return this.addressId;
    }

    public final List<String> component4() {
        return this.transportRequestIds;
    }

    public final List<String> component5() {
        return this.scannableIds;
    }

    public final RobotFeedbackMetadata copy(String robotId, String stopId, String addressId, List<String> transportRequestIds, List<String> scannableIds) {
        Intrinsics.checkNotNullParameter(stopId, "stopId");
        Intrinsics.checkNotNullParameter(addressId, "addressId");
        Intrinsics.checkNotNullParameter(transportRequestIds, "transportRequestIds");
        Intrinsics.checkNotNullParameter(scannableIds, "scannableIds");
        return new RobotFeedbackMetadata(robotId, stopId, addressId, transportRequestIds, scannableIds);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RobotFeedbackMetadata)) {
            return false;
        }
        RobotFeedbackMetadata robotFeedbackMetadata = (RobotFeedbackMetadata) other;
        return Intrinsics.areEqual(this.robotId, robotFeedbackMetadata.robotId) && Intrinsics.areEqual(this.stopId, robotFeedbackMetadata.stopId) && Intrinsics.areEqual(this.addressId, robotFeedbackMetadata.addressId) && Intrinsics.areEqual(this.transportRequestIds, robotFeedbackMetadata.transportRequestIds) && Intrinsics.areEqual(this.scannableIds, robotFeedbackMetadata.scannableIds);
    }

    public final String getAddressId() {
        return this.addressId;
    }

    public final String getRobotId() {
        return this.robotId;
    }

    public final List<String> getScannableIds() {
        return this.scannableIds;
    }

    public final String getStopId() {
        return this.stopId;
    }

    public final List<String> getTransportRequestIds() {
        return this.transportRequestIds;
    }

    public int hashCode() {
        String str = this.robotId;
        return this.scannableIds.hashCode() + B$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m((str == null ? 0 : str.hashCode()) * 31, 31, this.stopId), 31, this.addressId), 31, this.transportRequestIds);
    }

    public String toString() {
        String str = this.robotId;
        String str2 = this.stopId;
        String str3 = this.addressId;
        List<String> list = this.transportRequestIds;
        List<String> list2 = this.scannableIds;
        StringBuilder sbM = MetricSchema$$ExternalSyntheticOutline2.m("RobotFeedbackMetadata(robotId=", str, ", stopId=", str2, ", addressId=");
        D$$ExternalSyntheticOutline1.m(str3, ", transportRequestIds=", ", scannableIds=", sbM, list);
        return D$$ExternalSyntheticOutline0.m(sbM, list2, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}

package com.amazon.rabbit.pickup.routeexception.taskHandler;

import a.G$$ExternalSyntheticOutline0;
import a.c$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.android.presentation.arrivalscan.DischargeQRCodeDialogFragment;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RouteExceptionTaskHandlerContract.kt */
/* JADX INFO: loaded from: classes16.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J'\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0013\u001a\u00020\u0014HÖ\u0081\u0004J\n\u0010\u0015\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0016"}, d2 = {"Lcom/amazon/rabbit/pickup/routeexception/taskHandler/RouteExceptionTaskHandlerContract;", "", "localizedTitleText", "", "localizedBodyText", DischargeQRCodeDialogFragment.TRANSPORTER_EMAIL_ID, "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getLocalizedTitleText", "()Ljava/lang/String;", "getLocalizedBodyText", "getTransporterEmailId", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "RabbitPickup-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class RouteExceptionTaskHandlerContract {
    private final String localizedBodyText;
    private final String localizedTitleText;
    private final String transporterEmailId;

    public RouteExceptionTaskHandlerContract(String localizedTitleText, String localizedBodyText, String transporterEmailId) {
        Intrinsics.checkNotNullParameter(localizedTitleText, "localizedTitleText");
        Intrinsics.checkNotNullParameter(localizedBodyText, "localizedBodyText");
        Intrinsics.checkNotNullParameter(transporterEmailId, "transporterEmailId");
        this.localizedTitleText = localizedTitleText;
        this.localizedBodyText = localizedBodyText;
        this.transporterEmailId = transporterEmailId;
    }

    public static /* synthetic */ RouteExceptionTaskHandlerContract copy$default(RouteExceptionTaskHandlerContract routeExceptionTaskHandlerContract, String str, String str2, String str3, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = routeExceptionTaskHandlerContract.localizedTitleText;
        }
        if ((i2 & 2) != 0) {
            str2 = routeExceptionTaskHandlerContract.localizedBodyText;
        }
        if ((i2 & 4) != 0) {
            str3 = routeExceptionTaskHandlerContract.transporterEmailId;
        }
        return routeExceptionTaskHandlerContract.copy(str, str2, str3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getLocalizedTitleText() {
        return this.localizedTitleText;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getLocalizedBodyText() {
        return this.localizedBodyText;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getTransporterEmailId() {
        return this.transporterEmailId;
    }

    public final RouteExceptionTaskHandlerContract copy(String localizedTitleText, String localizedBodyText, String transporterEmailId) {
        Intrinsics.checkNotNullParameter(localizedTitleText, "localizedTitleText");
        Intrinsics.checkNotNullParameter(localizedBodyText, "localizedBodyText");
        Intrinsics.checkNotNullParameter(transporterEmailId, "transporterEmailId");
        return new RouteExceptionTaskHandlerContract(localizedTitleText, localizedBodyText, transporterEmailId);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RouteExceptionTaskHandlerContract)) {
            return false;
        }
        RouteExceptionTaskHandlerContract routeExceptionTaskHandlerContract = (RouteExceptionTaskHandlerContract) other;
        return Intrinsics.areEqual(this.localizedTitleText, routeExceptionTaskHandlerContract.localizedTitleText) && Intrinsics.areEqual(this.localizedBodyText, routeExceptionTaskHandlerContract.localizedBodyText) && Intrinsics.areEqual(this.transporterEmailId, routeExceptionTaskHandlerContract.transporterEmailId);
    }

    public final String getLocalizedBodyText() {
        return this.localizedBodyText;
    }

    public final String getLocalizedTitleText() {
        return this.localizedTitleText;
    }

    public final String getTransporterEmailId() {
        return this.transporterEmailId;
    }

    public int hashCode() {
        return this.transporterEmailId.hashCode() + c$$ExternalSyntheticOutline0.m(this.localizedTitleText.hashCode() * 31, 31, this.localizedBodyText);
    }

    public String toString() {
        String str = this.localizedTitleText;
        String str2 = this.localizedBodyText;
        return G$$ExternalSyntheticOutline0.m(MetricSchema$$ExternalSyntheticOutline2.m("RouteExceptionTaskHandlerContract(localizedTitleText=", str, ", localizedBodyText=", str2, ", transporterEmailId="), this.transporterEmailId, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}

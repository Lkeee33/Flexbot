package com.amazon.rabbit.android.ees;

import a.G$$ExternalSyntheticOutline0;
import a.c$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.keyforbusiness.lockbox.common.HandleDeliveryExceptionTask;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: EESEventTRData.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J)\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0014\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0013\u001a\u00020\u0014HÖ\u0081\u0004J\n\u0010\u0015\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0016"}, d2 = {"Lcom/amazon/rabbit/android/ees/EESEventTRData;", "", "externalAccountId", "", HandleDeliveryExceptionTask.KEY_TRANSPORT_REQUEST_ID, "scannableId", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getExternalAccountId", "()Ljava/lang/String;", "getTransportRequestId", "getScannableId", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "RabbitExecutionEventsService-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class EESEventTRData {
    private final String externalAccountId;
    private final String scannableId;
    private final String transportRequestId;

    public EESEventTRData(String externalAccountId, String transportRequestId, String str) {
        Intrinsics.checkNotNullParameter(externalAccountId, "externalAccountId");
        Intrinsics.checkNotNullParameter(transportRequestId, "transportRequestId");
        this.externalAccountId = externalAccountId;
        this.transportRequestId = transportRequestId;
        this.scannableId = str;
    }

    public static /* synthetic */ EESEventTRData copy$default(EESEventTRData eESEventTRData, String str, String str2, String str3, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = eESEventTRData.externalAccountId;
        }
        if ((i2 & 2) != 0) {
            str2 = eESEventTRData.transportRequestId;
        }
        if ((i2 & 4) != 0) {
            str3 = eESEventTRData.scannableId;
        }
        return eESEventTRData.copy(str, str2, str3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getExternalAccountId() {
        return this.externalAccountId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getTransportRequestId() {
        return this.transportRequestId;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getScannableId() {
        return this.scannableId;
    }

    public final EESEventTRData copy(String externalAccountId, String transportRequestId, String scannableId) {
        Intrinsics.checkNotNullParameter(externalAccountId, "externalAccountId");
        Intrinsics.checkNotNullParameter(transportRequestId, "transportRequestId");
        return new EESEventTRData(externalAccountId, transportRequestId, scannableId);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EESEventTRData)) {
            return false;
        }
        EESEventTRData eESEventTRData = (EESEventTRData) other;
        return Intrinsics.areEqual(this.externalAccountId, eESEventTRData.externalAccountId) && Intrinsics.areEqual(this.transportRequestId, eESEventTRData.transportRequestId) && Intrinsics.areEqual(this.scannableId, eESEventTRData.scannableId);
    }

    public final String getExternalAccountId() {
        return this.externalAccountId;
    }

    public final String getScannableId() {
        return this.scannableId;
    }

    public final String getTransportRequestId() {
        return this.transportRequestId;
    }

    public int hashCode() {
        int iM = c$$ExternalSyntheticOutline0.m(this.externalAccountId.hashCode() * 31, 31, this.transportRequestId);
        String str = this.scannableId;
        return iM + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        String str = this.externalAccountId;
        String str2 = this.transportRequestId;
        return G$$ExternalSyntheticOutline0.m(MetricSchema$$ExternalSyntheticOutline2.m("EESEventTRData(externalAccountId=", str, ", transportRequestId=", str2, ", scannableId="), this.scannableId, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}

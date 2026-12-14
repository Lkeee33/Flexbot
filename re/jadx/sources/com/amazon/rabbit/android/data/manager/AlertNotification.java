package com.amazon.rabbit.android.data.manager;

import a.c$$ExternalSyntheticOutline0;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.google.crypto.tink.aead.AesGcmSivProtoSerialization$$ExternalSyntheticLambda1;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AlertNotificationManager.kt */
/* JADX INFO: loaded from: classes3.dex */
@StabilityInferred(parameters = 0)
@kotlin.Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B9\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\t\u0010\u001d\u001a\u00020\tHÆ\u0003J?\u0010\u001e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\b\u001a\u00020\tHÆ\u0001J\u0014\u0010\u001f\u001a\u00020 2\b\u0010!\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\"\u001a\u00020#HÖ\u0081\u0004J\n\u0010$\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\r\"\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0005\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\r\"\u0004\b\u0012\u0010\u0010R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u001a\u0010\b\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018¨\u0006%"}, d2 = {"Lcom/amazon/rabbit/android/data/manager/AlertNotification;", "", "id", "", "alertHeader", "alertMessage", "metadata", "Lcom/amazon/rabbit/android/data/manager/Metadata;", "screenType", "Lcom/amazon/rabbit/android/data/manager/AlertNotificationScreenType;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/amazon/rabbit/android/data/manager/Metadata;Lcom/amazon/rabbit/android/data/manager/AlertNotificationScreenType;)V", "getId", "()Ljava/lang/String;", "getAlertHeader", "setAlertHeader", "(Ljava/lang/String;)V", "getAlertMessage", "setAlertMessage", "getMetadata", "()Lcom/amazon/rabbit/android/data/manager/Metadata;", "getScreenType", "()Lcom/amazon/rabbit/android/data/manager/AlertNotificationScreenType;", "setScreenType", "(Lcom/amazon/rabbit/android/data/manager/AlertNotificationScreenType;)V", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "RabbitAndroidFramework_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class AlertNotification {
    public static final int $stable = 8;
    private String alertHeader;
    private String alertMessage;
    private final String id;
    private final Metadata metadata;
    private AlertNotificationScreenType screenType;

    public AlertNotification(String id, String str, String alertMessage, Metadata metadata, AlertNotificationScreenType screenType) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(alertMessage, "alertMessage");
        Intrinsics.checkNotNullParameter(screenType, "screenType");
        this.id = id;
        this.alertHeader = str;
        this.alertMessage = alertMessage;
        this.metadata = metadata;
        this.screenType = screenType;
    }

    public /* synthetic */ AlertNotification(String str, String str2, String str3, Metadata metadata, AlertNotificationScreenType alertNotificationScreenType, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? AesGcmSivProtoSerialization$$ExternalSyntheticLambda1.m("toString(...)") : str, (i2 & 2) != 0 ? null : str2, str3, (i2 & 8) != 0 ? null : metadata, alertNotificationScreenType);
    }

    public static /* synthetic */ AlertNotification copy$default(AlertNotification alertNotification, String str, String str2, String str3, Metadata metadata, AlertNotificationScreenType alertNotificationScreenType, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = alertNotification.id;
        }
        if ((i2 & 2) != 0) {
            str2 = alertNotification.alertHeader;
        }
        if ((i2 & 4) != 0) {
            str3 = alertNotification.alertMessage;
        }
        if ((i2 & 8) != 0) {
            metadata = alertNotification.metadata;
        }
        if ((i2 & 16) != 0) {
            alertNotificationScreenType = alertNotification.screenType;
        }
        AlertNotificationScreenType alertNotificationScreenType2 = alertNotificationScreenType;
        String str4 = str3;
        return alertNotification.copy(str, str2, str4, metadata, alertNotificationScreenType2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getAlertHeader() {
        return this.alertHeader;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getAlertMessage() {
        return this.alertMessage;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Metadata getMetadata() {
        return this.metadata;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final AlertNotificationScreenType getScreenType() {
        return this.screenType;
    }

    public final AlertNotification copy(String id, String alertHeader, String alertMessage, Metadata metadata, AlertNotificationScreenType screenType) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(alertMessage, "alertMessage");
        Intrinsics.checkNotNullParameter(screenType, "screenType");
        return new AlertNotification(id, alertHeader, alertMessage, metadata, screenType);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AlertNotification)) {
            return false;
        }
        AlertNotification alertNotification = (AlertNotification) other;
        return Intrinsics.areEqual(this.id, alertNotification.id) && Intrinsics.areEqual(this.alertHeader, alertNotification.alertHeader) && Intrinsics.areEqual(this.alertMessage, alertNotification.alertMessage) && Intrinsics.areEqual(this.metadata, alertNotification.metadata) && this.screenType == alertNotification.screenType;
    }

    public final String getAlertHeader() {
        return this.alertHeader;
    }

    public final String getAlertMessage() {
        return this.alertMessage;
    }

    public final String getId() {
        return this.id;
    }

    public final Metadata getMetadata() {
        return this.metadata;
    }

    public final AlertNotificationScreenType getScreenType() {
        return this.screenType;
    }

    public int hashCode() {
        int iHashCode = this.id.hashCode() * 31;
        String str = this.alertHeader;
        int iM = c$$ExternalSyntheticOutline0.m((iHashCode + (str == null ? 0 : str.hashCode())) * 31, 31, this.alertMessage);
        Metadata metadata = this.metadata;
        return this.screenType.hashCode() + ((iM + (metadata != null ? metadata.hashCode() : 0)) * 31);
    }

    public final void setAlertHeader(String str) {
        this.alertHeader = str;
    }

    public final void setAlertMessage(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.alertMessage = str;
    }

    public final void setScreenType(AlertNotificationScreenType alertNotificationScreenType) {
        Intrinsics.checkNotNullParameter(alertNotificationScreenType, "<set-?>");
        this.screenType = alertNotificationScreenType;
    }

    public String toString() {
        String str = this.id;
        String str2 = this.alertHeader;
        String str3 = this.alertMessage;
        Metadata metadata = this.metadata;
        AlertNotificationScreenType alertNotificationScreenType = this.screenType;
        StringBuilder sbM = MetricSchema$$ExternalSyntheticOutline2.m("AlertNotification(id=", str, ", alertHeader=", str2, ", alertMessage=");
        sbM.append(str3);
        sbM.append(", metadata=");
        sbM.append(metadata);
        sbM.append(", screenType=");
        sbM.append(alertNotificationScreenType);
        sbM.append(CrashDetailKeys.CLOSED_PARENTHESIS);
        return sbM.toString();
    }
}

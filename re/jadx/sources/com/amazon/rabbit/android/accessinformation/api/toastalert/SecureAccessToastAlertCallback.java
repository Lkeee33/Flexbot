package com.amazon.rabbit.android.accessinformation.api.toastalert;

import a.C0742g$$ExternalSyntheticOutline0;
import a.c$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SecureAccessToastAlertContract.kt */
/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bæ\u0080\u0001\u0018\u00002\u00020\u0001:\u0001\u0006J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0007À\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/android/accessinformation/api/toastalert/SecureAccessToastAlertCallback;", "", "showToastAlert", "", "toastAlertData", "Lcom/amazon/rabbit/android/accessinformation/api/toastalert/SecureAccessToastAlertCallback$Data;", "Data", "RabbitAndroidAccessInformationApi_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface SecureAccessToastAlertCallback {

    /* JADX INFO: compiled from: SecureAccessToastAlertContract.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J1\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0016\u001a\u00020\u0017HÖ\u0081\u0004J\n\u0010\u0018\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006\u0019"}, d2 = {"Lcom/amazon/rabbit/android/accessinformation/api/toastalert/SecureAccessToastAlertCallback$Data;", "", "alertTitle", "", "alertMessage", "alertCta", "accessPointThumbnailBase64", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getAlertTitle", "()Ljava/lang/String;", "getAlertMessage", "getAlertCta", "getAccessPointThumbnailBase64", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "RabbitAndroidAccessInformationApi_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Data {
        private final String accessPointThumbnailBase64;
        private final String alertCta;
        private final String alertMessage;
        private final String alertTitle;

        public Data(String alertTitle, String alertMessage, String alertCta, String accessPointThumbnailBase64) {
            Intrinsics.checkNotNullParameter(alertTitle, "alertTitle");
            Intrinsics.checkNotNullParameter(alertMessage, "alertMessage");
            Intrinsics.checkNotNullParameter(alertCta, "alertCta");
            Intrinsics.checkNotNullParameter(accessPointThumbnailBase64, "accessPointThumbnailBase64");
            this.alertTitle = alertTitle;
            this.alertMessage = alertMessage;
            this.alertCta = alertCta;
            this.accessPointThumbnailBase64 = accessPointThumbnailBase64;
        }

        public static /* synthetic */ Data copy$default(Data data, String str, String str2, String str3, String str4, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = data.alertTitle;
            }
            if ((i2 & 2) != 0) {
                str2 = data.alertMessage;
            }
            if ((i2 & 4) != 0) {
                str3 = data.alertCta;
            }
            if ((i2 & 8) != 0) {
                str4 = data.accessPointThumbnailBase64;
            }
            return data.copy(str, str2, str3, str4);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getAlertTitle() {
            return this.alertTitle;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getAlertMessage() {
            return this.alertMessage;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getAlertCta() {
            return this.alertCta;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getAccessPointThumbnailBase64() {
            return this.accessPointThumbnailBase64;
        }

        public final Data copy(String alertTitle, String alertMessage, String alertCta, String accessPointThumbnailBase64) {
            Intrinsics.checkNotNullParameter(alertTitle, "alertTitle");
            Intrinsics.checkNotNullParameter(alertMessage, "alertMessage");
            Intrinsics.checkNotNullParameter(alertCta, "alertCta");
            Intrinsics.checkNotNullParameter(accessPointThumbnailBase64, "accessPointThumbnailBase64");
            return new Data(alertTitle, alertMessage, alertCta, accessPointThumbnailBase64);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Data)) {
                return false;
            }
            Data data = (Data) other;
            return Intrinsics.areEqual(this.alertTitle, data.alertTitle) && Intrinsics.areEqual(this.alertMessage, data.alertMessage) && Intrinsics.areEqual(this.alertCta, data.alertCta) && Intrinsics.areEqual(this.accessPointThumbnailBase64, data.accessPointThumbnailBase64);
        }

        public final String getAccessPointThumbnailBase64() {
            return this.accessPointThumbnailBase64;
        }

        public final String getAlertCta() {
            return this.alertCta;
        }

        public final String getAlertMessage() {
            return this.alertMessage;
        }

        public final String getAlertTitle() {
            return this.alertTitle;
        }

        public int hashCode() {
            return this.accessPointThumbnailBase64.hashCode() + c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(this.alertTitle.hashCode() * 31, 31, this.alertMessage), 31, this.alertCta);
        }

        public String toString() {
            String str = this.alertTitle;
            String str2 = this.alertMessage;
            return C0742g$$ExternalSyntheticOutline0.m(MetricSchema$$ExternalSyntheticOutline2.m("Data(alertTitle=", str, ", alertMessage=", str2, ", alertCta="), this.alertCta, ", accessPointThumbnailBase64=", this.accessPointThumbnailBase64, CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    void showToastAlert(Data toastAlertData);
}

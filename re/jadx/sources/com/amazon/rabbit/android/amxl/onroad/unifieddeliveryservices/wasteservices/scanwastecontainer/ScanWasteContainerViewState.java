package com.amazon.rabbit.android.amxl.onroad.unifieddeliveryservices.wasteservices.scanwastecontainer;

import a.G$$ExternalSyntheticOutline0;
import a.Q$$ExternalSyntheticOutline0;
import a.c$$ExternalSyntheticOutline0;
import androidx.appcompat.app.AppCompatDelegateImpl$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ScanWasteContainerInteractor.kt */
/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b0\u0018\u00002\u00020\u0001:\u0003\n\u000b\fB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003R\u0012\u0010\u0004\u001a\u00020\u0005X \u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007R\u0012\u0010\b\u001a\u00020\u0005X \u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\u0007\u0082\u0001\u0003\r\u000e\u000f¨\u0006\u0010"}, d2 = {"Lcom/amazon/rabbit/android/amxl/onroad/unifieddeliveryservices/wasteservices/scanwastecontainer/ScanWasteContainerViewState;", "", "<init>", "()V", "title", "", "getTitle$RabbitAMXLOnroad_Kotlin_release", "()Ljava/lang/String;", "primaryButtonTitle", "getPrimaryButtonTitle$RabbitAMXLOnroad_Kotlin_release", "Setup", "WaitForResponse", "ShowAlert", "Lcom/amazon/rabbit/android/amxl/onroad/unifieddeliveryservices/wasteservices/scanwastecontainer/ScanWasteContainerViewState$Setup;", "Lcom/amazon/rabbit/android/amxl/onroad/unifieddeliveryservices/wasteservices/scanwastecontainer/ScanWasteContainerViewState$ShowAlert;", "Lcom/amazon/rabbit/android/amxl/onroad/unifieddeliveryservices/wasteservices/scanwastecontainer/ScanWasteContainerViewState$WaitForResponse;", "RabbitAMXLOnroad-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class ScanWasteContainerViewState {

    /* JADX INFO: compiled from: ScanWasteContainerInteractor.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u000e\u0010\u000e\u001a\u00020\u0003HÀ\u0003¢\u0006\u0002\b\u000fJ\u000e\u0010\u0010\u001a\u00020\u0003HÀ\u0003¢\u0006\u0002\b\u0011J\t\u0010\u0012\u001a\u00020\u0006HÆ\u0003J'\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0014\u0010\u0014\u001a\u00020\u00062\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016HÖ\u0083\u0004J\n\u0010\u0017\u001a\u00020\u0018HÖ\u0081\u0004J\n\u0010\u0019\u001a\u00020\u0003HÖ\u0081\u0004R\u0014\u0010\u0002\u001a\u00020\u0003X\u0090\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0014\u0010\u0004\u001a\u00020\u0003X\u0090\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u001a"}, d2 = {"Lcom/amazon/rabbit/android/amxl/onroad/unifieddeliveryservices/wasteservices/scanwastecontainer/ScanWasteContainerViewState$Setup;", "Lcom/amazon/rabbit/android/amxl/onroad/unifieddeliveryservices/wasteservices/scanwastecontainer/ScanWasteContainerViewState;", "title", "", "primaryButtonTitle", "showScanLink", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Z)V", "getTitle$RabbitAMXLOnroad_Kotlin_release", "()Ljava/lang/String;", "getPrimaryButtonTitle$RabbitAMXLOnroad_Kotlin_release", "getShowScanLink", "()Z", "component1", "component1$RabbitAMXLOnroad_Kotlin_release", "component2", "component2$RabbitAMXLOnroad_Kotlin_release", "component3", "copy", "equals", "other", "", "hashCode", "", "toString", "RabbitAMXLOnroad-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Setup extends ScanWasteContainerViewState {
        private final String primaryButtonTitle;
        private final boolean showScanLink;
        private final String title;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Setup(String title, String primaryButtonTitle, boolean z2) {
            super(null);
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(primaryButtonTitle, "primaryButtonTitle");
            this.title = title;
            this.primaryButtonTitle = primaryButtonTitle;
            this.showScanLink = z2;
        }

        public /* synthetic */ Setup(String str, String str2, boolean z2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, str2, (i2 & 4) != 0 ? false : z2);
        }

        public static /* synthetic */ Setup copy$default(Setup setup, String str, String str2, boolean z2, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = setup.title;
            }
            if ((i2 & 2) != 0) {
                str2 = setup.primaryButtonTitle;
            }
            if ((i2 & 4) != 0) {
                z2 = setup.showScanLink;
            }
            return setup.copy(str, str2, z2);
        }

        /* JADX INFO: renamed from: component1$RabbitAMXLOnroad_Kotlin_release, reason: from getter */
        public final String getTitle() {
            return this.title;
        }

        /* JADX INFO: renamed from: component2$RabbitAMXLOnroad_Kotlin_release, reason: from getter */
        public final String getPrimaryButtonTitle() {
            return this.primaryButtonTitle;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final boolean getShowScanLink() {
            return this.showScanLink;
        }

        public final Setup copy(String title, String primaryButtonTitle, boolean showScanLink) {
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(primaryButtonTitle, "primaryButtonTitle");
            return new Setup(title, primaryButtonTitle, showScanLink);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Setup)) {
                return false;
            }
            Setup setup = (Setup) other;
            return Intrinsics.areEqual(this.title, setup.title) && Intrinsics.areEqual(this.primaryButtonTitle, setup.primaryButtonTitle) && this.showScanLink == setup.showScanLink;
        }

        @Override // com.amazon.rabbit.android.amxl.onroad.unifieddeliveryservices.wasteservices.scanwastecontainer.ScanWasteContainerViewState
        public String getPrimaryButtonTitle$RabbitAMXLOnroad_Kotlin_release() {
            return this.primaryButtonTitle;
        }

        public final boolean getShowScanLink() {
            return this.showScanLink;
        }

        @Override // com.amazon.rabbit.android.amxl.onroad.unifieddeliveryservices.wasteservices.scanwastecontainer.ScanWasteContainerViewState
        public String getTitle$RabbitAMXLOnroad_Kotlin_release() {
            return this.title;
        }

        public int hashCode() {
            return Boolean.hashCode(this.showScanLink) + c$$ExternalSyntheticOutline0.m(this.title.hashCode() * 31, 31, this.primaryButtonTitle);
        }

        public String toString() {
            String str = this.title;
            String str2 = this.primaryButtonTitle;
            return AppCompatDelegateImpl$$ExternalSyntheticOutline0.m(MetricSchema$$ExternalSyntheticOutline2.m("Setup(title=", str, ", primaryButtonTitle=", str2, ", showScanLink="), this.showScanLink, CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    /* JADX INFO: compiled from: ScanWasteContainerInteractor.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u000e\u0010\f\u001a\u00020\u0003HÀ\u0003¢\u0006\u0002\b\rJ\u000e\u0010\u000e\u001a\u00020\u0003HÀ\u0003¢\u0006\u0002\b\u000fJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J'\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015HÖ\u0083\u0004J\n\u0010\u0016\u001a\u00020\u0017HÖ\u0081\u0004J\n\u0010\u0018\u001a\u00020\u0003HÖ\u0081\u0004R\u0014\u0010\u0002\u001a\u00020\u0003X\u0090\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0014\u0010\u0004\u001a\u00020\u0003X\u0090\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0019"}, d2 = {"Lcom/amazon/rabbit/android/amxl/onroad/unifieddeliveryservices/wasteservices/scanwastecontainer/ScanWasteContainerViewState$ShowAlert;", "Lcom/amazon/rabbit/android/amxl/onroad/unifieddeliveryservices/wasteservices/scanwastecontainer/ScanWasteContainerViewState;", "title", "", "primaryButtonTitle", "alertMessage", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getTitle$RabbitAMXLOnroad_Kotlin_release", "()Ljava/lang/String;", "getPrimaryButtonTitle$RabbitAMXLOnroad_Kotlin_release", "getAlertMessage", "component1", "component1$RabbitAMXLOnroad_Kotlin_release", "component2", "component2$RabbitAMXLOnroad_Kotlin_release", "component3", "copy", "equals", "", "other", "", "hashCode", "", "toString", "RabbitAMXLOnroad-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class ShowAlert extends ScanWasteContainerViewState {
        private final String alertMessage;
        private final String primaryButtonTitle;
        private final String title;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ShowAlert(String title, String primaryButtonTitle, String alertMessage) {
            super(null);
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(primaryButtonTitle, "primaryButtonTitle");
            Intrinsics.checkNotNullParameter(alertMessage, "alertMessage");
            this.title = title;
            this.primaryButtonTitle = primaryButtonTitle;
            this.alertMessage = alertMessage;
        }

        public static /* synthetic */ ShowAlert copy$default(ShowAlert showAlert, String str, String str2, String str3, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = showAlert.title;
            }
            if ((i2 & 2) != 0) {
                str2 = showAlert.primaryButtonTitle;
            }
            if ((i2 & 4) != 0) {
                str3 = showAlert.alertMessage;
            }
            return showAlert.copy(str, str2, str3);
        }

        /* JADX INFO: renamed from: component1$RabbitAMXLOnroad_Kotlin_release, reason: from getter */
        public final String getTitle() {
            return this.title;
        }

        /* JADX INFO: renamed from: component2$RabbitAMXLOnroad_Kotlin_release, reason: from getter */
        public final String getPrimaryButtonTitle() {
            return this.primaryButtonTitle;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getAlertMessage() {
            return this.alertMessage;
        }

        public final ShowAlert copy(String title, String primaryButtonTitle, String alertMessage) {
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(primaryButtonTitle, "primaryButtonTitle");
            Intrinsics.checkNotNullParameter(alertMessage, "alertMessage");
            return new ShowAlert(title, primaryButtonTitle, alertMessage);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ShowAlert)) {
                return false;
            }
            ShowAlert showAlert = (ShowAlert) other;
            return Intrinsics.areEqual(this.title, showAlert.title) && Intrinsics.areEqual(this.primaryButtonTitle, showAlert.primaryButtonTitle) && Intrinsics.areEqual(this.alertMessage, showAlert.alertMessage);
        }

        public final String getAlertMessage() {
            return this.alertMessage;
        }

        @Override // com.amazon.rabbit.android.amxl.onroad.unifieddeliveryservices.wasteservices.scanwastecontainer.ScanWasteContainerViewState
        public String getPrimaryButtonTitle$RabbitAMXLOnroad_Kotlin_release() {
            return this.primaryButtonTitle;
        }

        @Override // com.amazon.rabbit.android.amxl.onroad.unifieddeliveryservices.wasteservices.scanwastecontainer.ScanWasteContainerViewState
        public String getTitle$RabbitAMXLOnroad_Kotlin_release() {
            return this.title;
        }

        public int hashCode() {
            return this.alertMessage.hashCode() + c$$ExternalSyntheticOutline0.m(this.title.hashCode() * 31, 31, this.primaryButtonTitle);
        }

        public String toString() {
            String str = this.title;
            String str2 = this.primaryButtonTitle;
            return G$$ExternalSyntheticOutline0.m(MetricSchema$$ExternalSyntheticOutline2.m("ShowAlert(title=", str, ", primaryButtonTitle=", str2, ", alertMessage="), this.alertMessage, CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    /* JADX INFO: compiled from: ScanWasteContainerInteractor.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000e\u0010\n\u001a\u00020\u0003HÀ\u0003¢\u0006\u0002\b\u000bJ\u000e\u0010\f\u001a\u00020\u0003HÀ\u0003¢\u0006\u0002\b\rJ\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0083\u0004J\n\u0010\u0013\u001a\u00020\u0014HÖ\u0081\u0004J\n\u0010\u0015\u001a\u00020\u0003HÖ\u0081\u0004R\u0014\u0010\u0002\u001a\u00020\u0003X\u0090\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0014\u0010\u0004\u001a\u00020\u0003X\u0090\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0016"}, d2 = {"Lcom/amazon/rabbit/android/amxl/onroad/unifieddeliveryservices/wasteservices/scanwastecontainer/ScanWasteContainerViewState$WaitForResponse;", "Lcom/amazon/rabbit/android/amxl/onroad/unifieddeliveryservices/wasteservices/scanwastecontainer/ScanWasteContainerViewState;", "title", "", "primaryButtonTitle", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getTitle$RabbitAMXLOnroad_Kotlin_release", "()Ljava/lang/String;", "getPrimaryButtonTitle$RabbitAMXLOnroad_Kotlin_release", "component1", "component1$RabbitAMXLOnroad_Kotlin_release", "component2", "component2$RabbitAMXLOnroad_Kotlin_release", "copy", "equals", "", "other", "", "hashCode", "", "toString", "RabbitAMXLOnroad-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class WaitForResponse extends ScanWasteContainerViewState {
        private final String primaryButtonTitle;
        private final String title;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public WaitForResponse(String title, String primaryButtonTitle) {
            super(null);
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(primaryButtonTitle, "primaryButtonTitle");
            this.title = title;
            this.primaryButtonTitle = primaryButtonTitle;
        }

        public static /* synthetic */ WaitForResponse copy$default(WaitForResponse waitForResponse, String str, String str2, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = waitForResponse.title;
            }
            if ((i2 & 2) != 0) {
                str2 = waitForResponse.primaryButtonTitle;
            }
            return waitForResponse.copy(str, str2);
        }

        /* JADX INFO: renamed from: component1$RabbitAMXLOnroad_Kotlin_release, reason: from getter */
        public final String getTitle() {
            return this.title;
        }

        /* JADX INFO: renamed from: component2$RabbitAMXLOnroad_Kotlin_release, reason: from getter */
        public final String getPrimaryButtonTitle() {
            return this.primaryButtonTitle;
        }

        public final WaitForResponse copy(String title, String primaryButtonTitle) {
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(primaryButtonTitle, "primaryButtonTitle");
            return new WaitForResponse(title, primaryButtonTitle);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof WaitForResponse)) {
                return false;
            }
            WaitForResponse waitForResponse = (WaitForResponse) other;
            return Intrinsics.areEqual(this.title, waitForResponse.title) && Intrinsics.areEqual(this.primaryButtonTitle, waitForResponse.primaryButtonTitle);
        }

        @Override // com.amazon.rabbit.android.amxl.onroad.unifieddeliveryservices.wasteservices.scanwastecontainer.ScanWasteContainerViewState
        public String getPrimaryButtonTitle$RabbitAMXLOnroad_Kotlin_release() {
            return this.primaryButtonTitle;
        }

        @Override // com.amazon.rabbit.android.amxl.onroad.unifieddeliveryservices.wasteservices.scanwastecontainer.ScanWasteContainerViewState
        public String getTitle$RabbitAMXLOnroad_Kotlin_release() {
            return this.title;
        }

        public int hashCode() {
            return this.primaryButtonTitle.hashCode() + (this.title.hashCode() * 31);
        }

        public String toString() {
            return Q$$ExternalSyntheticOutline0.m("WaitForResponse(title=", this.title, ", primaryButtonTitle=", this.primaryButtonTitle, CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    private ScanWasteContainerViewState() {
    }

    public /* synthetic */ ScanWasteContainerViewState(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public abstract String getPrimaryButtonTitle$RabbitAMXLOnroad_Kotlin_release();

    public abstract String getTitle$RabbitAMXLOnroad_Kotlin_release();
}

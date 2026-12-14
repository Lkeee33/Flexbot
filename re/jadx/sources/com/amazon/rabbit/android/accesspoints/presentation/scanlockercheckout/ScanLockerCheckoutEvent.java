package com.amazon.rabbit.android.accesspoints.presentation.scanlockercheckout;

import a.G$$ExternalSyntheticOutline0;
import a.c$$ExternalSyntheticOutline0;
import androidx.collection.DoubleList$$ExternalSyntheticOutline1;
import com.amazon.lastmile.itinerary.models.FulfillmentReason;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.android.scanner.bric.ScanFeedback;
import com.amazon.rabbit.widgets.homescreen.navigation.Workflow;
import defpackage.GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ScanLockerCheckoutInteractor.kt */
/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b0\u0018\u00002\u00020\u0001:\u0004\u0004\u0005\u0006\u0007B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0004\b\t\n\u000b¨\u0006\f"}, d2 = {"Lcom/amazon/rabbit/android/accesspoints/presentation/scanlockercheckout/ScanLockerCheckoutEvent;", "", "<init>", "()V", "QRCodeScanned", "QRCodeProcessed", "AllQRCodesProcessed", "ManualCodeEntryRequested", "Lcom/amazon/rabbit/android/accesspoints/presentation/scanlockercheckout/ScanLockerCheckoutEvent$AllQRCodesProcessed;", "Lcom/amazon/rabbit/android/accesspoints/presentation/scanlockercheckout/ScanLockerCheckoutEvent$ManualCodeEntryRequested;", "Lcom/amazon/rabbit/android/accesspoints/presentation/scanlockercheckout/ScanLockerCheckoutEvent$QRCodeProcessed;", "Lcom/amazon/rabbit/android/accesspoints/presentation/scanlockercheckout/ScanLockerCheckoutEvent$QRCodeScanned;", "RabbitAndroidAccessPoints_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class ScanLockerCheckoutEvent {

    /* JADX INFO: compiled from: ScanLockerCheckoutInteractor.kt */
    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\u001c\u0010\u0002\u001a\u0018\u0012\b\u0012\u00060\u0004j\u0002`\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00060\u0003¢\u0006\u0004\b\b\u0010\tJ$\u0010\f\u001a\u0018\u0012\b\u0012\u00060\u0004j\u0002`\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00060\u0003HÀ\u0003¢\u0006\u0002\b\rJ)\u0010\u000e\u001a\u00020\u00002\u001e\b\u0002\u0010\u0002\u001a\u0018\u0012\b\u0012\u00060\u0004j\u0002`\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00060\u0003HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0083\u0004J\n\u0010\u0013\u001a\u00020\u0014HÖ\u0081\u0004J\n\u0010\u0015\u001a\u00020\u0007HÖ\u0081\u0004R*\u0010\u0002\u001a\u0018\u0012\b\u0012\u00060\u0004j\u0002`\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00060\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/amazon/rabbit/android/accesspoints/presentation/scanlockercheckout/ScanLockerCheckoutEvent$AllQRCodesProcessed;", "Lcom/amazon/rabbit/android/accesspoints/presentation/scanlockercheckout/ScanLockerCheckoutEvent;", "reasonToScannableIds", "", "Lcom/amazon/lastmile/itinerary/models/FulfillmentReason;", "Lcom/amazon/rabbit/android/itinerary/models/bundles/FulfillmentReason;", "", "", "<init>", "(Ljava/util/Map;)V", "getReasonToScannableIds$RabbitAndroidAccessPoints_release", "()Ljava/util/Map;", "component1", "component1$RabbitAndroidAccessPoints_release", "copy", "equals", "", "other", "", "hashCode", "", "toString", "RabbitAndroidAccessPoints_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class AllQRCodesProcessed extends ScanLockerCheckoutEvent {
        private final Map<FulfillmentReason, Set<String>> reasonToScannableIds;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public AllQRCodesProcessed(Map<FulfillmentReason, ? extends Set<String>> reasonToScannableIds) {
            super(null);
            Intrinsics.checkNotNullParameter(reasonToScannableIds, "reasonToScannableIds");
            this.reasonToScannableIds = reasonToScannableIds;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ AllQRCodesProcessed copy$default(AllQRCodesProcessed allQRCodesProcessed, Map map, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                map = allQRCodesProcessed.reasonToScannableIds;
            }
            return allQRCodesProcessed.copy(map);
        }

        public final Map<FulfillmentReason, Set<String>> component1$RabbitAndroidAccessPoints_release() {
            return this.reasonToScannableIds;
        }

        public final AllQRCodesProcessed copy(Map<FulfillmentReason, ? extends Set<String>> reasonToScannableIds) {
            Intrinsics.checkNotNullParameter(reasonToScannableIds, "reasonToScannableIds");
            return new AllQRCodesProcessed(reasonToScannableIds);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof AllQRCodesProcessed) && Intrinsics.areEqual(this.reasonToScannableIds, ((AllQRCodesProcessed) other).reasonToScannableIds);
        }

        public final Map<FulfillmentReason, Set<String>> getReasonToScannableIds$RabbitAndroidAccessPoints_release() {
            return this.reasonToScannableIds;
        }

        public int hashCode() {
            return this.reasonToScannableIds.hashCode();
        }

        public String toString() {
            return DoubleList$$ExternalSyntheticOutline1.m("AllQRCodesProcessed(reasonToScannableIds=", CrashDetailKeys.CLOSED_PARENTHESIS, this.reasonToScannableIds);
        }
    }

    /* JADX INFO: compiled from: ScanLockerCheckoutInteractor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/accesspoints/presentation/scanlockercheckout/ScanLockerCheckoutEvent$ManualCodeEntryRequested;", "Lcom/amazon/rabbit/android/accesspoints/presentation/scanlockercheckout/ScanLockerCheckoutEvent;", "<init>", "()V", "RabbitAndroidAccessPoints_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class ManualCodeEntryRequested extends ScanLockerCheckoutEvent {
        public static final ManualCodeEntryRequested INSTANCE = new ManualCodeEntryRequested();

        private ManualCodeEntryRequested() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: ScanLockerCheckoutInteractor.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000e\u0010\u000e\u001a\u00020\u0003HÀ\u0003¢\u0006\u0002\b\u000fJ\u000e\u0010\u0010\u001a\u00020\u0005HÀ\u0003¢\u0006\u0002\b\u0011J\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0005HÀ\u0003¢\u0006\u0002\b\u0013J)\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0014\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018HÖ\u0083\u0004J\n\u0010\u0019\u001a\u00020\u001aHÖ\u0081\u0004J\n\u0010\u001b\u001a\u00020\u0005HÖ\u0081\u0004R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0014\u0010\u0004\u001a\u00020\u0005X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0016\u0010\u0006\u001a\u0004\u0018\u00010\u0005X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\f¨\u0006\u001c"}, d2 = {"Lcom/amazon/rabbit/android/accesspoints/presentation/scanlockercheckout/ScanLockerCheckoutEvent$QRCodeProcessed;", "Lcom/amazon/rabbit/android/accesspoints/presentation/scanlockercheckout/ScanLockerCheckoutEvent;", Workflow.FEEDBACK, "Lcom/amazon/rabbit/android/scanner/bric/ScanFeedback;", "qrCode", "", "overlay", "<init>", "(Lcom/amazon/rabbit/android/scanner/bric/ScanFeedback;Ljava/lang/String;Ljava/lang/String;)V", "getFeedback$RabbitAndroidAccessPoints_release", "()Lcom/amazon/rabbit/android/scanner/bric/ScanFeedback;", "getQrCode$RabbitAndroidAccessPoints_release", "()Ljava/lang/String;", "getOverlay$RabbitAndroidAccessPoints_release", "component1", "component1$RabbitAndroidAccessPoints_release", "component2", "component2$RabbitAndroidAccessPoints_release", "component3", "component3$RabbitAndroidAccessPoints_release", "copy", "equals", "", "other", "", "hashCode", "", "toString", "RabbitAndroidAccessPoints_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class QRCodeProcessed extends ScanLockerCheckoutEvent {
        private final ScanFeedback feedback;
        private final String overlay;
        private final String qrCode;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public QRCodeProcessed(ScanFeedback feedback, String qrCode, String str) {
            super(null);
            Intrinsics.checkNotNullParameter(feedback, "feedback");
            Intrinsics.checkNotNullParameter(qrCode, "qrCode");
            this.feedback = feedback;
            this.qrCode = qrCode;
            this.overlay = str;
        }

        public /* synthetic */ QRCodeProcessed(ScanFeedback scanFeedback, String str, String str2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(scanFeedback, str, (i2 & 4) != 0 ? null : str2);
        }

        public static /* synthetic */ QRCodeProcessed copy$default(QRCodeProcessed qRCodeProcessed, ScanFeedback scanFeedback, String str, String str2, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                scanFeedback = qRCodeProcessed.feedback;
            }
            if ((i2 & 2) != 0) {
                str = qRCodeProcessed.qrCode;
            }
            if ((i2 & 4) != 0) {
                str2 = qRCodeProcessed.overlay;
            }
            return qRCodeProcessed.copy(scanFeedback, str, str2);
        }

        /* JADX INFO: renamed from: component1$RabbitAndroidAccessPoints_release, reason: from getter */
        public final ScanFeedback getFeedback() {
            return this.feedback;
        }

        /* JADX INFO: renamed from: component2$RabbitAndroidAccessPoints_release, reason: from getter */
        public final String getQrCode() {
            return this.qrCode;
        }

        /* JADX INFO: renamed from: component3$RabbitAndroidAccessPoints_release, reason: from getter */
        public final String getOverlay() {
            return this.overlay;
        }

        public final QRCodeProcessed copy(ScanFeedback feedback, String qrCode, String overlay) {
            Intrinsics.checkNotNullParameter(feedback, "feedback");
            Intrinsics.checkNotNullParameter(qrCode, "qrCode");
            return new QRCodeProcessed(feedback, qrCode, overlay);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof QRCodeProcessed)) {
                return false;
            }
            QRCodeProcessed qRCodeProcessed = (QRCodeProcessed) other;
            return Intrinsics.areEqual(this.feedback, qRCodeProcessed.feedback) && Intrinsics.areEqual(this.qrCode, qRCodeProcessed.qrCode) && Intrinsics.areEqual(this.overlay, qRCodeProcessed.overlay);
        }

        public final ScanFeedback getFeedback$RabbitAndroidAccessPoints_release() {
            return this.feedback;
        }

        public final String getOverlay$RabbitAndroidAccessPoints_release() {
            return this.overlay;
        }

        public final String getQrCode$RabbitAndroidAccessPoints_release() {
            return this.qrCode;
        }

        public int hashCode() {
            int iM = c$$ExternalSyntheticOutline0.m(this.feedback.hashCode() * 31, 31, this.qrCode);
            String str = this.overlay;
            return iM + (str == null ? 0 : str.hashCode());
        }

        public String toString() {
            ScanFeedback scanFeedback = this.feedback;
            String str = this.qrCode;
            String str2 = this.overlay;
            StringBuilder sb = new StringBuilder("QRCodeProcessed(feedback=");
            sb.append(scanFeedback);
            sb.append(", qrCode=");
            sb.append(str);
            sb.append(", overlay=");
            return G$$ExternalSyntheticOutline0.m(sb, str2, CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    /* JADX INFO: compiled from: ScanLockerCheckoutInteractor.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\b\u001a\u00020\u0003HÀ\u0003¢\u0006\u0002\b\tJ\u0013\u0010\n\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eHÖ\u0083\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004J\n\u0010\u0011\u001a\u00020\u0003HÖ\u0081\u0004R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/amazon/rabbit/android/accesspoints/presentation/scanlockercheckout/ScanLockerCheckoutEvent$QRCodeScanned;", "Lcom/amazon/rabbit/android/accesspoints/presentation/scanlockercheckout/ScanLockerCheckoutEvent;", "qrCode", "", "<init>", "(Ljava/lang/String;)V", "getQrCode$RabbitAndroidAccessPoints_release", "()Ljava/lang/String;", "component1", "component1$RabbitAndroidAccessPoints_release", "copy", "equals", "", "other", "", "hashCode", "", "toString", "RabbitAndroidAccessPoints_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class QRCodeScanned extends ScanLockerCheckoutEvent {
        private final String qrCode;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public QRCodeScanned(String qrCode) {
            super(null);
            Intrinsics.checkNotNullParameter(qrCode, "qrCode");
            this.qrCode = qrCode;
        }

        public static /* synthetic */ QRCodeScanned copy$default(QRCodeScanned qRCodeScanned, String str, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = qRCodeScanned.qrCode;
            }
            return qRCodeScanned.copy(str);
        }

        /* JADX INFO: renamed from: component1$RabbitAndroidAccessPoints_release, reason: from getter */
        public final String getQrCode() {
            return this.qrCode;
        }

        public final QRCodeScanned copy(String qrCode) {
            Intrinsics.checkNotNullParameter(qrCode, "qrCode");
            return new QRCodeScanned(qrCode);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof QRCodeScanned) && Intrinsics.areEqual(this.qrCode, ((QRCodeScanned) other).qrCode);
        }

        public final String getQrCode$RabbitAndroidAccessPoints_release() {
            return this.qrCode;
        }

        public int hashCode() {
            return this.qrCode.hashCode();
        }

        public String toString() {
            return GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0.m("QRCodeScanned(qrCode=", this.qrCode, CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    private ScanLockerCheckoutEvent() {
    }

    public /* synthetic */ ScanLockerCheckoutEvent(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}

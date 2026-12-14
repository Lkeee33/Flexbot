package com.amazon.rabbit.android.scanner.bric;

import a.Q$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.data.scan.ScanOverlay;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.widgets.homescreen.navigation.Workflow;
import com.scandit.datacapture.core.logger.Event;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ScanInteractor.kt */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0006\u0004\u0005\u0006\u0007\b\tB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0006\n\u000b\f\r\u000e\u000f¨\u0006\u0010"}, d2 = {"Lcom/amazon/rabbit/android/scanner/bric/ScanEvent;", "", "<init>", "()V", "Setup", "BarcodeScan", "RecordScanditMetric", "ProvideFeedback", "UpdateOverlay", "ClearFeedback", "Lcom/amazon/rabbit/android/scanner/bric/ScanEvent$BarcodeScan;", "Lcom/amazon/rabbit/android/scanner/bric/ScanEvent$ClearFeedback;", "Lcom/amazon/rabbit/android/scanner/bric/ScanEvent$ProvideFeedback;", "Lcom/amazon/rabbit/android/scanner/bric/ScanEvent$RecordScanditMetric;", "Lcom/amazon/rabbit/android/scanner/bric/ScanEvent$Setup;", "Lcom/amazon/rabbit/android/scanner/bric/ScanEvent$UpdateOverlay;", "RabbitAndroidScanner_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class ScanEvent {

    /* JADX INFO: compiled from: ScanInteractor.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0080\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000e\u0010\n\u001a\u00020\u0003HÀ\u0003¢\u0006\u0002\b\u000bJ\u000e\u0010\f\u001a\u00020\u0003HÀ\u0003¢\u0006\u0002\b\rJ\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0083\u0004J\n\u0010\u0013\u001a\u00020\u0014HÖ\u0081\u0004J\n\u0010\u0015\u001a\u00020\u0003HÖ\u0081\u0004R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0014\u0010\u0004\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0016"}, d2 = {"Lcom/amazon/rabbit/android/scanner/bric/ScanEvent$BarcodeScan;", "Lcom/amazon/rabbit/android/scanner/bric/ScanEvent;", "scannedValue", "", "symbologyName", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getScannedValue$RabbitAndroidScanner_release", "()Ljava/lang/String;", "getSymbologyName$RabbitAndroidScanner_release", "component1", "component1$RabbitAndroidScanner_release", "component2", "component2$RabbitAndroidScanner_release", "copy", "equals", "", "other", "", "hashCode", "", "toString", "RabbitAndroidScanner_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class BarcodeScan extends ScanEvent {
        private final String scannedValue;
        private final String symbologyName;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public BarcodeScan(String scannedValue, String symbologyName) {
            super(null);
            Intrinsics.checkNotNullParameter(scannedValue, "scannedValue");
            Intrinsics.checkNotNullParameter(symbologyName, "symbologyName");
            this.scannedValue = scannedValue;
            this.symbologyName = symbologyName;
        }

        public static /* synthetic */ BarcodeScan copy$default(BarcodeScan barcodeScan, String str, String str2, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = barcodeScan.scannedValue;
            }
            if ((i2 & 2) != 0) {
                str2 = barcodeScan.symbologyName;
            }
            return barcodeScan.copy(str, str2);
        }

        /* JADX INFO: renamed from: component1$RabbitAndroidScanner_release, reason: from getter */
        public final String getScannedValue() {
            return this.scannedValue;
        }

        /* JADX INFO: renamed from: component2$RabbitAndroidScanner_release, reason: from getter */
        public final String getSymbologyName() {
            return this.symbologyName;
        }

        public final BarcodeScan copy(String scannedValue, String symbologyName) {
            Intrinsics.checkNotNullParameter(scannedValue, "scannedValue");
            Intrinsics.checkNotNullParameter(symbologyName, "symbologyName");
            return new BarcodeScan(scannedValue, symbologyName);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof BarcodeScan)) {
                return false;
            }
            BarcodeScan barcodeScan = (BarcodeScan) other;
            return Intrinsics.areEqual(this.scannedValue, barcodeScan.scannedValue) && Intrinsics.areEqual(this.symbologyName, barcodeScan.symbologyName);
        }

        public final String getScannedValue$RabbitAndroidScanner_release() {
            return this.scannedValue;
        }

        public final String getSymbologyName$RabbitAndroidScanner_release() {
            return this.symbologyName;
        }

        public int hashCode() {
            return this.symbologyName.hashCode() + (this.scannedValue.hashCode() * 31);
        }

        public String toString() {
            return Q$$ExternalSyntheticOutline0.m("BarcodeScan(scannedValue=", this.scannedValue, ", symbologyName=", this.symbologyName, CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    /* JADX INFO: compiled from: ScanInteractor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/scanner/bric/ScanEvent$ClearFeedback;", "Lcom/amazon/rabbit/android/scanner/bric/ScanEvent;", "<init>", "()V", "RabbitAndroidScanner_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class ClearFeedback extends ScanEvent {
        public static final ClearFeedback INSTANCE = new ClearFeedback();

        private ClearFeedback() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: ScanInteractor.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00052\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011HÖ\u0083\u0004J\n\u0010\u0012\u001a\u00020\u0013HÖ\u0081\u0004J\n\u0010\u0014\u001a\u00020\u0015HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/amazon/rabbit/android/scanner/bric/ScanEvent$ProvideFeedback;", "Lcom/amazon/rabbit/android/scanner/bric/ScanEvent;", Workflow.FEEDBACK, "Lcom/amazon/rabbit/android/scanner/bric/ScanFeedback;", "pauseScanner", "", "<init>", "(Lcom/amazon/rabbit/android/scanner/bric/ScanFeedback;Z)V", "getFeedback", "()Lcom/amazon/rabbit/android/scanner/bric/ScanFeedback;", "getPauseScanner", "()Z", "component1", "component2", "copy", "equals", "other", "", "hashCode", "", "toString", "", "RabbitAndroidScanner_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class ProvideFeedback extends ScanEvent {
        private final ScanFeedback feedback;
        private final boolean pauseScanner;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ProvideFeedback(ScanFeedback feedback, boolean z2) {
            super(null);
            Intrinsics.checkNotNullParameter(feedback, "feedback");
            this.feedback = feedback;
            this.pauseScanner = z2;
        }

        public static /* synthetic */ ProvideFeedback copy$default(ProvideFeedback provideFeedback, ScanFeedback scanFeedback, boolean z2, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                scanFeedback = provideFeedback.feedback;
            }
            if ((i2 & 2) != 0) {
                z2 = provideFeedback.pauseScanner;
            }
            return provideFeedback.copy(scanFeedback, z2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final ScanFeedback getFeedback() {
            return this.feedback;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final boolean getPauseScanner() {
            return this.pauseScanner;
        }

        public final ProvideFeedback copy(ScanFeedback feedback, boolean pauseScanner) {
            Intrinsics.checkNotNullParameter(feedback, "feedback");
            return new ProvideFeedback(feedback, pauseScanner);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ProvideFeedback)) {
                return false;
            }
            ProvideFeedback provideFeedback = (ProvideFeedback) other;
            return Intrinsics.areEqual(this.feedback, provideFeedback.feedback) && this.pauseScanner == provideFeedback.pauseScanner;
        }

        public final ScanFeedback getFeedback() {
            return this.feedback;
        }

        public final boolean getPauseScanner() {
            return this.pauseScanner;
        }

        public int hashCode() {
            return Boolean.hashCode(this.pauseScanner) + (this.feedback.hashCode() * 31);
        }

        public String toString() {
            return "ProvideFeedback(feedback=" + this.feedback + ", pauseScanner=" + this.pauseScanner + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: ScanInteractor.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/amazon/rabbit/android/scanner/bric/ScanEvent$RecordScanditMetric;", "Lcom/amazon/rabbit/android/scanner/bric/ScanEvent;", "crashEvent", "Lcom/scandit/datacapture/core/logger/Event;", "<init>", "(Lcom/scandit/datacapture/core/logger/Event;)V", "getCrashEvent", "()Lcom/scandit/datacapture/core/logger/Event;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitAndroidScanner_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class RecordScanditMetric extends ScanEvent {
        private final Event crashEvent;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RecordScanditMetric(Event crashEvent) {
            super(null);
            Intrinsics.checkNotNullParameter(crashEvent, "crashEvent");
            this.crashEvent = crashEvent;
        }

        public static /* synthetic */ RecordScanditMetric copy$default(RecordScanditMetric recordScanditMetric, Event event, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                event = recordScanditMetric.crashEvent;
            }
            return recordScanditMetric.copy(event);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final Event getCrashEvent() {
            return this.crashEvent;
        }

        public final RecordScanditMetric copy(Event crashEvent) {
            Intrinsics.checkNotNullParameter(crashEvent, "crashEvent");
            return new RecordScanditMetric(crashEvent);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof RecordScanditMetric) && Intrinsics.areEqual(this.crashEvent, ((RecordScanditMetric) other).crashEvent);
        }

        public final Event getCrashEvent() {
            return this.crashEvent;
        }

        public int hashCode() {
            return this.crashEvent.hashCode();
        }

        public String toString() {
            return "RecordScanditMetric(crashEvent=" + this.crashEvent + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: ScanInteractor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/scanner/bric/ScanEvent$Setup;", "Lcom/amazon/rabbit/android/scanner/bric/ScanEvent;", "<init>", "()V", "RabbitAndroidScanner_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Setup extends ScanEvent {
        public static final Setup INSTANCE = new Setup();

        private Setup() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: ScanInteractor.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0013\u0012\n\u0010\u0002\u001a\u00060\u0003j\u0002`\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\r\u0010\t\u001a\u00060\u0003j\u0002`\u0004HÆ\u0003J\u0017\u0010\n\u001a\u00020\u00002\f\b\u0002\u0010\u0002\u001a\u00060\u0003j\u0002`\u0004HÆ\u0001J\u0014\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eHÖ\u0083\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004J\n\u0010\u0011\u001a\u00020\u0012HÖ\u0081\u0004R\u0015\u0010\u0002\u001a\u00060\u0003j\u0002`\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/amazon/rabbit/android/scanner/bric/ScanEvent$UpdateOverlay;", "Lcom/amazon/rabbit/android/scanner/bric/ScanEvent;", "overlay", "Lcom/amazon/rabbit/android/data/scan/ScanOverlay;", "Lcom/amazon/rabbit/android/scanner/bric/ScanOverlay;", "<init>", "(Lcom/amazon/rabbit/android/data/scan/ScanOverlay;)V", "getOverlay", "()Lcom/amazon/rabbit/android/data/scan/ScanOverlay;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitAndroidScanner_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class UpdateOverlay extends ScanEvent {
        private final ScanOverlay overlay;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public UpdateOverlay(ScanOverlay overlay) {
            super(null);
            Intrinsics.checkNotNullParameter(overlay, "overlay");
            this.overlay = overlay;
        }

        public static /* synthetic */ UpdateOverlay copy$default(UpdateOverlay updateOverlay, ScanOverlay scanOverlay, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                scanOverlay = updateOverlay.overlay;
            }
            return updateOverlay.copy(scanOverlay);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final ScanOverlay getOverlay() {
            return this.overlay;
        }

        public final UpdateOverlay copy(ScanOverlay overlay) {
            Intrinsics.checkNotNullParameter(overlay, "overlay");
            return new UpdateOverlay(overlay);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof UpdateOverlay) && Intrinsics.areEqual(this.overlay, ((UpdateOverlay) other).overlay);
        }

        public final ScanOverlay getOverlay() {
            return this.overlay;
        }

        public int hashCode() {
            return this.overlay.hashCode();
        }

        public String toString() {
            return "UpdateOverlay(overlay=" + this.overlay + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    private ScanEvent() {
    }

    public /* synthetic */ ScanEvent(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}

package com.amazon.rabbit.android.dvic.presentation.dvicscanvin.scanvin;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.dvic.models.ScannedBarCode;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.android.scanner.bric.ScanFeedback;
import com.amazon.rabbit.widgets.homescreen.navigation.Workflow;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DVICScanVINInteractor.kt */
/* JADX INFO: loaded from: classes4.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0005\u0004\u0005\u0006\u0007\bB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0005\t\n\u000b\f\r¨\u0006\u000e"}, d2 = {"Lcom/amazon/rabbit/android/dvic/presentation/dvicscanvin/scanvin/DVICScanVINEvent;", "", "<init>", "()V", "ScanStopped", "FeedbackPresented", "Resume", "CodeScanned", "CodeProcessed", "Lcom/amazon/rabbit/android/dvic/presentation/dvicscanvin/scanvin/DVICScanVINEvent$CodeProcessed;", "Lcom/amazon/rabbit/android/dvic/presentation/dvicscanvin/scanvin/DVICScanVINEvent$CodeScanned;", "Lcom/amazon/rabbit/android/dvic/presentation/dvicscanvin/scanvin/DVICScanVINEvent$FeedbackPresented;", "Lcom/amazon/rabbit/android/dvic/presentation/dvicscanvin/scanvin/DVICScanVINEvent$Resume;", "Lcom/amazon/rabbit/android/dvic/presentation/dvicscanvin/scanvin/DVICScanVINEvent$ScanStopped;", "RabbitDriverToVehicle-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class DVICScanVINEvent {
    public static final int $stable = 0;

    /* JADX INFO: compiled from: DVICScanVINInteractor.kt */
    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0083\u0004J\n\u0010\u0013\u001a\u00020\u0014HÖ\u0081\u0004J\n\u0010\u0015\u001a\u00020\u0016HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0017"}, d2 = {"Lcom/amazon/rabbit/android/dvic/presentation/dvicscanvin/scanvin/DVICScanVINEvent$CodeProcessed;", "Lcom/amazon/rabbit/android/dvic/presentation/dvicscanvin/scanvin/DVICScanVINEvent;", Workflow.FEEDBACK, "Lcom/amazon/rabbit/android/scanner/bric/ScanFeedback;", "barCode", "Lcom/amazon/rabbit/android/dvic/models/ScannedBarCode;", "<init>", "(Lcom/amazon/rabbit/android/scanner/bric/ScanFeedback;Lcom/amazon/rabbit/android/dvic/models/ScannedBarCode;)V", "getFeedback", "()Lcom/amazon/rabbit/android/scanner/bric/ScanFeedback;", "getBarCode", "()Lcom/amazon/rabbit/android/dvic/models/ScannedBarCode;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitDriverToVehicle-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class CodeProcessed extends DVICScanVINEvent {
        public static final int $stable = 8;
        private final ScannedBarCode barCode;
        private final ScanFeedback feedback;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public CodeProcessed(ScanFeedback feedback, ScannedBarCode barCode) {
            super(null);
            Intrinsics.checkNotNullParameter(feedback, "feedback");
            Intrinsics.checkNotNullParameter(barCode, "barCode");
            this.feedback = feedback;
            this.barCode = barCode;
        }

        public static /* synthetic */ CodeProcessed copy$default(CodeProcessed codeProcessed, ScanFeedback scanFeedback, ScannedBarCode scannedBarCode, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                scanFeedback = codeProcessed.feedback;
            }
            if ((i2 & 2) != 0) {
                scannedBarCode = codeProcessed.barCode;
            }
            return codeProcessed.copy(scanFeedback, scannedBarCode);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final ScanFeedback getFeedback() {
            return this.feedback;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final ScannedBarCode getBarCode() {
            return this.barCode;
        }

        public final CodeProcessed copy(ScanFeedback feedback, ScannedBarCode barCode) {
            Intrinsics.checkNotNullParameter(feedback, "feedback");
            Intrinsics.checkNotNullParameter(barCode, "barCode");
            return new CodeProcessed(feedback, barCode);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof CodeProcessed)) {
                return false;
            }
            CodeProcessed codeProcessed = (CodeProcessed) other;
            return Intrinsics.areEqual(this.feedback, codeProcessed.feedback) && Intrinsics.areEqual(this.barCode, codeProcessed.barCode);
        }

        public final ScannedBarCode getBarCode() {
            return this.barCode;
        }

        public final ScanFeedback getFeedback() {
            return this.feedback;
        }

        public int hashCode() {
            return this.barCode.hashCode() + (this.feedback.hashCode() * 31);
        }

        public String toString() {
            return "CodeProcessed(feedback=" + this.feedback + ", barCode=" + this.barCode + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: DVICScanVINInteractor.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/amazon/rabbit/android/dvic/presentation/dvicscanvin/scanvin/DVICScanVINEvent$CodeScanned;", "Lcom/amazon/rabbit/android/dvic/presentation/dvicscanvin/scanvin/DVICScanVINEvent;", "barCode", "Lcom/amazon/rabbit/android/dvic/models/ScannedBarCode;", "<init>", "(Lcom/amazon/rabbit/android/dvic/models/ScannedBarCode;)V", "getBarCode", "()Lcom/amazon/rabbit/android/dvic/models/ScannedBarCode;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitDriverToVehicle-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class CodeScanned extends DVICScanVINEvent {
        public static final int $stable = 0;
        private final ScannedBarCode barCode;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public CodeScanned(ScannedBarCode barCode) {
            super(null);
            Intrinsics.checkNotNullParameter(barCode, "barCode");
            this.barCode = barCode;
        }

        public static /* synthetic */ CodeScanned copy$default(CodeScanned codeScanned, ScannedBarCode scannedBarCode, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                scannedBarCode = codeScanned.barCode;
            }
            return codeScanned.copy(scannedBarCode);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final ScannedBarCode getBarCode() {
            return this.barCode;
        }

        public final CodeScanned copy(ScannedBarCode barCode) {
            Intrinsics.checkNotNullParameter(barCode, "barCode");
            return new CodeScanned(barCode);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof CodeScanned) && Intrinsics.areEqual(this.barCode, ((CodeScanned) other).barCode);
        }

        public final ScannedBarCode getBarCode() {
            return this.barCode;
        }

        public int hashCode() {
            return this.barCode.hashCode();
        }

        public String toString() {
            return "CodeScanned(barCode=" + this.barCode + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: DVICScanVINInteractor.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, d2 = {"Lcom/amazon/rabbit/android/dvic/presentation/dvicscanvin/scanvin/DVICScanVINEvent$FeedbackPresented;", "Lcom/amazon/rabbit/android/dvic/presentation/dvicscanvin/scanvin/DVICScanVINEvent;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitDriverToVehicle-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class FeedbackPresented extends DVICScanVINEvent {
        public static final int $stable = 0;
        public static final FeedbackPresented INSTANCE = new FeedbackPresented();

        private FeedbackPresented() {
            super(null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof FeedbackPresented);
        }

        public int hashCode() {
            return -786849053;
        }

        public String toString() {
            return "FeedbackPresented";
        }
    }

    /* JADX INFO: compiled from: DVICScanVINInteractor.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, d2 = {"Lcom/amazon/rabbit/android/dvic/presentation/dvicscanvin/scanvin/DVICScanVINEvent$Resume;", "Lcom/amazon/rabbit/android/dvic/presentation/dvicscanvin/scanvin/DVICScanVINEvent;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitDriverToVehicle-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Resume extends DVICScanVINEvent {
        public static final int $stable = 0;
        public static final Resume INSTANCE = new Resume();

        private Resume() {
            super(null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof Resume);
        }

        public int hashCode() {
            return -1335777633;
        }

        public String toString() {
            return "Resume";
        }
    }

    /* JADX INFO: compiled from: DVICScanVINInteractor.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, d2 = {"Lcom/amazon/rabbit/android/dvic/presentation/dvicscanvin/scanvin/DVICScanVINEvent$ScanStopped;", "Lcom/amazon/rabbit/android/dvic/presentation/dvicscanvin/scanvin/DVICScanVINEvent;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitDriverToVehicle-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class ScanStopped extends DVICScanVINEvent {
        public static final int $stable = 0;
        public static final ScanStopped INSTANCE = new ScanStopped();

        private ScanStopped() {
            super(null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof ScanStopped);
        }

        public int hashCode() {
            return -521542306;
        }

        public String toString() {
            return "ScanStopped";
        }
    }

    private DVICScanVINEvent() {
    }

    public /* synthetic */ DVICScanVINEvent(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}

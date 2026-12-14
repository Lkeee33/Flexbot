package com.amazon.rabbit.android.accesspoints.presentation.scancounterqrcode;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.android.scanner.bric.ScanFeedback;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ScanCounterQRCodeInteractor.kt */
/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t¨\u0006\n"}, d2 = {"Lcom/amazon/rabbit/android/accesspoints/presentation/scancounterqrcode/ScanCounterQRCodeCommand;", "", "<init>", "()V", "Complete", "ScanFailure", "RenderToast", "Lcom/amazon/rabbit/android/accesspoints/presentation/scancounterqrcode/ScanCounterQRCodeCommand$Complete;", "Lcom/amazon/rabbit/android/accesspoints/presentation/scancounterqrcode/ScanCounterQRCodeCommand$RenderToast;", "Lcom/amazon/rabbit/android/accesspoints/presentation/scancounterqrcode/ScanCounterQRCodeCommand$ScanFailure;", "RabbitAndroidAccessPoints_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class ScanCounterQRCodeCommand {

    /* JADX INFO: compiled from: ScanCounterQRCodeInteractor.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/amazon/rabbit/android/accesspoints/presentation/scancounterqrcode/ScanCounterQRCodeCommand$Complete;", "Lcom/amazon/rabbit/android/accesspoints/presentation/scancounterqrcode/ScanCounterQRCodeCommand;", "result", "Lcom/amazon/rabbit/android/accesspoints/presentation/scancounterqrcode/ScanCounterQRCodeResult;", "<init>", "(Lcom/amazon/rabbit/android/accesspoints/presentation/scancounterqrcode/ScanCounterQRCodeResult;)V", "getResult", "()Lcom/amazon/rabbit/android/accesspoints/presentation/scancounterqrcode/ScanCounterQRCodeResult;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitAndroidAccessPoints_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Complete extends ScanCounterQRCodeCommand {
        private final ScanCounterQRCodeResult result;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Complete(ScanCounterQRCodeResult result) {
            super(null);
            Intrinsics.checkNotNullParameter(result, "result");
            this.result = result;
        }

        public static /* synthetic */ Complete copy$default(Complete complete, ScanCounterQRCodeResult scanCounterQRCodeResult, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                scanCounterQRCodeResult = complete.result;
            }
            return complete.copy(scanCounterQRCodeResult);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final ScanCounterQRCodeResult getResult() {
            return this.result;
        }

        public final Complete copy(ScanCounterQRCodeResult result) {
            Intrinsics.checkNotNullParameter(result, "result");
            return new Complete(result);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Complete) && this.result == ((Complete) other).result;
        }

        public final ScanCounterQRCodeResult getResult() {
            return this.result;
        }

        public int hashCode() {
            return this.result.hashCode();
        }

        public String toString() {
            return "Complete(result=" + this.result + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: ScanCounterQRCodeInteractor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/accesspoints/presentation/scancounterqrcode/ScanCounterQRCodeCommand$RenderToast;", "Lcom/amazon/rabbit/android/accesspoints/presentation/scancounterqrcode/ScanCounterQRCodeCommand;", "<init>", "()V", "RabbitAndroidAccessPoints_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class RenderToast extends ScanCounterQRCodeCommand {
        public static final RenderToast INSTANCE = new RenderToast();

        private RenderToast() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: ScanCounterQRCodeInteractor.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/amazon/rabbit/android/accesspoints/presentation/scancounterqrcode/ScanCounterQRCodeCommand$ScanFailure;", "Lcom/amazon/rabbit/android/accesspoints/presentation/scancounterqrcode/ScanCounterQRCodeCommand;", "scanFeedback", "Lcom/amazon/rabbit/android/scanner/bric/ScanFeedback;", "<init>", "(Lcom/amazon/rabbit/android/scanner/bric/ScanFeedback;)V", "getScanFeedback", "()Lcom/amazon/rabbit/android/scanner/bric/ScanFeedback;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitAndroidAccessPoints_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class ScanFailure extends ScanCounterQRCodeCommand {
        private final ScanFeedback scanFeedback;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ScanFailure(ScanFeedback scanFeedback) {
            super(null);
            Intrinsics.checkNotNullParameter(scanFeedback, "scanFeedback");
            this.scanFeedback = scanFeedback;
        }

        public static /* synthetic */ ScanFailure copy$default(ScanFailure scanFailure, ScanFeedback scanFeedback, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                scanFeedback = scanFailure.scanFeedback;
            }
            return scanFailure.copy(scanFeedback);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final ScanFeedback getScanFeedback() {
            return this.scanFeedback;
        }

        public final ScanFailure copy(ScanFeedback scanFeedback) {
            Intrinsics.checkNotNullParameter(scanFeedback, "scanFeedback");
            return new ScanFailure(scanFeedback);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ScanFailure) && Intrinsics.areEqual(this.scanFeedback, ((ScanFailure) other).scanFeedback);
        }

        public final ScanFeedback getScanFeedback() {
            return this.scanFeedback;
        }

        public int hashCode() {
            return this.scanFeedback.hashCode();
        }

        public String toString() {
            return "ScanFailure(scanFeedback=" + this.scanFeedback + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    private ScanCounterQRCodeCommand() {
    }

    public /* synthetic */ ScanCounterQRCodeCommand(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}

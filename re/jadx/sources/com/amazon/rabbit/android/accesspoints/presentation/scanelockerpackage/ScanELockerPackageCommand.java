package com.amazon.rabbit.android.accesspoints.presentation.scanelockerpackage;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.android.scanner.bric.ScanFeedback;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ScanELockerPackageInteractor.kt */
/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b0\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t¨\u0006\n"}, d2 = {"Lcom/amazon/rabbit/android/accesspoints/presentation/scanelockerpackage/ScanELockerPackageCommand;", "", "<init>", "()V", "ScanSuccess", "ScanSuccessLegacy", "ScanFailure", "Lcom/amazon/rabbit/android/accesspoints/presentation/scanelockerpackage/ScanELockerPackageCommand$ScanFailure;", "Lcom/amazon/rabbit/android/accesspoints/presentation/scanelockerpackage/ScanELockerPackageCommand$ScanSuccess;", "Lcom/amazon/rabbit/android/accesspoints/presentation/scanelockerpackage/ScanELockerPackageCommand$ScanSuccessLegacy;", "RabbitAndroidAccessPoints_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class ScanELockerPackageCommand {

    /* JADX INFO: compiled from: ScanELockerPackageInteractor.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/amazon/rabbit/android/accesspoints/presentation/scanelockerpackage/ScanELockerPackageCommand$ScanFailure;", "Lcom/amazon/rabbit/android/accesspoints/presentation/scanelockerpackage/ScanELockerPackageCommand;", "scanFeedback", "Lcom/amazon/rabbit/android/scanner/bric/ScanFeedback;", "<init>", "(Lcom/amazon/rabbit/android/scanner/bric/ScanFeedback;)V", "getScanFeedback", "()Lcom/amazon/rabbit/android/scanner/bric/ScanFeedback;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitAndroidAccessPoints_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class ScanFailure extends ScanELockerPackageCommand {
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

    /* JADX INFO: compiled from: ScanELockerPackageInteractor.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0083\u0004J\n\u0010\u0013\u001a\u00020\u0014HÖ\u0081\u0004J\n\u0010\u0015\u001a\u00020\u0016HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0017"}, d2 = {"Lcom/amazon/rabbit/android/accesspoints/presentation/scanelockerpackage/ScanELockerPackageCommand$ScanSuccess;", "Lcom/amazon/rabbit/android/accesspoints/presentation/scanelockerpackage/ScanELockerPackageCommand;", "result", "Lcom/amazon/rabbit/android/accesspoints/presentation/scanelockerpackage/ScanELockerPackageResult;", "scanFeedback", "Lcom/amazon/rabbit/android/scanner/bric/ScanFeedback;", "<init>", "(Lcom/amazon/rabbit/android/accesspoints/presentation/scanelockerpackage/ScanELockerPackageResult;Lcom/amazon/rabbit/android/scanner/bric/ScanFeedback;)V", "getResult", "()Lcom/amazon/rabbit/android/accesspoints/presentation/scanelockerpackage/ScanELockerPackageResult;", "getScanFeedback", "()Lcom/amazon/rabbit/android/scanner/bric/ScanFeedback;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitAndroidAccessPoints_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class ScanSuccess extends ScanELockerPackageCommand {
        private final ScanELockerPackageResult result;
        private final ScanFeedback scanFeedback;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ScanSuccess(ScanELockerPackageResult result, ScanFeedback scanFeedback) {
            super(null);
            Intrinsics.checkNotNullParameter(result, "result");
            Intrinsics.checkNotNullParameter(scanFeedback, "scanFeedback");
            this.result = result;
            this.scanFeedback = scanFeedback;
        }

        public static /* synthetic */ ScanSuccess copy$default(ScanSuccess scanSuccess, ScanELockerPackageResult scanELockerPackageResult, ScanFeedback scanFeedback, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                scanELockerPackageResult = scanSuccess.result;
            }
            if ((i2 & 2) != 0) {
                scanFeedback = scanSuccess.scanFeedback;
            }
            return scanSuccess.copy(scanELockerPackageResult, scanFeedback);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final ScanELockerPackageResult getResult() {
            return this.result;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final ScanFeedback getScanFeedback() {
            return this.scanFeedback;
        }

        public final ScanSuccess copy(ScanELockerPackageResult result, ScanFeedback scanFeedback) {
            Intrinsics.checkNotNullParameter(result, "result");
            Intrinsics.checkNotNullParameter(scanFeedback, "scanFeedback");
            return new ScanSuccess(result, scanFeedback);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ScanSuccess)) {
                return false;
            }
            ScanSuccess scanSuccess = (ScanSuccess) other;
            return Intrinsics.areEqual(this.result, scanSuccess.result) && Intrinsics.areEqual(this.scanFeedback, scanSuccess.scanFeedback);
        }

        public final ScanELockerPackageResult getResult() {
            return this.result;
        }

        public final ScanFeedback getScanFeedback() {
            return this.scanFeedback;
        }

        public int hashCode() {
            return this.scanFeedback.hashCode() + (this.result.hashCode() * 31);
        }

        public String toString() {
            return "ScanSuccess(result=" + this.result + ", scanFeedback=" + this.scanFeedback + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: ScanELockerPackageInteractor.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0083\u0004J\n\u0010\u0013\u001a\u00020\u0014HÖ\u0081\u0004J\n\u0010\u0015\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/amazon/rabbit/android/accesspoints/presentation/scanelockerpackage/ScanELockerPackageCommand$ScanSuccessLegacy;", "Lcom/amazon/rabbit/android/accesspoints/presentation/scanelockerpackage/ScanELockerPackageCommand;", "result", "", "scanFeedback", "Lcom/amazon/rabbit/android/scanner/bric/ScanFeedback;", "<init>", "(Ljava/lang/String;Lcom/amazon/rabbit/android/scanner/bric/ScanFeedback;)V", "getResult", "()Ljava/lang/String;", "getScanFeedback", "()Lcom/amazon/rabbit/android/scanner/bric/ScanFeedback;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "RabbitAndroidAccessPoints_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class ScanSuccessLegacy extends ScanELockerPackageCommand {
        private final String result;
        private final ScanFeedback scanFeedback;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ScanSuccessLegacy(String result, ScanFeedback scanFeedback) {
            super(null);
            Intrinsics.checkNotNullParameter(result, "result");
            Intrinsics.checkNotNullParameter(scanFeedback, "scanFeedback");
            this.result = result;
            this.scanFeedback = scanFeedback;
        }

        public static /* synthetic */ ScanSuccessLegacy copy$default(ScanSuccessLegacy scanSuccessLegacy, String str, ScanFeedback scanFeedback, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = scanSuccessLegacy.result;
            }
            if ((i2 & 2) != 0) {
                scanFeedback = scanSuccessLegacy.scanFeedback;
            }
            return scanSuccessLegacy.copy(str, scanFeedback);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getResult() {
            return this.result;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final ScanFeedback getScanFeedback() {
            return this.scanFeedback;
        }

        public final ScanSuccessLegacy copy(String result, ScanFeedback scanFeedback) {
            Intrinsics.checkNotNullParameter(result, "result");
            Intrinsics.checkNotNullParameter(scanFeedback, "scanFeedback");
            return new ScanSuccessLegacy(result, scanFeedback);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ScanSuccessLegacy)) {
                return false;
            }
            ScanSuccessLegacy scanSuccessLegacy = (ScanSuccessLegacy) other;
            return Intrinsics.areEqual(this.result, scanSuccessLegacy.result) && Intrinsics.areEqual(this.scanFeedback, scanSuccessLegacy.scanFeedback);
        }

        public final String getResult() {
            return this.result;
        }

        public final ScanFeedback getScanFeedback() {
            return this.scanFeedback;
        }

        public int hashCode() {
            return this.scanFeedback.hashCode() + (this.result.hashCode() * 31);
        }

        public String toString() {
            return "ScanSuccessLegacy(result=" + this.result + ", scanFeedback=" + this.scanFeedback + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    private ScanELockerPackageCommand() {
    }

    public /* synthetic */ ScanELockerPackageCommand(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}

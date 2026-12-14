package com.amazon.rabbit.android.presentation.scan.packagescanner;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.google.mlkit.common.sdkinternal.OptionalModuleUtils;
import defpackage.GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PackageScannerInteractor.kt */
/* JADX INFO: loaded from: classes9.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0005\u0004\u0005\u0006\u0007\bB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0005\t\n\u000b\f\r¨\u0006\u000e"}, d2 = {"Lcom/amazon/rabbit/android/presentation/scan/packagescanner/PackageScannerEvent;", "", "<init>", "()V", "Init", "PrimaryButtonClicked", "BarcodeScanned", "BackPressed", "ScanCancelWarningAccepted", "Lcom/amazon/rabbit/android/presentation/scan/packagescanner/PackageScannerEvent$BackPressed;", "Lcom/amazon/rabbit/android/presentation/scan/packagescanner/PackageScannerEvent$BarcodeScanned;", "Lcom/amazon/rabbit/android/presentation/scan/packagescanner/PackageScannerEvent$Init;", "Lcom/amazon/rabbit/android/presentation/scan/packagescanner/PackageScannerEvent$PrimaryButtonClicked;", "Lcom/amazon/rabbit/android/presentation/scan/packagescanner/PackageScannerEvent$ScanCancelWarningAccepted;", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class PackageScannerEvent {
    public static final int $stable = 0;

    /* JADX INFO: compiled from: PackageScannerInteractor.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u0019\u0010\n\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0014\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eHÖ\u0083\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004J\n\u0010\u0011\u001a\u00020\u0012HÖ\u0081\u0004R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/amazon/rabbit/android/presentation/scan/packagescanner/PackageScannerEvent$BackPressed;", "Lcom/amazon/rabbit/android/presentation/scan/packagescanner/PackageScannerEvent;", "default", "Lkotlin/Function0;", "", "<init>", "(Lkotlin/jvm/functions/Function0;)V", "getDefault", "()Lkotlin/jvm/functions/Function0;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class BackPressed extends PackageScannerEvent {
        public static final int $stable = 0;
        private final Function0<Unit> default;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public BackPressed(Function0<Unit> function0) {
            super(null);
            Intrinsics.checkNotNullParameter(function0, "default");
            this.default = function0;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ BackPressed copy$default(BackPressed backPressed, Function0 function0, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                function0 = backPressed.default;
            }
            return backPressed.copy(function0);
        }

        public final Function0<Unit> component1() {
            return this.default;
        }

        public final BackPressed copy(Function0<Unit> function0) {
            Intrinsics.checkNotNullParameter(function0, "default");
            return new BackPressed(function0);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof BackPressed) && Intrinsics.areEqual(this.default, ((BackPressed) other).default);
        }

        public final Function0<Unit> getDefault() {
            return this.default;
        }

        public int hashCode() {
            return this.default.hashCode();
        }

        public String toString() {
            return "BackPressed(default=" + this.default + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: PackageScannerInteractor.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/amazon/rabbit/android/presentation/scan/packagescanner/PackageScannerEvent$BarcodeScanned;", "Lcom/amazon/rabbit/android/presentation/scan/packagescanner/PackageScannerEvent;", OptionalModuleUtils.BARCODE, "", "<init>", "(Ljava/lang/String;)V", "getBarcode", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class BarcodeScanned extends PackageScannerEvent {
        public static final int $stable = 0;
        private final String barcode;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public BarcodeScanned(String barcode) {
            super(null);
            Intrinsics.checkNotNullParameter(barcode, "barcode");
            this.barcode = barcode;
        }

        public static /* synthetic */ BarcodeScanned copy$default(BarcodeScanned barcodeScanned, String str, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = barcodeScanned.barcode;
            }
            return barcodeScanned.copy(str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getBarcode() {
            return this.barcode;
        }

        public final BarcodeScanned copy(String barcode) {
            Intrinsics.checkNotNullParameter(barcode, "barcode");
            return new BarcodeScanned(barcode);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof BarcodeScanned) && Intrinsics.areEqual(this.barcode, ((BarcodeScanned) other).barcode);
        }

        public final String getBarcode() {
            return this.barcode;
        }

        public int hashCode() {
            return this.barcode.hashCode();
        }

        public String toString() {
            return GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0.m("BarcodeScanned(barcode=", this.barcode, CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    /* JADX INFO: compiled from: PackageScannerInteractor.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/presentation/scan/packagescanner/PackageScannerEvent$Init;", "Lcom/amazon/rabbit/android/presentation/scan/packagescanner/PackageScannerEvent;", "<init>", "()V", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Init extends PackageScannerEvent {
        public static final int $stable = 0;
        public static final Init INSTANCE = new Init();

        private Init() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: PackageScannerInteractor.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/presentation/scan/packagescanner/PackageScannerEvent$PrimaryButtonClicked;", "Lcom/amazon/rabbit/android/presentation/scan/packagescanner/PackageScannerEvent;", "<init>", "()V", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class PrimaryButtonClicked extends PackageScannerEvent {
        public static final int $stable = 0;
        public static final PrimaryButtonClicked INSTANCE = new PrimaryButtonClicked();

        private PrimaryButtonClicked() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: PackageScannerInteractor.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u0019\u0010\n\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0014\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eHÖ\u0083\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004J\n\u0010\u0011\u001a\u00020\u0012HÖ\u0081\u0004R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/amazon/rabbit/android/presentation/scan/packagescanner/PackageScannerEvent$ScanCancelWarningAccepted;", "Lcom/amazon/rabbit/android/presentation/scan/packagescanner/PackageScannerEvent;", "onBackPress", "Lkotlin/Function0;", "", "<init>", "(Lkotlin/jvm/functions/Function0;)V", "getOnBackPress", "()Lkotlin/jvm/functions/Function0;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class ScanCancelWarningAccepted extends PackageScannerEvent {
        public static final int $stable = 0;
        private final Function0<Unit> onBackPress;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ScanCancelWarningAccepted(Function0<Unit> onBackPress) {
            super(null);
            Intrinsics.checkNotNullParameter(onBackPress, "onBackPress");
            this.onBackPress = onBackPress;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ ScanCancelWarningAccepted copy$default(ScanCancelWarningAccepted scanCancelWarningAccepted, Function0 function0, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                function0 = scanCancelWarningAccepted.onBackPress;
            }
            return scanCancelWarningAccepted.copy(function0);
        }

        public final Function0<Unit> component1() {
            return this.onBackPress;
        }

        public final ScanCancelWarningAccepted copy(Function0<Unit> onBackPress) {
            Intrinsics.checkNotNullParameter(onBackPress, "onBackPress");
            return new ScanCancelWarningAccepted(onBackPress);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ScanCancelWarningAccepted) && Intrinsics.areEqual(this.onBackPress, ((ScanCancelWarningAccepted) other).onBackPress);
        }

        public final Function0<Unit> getOnBackPress() {
            return this.onBackPress;
        }

        public int hashCode() {
            return this.onBackPress.hashCode();
        }

        public String toString() {
            return "ScanCancelWarningAccepted(onBackPress=" + this.onBackPress + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    private PackageScannerEvent() {
    }

    public /* synthetic */ PackageScannerEvent(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}

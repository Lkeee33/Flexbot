package com.amazon.rabbit.android.thirdpartylockers.presentation.scanpackage;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ScanPackageInteractor.kt */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b0\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t¨\u0006\n"}, d2 = {"Lcom/amazon/rabbit/android/thirdpartylockers/presentation/scanpackage/ScanPackageEvent;", "", "<init>", "()V", "ScreenLoaded", "BarcodeScanned", "ManualBarcodeEntered", "Lcom/amazon/rabbit/android/thirdpartylockers/presentation/scanpackage/ScanPackageEvent$BarcodeScanned;", "Lcom/amazon/rabbit/android/thirdpartylockers/presentation/scanpackage/ScanPackageEvent$ManualBarcodeEntered;", "Lcom/amazon/rabbit/android/thirdpartylockers/presentation/scanpackage/ScanPackageEvent$ScreenLoaded;", "RabbitAndroid3PLockers_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class ScanPackageEvent {

    /* JADX INFO: compiled from: ScanPackageInteractor.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/amazon/rabbit/android/thirdpartylockers/presentation/scanpackage/ScanPackageEvent$BarcodeScanned;", "Lcom/amazon/rabbit/android/thirdpartylockers/presentation/scanpackage/ScanPackageEvent;", "scannedValue", "", "<init>", "(Ljava/lang/String;)V", "getScannedValue", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "RabbitAndroid3PLockers_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class BarcodeScanned extends ScanPackageEvent {
        private final String scannedValue;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public BarcodeScanned(String scannedValue) {
            super(null);
            Intrinsics.checkNotNullParameter(scannedValue, "scannedValue");
            this.scannedValue = scannedValue;
        }

        public static /* synthetic */ BarcodeScanned copy$default(BarcodeScanned barcodeScanned, String str, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = barcodeScanned.scannedValue;
            }
            return barcodeScanned.copy(str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getScannedValue() {
            return this.scannedValue;
        }

        public final BarcodeScanned copy(String scannedValue) {
            Intrinsics.checkNotNullParameter(scannedValue, "scannedValue");
            return new BarcodeScanned(scannedValue);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof BarcodeScanned) && Intrinsics.areEqual(this.scannedValue, ((BarcodeScanned) other).scannedValue);
        }

        public final String getScannedValue() {
            return this.scannedValue;
        }

        public int hashCode() {
            return this.scannedValue.hashCode();
        }

        public String toString() {
            return GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0.m("BarcodeScanned(scannedValue=", this.scannedValue, CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    /* JADX INFO: compiled from: ScanPackageInteractor.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/amazon/rabbit/android/thirdpartylockers/presentation/scanpackage/ScanPackageEvent$ManualBarcodeEntered;", "Lcom/amazon/rabbit/android/thirdpartylockers/presentation/scanpackage/ScanPackageEvent;", "scannedValue", "", "<init>", "(Ljava/lang/String;)V", "getScannedValue", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "RabbitAndroid3PLockers_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class ManualBarcodeEntered extends ScanPackageEvent {
        private final String scannedValue;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ManualBarcodeEntered(String scannedValue) {
            super(null);
            Intrinsics.checkNotNullParameter(scannedValue, "scannedValue");
            this.scannedValue = scannedValue;
        }

        public static /* synthetic */ ManualBarcodeEntered copy$default(ManualBarcodeEntered manualBarcodeEntered, String str, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = manualBarcodeEntered.scannedValue;
            }
            return manualBarcodeEntered.copy(str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getScannedValue() {
            return this.scannedValue;
        }

        public final ManualBarcodeEntered copy(String scannedValue) {
            Intrinsics.checkNotNullParameter(scannedValue, "scannedValue");
            return new ManualBarcodeEntered(scannedValue);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ManualBarcodeEntered) && Intrinsics.areEqual(this.scannedValue, ((ManualBarcodeEntered) other).scannedValue);
        }

        public final String getScannedValue() {
            return this.scannedValue;
        }

        public int hashCode() {
            return this.scannedValue.hashCode();
        }

        public String toString() {
            return GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0.m("ManualBarcodeEntered(scannedValue=", this.scannedValue, CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    /* JADX INFO: compiled from: ScanPackageInteractor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/thirdpartylockers/presentation/scanpackage/ScanPackageEvent$ScreenLoaded;", "Lcom/amazon/rabbit/android/thirdpartylockers/presentation/scanpackage/ScanPackageEvent;", "<init>", "()V", "RabbitAndroid3PLockers_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class ScreenLoaded extends ScanPackageEvent {
        public static final ScreenLoaded INSTANCE = new ScreenLoaded();

        private ScreenLoaded() {
            super(null);
        }
    }

    private ScanPackageEvent() {
    }

    public /* synthetic */ ScanPackageEvent(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}

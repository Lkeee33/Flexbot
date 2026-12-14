package com.amazon.rabbit.android.amxl.onroad.unifieddeliveryservices.wasteservices.scancontainer;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.google.mlkit.common.sdkinternal.OptionalModuleUtils;
import defpackage.GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ScanContainerInteractor.kt */
/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b0\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t¨\u0006\n"}, d2 = {"Lcom/amazon/rabbit/android/amxl/onroad/unifieddeliveryservices/wasteservices/scancontainer/ScanContainerEvent;", "", "<init>", "()V", "ScreenLaunched", "PrimaryButtonClicked", "BarcodeScanned", "Lcom/amazon/rabbit/android/amxl/onroad/unifieddeliveryservices/wasteservices/scancontainer/ScanContainerEvent$BarcodeScanned;", "Lcom/amazon/rabbit/android/amxl/onroad/unifieddeliveryservices/wasteservices/scancontainer/ScanContainerEvent$PrimaryButtonClicked;", "Lcom/amazon/rabbit/android/amxl/onroad/unifieddeliveryservices/wasteservices/scancontainer/ScanContainerEvent$ScreenLaunched;", "RabbitAMXLOnroad-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class ScanContainerEvent {

    /* JADX INFO: compiled from: ScanContainerInteractor.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/amazon/rabbit/android/amxl/onroad/unifieddeliveryservices/wasteservices/scancontainer/ScanContainerEvent$BarcodeScanned;", "Lcom/amazon/rabbit/android/amxl/onroad/unifieddeliveryservices/wasteservices/scancontainer/ScanContainerEvent;", OptionalModuleUtils.BARCODE, "", "<init>", "(Ljava/lang/String;)V", "getBarcode", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "RabbitAMXLOnroad-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class BarcodeScanned extends ScanContainerEvent {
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

    /* JADX INFO: compiled from: ScanContainerInteractor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/amxl/onroad/unifieddeliveryservices/wasteservices/scancontainer/ScanContainerEvent$PrimaryButtonClicked;", "Lcom/amazon/rabbit/android/amxl/onroad/unifieddeliveryservices/wasteservices/scancontainer/ScanContainerEvent;", "<init>", "()V", "RabbitAMXLOnroad-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class PrimaryButtonClicked extends ScanContainerEvent {
        public static final PrimaryButtonClicked INSTANCE = new PrimaryButtonClicked();

        private PrimaryButtonClicked() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: ScanContainerInteractor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/amxl/onroad/unifieddeliveryservices/wasteservices/scancontainer/ScanContainerEvent$ScreenLaunched;", "Lcom/amazon/rabbit/android/amxl/onroad/unifieddeliveryservices/wasteservices/scancontainer/ScanContainerEvent;", "<init>", "()V", "RabbitAMXLOnroad-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class ScreenLaunched extends ScanContainerEvent {
        public static final ScreenLaunched INSTANCE = new ScreenLaunched();

        private ScreenLaunched() {
            super(null);
        }
    }

    private ScanContainerEvent() {
    }

    public /* synthetic */ ScanContainerEvent(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}

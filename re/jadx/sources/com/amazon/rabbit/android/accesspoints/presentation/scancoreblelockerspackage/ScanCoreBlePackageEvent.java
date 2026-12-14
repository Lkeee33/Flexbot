package com.amazon.rabbit.android.accesspoints.presentation.scancoreblelockerspackage;

import androidx.collection.FloatFloatMap$$ExternalSyntheticOutline1;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ScanCoreBlePackageInteractor.kt */
/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0004\u0004\u0005\u0006\u0007B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0004\b\t\n\u000b¨\u0006\f"}, d2 = {"Lcom/amazon/rabbit/android/accesspoints/presentation/scancoreblelockerspackage/ScanCoreBlePackageEvent;", "", "<init>", "()V", "ScreenLoaded", "BarcodeScanned", "SendResult", "DoneClicked", "Lcom/amazon/rabbit/android/accesspoints/presentation/scancoreblelockerspackage/ScanCoreBlePackageEvent$BarcodeScanned;", "Lcom/amazon/rabbit/android/accesspoints/presentation/scancoreblelockerspackage/ScanCoreBlePackageEvent$DoneClicked;", "Lcom/amazon/rabbit/android/accesspoints/presentation/scancoreblelockerspackage/ScanCoreBlePackageEvent$ScreenLoaded;", "Lcom/amazon/rabbit/android/accesspoints/presentation/scancoreblelockerspackage/ScanCoreBlePackageEvent$SendResult;", "RabbitAndroidAccessPoints_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class ScanCoreBlePackageEvent {

    /* JADX INFO: compiled from: ScanCoreBlePackageInteractor.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/amazon/rabbit/android/accesspoints/presentation/scancoreblelockerspackage/ScanCoreBlePackageEvent$BarcodeScanned;", "Lcom/amazon/rabbit/android/accesspoints/presentation/scancoreblelockerspackage/ScanCoreBlePackageEvent;", "scannedValue", "", "<init>", "(Ljava/lang/String;)V", "getScannedValue", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "RabbitAndroidAccessPoints_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class BarcodeScanned extends ScanCoreBlePackageEvent {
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

    /* JADX INFO: compiled from: ScanCoreBlePackageInteractor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/accesspoints/presentation/scancoreblelockerspackage/ScanCoreBlePackageEvent$DoneClicked;", "Lcom/amazon/rabbit/android/accesspoints/presentation/scancoreblelockerspackage/ScanCoreBlePackageEvent;", "<init>", "()V", "RabbitAndroidAccessPoints_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class DoneClicked extends ScanCoreBlePackageEvent {
        public static final DoneClicked INSTANCE = new DoneClicked();

        private DoneClicked() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: ScanCoreBlePackageInteractor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/accesspoints/presentation/scancoreblelockerspackage/ScanCoreBlePackageEvent$ScreenLoaded;", "Lcom/amazon/rabbit/android/accesspoints/presentation/scancoreblelockerspackage/ScanCoreBlePackageEvent;", "<init>", "()V", "RabbitAndroidAccessPoints_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class ScreenLoaded extends ScanCoreBlePackageEvent {
        public static final ScreenLoaded INSTANCE = new ScreenLoaded();

        private ScreenLoaded() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: ScanCoreBlePackageInteractor.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00052\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011HÖ\u0083\u0004J\n\u0010\u0012\u001a\u00020\u0013HÖ\u0081\u0004J\n\u0010\u0014\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/amazon/rabbit/android/accesspoints/presentation/scancoreblelockerspackage/ScanCoreBlePackageEvent$SendResult;", "Lcom/amazon/rabbit/android/accesspoints/presentation/scancoreblelockerspackage/ScanCoreBlePackageEvent;", "trackingId", "", "success", "", "<init>", "(Ljava/lang/String;Z)V", "getTrackingId", "()Ljava/lang/String;", "getSuccess", "()Z", "component1", "component2", "copy", "equals", "other", "", "hashCode", "", "toString", "RabbitAndroidAccessPoints_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class SendResult extends ScanCoreBlePackageEvent {
        private final boolean success;
        private final String trackingId;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SendResult(String trackingId, boolean z2) {
            super(null);
            Intrinsics.checkNotNullParameter(trackingId, "trackingId");
            this.trackingId = trackingId;
            this.success = z2;
        }

        public static /* synthetic */ SendResult copy$default(SendResult sendResult, String str, boolean z2, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = sendResult.trackingId;
            }
            if ((i2 & 2) != 0) {
                z2 = sendResult.success;
            }
            return sendResult.copy(str, z2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getTrackingId() {
            return this.trackingId;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final boolean getSuccess() {
            return this.success;
        }

        public final SendResult copy(String trackingId, boolean success) {
            Intrinsics.checkNotNullParameter(trackingId, "trackingId");
            return new SendResult(trackingId, success);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof SendResult)) {
                return false;
            }
            SendResult sendResult = (SendResult) other;
            return Intrinsics.areEqual(this.trackingId, sendResult.trackingId) && this.success == sendResult.success;
        }

        public final boolean getSuccess() {
            return this.success;
        }

        public final String getTrackingId() {
            return this.trackingId;
        }

        public int hashCode() {
            return Boolean.hashCode(this.success) + (this.trackingId.hashCode() * 31);
        }

        public String toString() {
            return FloatFloatMap$$ExternalSyntheticOutline1.m("SendResult(trackingId=", this.trackingId, ", success=", CrashDetailKeys.CLOSED_PARENTHESIS, this.success);
        }
    }

    private ScanCoreBlePackageEvent() {
    }

    public /* synthetic */ ScanCoreBlePackageEvent(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}

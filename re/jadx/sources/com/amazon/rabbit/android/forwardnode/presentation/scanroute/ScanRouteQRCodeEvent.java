package com.amazon.rabbit.android.forwardnode.presentation.scanroute;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ScanRouteQRCodeInteractor.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0004\u0004\u0005\u0006\u0007B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0004\b\t\n\u000b¨\u0006\f"}, d2 = {"Lcom/amazon/rabbit/android/forwardnode/presentation/scanroute/ScanRouteQRCodeEvent;", "", "<init>", "()V", "OnFooterButtonTapped", "OnManualEntrySelected", "OnScan", "OnImmediateAlert", "Lcom/amazon/rabbit/android/forwardnode/presentation/scanroute/ScanRouteQRCodeEvent$OnFooterButtonTapped;", "Lcom/amazon/rabbit/android/forwardnode/presentation/scanroute/ScanRouteQRCodeEvent$OnImmediateAlert;", "Lcom/amazon/rabbit/android/forwardnode/presentation/scanroute/ScanRouteQRCodeEvent$OnManualEntrySelected;", "Lcom/amazon/rabbit/android/forwardnode/presentation/scanroute/ScanRouteQRCodeEvent$OnScan;", "RabbitForwardNode-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class ScanRouteQRCodeEvent {

    /* JADX INFO: compiled from: ScanRouteQRCodeInteractor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/forwardnode/presentation/scanroute/ScanRouteQRCodeEvent$OnFooterButtonTapped;", "Lcom/amazon/rabbit/android/forwardnode/presentation/scanroute/ScanRouteQRCodeEvent;", "<init>", "()V", "RabbitForwardNode-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class OnFooterButtonTapped extends ScanRouteQRCodeEvent {
        public static final OnFooterButtonTapped INSTANCE = new OnFooterButtonTapped();

        private OnFooterButtonTapped() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: ScanRouteQRCodeInteractor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/forwardnode/presentation/scanroute/ScanRouteQRCodeEvent$OnImmediateAlert;", "Lcom/amazon/rabbit/android/forwardnode/presentation/scanroute/ScanRouteQRCodeEvent;", "<init>", "()V", "RabbitForwardNode-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class OnImmediateAlert extends ScanRouteQRCodeEvent {
        public static final OnImmediateAlert INSTANCE = new OnImmediateAlert();

        private OnImmediateAlert() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: ScanRouteQRCodeInteractor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/forwardnode/presentation/scanroute/ScanRouteQRCodeEvent$OnManualEntrySelected;", "Lcom/amazon/rabbit/android/forwardnode/presentation/scanroute/ScanRouteQRCodeEvent;", "<init>", "()V", "RabbitForwardNode-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class OnManualEntrySelected extends ScanRouteQRCodeEvent {
        public static final OnManualEntrySelected INSTANCE = new OnManualEntrySelected();

        private OnManualEntrySelected() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: ScanRouteQRCodeInteractor.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/amazon/rabbit/android/forwardnode/presentation/scanroute/ScanRouteQRCodeEvent$OnScan;", "Lcom/amazon/rabbit/android/forwardnode/presentation/scanroute/ScanRouteQRCodeEvent;", "scannedValue", "", "<init>", "(Ljava/lang/String;)V", "getScannedValue", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "RabbitForwardNode-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class OnScan extends ScanRouteQRCodeEvent {
        private final String scannedValue;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OnScan(String scannedValue) {
            super(null);
            Intrinsics.checkNotNullParameter(scannedValue, "scannedValue");
            this.scannedValue = scannedValue;
        }

        public static /* synthetic */ OnScan copy$default(OnScan onScan, String str, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = onScan.scannedValue;
            }
            return onScan.copy(str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getScannedValue() {
            return this.scannedValue;
        }

        public final OnScan copy(String scannedValue) {
            Intrinsics.checkNotNullParameter(scannedValue, "scannedValue");
            return new OnScan(scannedValue);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof OnScan) && Intrinsics.areEqual(this.scannedValue, ((OnScan) other).scannedValue);
        }

        public final String getScannedValue() {
            return this.scannedValue;
        }

        public int hashCode() {
            return this.scannedValue.hashCode();
        }

        public String toString() {
            return GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0.m("OnScan(scannedValue=", this.scannedValue, CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    private ScanRouteQRCodeEvent() {
    }

    public /* synthetic */ ScanRouteQRCodeEvent(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}

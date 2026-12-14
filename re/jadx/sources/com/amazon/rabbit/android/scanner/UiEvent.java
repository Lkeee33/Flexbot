package com.amazon.rabbit.android.scanner;

import com.google.mlkit.common.sdkinternal.OptionalModuleUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: UiEvent.kt */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b0\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t¨\u0006\n"}, d2 = {"Lcom/amazon/rabbit/android/scanner/UiEvent;", "", "<init>", "()V", "ScanBarcode", "ToggleFlashlight", "Ready", "Lcom/amazon/rabbit/android/scanner/UiEvent$Ready;", "Lcom/amazon/rabbit/android/scanner/UiEvent$ScanBarcode;", "Lcom/amazon/rabbit/android/scanner/UiEvent$ToggleFlashlight;", "RabbitAndroidScanner_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class UiEvent {

    /* JADX INFO: compiled from: UiEvent.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/scanner/UiEvent$Ready;", "Lcom/amazon/rabbit/android/scanner/UiEvent;", "<init>", "()V", "RabbitAndroidScanner_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Ready extends UiEvent {
        public static final Ready INSTANCE = new Ready();

        private Ready() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: UiEvent.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/amazon/rabbit/android/scanner/UiEvent$ScanBarcode;", "Lcom/amazon/rabbit/android/scanner/UiEvent;", OptionalModuleUtils.BARCODE, "", "scanMethod", "Lcom/amazon/rabbit/android/scanner/ScanMethod;", "<init>", "(Ljava/lang/String;Lcom/amazon/rabbit/android/scanner/ScanMethod;)V", "getBarcode", "()Ljava/lang/String;", "getScanMethod", "()Lcom/amazon/rabbit/android/scanner/ScanMethod;", "RabbitAndroidScanner_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class ScanBarcode extends UiEvent {
        private final String barcode;
        private final ScanMethod scanMethod;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ScanBarcode(String barcode, ScanMethod scanMethod) {
            super(null);
            Intrinsics.checkNotNullParameter(barcode, "barcode");
            Intrinsics.checkNotNullParameter(scanMethod, "scanMethod");
            this.barcode = barcode;
            this.scanMethod = scanMethod;
        }

        public final String getBarcode() {
            return this.barcode;
        }

        public final ScanMethod getScanMethod() {
            return this.scanMethod;
        }
    }

    /* JADX INFO: compiled from: UiEvent.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/amazon/rabbit/android/scanner/UiEvent$ToggleFlashlight;", "Lcom/amazon/rabbit/android/scanner/UiEvent;", "enabled", "", "<init>", "(Z)V", "getEnabled", "()Z", "RabbitAndroidScanner_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class ToggleFlashlight extends UiEvent {
        private final boolean enabled;

        public ToggleFlashlight(boolean z2) {
            super(null);
            this.enabled = z2;
        }

        public final boolean getEnabled() {
            return this.enabled;
        }
    }

    private UiEvent() {
    }

    public /* synthetic */ UiEvent(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}

package com.amazon.rabbit.android.scanner.id;

import com.amazon.rabbit.android.delivery.util.StandardDeliveryMetrics;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: IdScannerDataType.kt */
/* JADX INFO: loaded from: classes11.dex */
@Deprecated
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0005\b\t\n\u000b\fB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003R\u0012\u0010\u0004\u001a\u00020\u0005X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007\u0082\u0001\u0005\r\u000e\u000f\u0010\u0011¨\u0006\u0012"}, d2 = {"Lcom/amazon/rabbit/android/scanner/id/IdScannerOverlayType;", "", "<init>", "()V", "auto", "", "getAuto", "()Z", "Auto", StandardDeliveryMetrics.NONE, "IdCard", "Passport", "Barcode", "Lcom/amazon/rabbit/android/scanner/id/IdScannerOverlayType$Auto;", "Lcom/amazon/rabbit/android/scanner/id/IdScannerOverlayType$Barcode;", "Lcom/amazon/rabbit/android/scanner/id/IdScannerOverlayType$IdCard;", "Lcom/amazon/rabbit/android/scanner/id/IdScannerOverlayType$None;", "Lcom/amazon/rabbit/android/scanner/id/IdScannerOverlayType$Passport;", "RabbitAndroidScanner_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class IdScannerOverlayType {

    /* JADX INFO: compiled from: IdScannerDataType.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/amazon/rabbit/android/scanner/id/IdScannerOverlayType$Auto;", "Lcom/amazon/rabbit/android/scanner/id/IdScannerOverlayType;", "<init>", "()V", "auto", "", "getAuto", "()Z", "RabbitAndroidScanner_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Auto extends IdScannerOverlayType {
        public static final Auto INSTANCE = new Auto();
        private static final boolean auto = false;

        private Auto() {
            super(null);
        }

        @Override // com.amazon.rabbit.android.scanner.id.IdScannerOverlayType
        public boolean getAuto() {
            return auto;
        }
    }

    /* JADX INFO: compiled from: IdScannerDataType.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/amazon/rabbit/android/scanner/id/IdScannerOverlayType$Barcode;", "Lcom/amazon/rabbit/android/scanner/id/IdScannerOverlayType;", "<init>", "()V", "auto", "", "getAuto", "()Z", "RabbitAndroidScanner_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Barcode extends IdScannerOverlayType {
        public static final Barcode INSTANCE = new Barcode();
        private static final boolean auto = false;

        private Barcode() {
            super(null);
        }

        @Override // com.amazon.rabbit.android.scanner.id.IdScannerOverlayType
        public boolean getAuto() {
            return auto;
        }
    }

    /* JADX INFO: compiled from: IdScannerDataType.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/amazon/rabbit/android/scanner/id/IdScannerOverlayType$IdCard;", "Lcom/amazon/rabbit/android/scanner/id/IdScannerOverlayType;", "<init>", "()V", "auto", "", "getAuto", "()Z", "RabbitAndroidScanner_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class IdCard extends IdScannerOverlayType {
        public static final IdCard INSTANCE = new IdCard();
        private static final boolean auto = false;

        private IdCard() {
            super(null);
        }

        @Override // com.amazon.rabbit.android.scanner.id.IdScannerOverlayType
        public boolean getAuto() {
            return auto;
        }
    }

    /* JADX INFO: compiled from: IdScannerDataType.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/amazon/rabbit/android/scanner/id/IdScannerOverlayType$None;", "Lcom/amazon/rabbit/android/scanner/id/IdScannerOverlayType;", "<init>", "()V", "auto", "", "getAuto", "()Z", "RabbitAndroidScanner_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class None extends IdScannerOverlayType {
        public static final None INSTANCE = new None();
        private static final boolean auto = false;

        private None() {
            super(null);
        }

        @Override // com.amazon.rabbit.android.scanner.id.IdScannerOverlayType
        public boolean getAuto() {
            return auto;
        }
    }

    /* JADX INFO: compiled from: IdScannerDataType.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/amazon/rabbit/android/scanner/id/IdScannerOverlayType$Passport;", "Lcom/amazon/rabbit/android/scanner/id/IdScannerOverlayType;", "<init>", "()V", "auto", "", "getAuto", "()Z", "RabbitAndroidScanner_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Passport extends IdScannerOverlayType {
        public static final Passport INSTANCE = new Passport();
        private static final boolean auto = false;

        private Passport() {
            super(null);
        }

        @Override // com.amazon.rabbit.android.scanner.id.IdScannerOverlayType
        public boolean getAuto() {
            return auto;
        }
    }

    private IdScannerOverlayType() {
    }

    public /* synthetic */ IdScannerOverlayType(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public abstract boolean getAuto();
}

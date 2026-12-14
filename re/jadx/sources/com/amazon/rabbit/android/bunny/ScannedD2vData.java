package com.amazon.rabbit.android.bunny;

import androidx.compose.animation.core.CubicBezierEasing$$ExternalSyntheticOutline0;
import com.amazon.bivis.middleware.utils.Logger;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt__StringsKt;

/* JADX INFO: compiled from: D2vVinProvider.kt */
/* JADX INFO: loaded from: classes28.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u0000 \u001a2\u00020\u0001:\u0001\u001aB'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0007HÆ\u0003J+\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001J\u0014\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0017\u001a\u00020\u0018HÖ\u0081\u0004J\n\u0010\u0019\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001b"}, d2 = {"Lcom/amazon/rabbit/android/bunny/ScannedD2vData;", "", "vin", "", "encodedKey", "Lcom/amazon/rabbit/android/bunny/ScannedEncodedPublicKey;", "dittoMetaData", "Lcom/amazon/rabbit/android/bunny/QrCodeMetadata;", "<init>", "(Ljava/lang/String;Lcom/amazon/rabbit/android/bunny/ScannedEncodedPublicKey;Lcom/amazon/rabbit/android/bunny/QrCodeMetadata;)V", "getVin", "()Ljava/lang/String;", "getEncodedKey", "()Lcom/amazon/rabbit/android/bunny/ScannedEncodedPublicKey;", "getDittoMetaData", "()Lcom/amazon/rabbit/android/bunny/QrCodeMetadata;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "Companion", "RabbitBunnyIntegration-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class ScannedD2vData {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final String SCANNED_ITEMS_DELIMITER = ":";
    private final QrCodeMetadata dittoMetaData;
    private final ScannedEncodedPublicKey encodedKey;
    private final String vin;

    /* JADX INFO: compiled from: D2vVinProvider.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0005R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lcom/amazon/rabbit/android/bunny/ScannedD2vData$Companion;", "", "<init>", "()V", "SCANNED_ITEMS_DELIMITER", "", "fromScannedQRCodeValue", "Lcom/amazon/rabbit/android/bunny/ScannedD2vData;", "value", "RabbitBunnyIntegration-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final ScannedD2vData fromScannedQRCodeValue(String value) {
            Intrinsics.checkNotNullParameter(value, "value");
            List<String> listSplit$default = StringsKt__StringsKt.split$default((CharSequence) StringsKt__StringsKt.trim((CharSequence) new Regex("[\\s|\b]").replace(value, "")).toString(), new String[]{":"}, false, 0, 6, (Object) null);
            String str = listSplit$default.get(0);
            Locale ENGLISH = Locale.ENGLISH;
            Intrinsics.checkNotNullExpressionValue(ENGLISH, "ENGLISH");
            String upperCase = str.toUpperCase(ENGLISH);
            Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
            DittoQrCodeMetadata scannedDittoQrCodeOrNull = DittoQrCodeMetadata.INSTANCE.parseScannedDittoQrCodeOrNull(value);
            if (scannedDittoQrCodeOrNull != null) {
                return new ScannedD2vData(upperCase, null, scannedDittoQrCodeOrNull.getMetadata(), 2, null);
            }
            return new ScannedD2vData(upperCase, ScannedEncodedPublicKey.INSTANCE.fromScannedQRCodeItems(listSplit$default), null, 4, null);
        }
    }

    public ScannedD2vData(String vin, ScannedEncodedPublicKey scannedEncodedPublicKey, QrCodeMetadata qrCodeMetadata) {
        Intrinsics.checkNotNullParameter(vin, "vin");
        this.vin = vin;
        this.encodedKey = scannedEncodedPublicKey;
        this.dittoMetaData = qrCodeMetadata;
        if (vin.length() > 0) {
            return;
        }
        Logger logger = Logger.INSTANCE;
        CubicBezierEasing$$ExternalSyntheticOutline0.m("lookupClass(...)", logger, "VIN cannot be empty!", logger.getTAG());
        Unit.INSTANCE.getClass();
        throw new IllegalArgumentException("kotlin.Unit");
    }

    public /* synthetic */ ScannedD2vData(String str, ScannedEncodedPublicKey scannedEncodedPublicKey, QrCodeMetadata qrCodeMetadata, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i2 & 2) != 0 ? null : scannedEncodedPublicKey, (i2 & 4) != 0 ? null : qrCodeMetadata);
    }

    public static /* synthetic */ ScannedD2vData copy$default(ScannedD2vData scannedD2vData, String str, ScannedEncodedPublicKey scannedEncodedPublicKey, QrCodeMetadata qrCodeMetadata, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = scannedD2vData.vin;
        }
        if ((i2 & 2) != 0) {
            scannedEncodedPublicKey = scannedD2vData.encodedKey;
        }
        if ((i2 & 4) != 0) {
            qrCodeMetadata = scannedD2vData.dittoMetaData;
        }
        return scannedD2vData.copy(str, scannedEncodedPublicKey, qrCodeMetadata);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getVin() {
        return this.vin;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final ScannedEncodedPublicKey getEncodedKey() {
        return this.encodedKey;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final QrCodeMetadata getDittoMetaData() {
        return this.dittoMetaData;
    }

    public final ScannedD2vData copy(String vin, ScannedEncodedPublicKey encodedKey, QrCodeMetadata dittoMetaData) {
        Intrinsics.checkNotNullParameter(vin, "vin");
        return new ScannedD2vData(vin, encodedKey, dittoMetaData);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ScannedD2vData)) {
            return false;
        }
        ScannedD2vData scannedD2vData = (ScannedD2vData) other;
        return Intrinsics.areEqual(this.vin, scannedD2vData.vin) && Intrinsics.areEqual(this.encodedKey, scannedD2vData.encodedKey) && Intrinsics.areEqual(this.dittoMetaData, scannedD2vData.dittoMetaData);
    }

    public final QrCodeMetadata getDittoMetaData() {
        return this.dittoMetaData;
    }

    public final ScannedEncodedPublicKey getEncodedKey() {
        return this.encodedKey;
    }

    public final String getVin() {
        return this.vin;
    }

    public int hashCode() {
        int iHashCode = this.vin.hashCode() * 31;
        ScannedEncodedPublicKey scannedEncodedPublicKey = this.encodedKey;
        int iHashCode2 = (iHashCode + (scannedEncodedPublicKey == null ? 0 : scannedEncodedPublicKey.hashCode())) * 31;
        QrCodeMetadata qrCodeMetadata = this.dittoMetaData;
        return iHashCode2 + (qrCodeMetadata != null ? qrCodeMetadata.hashCode() : 0);
    }

    public String toString() {
        return "ScannedD2vData(vin=" + this.vin + ", encodedKey=" + this.encodedKey + ", dittoMetaData=" + this.dittoMetaData + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}

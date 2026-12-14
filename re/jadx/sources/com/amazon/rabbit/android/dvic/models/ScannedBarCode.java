package com.amazon.rabbit.android.dvic.models;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.log.RLog;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt__StringsKt;

/* JADX INFO: compiled from: ScannedBarCode.kt */
/* JADX INFO: loaded from: classes4.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0003\b\u0087\b\u0018\u0000 \u001a2\u00020\u0001:\u0001\u001aB\u001b\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u001f\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0014\u0010\u0015\u001a\u00020\r2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0017\u001a\u00020\u0018HÖ\u0081\u0004J\n\u0010\u0019\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\f\u001a\u00020\r8F¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0010\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u000b¨\u0006\u001b"}, d2 = {"Lcom/amazon/rabbit/android/dvic/models/ScannedBarCode;", "", "vin", "", "encodedKey", "Lcom/amazon/rabbit/android/dvic/models/ScannedEncodedKey;", "<init>", "(Ljava/lang/String;Lcom/amazon/rabbit/android/dvic/models/ScannedEncodedKey;)V", "getVin", "()Ljava/lang/String;", "getEncodedKey", "()Lcom/amazon/rabbit/android/dvic/models/ScannedEncodedKey;", "hasEncodedKey", "", "getHasEncodedKey", "()Z", "ensureEncodedKey", "getEnsureEncodedKey", "component1", "component2", "copy", "equals", "other", "hashCode", "", "toString", "Companion", "RabbitDriverToVehicle-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class ScannedBarCode {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final String SCANNED_ITEMS_DELIMITER = ":";
    private final ScannedEncodedKey encodedKey;
    private final String vin;

    /* JADX INFO: compiled from: ScannedBarCode.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0005R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lcom/amazon/rabbit/android/dvic/models/ScannedBarCode$Companion;", "", "<init>", "()V", "SCANNED_ITEMS_DELIMITER", "", "fromScannedValue", "Lcom/amazon/rabbit/android/dvic/models/ScannedBarCode;", "value", "RabbitDriverToVehicle-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final ScannedBarCode fromScannedValue(String value) {
            Intrinsics.checkNotNullParameter(value, "value");
            List<String> listSplit$default = StringsKt__StringsKt.split$default((CharSequence) StringsKt__StringsKt.trim((CharSequence) new Regex("[\\s|\b]").replace(value, "")).toString(), new String[]{":"}, false, 0, 6, (Object) null);
            return new ScannedBarCode(listSplit$default.get(0), ScannedEncodedKey.INSTANCE.fromScannedItems(listSplit$default));
        }
    }

    public ScannedBarCode(String vin, ScannedEncodedKey scannedEncodedKey) {
        Intrinsics.checkNotNullParameter(vin, "vin");
        this.vin = vin;
        this.encodedKey = scannedEncodedKey;
        if (vin.length() <= 0) {
            throw new IllegalArgumentException(Integer.valueOf(RLog.e("ScannedBarCode", "VIN cannot be empty!")).toString());
        }
    }

    public /* synthetic */ ScannedBarCode(String str, ScannedEncodedKey scannedEncodedKey, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i2 & 2) != 0 ? null : scannedEncodedKey);
    }

    public static /* synthetic */ ScannedBarCode copy$default(ScannedBarCode scannedBarCode, String str, ScannedEncodedKey scannedEncodedKey, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = scannedBarCode.vin;
        }
        if ((i2 & 2) != 0) {
            scannedEncodedKey = scannedBarCode.encodedKey;
        }
        return scannedBarCode.copy(str, scannedEncodedKey);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getVin() {
        return this.vin;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final ScannedEncodedKey getEncodedKey() {
        return this.encodedKey;
    }

    public final ScannedBarCode copy(String vin, ScannedEncodedKey encodedKey) {
        Intrinsics.checkNotNullParameter(vin, "vin");
        return new ScannedBarCode(vin, encodedKey);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ScannedBarCode)) {
            return false;
        }
        ScannedBarCode scannedBarCode = (ScannedBarCode) other;
        return Intrinsics.areEqual(this.vin, scannedBarCode.vin) && Intrinsics.areEqual(this.encodedKey, scannedBarCode.encodedKey);
    }

    public final ScannedEncodedKey getEncodedKey() {
        return this.encodedKey;
    }

    public final ScannedEncodedKey getEnsureEncodedKey() {
        ScannedEncodedKey scannedEncodedKey = this.encodedKey;
        if (scannedEncodedKey != null) {
            return scannedEncodedKey;
        }
        throw new IllegalStateException("Encoded key is not present");
    }

    public final boolean getHasEncodedKey() {
        return this.encodedKey != null;
    }

    public final String getVin() {
        return this.vin;
    }

    public int hashCode() {
        int iHashCode = this.vin.hashCode() * 31;
        ScannedEncodedKey scannedEncodedKey = this.encodedKey;
        return iHashCode + (scannedEncodedKey == null ? 0 : scannedEncodedKey.hashCode());
    }

    public String toString() {
        return "ScannedBarCode(vin=" + this.vin + ", encodedKey=" + this.encodedKey + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}

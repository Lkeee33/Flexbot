package com.amazon.rabbit.android.shared.parsemaskedpin;

import androidx.collection.DoubleList$$ExternalSyntheticOutline0;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ParseMaskedPINContract.kt */
/* JADX INFO: loaded from: classes11.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0081\b\u0018\u00002\u00020\u0001BC\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0007\u0012\u0014\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0005HÆ\u0003J\u0015\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0007HÆ\u0003J\u0017\u0010\u0015\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0007HÆ\u0003JM\u0010\u0016\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\u0014\b\u0002\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u00072\u0016\b\u0002\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0007HÆ\u0001J\u0014\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001a\u001a\u00020\u001bHÖ\u0081\u0004J\n\u0010\u001c\u001a\u00020\u0003HÖ\u0081\u0004R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u001d\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u001f\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010¨\u0006\u001d"}, d2 = {"Lcom/amazon/rabbit/android/shared/parsemaskedpin/ParseMaskedPINContract;", "", "maskedPIN", "", "PINType", "Lcom/amazon/rabbit/android/shared/parsemaskedpin/PINType;", "PINAttributes", "", "metricAttributes", "<init>", "(Ljava/lang/String;Lcom/amazon/rabbit/android/shared/parsemaskedpin/PINType;Ljava/util/Map;Ljava/util/Map;)V", "getMaskedPIN", "()Ljava/lang/String;", "getPINType", "()Lcom/amazon/rabbit/android/shared/parsemaskedpin/PINType;", "getPINAttributes", "()Ljava/util/Map;", "getMetricAttributes", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "RabbitAndroidCommon_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class ParseMaskedPINContract {
    public static final int $stable = 8;
    private final Map<String, String> PINAttributes;
    private final PINType PINType;
    private final String maskedPIN;
    private final Map<String, String> metricAttributes;

    public ParseMaskedPINContract(String str, PINType PINType, Map<String, String> PINAttributes, Map<String, String> map) {
        Intrinsics.checkNotNullParameter(PINType, "PINType");
        Intrinsics.checkNotNullParameter(PINAttributes, "PINAttributes");
        this.maskedPIN = str;
        this.PINType = PINType;
        this.PINAttributes = PINAttributes;
        this.metricAttributes = map;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ParseMaskedPINContract copy$default(ParseMaskedPINContract parseMaskedPINContract, String str, PINType pINType, Map map, Map map2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = parseMaskedPINContract.maskedPIN;
        }
        if ((i2 & 2) != 0) {
            pINType = parseMaskedPINContract.PINType;
        }
        if ((i2 & 4) != 0) {
            map = parseMaskedPINContract.PINAttributes;
        }
        if ((i2 & 8) != 0) {
            map2 = parseMaskedPINContract.metricAttributes;
        }
        return parseMaskedPINContract.copy(str, pINType, map, map2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getMaskedPIN() {
        return this.maskedPIN;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final PINType getPINType() {
        return this.PINType;
    }

    public final Map<String, String> component3() {
        return this.PINAttributes;
    }

    public final Map<String, String> component4() {
        return this.metricAttributes;
    }

    public final ParseMaskedPINContract copy(String maskedPIN, PINType PINType, Map<String, String> PINAttributes, Map<String, String> metricAttributes) {
        Intrinsics.checkNotNullParameter(PINType, "PINType");
        Intrinsics.checkNotNullParameter(PINAttributes, "PINAttributes");
        return new ParseMaskedPINContract(maskedPIN, PINType, PINAttributes, metricAttributes);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ParseMaskedPINContract)) {
            return false;
        }
        ParseMaskedPINContract parseMaskedPINContract = (ParseMaskedPINContract) other;
        return Intrinsics.areEqual(this.maskedPIN, parseMaskedPINContract.maskedPIN) && this.PINType == parseMaskedPINContract.PINType && Intrinsics.areEqual(this.PINAttributes, parseMaskedPINContract.PINAttributes) && Intrinsics.areEqual(this.metricAttributes, parseMaskedPINContract.metricAttributes);
    }

    public final String getMaskedPIN() {
        return this.maskedPIN;
    }

    public final Map<String, String> getMetricAttributes() {
        return this.metricAttributes;
    }

    public final Map<String, String> getPINAttributes() {
        return this.PINAttributes;
    }

    public final PINType getPINType() {
        return this.PINType;
    }

    public int hashCode() {
        String str = this.maskedPIN;
        int iM = DoubleList$$ExternalSyntheticOutline0.m(this.PINAttributes, (this.PINType.hashCode() + ((str == null ? 0 : str.hashCode()) * 31)) * 31, 31);
        Map<String, String> map = this.metricAttributes;
        return iM + (map != null ? map.hashCode() : 0);
    }

    public String toString() {
        return "ParseMaskedPINContract(maskedPIN=" + this.maskedPIN + ", PINType=" + this.PINType + ", PINAttributes=" + this.PINAttributes + ", metricAttributes=" + this.metricAttributes + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}

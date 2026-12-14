package com.amazon.rabbit.lapin.stringservice;

import a.C0742g$$ExternalSyntheticOutline0;
import android.icu.text.PluralRules;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.eva.core.config.secsv2.model.Keys;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import defpackage.MetricSchema$$ExternalSyntheticOutline3;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import kotlinx.serialization.internal.StringSerializer;

/* JADX INFO: compiled from: StringsV2.kt */
/* JADX INFO: loaded from: classes8.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 12\u00020\u0001:\u000201BK\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003¢\u0006\u0004\b\t\u0010\nBW\b\u0010\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\t\u0010\u000fJ\u0016\u0010\u0017\u001a\u00020\u00032\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001bJ\u0018\u0010\u001c\u001a\u00020\u00032\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001bH\u0002J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\"\u001a\u00020\u0003HÆ\u0003JO\u0010#\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\b\u001a\u00020\u0003HÆ\u0001J\u0014\u0010$\u001a\u00020%2\b\u0010\b\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010&\u001a\u00020\fHÖ\u0081\u0004J\n\u0010'\u001a\u00020\u0003HÖ\u0081\u0004J%\u0010(\u001a\u00020)2\u0006\u0010*\u001a\u00020\u00002\u0006\u0010+\u001a\u00020,2\u0006\u0010-\u001a\u00020.H\u0001¢\u0006\u0002\b/R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0011R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0011R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0011R\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0011¨\u00062"}, d2 = {"Lcom/amazon/rabbit/lapin/stringservice/PluralStrings;", "", "zero", "", "one", "two", "few", "many", "other", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getZero", "()Ljava/lang/String;", "getOne", "getTwo", "getFew", "getMany", "getOther", "getString", Keys.NUM, "", "locale", "Ljava/util/Locale;", "getPluralRule", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$LapinCommon_Kotlin_release", "$serializer", "Companion", "LapinCommon-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
@Serializable
public final /* data */ class PluralStrings {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final String few;
    private final String many;
    private final String one;
    private final String other;
    private final String two;
    private final String zero;

    /* JADX INFO: compiled from: StringsV2.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/amazon/rabbit/lapin/stringservice/PluralStrings$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/amazon/rabbit/lapin/stringservice/PluralStrings;", "LapinCommon-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final KSerializer<PluralStrings> serializer() {
            return PluralStrings$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ PluralStrings(int i2, String str, String str2, String str3, String str4, String str5, String str6, SerializationConstructorMarker serializationConstructorMarker) {
        if (32 != (i2 & 32)) {
            PluginExceptionsKt.throwMissingFieldException(i2, 32, PluralStrings$$serializer.INSTANCE.getDescriptor());
        }
        if ((i2 & 1) == 0) {
            this.zero = null;
        } else {
            this.zero = str;
        }
        if ((i2 & 2) == 0) {
            this.one = null;
        } else {
            this.one = str2;
        }
        if ((i2 & 4) == 0) {
            this.two = null;
        } else {
            this.two = str3;
        }
        if ((i2 & 8) == 0) {
            this.few = null;
        } else {
            this.few = str4;
        }
        if ((i2 & 16) == 0) {
            this.many = null;
        } else {
            this.many = str5;
        }
        this.other = str6;
    }

    public PluralStrings(String str, String str2, String str3, String str4, String str5, String other) {
        Intrinsics.checkNotNullParameter(other, "other");
        this.zero = str;
        this.one = str2;
        this.two = str3;
        this.few = str4;
        this.many = str5;
        this.other = other;
    }

    public /* synthetic */ PluralStrings(String str, String str2, String str3, String str4, String str5, String str6, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : str, (i2 & 2) != 0 ? null : str2, (i2 & 4) != 0 ? null : str3, (i2 & 8) != 0 ? null : str4, (i2 & 16) != 0 ? null : str5, str6);
    }

    public static /* synthetic */ PluralStrings copy$default(PluralStrings pluralStrings, String str, String str2, String str3, String str4, String str5, String str6, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = pluralStrings.zero;
        }
        if ((i2 & 2) != 0) {
            str2 = pluralStrings.one;
        }
        if ((i2 & 4) != 0) {
            str3 = pluralStrings.two;
        }
        if ((i2 & 8) != 0) {
            str4 = pluralStrings.few;
        }
        if ((i2 & 16) != 0) {
            str5 = pluralStrings.many;
        }
        if ((i2 & 32) != 0) {
            str6 = pluralStrings.other;
        }
        String str7 = str5;
        String str8 = str6;
        return pluralStrings.copy(str, str2, str3, str4, str7, str8);
    }

    private final String getPluralRule(long num, Locale locale) {
        String strSelect = PluralRules.forLocale(locale, PluralRules.PluralType.CARDINAL).select(num);
        Intrinsics.checkNotNullExpressionValue(strSelect, "select(...)");
        return strSelect;
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$LapinCommon_Kotlin_release(PluralStrings self, CompositeEncoder output, SerialDescriptor serialDesc) {
        if (output.shouldEncodeElementDefault(serialDesc, 0) || self.zero != null) {
            output.encodeNullableSerializableElement(serialDesc, 0, StringSerializer.INSTANCE, self.zero);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 1) || self.one != null) {
            output.encodeNullableSerializableElement(serialDesc, 1, StringSerializer.INSTANCE, self.one);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 2) || self.two != null) {
            output.encodeNullableSerializableElement(serialDesc, 2, StringSerializer.INSTANCE, self.two);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 3) || self.few != null) {
            output.encodeNullableSerializableElement(serialDesc, 3, StringSerializer.INSTANCE, self.few);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 4) || self.many != null) {
            output.encodeNullableSerializableElement(serialDesc, 4, StringSerializer.INSTANCE, self.many);
        }
        output.encodeStringElement(serialDesc, 5, self.other);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getZero() {
        return this.zero;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getOne() {
        return this.one;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getTwo() {
        return this.two;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getFew() {
        return this.few;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getMany() {
        return this.many;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getOther() {
        return this.other;
    }

    public final PluralStrings copy(String zero, String one, String two, String few, String many, String other) {
        Intrinsics.checkNotNullParameter(other, "other");
        return new PluralStrings(zero, one, two, few, many, other);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PluralStrings)) {
            return false;
        }
        PluralStrings pluralStrings = (PluralStrings) other;
        return Intrinsics.areEqual(this.zero, pluralStrings.zero) && Intrinsics.areEqual(this.one, pluralStrings.one) && Intrinsics.areEqual(this.two, pluralStrings.two) && Intrinsics.areEqual(this.few, pluralStrings.few) && Intrinsics.areEqual(this.many, pluralStrings.many) && Intrinsics.areEqual(this.other, pluralStrings.other);
    }

    public final String getFew() {
        return this.few;
    }

    public final String getMany() {
        return this.many;
    }

    public final String getOne() {
        return this.one;
    }

    public final String getOther() {
        return this.other;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:23:0x0049  */
    public final String getString(long num, Locale locale) {
        String str;
        Intrinsics.checkNotNullParameter(locale, "locale");
        switch (getPluralRule(num, locale)) {
            case "few":
                str = this.few;
                break;
            case "one":
                str = this.one;
                break;
            case "two":
                str = this.two;
                break;
            case "many":
                str = this.many;
                break;
            case "zero":
                str = this.zero;
                break;
            default:
                str = this.other;
                break;
        }
        return str == null ? this.other : str;
    }

    public final String getTwo() {
        return this.two;
    }

    public final String getZero() {
        return this.zero;
    }

    public int hashCode() {
        String str = this.zero;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.one;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.two;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.few;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.many;
        return this.other.hashCode() + ((iHashCode4 + (str5 != null ? str5.hashCode() : 0)) * 31);
    }

    public String toString() {
        String str = this.zero;
        String str2 = this.one;
        String str3 = this.two;
        String str4 = this.few;
        String str5 = this.many;
        String str6 = this.other;
        StringBuilder sbM = MetricSchema$$ExternalSyntheticOutline2.m("PluralStrings(zero=", str, ", one=", str2, ", two=");
        MetricSchema$$ExternalSyntheticOutline3.m(sbM, str3, ", few=", str4, ", many=");
        return C0742g$$ExternalSyntheticOutline0.m(sbM, str5, ", other=", str6, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}

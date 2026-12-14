package com.amazon.rabbit.lapin.stringservice;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: StringsV2.kt */
/* JADX INFO: loaded from: classes8.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B3\u0012\u0014\u0010\u0002\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\u0014\u0010\u0005\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\f\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J\u0017\u0010\r\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0003HÆ\u0003J9\u0010\u000e\u001a\u00020\u00002\u0016\b\u0002\u0010\u0002\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\u0016\b\u0002\u0010\u0005\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0003HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0012\u001a\u00020\u0013HÖ\u0081\u0004J\n\u0010\u0014\u001a\u00020\u0004HÖ\u0081\u0004R\u001f\u0010\u0002\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u001f\u0010\u0005\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\n¨\u0006\u0015"}, d2 = {"Lcom/amazon/rabbit/lapin/stringservice/StringsV2;", "", "singular", "", "", "plurals", "Lcom/amazon/rabbit/lapin/stringservice/PluralStrings;", "<init>", "(Ljava/util/Map;Ljava/util/Map;)V", "getSingular", "()Ljava/util/Map;", "getPlurals", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "LapinCommon-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class StringsV2 {
    public static final int $stable = 8;
    private final Map<String, PluralStrings> plurals;
    private final Map<String, String> singular;

    public StringsV2(Map<String, String> map, Map<String, PluralStrings> map2) {
        this.singular = map;
        this.plurals = map2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ StringsV2 copy$default(StringsV2 stringsV2, Map map, Map map2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            map = stringsV2.singular;
        }
        if ((i2 & 2) != 0) {
            map2 = stringsV2.plurals;
        }
        return stringsV2.copy(map, map2);
    }

    public final Map<String, String> component1() {
        return this.singular;
    }

    public final Map<String, PluralStrings> component2() {
        return this.plurals;
    }

    public final StringsV2 copy(Map<String, String> singular, Map<String, PluralStrings> plurals) {
        return new StringsV2(singular, plurals);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof StringsV2)) {
            return false;
        }
        StringsV2 stringsV2 = (StringsV2) other;
        return Intrinsics.areEqual(this.singular, stringsV2.singular) && Intrinsics.areEqual(this.plurals, stringsV2.plurals);
    }

    public final Map<String, PluralStrings> getPlurals() {
        return this.plurals;
    }

    public final Map<String, String> getSingular() {
        return this.singular;
    }

    public int hashCode() {
        Map<String, String> map = this.singular;
        int iHashCode = (map == null ? 0 : map.hashCode()) * 31;
        Map<String, PluralStrings> map2 = this.plurals;
        return iHashCode + (map2 != null ? map2.hashCode() : 0);
    }

    public String toString() {
        return "StringsV2(singular=" + this.singular + ", plurals=" + this.plurals + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}

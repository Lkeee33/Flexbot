package com.withpersona.sdk2.inquiry.steps.ui.components.utils;

import a.C0742g$$ExternalSyntheticOutline0;
import a.c$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CountryCodeUtils.kt */
/* JADX INFO: loaded from: classes19.dex */
public final class CountryCodeMetadata {
    public final String countryCode;
    public final String defaultFlagEmoji;
    public final String pattern;
    public final String prefix;

    public /* synthetic */ CountryCodeMetadata(String str, String str2, String str3, int i2) {
        this(str, str2, (i2 & 4) != 0 ? null : str3, "🌐");
    }

    public CountryCodeMetadata(String prefix, String countryCode, String str, String defaultFlagEmoji) {
        Intrinsics.checkNotNullParameter(prefix, "prefix");
        Intrinsics.checkNotNullParameter(countryCode, "countryCode");
        Intrinsics.checkNotNullParameter(defaultFlagEmoji, "defaultFlagEmoji");
        this.prefix = prefix;
        this.countryCode = countryCode;
        this.pattern = str;
        this.defaultFlagEmoji = defaultFlagEmoji;
    }

    public static CountryCodeMetadata copy$default(CountryCodeMetadata countryCodeMetadata, String prefix, String countryCode, String str, String defaultFlagEmoji, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            prefix = countryCodeMetadata.prefix;
        }
        if ((i2 & 2) != 0) {
            countryCode = countryCodeMetadata.countryCode;
        }
        if ((i2 & 4) != 0) {
            str = countryCodeMetadata.pattern;
        }
        if ((i2 & 8) != 0) {
            defaultFlagEmoji = countryCodeMetadata.defaultFlagEmoji;
        }
        countryCodeMetadata.getClass();
        Intrinsics.checkNotNullParameter(prefix, "prefix");
        Intrinsics.checkNotNullParameter(countryCode, "countryCode");
        Intrinsics.checkNotNullParameter(defaultFlagEmoji, "defaultFlagEmoji");
        return new CountryCodeMetadata(prefix, countryCode, str, defaultFlagEmoji);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CountryCodeMetadata)) {
            return false;
        }
        CountryCodeMetadata countryCodeMetadata = (CountryCodeMetadata) obj;
        return Intrinsics.areEqual(this.prefix, countryCodeMetadata.prefix) && Intrinsics.areEqual(this.countryCode, countryCodeMetadata.countryCode) && Intrinsics.areEqual(this.pattern, countryCodeMetadata.pattern) && Intrinsics.areEqual(this.defaultFlagEmoji, countryCodeMetadata.defaultFlagEmoji);
    }

    public final int hashCode() {
        int iM = c$$ExternalSyntheticOutline0.m(this.prefix.hashCode() * 31, 31, this.countryCode);
        String str = this.pattern;
        return this.defaultFlagEmoji.hashCode() + ((iM + (str == null ? 0 : str.hashCode())) * 31);
    }

    public final String toString() {
        return C0742g$$ExternalSyntheticOutline0.m(MetricSchema$$ExternalSyntheticOutline2.m("CountryCodeMetadata(prefix=", this.prefix, ", countryCode=", this.countryCode, ", pattern="), this.pattern, ", defaultFlagEmoji=", this.defaultFlagEmoji, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}

package com.amazon.rabbit.androidPokedexLibrary.model;

import a.c$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.androidPokedexLibrary.model.alm.Weblabs;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import defpackage.MetricSchema$$ExternalSyntheticOutline3;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CategoryRequestMessage.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BG\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\nHÆ\u0003JS\u0010\u001d\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\nHÆ\u0001J\u0014\u0010\u001e\u001a\u00020\u001f2\b\u0010 \u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010!\u001a\u00020\"HÖ\u0081\u0004J\n\u0010#\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000eR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000eR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000eR\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000eR\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015¨\u0006$"}, d2 = {"Lcom/amazon/rabbit/androidPokedexLibrary/model/CategoryRequestMessage;", "", "locale", "", "driverType", "countryCode", "categoryId", "categoryPageUrl", "categoryName", "weblabs", "Lcom/amazon/rabbit/androidPokedexLibrary/model/alm/Weblabs;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/amazon/rabbit/androidPokedexLibrary/model/alm/Weblabs;)V", "getLocale", "()Ljava/lang/String;", "getDriverType", "getCountryCode", "getCategoryId", "getCategoryPageUrl", "getCategoryName", "getWeblabs", "()Lcom/amazon/rabbit/androidPokedexLibrary/model/alm/Weblabs;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", "other", "hashCode", "", "toString", "AndroidPokedexLibrary_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class CategoryRequestMessage {
    private final String categoryId;
    private final String categoryName;
    private final String categoryPageUrl;
    private final String countryCode;
    private final String driverType;
    private final String locale;
    private final Weblabs weblabs;

    public CategoryRequestMessage(String locale, String driverType, String countryCode, String str, String str2, String categoryName, Weblabs weblabs) {
        Intrinsics.checkNotNullParameter(locale, "locale");
        Intrinsics.checkNotNullParameter(driverType, "driverType");
        Intrinsics.checkNotNullParameter(countryCode, "countryCode");
        Intrinsics.checkNotNullParameter(categoryName, "categoryName");
        Intrinsics.checkNotNullParameter(weblabs, "weblabs");
        this.locale = locale;
        this.driverType = driverType;
        this.countryCode = countryCode;
        this.categoryId = str;
        this.categoryPageUrl = str2;
        this.categoryName = categoryName;
        this.weblabs = weblabs;
    }

    public /* synthetic */ CategoryRequestMessage(String str, String str2, String str3, String str4, String str5, String str6, Weblabs weblabs, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, (i2 & 8) != 0 ? null : str4, (i2 & 16) != 0 ? null : str5, str6, weblabs);
    }

    public static /* synthetic */ CategoryRequestMessage copy$default(CategoryRequestMessage categoryRequestMessage, String str, String str2, String str3, String str4, String str5, String str6, Weblabs weblabs, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = categoryRequestMessage.locale;
        }
        if ((i2 & 2) != 0) {
            str2 = categoryRequestMessage.driverType;
        }
        if ((i2 & 4) != 0) {
            str3 = categoryRequestMessage.countryCode;
        }
        if ((i2 & 8) != 0) {
            str4 = categoryRequestMessage.categoryId;
        }
        if ((i2 & 16) != 0) {
            str5 = categoryRequestMessage.categoryPageUrl;
        }
        if ((i2 & 32) != 0) {
            str6 = categoryRequestMessage.categoryName;
        }
        if ((i2 & 64) != 0) {
            weblabs = categoryRequestMessage.weblabs;
        }
        String str7 = str6;
        Weblabs weblabs2 = weblabs;
        String str8 = str5;
        String str9 = str3;
        return categoryRequestMessage.copy(str, str2, str9, str4, str8, str7, weblabs2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getLocale() {
        return this.locale;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getDriverType() {
        return this.driverType;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getCountryCode() {
        return this.countryCode;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getCategoryId() {
        return this.categoryId;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getCategoryPageUrl() {
        return this.categoryPageUrl;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getCategoryName() {
        return this.categoryName;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final Weblabs getWeblabs() {
        return this.weblabs;
    }

    public final CategoryRequestMessage copy(String locale, String driverType, String countryCode, String categoryId, String categoryPageUrl, String categoryName, Weblabs weblabs) {
        Intrinsics.checkNotNullParameter(locale, "locale");
        Intrinsics.checkNotNullParameter(driverType, "driverType");
        Intrinsics.checkNotNullParameter(countryCode, "countryCode");
        Intrinsics.checkNotNullParameter(categoryName, "categoryName");
        Intrinsics.checkNotNullParameter(weblabs, "weblabs");
        return new CategoryRequestMessage(locale, driverType, countryCode, categoryId, categoryPageUrl, categoryName, weblabs);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CategoryRequestMessage)) {
            return false;
        }
        CategoryRequestMessage categoryRequestMessage = (CategoryRequestMessage) other;
        return Intrinsics.areEqual(this.locale, categoryRequestMessage.locale) && Intrinsics.areEqual(this.driverType, categoryRequestMessage.driverType) && Intrinsics.areEqual(this.countryCode, categoryRequestMessage.countryCode) && Intrinsics.areEqual(this.categoryId, categoryRequestMessage.categoryId) && Intrinsics.areEqual(this.categoryPageUrl, categoryRequestMessage.categoryPageUrl) && Intrinsics.areEqual(this.categoryName, categoryRequestMessage.categoryName) && Intrinsics.areEqual(this.weblabs, categoryRequestMessage.weblabs);
    }

    public final String getCategoryId() {
        return this.categoryId;
    }

    public final String getCategoryName() {
        return this.categoryName;
    }

    public final String getCategoryPageUrl() {
        return this.categoryPageUrl;
    }

    public final String getCountryCode() {
        return this.countryCode;
    }

    public final String getDriverType() {
        return this.driverType;
    }

    public final String getLocale() {
        return this.locale;
    }

    public final Weblabs getWeblabs() {
        return this.weblabs;
    }

    public int hashCode() {
        int iM = c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(this.locale.hashCode() * 31, 31, this.driverType), 31, this.countryCode);
        String str = this.categoryId;
        int iHashCode = (iM + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.categoryPageUrl;
        return this.weblabs.hashCode() + c$$ExternalSyntheticOutline0.m((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31, 31, this.categoryName);
    }

    public String toString() {
        String str = this.locale;
        String str2 = this.driverType;
        String str3 = this.countryCode;
        String str4 = this.categoryId;
        String str5 = this.categoryPageUrl;
        String str6 = this.categoryName;
        Weblabs weblabs = this.weblabs;
        StringBuilder sbM = MetricSchema$$ExternalSyntheticOutline2.m("CategoryRequestMessage(locale=", str, ", driverType=", str2, ", countryCode=");
        MetricSchema$$ExternalSyntheticOutline3.m(sbM, str3, ", categoryId=", str4, ", categoryPageUrl=");
        MetricSchema$$ExternalSyntheticOutline3.m(sbM, str5, ", categoryName=", str6, ", weblabs=");
        sbM.append(weblabs);
        sbM.append(CrashDetailKeys.CLOSED_PARENTHESIS);
        return sbM.toString();
    }
}

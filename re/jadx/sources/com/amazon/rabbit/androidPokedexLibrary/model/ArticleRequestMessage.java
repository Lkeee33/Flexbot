package com.amazon.rabbit.androidPokedexLibrary.model;

import a.G$$ExternalSyntheticOutline0;
import a.c$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.androidPokedexLibrary.statemachine.preparedeeplink.PrepareDeepLinkTaskHandlerInteractor;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import defpackage.MetricSchema$$ExternalSyntheticOutline3;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ArticleRequestMessage.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0019\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BS\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003JY\u0010\u001b\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\t\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001f\u001a\u00020 HÖ\u0081\u0004J\n\u0010!\u001a\u00020\u0003HÖ\u0081\u0004R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\rR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\rR\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\rR\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\r¨\u0006\""}, d2 = {"Lcom/amazon/rabbit/androidPokedexLibrary/model/ArticleRequestMessage;", "", "locale", "", "driverType", "countryCode", "categoryName", "articleId", "articlePageUrl", PrepareDeepLinkTaskHandlerInteractor.ARTICLE_FIELD_ARTICLE_NAME, "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getLocale", "()Ljava/lang/String;", "getDriverType", "getCountryCode", "getCategoryName", "getArticleId", "getArticlePageUrl", "getArticleName", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", "other", "hashCode", "", "toString", "AndroidPokedexLibrary_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class ArticleRequestMessage {
    private final String articleId;
    private final String articleName;
    private final String articlePageUrl;
    private final String categoryName;
    private final String countryCode;
    private final String driverType;
    private final String locale;

    public ArticleRequestMessage(String str, String str2, String str3, String categoryName, String str4, String str5, String articleName) {
        Intrinsics.checkNotNullParameter(categoryName, "categoryName");
        Intrinsics.checkNotNullParameter(articleName, "articleName");
        this.locale = str;
        this.driverType = str2;
        this.countryCode = str3;
        this.categoryName = categoryName;
        this.articleId = str4;
        this.articlePageUrl = str5;
        this.articleName = articleName;
    }

    public /* synthetic */ ArticleRequestMessage(String str, String str2, String str3, String str4, String str5, String str6, String str7, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : str, (i2 & 2) != 0 ? null : str2, (i2 & 4) != 0 ? null : str3, str4, (i2 & 16) != 0 ? null : str5, (i2 & 32) != 0 ? null : str6, str7);
    }

    public static /* synthetic */ ArticleRequestMessage copy$default(ArticleRequestMessage articleRequestMessage, String str, String str2, String str3, String str4, String str5, String str6, String str7, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = articleRequestMessage.locale;
        }
        if ((i2 & 2) != 0) {
            str2 = articleRequestMessage.driverType;
        }
        if ((i2 & 4) != 0) {
            str3 = articleRequestMessage.countryCode;
        }
        if ((i2 & 8) != 0) {
            str4 = articleRequestMessage.categoryName;
        }
        if ((i2 & 16) != 0) {
            str5 = articleRequestMessage.articleId;
        }
        if ((i2 & 32) != 0) {
            str6 = articleRequestMessage.articlePageUrl;
        }
        if ((i2 & 64) != 0) {
            str7 = articleRequestMessage.articleName;
        }
        String str8 = str6;
        String str9 = str7;
        String str10 = str5;
        String str11 = str3;
        return articleRequestMessage.copy(str, str2, str11, str4, str10, str8, str9);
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
    public final String getCategoryName() {
        return this.categoryName;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getArticleId() {
        return this.articleId;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getArticlePageUrl() {
        return this.articlePageUrl;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getArticleName() {
        return this.articleName;
    }

    public final ArticleRequestMessage copy(String locale, String driverType, String countryCode, String categoryName, String articleId, String articlePageUrl, String articleName) {
        Intrinsics.checkNotNullParameter(categoryName, "categoryName");
        Intrinsics.checkNotNullParameter(articleName, "articleName");
        return new ArticleRequestMessage(locale, driverType, countryCode, categoryName, articleId, articlePageUrl, articleName);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ArticleRequestMessage)) {
            return false;
        }
        ArticleRequestMessage articleRequestMessage = (ArticleRequestMessage) other;
        return Intrinsics.areEqual(this.locale, articleRequestMessage.locale) && Intrinsics.areEqual(this.driverType, articleRequestMessage.driverType) && Intrinsics.areEqual(this.countryCode, articleRequestMessage.countryCode) && Intrinsics.areEqual(this.categoryName, articleRequestMessage.categoryName) && Intrinsics.areEqual(this.articleId, articleRequestMessage.articleId) && Intrinsics.areEqual(this.articlePageUrl, articleRequestMessage.articlePageUrl) && Intrinsics.areEqual(this.articleName, articleRequestMessage.articleName);
    }

    public final String getArticleId() {
        return this.articleId;
    }

    public final String getArticleName() {
        return this.articleName;
    }

    public final String getArticlePageUrl() {
        return this.articlePageUrl;
    }

    public final String getCategoryName() {
        return this.categoryName;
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

    public int hashCode() {
        String str = this.locale;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.driverType;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.countryCode;
        int iM = c$$ExternalSyntheticOutline0.m((iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31, 31, this.categoryName);
        String str4 = this.articleId;
        int iHashCode3 = (iM + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.articlePageUrl;
        return this.articleName.hashCode() + ((iHashCode3 + (str5 != null ? str5.hashCode() : 0)) * 31);
    }

    public String toString() {
        String str = this.locale;
        String str2 = this.driverType;
        String str3 = this.countryCode;
        String str4 = this.categoryName;
        String str5 = this.articleId;
        String str6 = this.articlePageUrl;
        String str7 = this.articleName;
        StringBuilder sbM = MetricSchema$$ExternalSyntheticOutline2.m("ArticleRequestMessage(locale=", str, ", driverType=", str2, ", countryCode=");
        MetricSchema$$ExternalSyntheticOutline3.m(sbM, str3, ", categoryName=", str4, ", articleId=");
        MetricSchema$$ExternalSyntheticOutline3.m(sbM, str5, ", articlePageUrl=", str6, ", articleName=");
        return G$$ExternalSyntheticOutline0.m(sbM, str7, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}

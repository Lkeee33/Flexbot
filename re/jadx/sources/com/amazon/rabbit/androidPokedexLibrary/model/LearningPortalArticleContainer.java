package com.amazon.rabbit.androidPokedexLibrary.model;

import a.G$$ExternalSyntheticOutline0;
import a.c$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.androidPokedexLibrary.deeplink.LearningPortalDeepLinkPaths;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LearningPortalArticleContainer.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B1\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0007HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003J=\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0014\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001b\u001a\u00020\u001cHÖ\u0081\u0004J\n\u0010\u001d\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\f¨\u0006\u001e"}, d2 = {"Lcom/amazon/rabbit/androidPokedexLibrary/model/LearningPortalArticleContainer;", "", "driverType", "", "countryCode", "locale", LearningPortalDeepLinkPaths.ARTICLE, "Lcom/amazon/rabbit/androidPokedexLibrary/model/LearningPortalArticle;", "recommendationId", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/amazon/rabbit/androidPokedexLibrary/model/LearningPortalArticle;Ljava/lang/String;)V", "getDriverType", "()Ljava/lang/String;", "getCountryCode", "getLocale", "getArticle", "()Lcom/amazon/rabbit/androidPokedexLibrary/model/LearningPortalArticle;", "getRecommendationId", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "AndroidPokedexLibrary_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class LearningPortalArticleContainer {
    private final LearningPortalArticle article;
    private final String countryCode;
    private final String driverType;
    private final String locale;
    private final String recommendationId;

    public LearningPortalArticleContainer(String driverType, String countryCode, String locale, LearningPortalArticle article, String str) {
        Intrinsics.checkNotNullParameter(driverType, "driverType");
        Intrinsics.checkNotNullParameter(countryCode, "countryCode");
        Intrinsics.checkNotNullParameter(locale, "locale");
        Intrinsics.checkNotNullParameter(article, "article");
        this.driverType = driverType;
        this.countryCode = countryCode;
        this.locale = locale;
        this.article = article;
        this.recommendationId = str;
    }

    public static /* synthetic */ LearningPortalArticleContainer copy$default(LearningPortalArticleContainer learningPortalArticleContainer, String str, String str2, String str3, LearningPortalArticle learningPortalArticle, String str4, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = learningPortalArticleContainer.driverType;
        }
        if ((i2 & 2) != 0) {
            str2 = learningPortalArticleContainer.countryCode;
        }
        if ((i2 & 4) != 0) {
            str3 = learningPortalArticleContainer.locale;
        }
        if ((i2 & 8) != 0) {
            learningPortalArticle = learningPortalArticleContainer.article;
        }
        if ((i2 & 16) != 0) {
            str4 = learningPortalArticleContainer.recommendationId;
        }
        String str5 = str4;
        String str6 = str3;
        return learningPortalArticleContainer.copy(str, str2, str6, learningPortalArticle, str5);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getDriverType() {
        return this.driverType;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getCountryCode() {
        return this.countryCode;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getLocale() {
        return this.locale;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final LearningPortalArticle getArticle() {
        return this.article;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getRecommendationId() {
        return this.recommendationId;
    }

    public final LearningPortalArticleContainer copy(String driverType, String countryCode, String locale, LearningPortalArticle article, String recommendationId) {
        Intrinsics.checkNotNullParameter(driverType, "driverType");
        Intrinsics.checkNotNullParameter(countryCode, "countryCode");
        Intrinsics.checkNotNullParameter(locale, "locale");
        Intrinsics.checkNotNullParameter(article, "article");
        return new LearningPortalArticleContainer(driverType, countryCode, locale, article, recommendationId);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LearningPortalArticleContainer)) {
            return false;
        }
        LearningPortalArticleContainer learningPortalArticleContainer = (LearningPortalArticleContainer) other;
        return Intrinsics.areEqual(this.driverType, learningPortalArticleContainer.driverType) && Intrinsics.areEqual(this.countryCode, learningPortalArticleContainer.countryCode) && Intrinsics.areEqual(this.locale, learningPortalArticleContainer.locale) && Intrinsics.areEqual(this.article, learningPortalArticleContainer.article) && Intrinsics.areEqual(this.recommendationId, learningPortalArticleContainer.recommendationId);
    }

    public final LearningPortalArticle getArticle() {
        return this.article;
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

    public final String getRecommendationId() {
        return this.recommendationId;
    }

    public int hashCode() {
        int iHashCode = (this.article.hashCode() + c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(this.driverType.hashCode() * 31, 31, this.countryCode), 31, this.locale)) * 31;
        String str = this.recommendationId;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        String str = this.driverType;
        String str2 = this.countryCode;
        String str3 = this.locale;
        LearningPortalArticle learningPortalArticle = this.article;
        String str4 = this.recommendationId;
        StringBuilder sbM = MetricSchema$$ExternalSyntheticOutline2.m("LearningPortalArticleContainer(driverType=", str, ", countryCode=", str2, ", locale=");
        sbM.append(str3);
        sbM.append(", article=");
        sbM.append(learningPortalArticle);
        sbM.append(", recommendationId=");
        return G$$ExternalSyntheticOutline0.m(sbM, str4, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}

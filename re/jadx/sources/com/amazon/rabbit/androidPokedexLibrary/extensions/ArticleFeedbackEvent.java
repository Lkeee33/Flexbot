package com.amazon.rabbit.androidPokedexLibrary.extensions;

import a.c$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.androidPokedexLibrary.model.FeedbackRatingType;
import com.amazon.rabbit.androidPokedexLibrary.statemachine.preparedeeplink.PrepareDeepLinkTaskHandlerInteractor;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import defpackage.MetricSchema$$ExternalSyntheticOutline3;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MessageBusQueueServiceExt.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BI\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\n\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\f\u0010\rJ\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001e\u001a\u00020\nHÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J[\u0010 \u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0014\u0010!\u001a\u00020\"2\b\u0010#\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010$\u001a\u00020%HÖ\u0081\u0004J\n\u0010&\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000fR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000fR\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u000fR\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u000f¨\u0006'"}, d2 = {"Lcom/amazon/rabbit/androidPokedexLibrary/extensions/ArticleFeedbackEvent;", "", "categoryName", "", PrepareDeepLinkTaskHandlerInteractor.ARTICLE_FIELD_ARTICLE_NAME, "articleId", "driverContentType", "country", "locale", "feedbackRatingType", "Lcom/amazon/rabbit/androidPokedexLibrary/model/FeedbackRatingType;", "recommendationId", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/amazon/rabbit/androidPokedexLibrary/model/FeedbackRatingType;Ljava/lang/String;)V", "getCategoryName", "()Ljava/lang/String;", "getArticleName", "getArticleId", "getDriverContentType", "getCountry", "getLocale", "getFeedbackRatingType", "()Lcom/amazon/rabbit/androidPokedexLibrary/model/FeedbackRatingType;", "getRecommendationId", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "", "other", "hashCode", "", "toString", "AndroidPokedexLibrary_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class ArticleFeedbackEvent {
    private final String articleId;
    private final String articleName;
    private final String categoryName;
    private final String country;
    private final String driverContentType;
    private final FeedbackRatingType feedbackRatingType;
    private final String locale;
    private final String recommendationId;

    public ArticleFeedbackEvent(String categoryName, String articleName, String articleId, String driverContentType, String country, String locale, FeedbackRatingType feedbackRatingType, String str) {
        Intrinsics.checkNotNullParameter(categoryName, "categoryName");
        Intrinsics.checkNotNullParameter(articleName, "articleName");
        Intrinsics.checkNotNullParameter(articleId, "articleId");
        Intrinsics.checkNotNullParameter(driverContentType, "driverContentType");
        Intrinsics.checkNotNullParameter(country, "country");
        Intrinsics.checkNotNullParameter(locale, "locale");
        Intrinsics.checkNotNullParameter(feedbackRatingType, "feedbackRatingType");
        this.categoryName = categoryName;
        this.articleName = articleName;
        this.articleId = articleId;
        this.driverContentType = driverContentType;
        this.country = country;
        this.locale = locale;
        this.feedbackRatingType = feedbackRatingType;
        this.recommendationId = str;
    }

    public static /* synthetic */ ArticleFeedbackEvent copy$default(ArticleFeedbackEvent articleFeedbackEvent, String str, String str2, String str3, String str4, String str5, String str6, FeedbackRatingType feedbackRatingType, String str7, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = articleFeedbackEvent.categoryName;
        }
        if ((i2 & 2) != 0) {
            str2 = articleFeedbackEvent.articleName;
        }
        if ((i2 & 4) != 0) {
            str3 = articleFeedbackEvent.articleId;
        }
        if ((i2 & 8) != 0) {
            str4 = articleFeedbackEvent.driverContentType;
        }
        if ((i2 & 16) != 0) {
            str5 = articleFeedbackEvent.country;
        }
        if ((i2 & 32) != 0) {
            str6 = articleFeedbackEvent.locale;
        }
        if ((i2 & 64) != 0) {
            feedbackRatingType = articleFeedbackEvent.feedbackRatingType;
        }
        if ((i2 & 128) != 0) {
            str7 = articleFeedbackEvent.recommendationId;
        }
        FeedbackRatingType feedbackRatingType2 = feedbackRatingType;
        String str8 = str7;
        String str9 = str5;
        String str10 = str6;
        return articleFeedbackEvent.copy(str, str2, str3, str4, str9, str10, feedbackRatingType2, str8);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getCategoryName() {
        return this.categoryName;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getArticleName() {
        return this.articleName;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getArticleId() {
        return this.articleId;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getDriverContentType() {
        return this.driverContentType;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getCountry() {
        return this.country;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getLocale() {
        return this.locale;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final FeedbackRatingType getFeedbackRatingType() {
        return this.feedbackRatingType;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getRecommendationId() {
        return this.recommendationId;
    }

    public final ArticleFeedbackEvent copy(String categoryName, String articleName, String articleId, String driverContentType, String country, String locale, FeedbackRatingType feedbackRatingType, String recommendationId) {
        Intrinsics.checkNotNullParameter(categoryName, "categoryName");
        Intrinsics.checkNotNullParameter(articleName, "articleName");
        Intrinsics.checkNotNullParameter(articleId, "articleId");
        Intrinsics.checkNotNullParameter(driverContentType, "driverContentType");
        Intrinsics.checkNotNullParameter(country, "country");
        Intrinsics.checkNotNullParameter(locale, "locale");
        Intrinsics.checkNotNullParameter(feedbackRatingType, "feedbackRatingType");
        return new ArticleFeedbackEvent(categoryName, articleName, articleId, driverContentType, country, locale, feedbackRatingType, recommendationId);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ArticleFeedbackEvent)) {
            return false;
        }
        ArticleFeedbackEvent articleFeedbackEvent = (ArticleFeedbackEvent) other;
        return Intrinsics.areEqual(this.categoryName, articleFeedbackEvent.categoryName) && Intrinsics.areEqual(this.articleName, articleFeedbackEvent.articleName) && Intrinsics.areEqual(this.articleId, articleFeedbackEvent.articleId) && Intrinsics.areEqual(this.driverContentType, articleFeedbackEvent.driverContentType) && Intrinsics.areEqual(this.country, articleFeedbackEvent.country) && Intrinsics.areEqual(this.locale, articleFeedbackEvent.locale) && this.feedbackRatingType == articleFeedbackEvent.feedbackRatingType && Intrinsics.areEqual(this.recommendationId, articleFeedbackEvent.recommendationId);
    }

    public final String getArticleId() {
        return this.articleId;
    }

    public final String getArticleName() {
        return this.articleName;
    }

    public final String getCategoryName() {
        return this.categoryName;
    }

    public final String getCountry() {
        return this.country;
    }

    public final String getDriverContentType() {
        return this.driverContentType;
    }

    public final FeedbackRatingType getFeedbackRatingType() {
        return this.feedbackRatingType;
    }

    public final String getLocale() {
        return this.locale;
    }

    public final String getRecommendationId() {
        return this.recommendationId;
    }

    public int hashCode() {
        int iHashCode = (this.feedbackRatingType.hashCode() + c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(this.categoryName.hashCode() * 31, 31, this.articleName), 31, this.articleId), 31, this.driverContentType), 31, this.country), 31, this.locale)) * 31;
        String str = this.recommendationId;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        String str = this.categoryName;
        String str2 = this.articleName;
        String str3 = this.articleId;
        String str4 = this.driverContentType;
        String str5 = this.country;
        String str6 = this.locale;
        FeedbackRatingType feedbackRatingType = this.feedbackRatingType;
        String str7 = this.recommendationId;
        StringBuilder sbM = MetricSchema$$ExternalSyntheticOutline2.m("ArticleFeedbackEvent(categoryName=", str, ", articleName=", str2, ", articleId=");
        MetricSchema$$ExternalSyntheticOutline3.m(sbM, str3, ", driverContentType=", str4, ", country=");
        MetricSchema$$ExternalSyntheticOutline3.m(sbM, str5, ", locale=", str6, ", feedbackRatingType=");
        sbM.append(feedbackRatingType);
        sbM.append(", recommendationId=");
        sbM.append(str7);
        sbM.append(CrashDetailKeys.CLOSED_PARENTHESIS);
        return sbM.toString();
    }
}

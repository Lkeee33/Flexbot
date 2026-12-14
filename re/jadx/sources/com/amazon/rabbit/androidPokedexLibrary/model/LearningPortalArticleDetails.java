package com.amazon.rabbit.androidPokedexLibrary.model;

import a.G$$ExternalSyntheticOutline0;
import a.c$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.androidPokedexLibrary.statemachine.preparedeeplink.PrepareDeepLinkTaskHandlerInteractor;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import defpackage.MetricSchema$$ExternalSyntheticOutline3;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LearningPortalArticleDetails.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001c\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BW\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\r\u001a\u00020\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010#\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0002\u0010\u0018J\t\u0010$\u001a\u00020\fHÆ\u0003J\t\u0010%\u001a\u00020\u0003HÆ\u0003Jp\u0010&\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\u0003HÆ\u0001¢\u0006\u0002\u0010'J\u0014\u0010(\u001a\u00020)2\b\u0010*\u001a\u0004\u0018\u00010+HÖ\u0083\u0004J\n\u0010,\u001a\u00020-HÖ\u0081\u0004J\n\u0010.\u001a\u00020\u0003HÖ\u0081\u0004R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0004\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u0014\u0010\u0005\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0011R\u0016\u0010\u0006\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0011R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0011R\u0016\u0010\b\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0011R\u0018\u0010\t\u001a\u0004\u0018\u00010\nX\u0096\u0004¢\u0006\n\n\u0002\u0010\u0019\u001a\u0004\b\u0017\u0010\u0018R\u0014\u0010\u000b\u001a\u00020\fX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0011\u0010\r\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0011¨\u0006/"}, d2 = {"Lcom/amazon/rabbit/androidPokedexLibrary/model/LearningPortalArticleDetails;", "Lcom/amazon/rabbit/androidPokedexLibrary/model/ArticleCommon;", "articleId", "", PrepareDeepLinkTaskHandlerInteractor.ARTICLE_FIELD_ARTICLE_NAME, "categoryName", "articleTitle", "articleDescription", "articleIconImagePath", "articleDuration", "", "articleType", "Lcom/amazon/rabbit/androidPokedexLibrary/model/LearningPortalArticleType;", "articlePageUrl", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Double;Lcom/amazon/rabbit/androidPokedexLibrary/model/LearningPortalArticleType;Ljava/lang/String;)V", "getArticleId", "()Ljava/lang/String;", "getArticleName", "getCategoryName", "getArticleTitle", "getArticleDescription", "getArticleIconImagePath", "getArticleDuration", "()Ljava/lang/Double;", "Ljava/lang/Double;", "getArticleType", "()Lcom/amazon/rabbit/androidPokedexLibrary/model/LearningPortalArticleType;", "getArticlePageUrl", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Double;Lcom/amazon/rabbit/androidPokedexLibrary/model/LearningPortalArticleType;Ljava/lang/String;)Lcom/amazon/rabbit/androidPokedexLibrary/model/LearningPortalArticleDetails;", "equals", "", "other", "", "hashCode", "", "toString", "AndroidPokedexLibrary_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class LearningPortalArticleDetails implements ArticleCommon {
    private final String articleDescription;
    private final Double articleDuration;
    private final String articleIconImagePath;
    private final String articleId;
    private final String articleName;
    private final String articlePageUrl;
    private final String articleTitle;
    private final LearningPortalArticleType articleType;
    private final String categoryName;

    public LearningPortalArticleDetails(String articleId, String articleName, String categoryName, String str, String str2, String str3, Double d2, LearningPortalArticleType articleType, String articlePageUrl) {
        Intrinsics.checkNotNullParameter(articleId, "articleId");
        Intrinsics.checkNotNullParameter(articleName, "articleName");
        Intrinsics.checkNotNullParameter(categoryName, "categoryName");
        Intrinsics.checkNotNullParameter(articleType, "articleType");
        Intrinsics.checkNotNullParameter(articlePageUrl, "articlePageUrl");
        this.articleId = articleId;
        this.articleName = articleName;
        this.categoryName = categoryName;
        this.articleTitle = str;
        this.articleDescription = str2;
        this.articleIconImagePath = str3;
        this.articleDuration = d2;
        this.articleType = articleType;
        this.articlePageUrl = articlePageUrl;
    }

    public static /* synthetic */ LearningPortalArticleDetails copy$default(LearningPortalArticleDetails learningPortalArticleDetails, String str, String str2, String str3, String str4, String str5, String str6, Double d2, LearningPortalArticleType learningPortalArticleType, String str7, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = learningPortalArticleDetails.articleId;
        }
        if ((i2 & 2) != 0) {
            str2 = learningPortalArticleDetails.articleName;
        }
        if ((i2 & 4) != 0) {
            str3 = learningPortalArticleDetails.categoryName;
        }
        if ((i2 & 8) != 0) {
            str4 = learningPortalArticleDetails.articleTitle;
        }
        if ((i2 & 16) != 0) {
            str5 = learningPortalArticleDetails.articleDescription;
        }
        if ((i2 & 32) != 0) {
            str6 = learningPortalArticleDetails.articleIconImagePath;
        }
        if ((i2 & 64) != 0) {
            d2 = learningPortalArticleDetails.articleDuration;
        }
        if ((i2 & 128) != 0) {
            learningPortalArticleType = learningPortalArticleDetails.articleType;
        }
        if ((i2 & 256) != 0) {
            str7 = learningPortalArticleDetails.articlePageUrl;
        }
        LearningPortalArticleType learningPortalArticleType2 = learningPortalArticleType;
        String str8 = str7;
        String str9 = str6;
        Double d3 = d2;
        String str10 = str5;
        String str11 = str3;
        return learningPortalArticleDetails.copy(str, str2, str11, str4, str10, str9, d3, learningPortalArticleType2, str8);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getArticleId() {
        return this.articleId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getArticleName() {
        return this.articleName;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getCategoryName() {
        return this.categoryName;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getArticleTitle() {
        return this.articleTitle;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getArticleDescription() {
        return this.articleDescription;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getArticleIconImagePath() {
        return this.articleIconImagePath;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final Double getArticleDuration() {
        return this.articleDuration;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final LearningPortalArticleType getArticleType() {
        return this.articleType;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getArticlePageUrl() {
        return this.articlePageUrl;
    }

    public final LearningPortalArticleDetails copy(String articleId, String articleName, String categoryName, String articleTitle, String articleDescription, String articleIconImagePath, Double articleDuration, LearningPortalArticleType articleType, String articlePageUrl) {
        Intrinsics.checkNotNullParameter(articleId, "articleId");
        Intrinsics.checkNotNullParameter(articleName, "articleName");
        Intrinsics.checkNotNullParameter(categoryName, "categoryName");
        Intrinsics.checkNotNullParameter(articleType, "articleType");
        Intrinsics.checkNotNullParameter(articlePageUrl, "articlePageUrl");
        return new LearningPortalArticleDetails(articleId, articleName, categoryName, articleTitle, articleDescription, articleIconImagePath, articleDuration, articleType, articlePageUrl);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LearningPortalArticleDetails)) {
            return false;
        }
        LearningPortalArticleDetails learningPortalArticleDetails = (LearningPortalArticleDetails) other;
        return Intrinsics.areEqual(this.articleId, learningPortalArticleDetails.articleId) && Intrinsics.areEqual(this.articleName, learningPortalArticleDetails.articleName) && Intrinsics.areEqual(this.categoryName, learningPortalArticleDetails.categoryName) && Intrinsics.areEqual(this.articleTitle, learningPortalArticleDetails.articleTitle) && Intrinsics.areEqual(this.articleDescription, learningPortalArticleDetails.articleDescription) && Intrinsics.areEqual(this.articleIconImagePath, learningPortalArticleDetails.articleIconImagePath) && Intrinsics.areEqual((Object) this.articleDuration, (Object) learningPortalArticleDetails.articleDuration) && this.articleType == learningPortalArticleDetails.articleType && Intrinsics.areEqual(this.articlePageUrl, learningPortalArticleDetails.articlePageUrl);
    }

    public final String getArticleDescription() {
        return this.articleDescription;
    }

    @Override // com.amazon.rabbit.androidPokedexLibrary.model.ArticleCommon
    public Double getArticleDuration() {
        return this.articleDuration;
    }

    @Override // com.amazon.rabbit.androidPokedexLibrary.model.ArticleCommon
    public String getArticleIconImagePath() {
        return this.articleIconImagePath;
    }

    @Override // com.amazon.rabbit.androidPokedexLibrary.model.ArticleCommon
    public String getArticleId() {
        return this.articleId;
    }

    @Override // com.amazon.rabbit.androidPokedexLibrary.model.ArticleCommon
    public String getArticleName() {
        return this.articleName;
    }

    public final String getArticlePageUrl() {
        return this.articlePageUrl;
    }

    @Override // com.amazon.rabbit.androidPokedexLibrary.model.ArticleCommon
    public String getArticleTitle() {
        return this.articleTitle;
    }

    @Override // com.amazon.rabbit.androidPokedexLibrary.model.ArticleCommon
    public LearningPortalArticleType getArticleType() {
        return this.articleType;
    }

    @Override // com.amazon.rabbit.androidPokedexLibrary.model.ArticleCommon
    public String getCategoryName() {
        return this.categoryName;
    }

    public int hashCode() {
        int iM = c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(this.articleId.hashCode() * 31, 31, this.articleName), 31, this.categoryName);
        String str = this.articleTitle;
        int iHashCode = (iM + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.articleDescription;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.articleIconImagePath;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Double d2 = this.articleDuration;
        int iHashCode4 = d2 != null ? d2.hashCode() : 0;
        return this.articlePageUrl.hashCode() + ((this.articleType.hashCode() + ((iHashCode3 + iHashCode4) * 31)) * 31);
    }

    public String toString() {
        String str = this.articleId;
        String str2 = this.articleName;
        String str3 = this.categoryName;
        String str4 = this.articleTitle;
        String str5 = this.articleDescription;
        String str6 = this.articleIconImagePath;
        Double d2 = this.articleDuration;
        LearningPortalArticleType learningPortalArticleType = this.articleType;
        String str7 = this.articlePageUrl;
        StringBuilder sbM = MetricSchema$$ExternalSyntheticOutline2.m("LearningPortalArticleDetails(articleId=", str, ", articleName=", str2, ", categoryName=");
        MetricSchema$$ExternalSyntheticOutline3.m(sbM, str3, ", articleTitle=", str4, ", articleDescription=");
        MetricSchema$$ExternalSyntheticOutline3.m(sbM, str5, ", articleIconImagePath=", str6, ", articleDuration=");
        sbM.append(d2);
        sbM.append(", articleType=");
        sbM.append(learningPortalArticleType);
        sbM.append(", articlePageUrl=");
        return G$$ExternalSyntheticOutline0.m(sbM, str7, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}

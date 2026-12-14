package com.amazon.rabbit.androidPokedexLibrary.model;

import a.D$$ExternalSyntheticOutline1;
import a.c$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.androidPokedexLibrary.statemachine.preparedeeplink.PrepareDeepLinkTaskHandlerInteractor;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import defpackage.MetricSchema$$ExternalSyntheticOutline3;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* JADX INFO: compiled from: LearningPortalArticle.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b%\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001Bi\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\u000e\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\r\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011¢\u0006\u0004\b\u0012\u0010\u0013J\t\u0010*\u001a\u00020\u0003HÆ\u0003J\t\u0010+\u001a\u00020\u0003HÆ\u0003J\t\u0010,\u001a\u00020\u0003HÆ\u0003J\u000b\u0010-\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010.\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0002\u0010\u001aJ\t\u0010/\u001a\u00020\nHÆ\u0003J\u000b\u00100\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u00101\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\rHÆ\u0003J\u000b\u00102\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00103\u001a\u0004\u0018\u00010\u0011HÆ\u0003J\u0084\u0001\u00104\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\b\b\u0002\u0010\t\u001a\u00020\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\r2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0011HÆ\u0001¢\u0006\u0002\u00105J\u0014\u00106\u001a\u0002072\b\u00108\u001a\u0004\u0018\u000109HÖ\u0083\u0004J\n\u0010:\u001a\u00020;HÖ\u0081\u0004J\n\u0010<\u001a\u00020\u0003HÖ\u0081\u0004R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0004\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0015R\u0014\u0010\u0005\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0015R\u0016\u0010\u0006\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0015R\u0018\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0096\u0004¢\u0006\n\n\u0002\u0010\u001b\u001a\u0004\b\u0019\u0010\u001aR\u0014\u0010\t\u001a\u00020\nX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0016\u0010\u000b\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0015R\u0019\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u0015R\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R\u0013\u0010&\u001a\u0004\u0018\u00010\u00038F¢\u0006\u0006\u001a\u0004\b'\u0010\u0015R\u0011\u0010(\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b)\u0010\u0015¨\u0006="}, d2 = {"Lcom/amazon/rabbit/androidPokedexLibrary/model/LearningPortalArticle;", "Lcom/amazon/rabbit/androidPokedexLibrary/model/ArticleCommon;", "articleId", "", PrepareDeepLinkTaskHandlerInteractor.ARTICLE_FIELD_ARTICLE_NAME, "categoryName", "articleTitle", "articleDuration", "", "articleType", "Lcom/amazon/rabbit/androidPokedexLibrary/model/LearningPortalArticleType;", "articleIconImagePath", "articleContent", "", "Lcom/amazon/rabbit/androidPokedexLibrary/model/LearningPortalArticleContent;", "externalUrl", "feedbackRatingType", "Lcom/amazon/rabbit/androidPokedexLibrary/model/FeedbackRatingType;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Double;Lcom/amazon/rabbit/androidPokedexLibrary/model/LearningPortalArticleType;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Lcom/amazon/rabbit/androidPokedexLibrary/model/FeedbackRatingType;)V", "getArticleId", "()Ljava/lang/String;", "getArticleName", "getCategoryName", "getArticleTitle", "getArticleDuration", "()Ljava/lang/Double;", "Ljava/lang/Double;", "getArticleType", "()Lcom/amazon/rabbit/androidPokedexLibrary/model/LearningPortalArticleType;", "getArticleIconImagePath", "getArticleContent", "()Ljava/util/List;", "getExternalUrl", "getFeedbackRatingType", "()Lcom/amazon/rabbit/androidPokedexLibrary/model/FeedbackRatingType;", "setFeedbackRatingType", "(Lcom/amazon/rabbit/androidPokedexLibrary/model/FeedbackRatingType;)V", "duration", "getDuration", "durationSuffix", "getDurationSuffix", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Double;Lcom/amazon/rabbit/androidPokedexLibrary/model/LearningPortalArticleType;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Lcom/amazon/rabbit/androidPokedexLibrary/model/FeedbackRatingType;)Lcom/amazon/rabbit/androidPokedexLibrary/model/LearningPortalArticle;", "equals", "", "other", "", "hashCode", "", "toString", "AndroidPokedexLibrary_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class LearningPortalArticle implements ArticleCommon {
    private final List<LearningPortalArticleContent> articleContent;
    private final Double articleDuration;
    private final String articleIconImagePath;
    private final String articleId;
    private final String articleName;
    private final String articleTitle;
    private final LearningPortalArticleType articleType;
    private final String categoryName;
    private final String externalUrl;
    private FeedbackRatingType feedbackRatingType;

    /* JADX INFO: compiled from: LearningPortalArticle.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[LearningPortalArticleType.values().length];
            try {
                iArr[LearningPortalArticleType.PRACTICE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[LearningPortalArticleType.READ_AND_WATCH.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[LearningPortalArticleType.WATCH.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public LearningPortalArticle(String articleId, String articleName, String categoryName, String str, Double d2, LearningPortalArticleType articleType, String str2, List<LearningPortalArticleContent> list, String str3, FeedbackRatingType feedbackRatingType) {
        Intrinsics.checkNotNullParameter(articleId, "articleId");
        Intrinsics.checkNotNullParameter(articleName, "articleName");
        Intrinsics.checkNotNullParameter(categoryName, "categoryName");
        Intrinsics.checkNotNullParameter(articleType, "articleType");
        this.articleId = articleId;
        this.articleName = articleName;
        this.categoryName = categoryName;
        this.articleTitle = str;
        this.articleDuration = d2;
        this.articleType = articleType;
        this.articleIconImagePath = str2;
        this.articleContent = list;
        this.externalUrl = str3;
        this.feedbackRatingType = feedbackRatingType;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ LearningPortalArticle copy$default(LearningPortalArticle learningPortalArticle, String str, String str2, String str3, String str4, Double d2, LearningPortalArticleType learningPortalArticleType, String str5, List list, String str6, FeedbackRatingType feedbackRatingType, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = learningPortalArticle.articleId;
        }
        if ((i2 & 2) != 0) {
            str2 = learningPortalArticle.articleName;
        }
        if ((i2 & 4) != 0) {
            str3 = learningPortalArticle.categoryName;
        }
        if ((i2 & 8) != 0) {
            str4 = learningPortalArticle.articleTitle;
        }
        if ((i2 & 16) != 0) {
            d2 = learningPortalArticle.articleDuration;
        }
        if ((i2 & 32) != 0) {
            learningPortalArticleType = learningPortalArticle.articleType;
        }
        if ((i2 & 64) != 0) {
            str5 = learningPortalArticle.articleIconImagePath;
        }
        if ((i2 & 128) != 0) {
            list = learningPortalArticle.articleContent;
        }
        if ((i2 & 256) != 0) {
            str6 = learningPortalArticle.externalUrl;
        }
        if ((i2 & 512) != 0) {
            feedbackRatingType = learningPortalArticle.feedbackRatingType;
        }
        String str7 = str6;
        FeedbackRatingType feedbackRatingType2 = feedbackRatingType;
        String str8 = str5;
        List list2 = list;
        Double d3 = d2;
        LearningPortalArticleType learningPortalArticleType2 = learningPortalArticleType;
        return learningPortalArticle.copy(str, str2, str3, str4, d3, learningPortalArticleType2, str8, list2, str7, feedbackRatingType2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getArticleId() {
        return this.articleId;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final FeedbackRatingType getFeedbackRatingType() {
        return this.feedbackRatingType;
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
    public final Double getArticleDuration() {
        return this.articleDuration;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final LearningPortalArticleType getArticleType() {
        return this.articleType;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getArticleIconImagePath() {
        return this.articleIconImagePath;
    }

    public final List<LearningPortalArticleContent> component8() {
        return this.articleContent;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getExternalUrl() {
        return this.externalUrl;
    }

    public final LearningPortalArticle copy(String articleId, String articleName, String categoryName, String articleTitle, Double articleDuration, LearningPortalArticleType articleType, String articleIconImagePath, List<LearningPortalArticleContent> articleContent, String externalUrl, FeedbackRatingType feedbackRatingType) {
        Intrinsics.checkNotNullParameter(articleId, "articleId");
        Intrinsics.checkNotNullParameter(articleName, "articleName");
        Intrinsics.checkNotNullParameter(categoryName, "categoryName");
        Intrinsics.checkNotNullParameter(articleType, "articleType");
        return new LearningPortalArticle(articleId, articleName, categoryName, articleTitle, articleDuration, articleType, articleIconImagePath, articleContent, externalUrl, feedbackRatingType);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LearningPortalArticle)) {
            return false;
        }
        LearningPortalArticle learningPortalArticle = (LearningPortalArticle) other;
        return Intrinsics.areEqual(this.articleId, learningPortalArticle.articleId) && Intrinsics.areEqual(this.articleName, learningPortalArticle.articleName) && Intrinsics.areEqual(this.categoryName, learningPortalArticle.categoryName) && Intrinsics.areEqual(this.articleTitle, learningPortalArticle.articleTitle) && Intrinsics.areEqual((Object) this.articleDuration, (Object) learningPortalArticle.articleDuration) && this.articleType == learningPortalArticle.articleType && Intrinsics.areEqual(this.articleIconImagePath, learningPortalArticle.articleIconImagePath) && Intrinsics.areEqual(this.articleContent, learningPortalArticle.articleContent) && Intrinsics.areEqual(this.externalUrl, learningPortalArticle.externalUrl) && this.feedbackRatingType == learningPortalArticle.feedbackRatingType;
    }

    public final List<LearningPortalArticleContent> getArticleContent() {
        return this.articleContent;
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

    public final String getDuration() {
        if (getArticleDuration() != null) {
            return String.valueOf(MathKt__MathJVMKt.roundToInt(getArticleDuration().doubleValue()));
        }
        return null;
    }

    public final String getDurationSuffix() {
        int i2 = WhenMappings.$EnumSwitchMapping$0[getArticleType().ordinal()];
        if (i2 == 1) {
            return "PRACTICE";
        }
        if (i2 != 2) {
            return i2 != 3 ? "READ" : "WATCH";
        }
        return "READ_AND_WATCH";
    }

    public final String getExternalUrl() {
        return this.externalUrl;
    }

    public final FeedbackRatingType getFeedbackRatingType() {
        return this.feedbackRatingType;
    }

    public int hashCode() {
        int iM = c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(this.articleId.hashCode() * 31, 31, this.articleName), 31, this.categoryName);
        String str = this.articleTitle;
        int iHashCode = (iM + (str == null ? 0 : str.hashCode())) * 31;
        Double d2 = this.articleDuration;
        int iHashCode2 = (this.articleType.hashCode() + ((iHashCode + (d2 == null ? 0 : d2.hashCode())) * 31)) * 31;
        String str2 = this.articleIconImagePath;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        List<LearningPortalArticleContent> list = this.articleContent;
        int iHashCode4 = (iHashCode3 + (list == null ? 0 : list.hashCode())) * 31;
        String str3 = this.externalUrl;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        FeedbackRatingType feedbackRatingType = this.feedbackRatingType;
        return iHashCode5 + (feedbackRatingType != null ? feedbackRatingType.hashCode() : 0);
    }

    public final void setFeedbackRatingType(FeedbackRatingType feedbackRatingType) {
        this.feedbackRatingType = feedbackRatingType;
    }

    public String toString() {
        String str = this.articleId;
        String str2 = this.articleName;
        String str3 = this.categoryName;
        String str4 = this.articleTitle;
        Double d2 = this.articleDuration;
        LearningPortalArticleType learningPortalArticleType = this.articleType;
        String str5 = this.articleIconImagePath;
        List<LearningPortalArticleContent> list = this.articleContent;
        String str6 = this.externalUrl;
        FeedbackRatingType feedbackRatingType = this.feedbackRatingType;
        StringBuilder sbM = MetricSchema$$ExternalSyntheticOutline2.m("LearningPortalArticle(articleId=", str, ", articleName=", str2, ", categoryName=");
        MetricSchema$$ExternalSyntheticOutline3.m(sbM, str3, ", articleTitle=", str4, ", articleDuration=");
        sbM.append(d2);
        sbM.append(", articleType=");
        sbM.append(learningPortalArticleType);
        sbM.append(", articleIconImagePath=");
        D$$ExternalSyntheticOutline1.m(str5, ", articleContent=", ", externalUrl=", sbM, list);
        sbM.append(str6);
        sbM.append(", feedbackRatingType=");
        sbM.append(feedbackRatingType);
        sbM.append(CrashDetailKeys.CLOSED_PARENTHESIS);
        return sbM.toString();
    }
}

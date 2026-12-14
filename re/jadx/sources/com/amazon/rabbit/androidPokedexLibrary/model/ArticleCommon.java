package com.amazon.rabbit.androidPokedexLibrary.model;

import com.amazon.rabbit.androidPokedexLibrary.statemachine.preparedeeplink.PrepareDeepLinkTaskHandlerInteractor;
import kotlin.Metadata;

/* JADX INFO: compiled from: ArticleCommon.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0012\u0010\u0006\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\u0005R\u0012\u0010\b\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\u0005R\u0014\u0010\n\u001a\u0004\u0018\u00010\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\u0005R\u0014\u0010\f\u001a\u0004\u0018\u00010\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u0005R\u0014\u0010\u000e\u001a\u0004\u0018\u00010\u000fX¦\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011R\u0012\u0010\u0012\u001a\u00020\u0013X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0016À\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/androidPokedexLibrary/model/ArticleCommon;", "", "articleId", "", "getArticleId", "()Ljava/lang/String;", PrepareDeepLinkTaskHandlerInteractor.ARTICLE_FIELD_ARTICLE_NAME, "getArticleName", "categoryName", "getCategoryName", "articleTitle", "getArticleTitle", "articleIconImagePath", "getArticleIconImagePath", "articleDuration", "", "getArticleDuration", "()Ljava/lang/Double;", "articleType", "Lcom/amazon/rabbit/androidPokedexLibrary/model/LearningPortalArticleType;", "getArticleType", "()Lcom/amazon/rabbit/androidPokedexLibrary/model/LearningPortalArticleType;", "AndroidPokedexLibrary_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface ArticleCommon {
    Double getArticleDuration();

    String getArticleIconImagePath();

    String getArticleId();

    String getArticleName();

    String getArticleTitle();

    LearningPortalArticleType getArticleType();

    String getCategoryName();
}

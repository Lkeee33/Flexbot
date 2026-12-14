package com.amazon.rabbit.androidPokedexLibrary.model;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LearningPortalArticleContent.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/amazon/rabbit/androidPokedexLibrary/model/LearningPortalArticleContent;", "", "type", "Lcom/amazon/rabbit/androidPokedexLibrary/model/LearningPortalArticleContentType;", "content", "", "<init>", "(Lcom/amazon/rabbit/androidPokedexLibrary/model/LearningPortalArticleContentType;Ljava/lang/String;)V", "getType", "()Lcom/amazon/rabbit/androidPokedexLibrary/model/LearningPortalArticleContentType;", "getContent", "()Ljava/lang/String;", "AndroidPokedexLibrary_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class LearningPortalArticleContent {
    private final String content;
    private final LearningPortalArticleContentType type;

    public LearningPortalArticleContent(LearningPortalArticleContentType type, String content) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(content, "content");
        this.type = type;
        this.content = content;
    }

    public final String getContent() {
        return this.content;
    }

    public final LearningPortalArticleContentType getType() {
        return this.type;
    }
}

package com.amazon.rabbit.androidPokedexLibrary.statemachine.learningPortalArticleDisplay.articleDisplaySpotlight;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: ArticleDisplaySpotlightInteractor.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0001\u0004B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0001\u0005¨\u0006\u0006"}, d2 = {"Lcom/amazon/rabbit/androidPokedexLibrary/statemachine/learningPortalArticleDisplay/articleDisplaySpotlight/ArticleDisplaySpotlightEvent;", "", "<init>", "()V", "CloseSpotlightViewEvent", "Lcom/amazon/rabbit/androidPokedexLibrary/statemachine/learningPortalArticleDisplay/articleDisplaySpotlight/ArticleDisplaySpotlightEvent$CloseSpotlightViewEvent;", "AndroidPokedexLibrary_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class ArticleDisplaySpotlightEvent {

    /* JADX INFO: compiled from: ArticleDisplaySpotlightInteractor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/androidPokedexLibrary/statemachine/learningPortalArticleDisplay/articleDisplaySpotlight/ArticleDisplaySpotlightEvent$CloseSpotlightViewEvent;", "Lcom/amazon/rabbit/androidPokedexLibrary/statemachine/learningPortalArticleDisplay/articleDisplaySpotlight/ArticleDisplaySpotlightEvent;", "<init>", "()V", "AndroidPokedexLibrary_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class CloseSpotlightViewEvent extends ArticleDisplaySpotlightEvent {
        public static final CloseSpotlightViewEvent INSTANCE = new CloseSpotlightViewEvent();

        private CloseSpotlightViewEvent() {
            super(null);
        }
    }

    private ArticleDisplaySpotlightEvent() {
    }

    public /* synthetic */ ArticleDisplaySpotlightEvent(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}

package com.amazon.rabbit.androidPokedexLibrary.statemachine.learningPortalArticleDisplay;

import a.c$$ExternalSyntheticOutline0;
import androidx.appcompat.app.AppCompatDelegateImpl$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.androidPokedexLibrary.model.FeedbackRatingType;
import com.amazon.rabbit.androidPokedexLibrary.model.LearningPortalArticle;
import com.amazon.rabbit.androidPokedexLibrary.statemachine.LearningPortalSession;
import com.amazon.rabbit.lapin.metric.LapinMetric;
import com.amazon.rabbit.lapin.metric.PageMetricProvider;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LearningPortalArticleDisplayInteractor.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BC\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0005\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\b\b\u0002\u0010\f\u001a\u00020\r¢\u0006\u0004\b\u000e\u0010\u000fJ\t\u0010$\u001a\u00020\u0003HÆ\u0003J\t\u0010%\u001a\u00020\u0005HÆ\u0003J\t\u0010&\u001a\u00020\u0007HÆ\u0003J\t\u0010'\u001a\u00020\u0005HÆ\u0003J\u000b\u0010(\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010)\u001a\u00020\u000bHÆ\u0003J\t\u0010*\u001a\u00020\rHÆ\u0003JQ\u0010+\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00052\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\rHÆ\u0001J\u0014\u0010,\u001a\u00020\r2\b\u0010-\u001a\u0004\u0018\u00010.HÖ\u0083\u0004J\n\u0010/\u001a\u000200HÖ\u0081\u0004J\n\u00101\u001a\u00020\u0005HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0013R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0013R\u0014\u0010\n\u001a\u00020\u000bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u001a\u0010\f\u001a\u00020\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\u001a\u0010\u001e\u001a\u00020\u001fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#¨\u00062"}, d2 = {"Lcom/amazon/rabbit/androidPokedexLibrary/statemachine/learningPortalArticleDisplay/LearningPortalArticleDisplayViewState;", "Lcom/amazon/rabbit/lapin/metric/PageMetricProvider;", "session", "Lcom/amazon/rabbit/androidPokedexLibrary/statemachine/LearningPortalSession;", "transporterId", "", "learningContent", "Lcom/amazon/rabbit/androidPokedexLibrary/model/LearningPortalArticle;", "domain", "recommendationId", "pageMetric", "Lcom/amazon/rabbit/lapin/metric/LapinMetric;", "shouldShowArticleDisplaySpotlightFlow", "", "<init>", "(Lcom/amazon/rabbit/androidPokedexLibrary/statemachine/LearningPortalSession;Ljava/lang/String;Lcom/amazon/rabbit/androidPokedexLibrary/model/LearningPortalArticle;Ljava/lang/String;Ljava/lang/String;Lcom/amazon/rabbit/lapin/metric/LapinMetric;Z)V", "getSession", "()Lcom/amazon/rabbit/androidPokedexLibrary/statemachine/LearningPortalSession;", "getTransporterId", "()Ljava/lang/String;", "getLearningContent", "()Lcom/amazon/rabbit/androidPokedexLibrary/model/LearningPortalArticle;", "getDomain", "getRecommendationId", "getPageMetric", "()Lcom/amazon/rabbit/lapin/metric/LapinMetric;", "getShouldShowArticleDisplaySpotlightFlow", "()Z", "setShouldShowArticleDisplaySpotlightFlow", "(Z)V", "feedbackRatingType", "Lcom/amazon/rabbit/androidPokedexLibrary/model/FeedbackRatingType;", "getFeedbackRatingType", "()Lcom/amazon/rabbit/androidPokedexLibrary/model/FeedbackRatingType;", "setFeedbackRatingType", "(Lcom/amazon/rabbit/androidPokedexLibrary/model/FeedbackRatingType;)V", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "other", "", "hashCode", "", "toString", "AndroidPokedexLibrary_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class LearningPortalArticleDisplayViewState implements PageMetricProvider {
    private final String domain;
    private FeedbackRatingType feedbackRatingType;
    private final LearningPortalArticle learningContent;
    private final LapinMetric pageMetric;
    private final String recommendationId;
    private final LearningPortalSession session;
    private boolean shouldShowArticleDisplaySpotlightFlow;
    private final String transporterId;

    public LearningPortalArticleDisplayViewState(LearningPortalSession session, String transporterId, LearningPortalArticle learningContent, String domain, String str, LapinMetric pageMetric, boolean z2) {
        Intrinsics.checkNotNullParameter(session, "session");
        Intrinsics.checkNotNullParameter(transporterId, "transporterId");
        Intrinsics.checkNotNullParameter(learningContent, "learningContent");
        Intrinsics.checkNotNullParameter(domain, "domain");
        Intrinsics.checkNotNullParameter(pageMetric, "pageMetric");
        this.session = session;
        this.transporterId = transporterId;
        this.learningContent = learningContent;
        this.domain = domain;
        this.recommendationId = str;
        this.pageMetric = pageMetric;
        this.shouldShowArticleDisplaySpotlightFlow = z2;
        FeedbackRatingType feedbackRatingType = learningContent.getFeedbackRatingType();
        this.feedbackRatingType = feedbackRatingType == null ? FeedbackRatingType.NEUTRAL : feedbackRatingType;
    }

    public /* synthetic */ LearningPortalArticleDisplayViewState(LearningPortalSession learningPortalSession, String str, LearningPortalArticle learningPortalArticle, String str2, String str3, LapinMetric lapinMetric, boolean z2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(learningPortalSession, str, learningPortalArticle, str2, str3, lapinMetric, (i2 & 64) != 0 ? false : z2);
    }

    public static /* synthetic */ LearningPortalArticleDisplayViewState copy$default(LearningPortalArticleDisplayViewState learningPortalArticleDisplayViewState, LearningPortalSession learningPortalSession, String str, LearningPortalArticle learningPortalArticle, String str2, String str3, LapinMetric lapinMetric, boolean z2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            learningPortalSession = learningPortalArticleDisplayViewState.session;
        }
        if ((i2 & 2) != 0) {
            str = learningPortalArticleDisplayViewState.transporterId;
        }
        if ((i2 & 4) != 0) {
            learningPortalArticle = learningPortalArticleDisplayViewState.learningContent;
        }
        if ((i2 & 8) != 0) {
            str2 = learningPortalArticleDisplayViewState.domain;
        }
        if ((i2 & 16) != 0) {
            str3 = learningPortalArticleDisplayViewState.recommendationId;
        }
        if ((i2 & 32) != 0) {
            lapinMetric = learningPortalArticleDisplayViewState.pageMetric;
        }
        if ((i2 & 64) != 0) {
            z2 = learningPortalArticleDisplayViewState.shouldShowArticleDisplaySpotlightFlow;
        }
        LapinMetric lapinMetric2 = lapinMetric;
        boolean z3 = z2;
        String str4 = str3;
        LearningPortalArticle learningPortalArticle2 = learningPortalArticle;
        return learningPortalArticleDisplayViewState.copy(learningPortalSession, str, learningPortalArticle2, str2, str4, lapinMetric2, z3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final LearningPortalSession getSession() {
        return this.session;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getTransporterId() {
        return this.transporterId;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final LearningPortalArticle getLearningContent() {
        return this.learningContent;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getDomain() {
        return this.domain;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getRecommendationId() {
        return this.recommendationId;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final LapinMetric getPageMetric() {
        return this.pageMetric;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final boolean getShouldShowArticleDisplaySpotlightFlow() {
        return this.shouldShowArticleDisplaySpotlightFlow;
    }

    public final LearningPortalArticleDisplayViewState copy(LearningPortalSession session, String transporterId, LearningPortalArticle learningContent, String domain, String recommendationId, LapinMetric pageMetric, boolean shouldShowArticleDisplaySpotlightFlow) {
        Intrinsics.checkNotNullParameter(session, "session");
        Intrinsics.checkNotNullParameter(transporterId, "transporterId");
        Intrinsics.checkNotNullParameter(learningContent, "learningContent");
        Intrinsics.checkNotNullParameter(domain, "domain");
        Intrinsics.checkNotNullParameter(pageMetric, "pageMetric");
        return new LearningPortalArticleDisplayViewState(session, transporterId, learningContent, domain, recommendationId, pageMetric, shouldShowArticleDisplaySpotlightFlow);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LearningPortalArticleDisplayViewState)) {
            return false;
        }
        LearningPortalArticleDisplayViewState learningPortalArticleDisplayViewState = (LearningPortalArticleDisplayViewState) other;
        return Intrinsics.areEqual(this.session, learningPortalArticleDisplayViewState.session) && Intrinsics.areEqual(this.transporterId, learningPortalArticleDisplayViewState.transporterId) && Intrinsics.areEqual(this.learningContent, learningPortalArticleDisplayViewState.learningContent) && Intrinsics.areEqual(this.domain, learningPortalArticleDisplayViewState.domain) && Intrinsics.areEqual(this.recommendationId, learningPortalArticleDisplayViewState.recommendationId) && Intrinsics.areEqual(this.pageMetric, learningPortalArticleDisplayViewState.pageMetric) && this.shouldShowArticleDisplaySpotlightFlow == learningPortalArticleDisplayViewState.shouldShowArticleDisplaySpotlightFlow;
    }

    public final String getDomain() {
        return this.domain;
    }

    public final FeedbackRatingType getFeedbackRatingType() {
        return this.feedbackRatingType;
    }

    public final LearningPortalArticle getLearningContent() {
        return this.learningContent;
    }

    @Override // com.amazon.rabbit.lapin.metric.PageMetricProvider
    public LapinMetric getPageMetric() {
        return this.pageMetric;
    }

    public final String getRecommendationId() {
        return this.recommendationId;
    }

    public final LearningPortalSession getSession() {
        return this.session;
    }

    public final boolean getShouldShowArticleDisplaySpotlightFlow() {
        return this.shouldShowArticleDisplaySpotlightFlow;
    }

    public final String getTransporterId() {
        return this.transporterId;
    }

    public int hashCode() {
        int iM = c$$ExternalSyntheticOutline0.m((this.learningContent.hashCode() + c$$ExternalSyntheticOutline0.m(this.session.hashCode() * 31, 31, this.transporterId)) * 31, 31, this.domain);
        String str = this.recommendationId;
        return Boolean.hashCode(this.shouldShowArticleDisplaySpotlightFlow) + ((this.pageMetric.hashCode() + ((iM + (str == null ? 0 : str.hashCode())) * 31)) * 31);
    }

    public final void setFeedbackRatingType(FeedbackRatingType feedbackRatingType) {
        Intrinsics.checkNotNullParameter(feedbackRatingType, "<set-?>");
        this.feedbackRatingType = feedbackRatingType;
    }

    public final void setShouldShowArticleDisplaySpotlightFlow(boolean z2) {
        this.shouldShowArticleDisplaySpotlightFlow = z2;
    }

    public String toString() {
        LearningPortalSession learningPortalSession = this.session;
        String str = this.transporterId;
        LearningPortalArticle learningPortalArticle = this.learningContent;
        String str2 = this.domain;
        String str3 = this.recommendationId;
        LapinMetric lapinMetric = this.pageMetric;
        boolean z2 = this.shouldShowArticleDisplaySpotlightFlow;
        StringBuilder sb = new StringBuilder("LearningPortalArticleDisplayViewState(session=");
        sb.append(learningPortalSession);
        sb.append(", transporterId=");
        sb.append(str);
        sb.append(", learningContent=");
        sb.append(learningPortalArticle);
        sb.append(", domain=");
        sb.append(str2);
        sb.append(", recommendationId=");
        sb.append(str3);
        sb.append(", pageMetric=");
        sb.append(lapinMetric);
        sb.append(", shouldShowArticleDisplaySpotlightFlow=");
        return AppCompatDelegateImpl$$ExternalSyntheticOutline0.m(sb, z2, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}

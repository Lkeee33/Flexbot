package com.amazon.rabbit.androidPokedexLibrary.statemachine.learningPortalArticleDisplay.articleDisplaySpotlight;

import a.D$$ExternalSyntheticOutline1;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ArticleDisplaySpotlightInteractor.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0006HÆ\u0003J'\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0014\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0015\u001a\u00020\u0016HÖ\u0081\u0004J\n\u0010\u0017\u001a\u00020\u0018HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0019"}, d2 = {"Lcom/amazon/rabbit/androidPokedexLibrary/statemachine/learningPortalArticleDisplay/articleDisplaySpotlight/ArticleDisplaySpotlightViewState;", "", "firstSpotlight", "Lcom/amazon/rabbit/androidPokedexLibrary/statemachine/learningPortalArticleDisplay/articleDisplaySpotlight/SpotlightGeometry;", "secondSpotlight", "contentOffsetBottom", "", "<init>", "(Lcom/amazon/rabbit/androidPokedexLibrary/statemachine/learningPortalArticleDisplay/articleDisplaySpotlight/SpotlightGeometry;Lcom/amazon/rabbit/androidPokedexLibrary/statemachine/learningPortalArticleDisplay/articleDisplaySpotlight/SpotlightGeometry;F)V", "getFirstSpotlight", "()Lcom/amazon/rabbit/androidPokedexLibrary/statemachine/learningPortalArticleDisplay/articleDisplaySpotlight/SpotlightGeometry;", "getSecondSpotlight", "getContentOffsetBottom", "()F", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "", "AndroidPokedexLibrary_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class ArticleDisplaySpotlightViewState {
    private final float contentOffsetBottom;
    private final SpotlightGeometry firstSpotlight;
    private final SpotlightGeometry secondSpotlight;

    public ArticleDisplaySpotlightViewState(SpotlightGeometry firstSpotlight, SpotlightGeometry secondSpotlight, float f2) {
        Intrinsics.checkNotNullParameter(firstSpotlight, "firstSpotlight");
        Intrinsics.checkNotNullParameter(secondSpotlight, "secondSpotlight");
        this.firstSpotlight = firstSpotlight;
        this.secondSpotlight = secondSpotlight;
        this.contentOffsetBottom = f2;
    }

    public static /* synthetic */ ArticleDisplaySpotlightViewState copy$default(ArticleDisplaySpotlightViewState articleDisplaySpotlightViewState, SpotlightGeometry spotlightGeometry, SpotlightGeometry spotlightGeometry2, float f2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            spotlightGeometry = articleDisplaySpotlightViewState.firstSpotlight;
        }
        if ((i2 & 2) != 0) {
            spotlightGeometry2 = articleDisplaySpotlightViewState.secondSpotlight;
        }
        if ((i2 & 4) != 0) {
            f2 = articleDisplaySpotlightViewState.contentOffsetBottom;
        }
        return articleDisplaySpotlightViewState.copy(spotlightGeometry, spotlightGeometry2, f2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final SpotlightGeometry getFirstSpotlight() {
        return this.firstSpotlight;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final SpotlightGeometry getSecondSpotlight() {
        return this.secondSpotlight;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final float getContentOffsetBottom() {
        return this.contentOffsetBottom;
    }

    public final ArticleDisplaySpotlightViewState copy(SpotlightGeometry firstSpotlight, SpotlightGeometry secondSpotlight, float contentOffsetBottom) {
        Intrinsics.checkNotNullParameter(firstSpotlight, "firstSpotlight");
        Intrinsics.checkNotNullParameter(secondSpotlight, "secondSpotlight");
        return new ArticleDisplaySpotlightViewState(firstSpotlight, secondSpotlight, contentOffsetBottom);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ArticleDisplaySpotlightViewState)) {
            return false;
        }
        ArticleDisplaySpotlightViewState articleDisplaySpotlightViewState = (ArticleDisplaySpotlightViewState) other;
        return Intrinsics.areEqual(this.firstSpotlight, articleDisplaySpotlightViewState.firstSpotlight) && Intrinsics.areEqual(this.secondSpotlight, articleDisplaySpotlightViewState.secondSpotlight) && Float.compare(this.contentOffsetBottom, articleDisplaySpotlightViewState.contentOffsetBottom) == 0;
    }

    public final float getContentOffsetBottom() {
        return this.contentOffsetBottom;
    }

    public final SpotlightGeometry getFirstSpotlight() {
        return this.firstSpotlight;
    }

    public final SpotlightGeometry getSecondSpotlight() {
        return this.secondSpotlight;
    }

    public int hashCode() {
        return Float.hashCode(this.contentOffsetBottom) + ((this.secondSpotlight.hashCode() + (this.firstSpotlight.hashCode() * 31)) * 31);
    }

    public String toString() {
        SpotlightGeometry spotlightGeometry = this.firstSpotlight;
        SpotlightGeometry spotlightGeometry2 = this.secondSpotlight;
        float f2 = this.contentOffsetBottom;
        StringBuilder sb = new StringBuilder("ArticleDisplaySpotlightViewState(firstSpotlight=");
        sb.append(spotlightGeometry);
        sb.append(", secondSpotlight=");
        sb.append(spotlightGeometry2);
        sb.append(", contentOffsetBottom=");
        return D$$ExternalSyntheticOutline1.m(sb, CrashDetailKeys.CLOSED_PARENTHESIS, f2);
    }
}

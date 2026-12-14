package com.amazon.rabbit.androidPokedexLibrary.statemachine.learningPortalArticleDisplay;

import a.D$$ExternalSyntheticOutline1;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.androidPokedexLibrary.statemachine.learningPortalArticleDisplay.articleDisplaySpotlight.SpotlightGeometry;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LearningPortalArticleDisplayInteractor.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t¨\u0006\n"}, d2 = {"Lcom/amazon/rabbit/androidPokedexLibrary/statemachine/learningPortalArticleDisplay/LearningPortalArticleDisplayEvent;", "", "<init>", "()V", "ShowArticleDisplaySpotlightView", "ArticleDisplaySpotlightViewShown", "CheckShowArticleDisplaySpotlightView", "Lcom/amazon/rabbit/androidPokedexLibrary/statemachine/learningPortalArticleDisplay/LearningPortalArticleDisplayEvent$ArticleDisplaySpotlightViewShown;", "Lcom/amazon/rabbit/androidPokedexLibrary/statemachine/learningPortalArticleDisplay/LearningPortalArticleDisplayEvent$CheckShowArticleDisplaySpotlightView;", "Lcom/amazon/rabbit/androidPokedexLibrary/statemachine/learningPortalArticleDisplay/LearningPortalArticleDisplayEvent$ShowArticleDisplaySpotlightView;", "AndroidPokedexLibrary_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class LearningPortalArticleDisplayEvent {

    /* JADX INFO: compiled from: LearningPortalArticleDisplayInteractor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/androidPokedexLibrary/statemachine/learningPortalArticleDisplay/LearningPortalArticleDisplayEvent$ArticleDisplaySpotlightViewShown;", "Lcom/amazon/rabbit/androidPokedexLibrary/statemachine/learningPortalArticleDisplay/LearningPortalArticleDisplayEvent;", "<init>", "()V", "AndroidPokedexLibrary_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class ArticleDisplaySpotlightViewShown extends LearningPortalArticleDisplayEvent {
        public static final ArticleDisplaySpotlightViewShown INSTANCE = new ArticleDisplaySpotlightViewShown();

        private ArticleDisplaySpotlightViewShown() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: LearningPortalArticleDisplayInteractor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/androidPokedexLibrary/statemachine/learningPortalArticleDisplay/LearningPortalArticleDisplayEvent$CheckShowArticleDisplaySpotlightView;", "Lcom/amazon/rabbit/androidPokedexLibrary/statemachine/learningPortalArticleDisplay/LearningPortalArticleDisplayEvent;", "<init>", "()V", "AndroidPokedexLibrary_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class CheckShowArticleDisplaySpotlightView extends LearningPortalArticleDisplayEvent {
        public static final CheckShowArticleDisplaySpotlightView INSTANCE = new CheckShowArticleDisplaySpotlightView();

        private CheckShowArticleDisplaySpotlightView() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: LearningPortalArticleDisplayInteractor.kt */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0006HÆ\u0003J'\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0014\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015HÖ\u0083\u0004J\n\u0010\u0016\u001a\u00020\u0017HÖ\u0081\u0004J\n\u0010\u0018\u001a\u00020\u0019HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u001a"}, d2 = {"Lcom/amazon/rabbit/androidPokedexLibrary/statemachine/learningPortalArticleDisplay/LearningPortalArticleDisplayEvent$ShowArticleDisplaySpotlightView;", "Lcom/amazon/rabbit/androidPokedexLibrary/statemachine/learningPortalArticleDisplay/LearningPortalArticleDisplayEvent;", "firstSpotlight", "Lcom/amazon/rabbit/androidPokedexLibrary/statemachine/learningPortalArticleDisplay/articleDisplaySpotlight/SpotlightGeometry;", "secondSpotlight", "contentOffsetBottom", "", "<init>", "(Lcom/amazon/rabbit/androidPokedexLibrary/statemachine/learningPortalArticleDisplay/articleDisplaySpotlight/SpotlightGeometry;Lcom/amazon/rabbit/androidPokedexLibrary/statemachine/learningPortalArticleDisplay/articleDisplaySpotlight/SpotlightGeometry;F)V", "getFirstSpotlight", "()Lcom/amazon/rabbit/androidPokedexLibrary/statemachine/learningPortalArticleDisplay/articleDisplaySpotlight/SpotlightGeometry;", "getSecondSpotlight", "getContentOffsetBottom", "()F", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "AndroidPokedexLibrary_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class ShowArticleDisplaySpotlightView extends LearningPortalArticleDisplayEvent {
        private final float contentOffsetBottom;
        private final SpotlightGeometry firstSpotlight;
        private final SpotlightGeometry secondSpotlight;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ShowArticleDisplaySpotlightView(SpotlightGeometry firstSpotlight, SpotlightGeometry secondSpotlight, float f2) {
            super(null);
            Intrinsics.checkNotNullParameter(firstSpotlight, "firstSpotlight");
            Intrinsics.checkNotNullParameter(secondSpotlight, "secondSpotlight");
            this.firstSpotlight = firstSpotlight;
            this.secondSpotlight = secondSpotlight;
            this.contentOffsetBottom = f2;
        }

        public static /* synthetic */ ShowArticleDisplaySpotlightView copy$default(ShowArticleDisplaySpotlightView showArticleDisplaySpotlightView, SpotlightGeometry spotlightGeometry, SpotlightGeometry spotlightGeometry2, float f2, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                spotlightGeometry = showArticleDisplaySpotlightView.firstSpotlight;
            }
            if ((i2 & 2) != 0) {
                spotlightGeometry2 = showArticleDisplaySpotlightView.secondSpotlight;
            }
            if ((i2 & 4) != 0) {
                f2 = showArticleDisplaySpotlightView.contentOffsetBottom;
            }
            return showArticleDisplaySpotlightView.copy(spotlightGeometry, spotlightGeometry2, f2);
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

        public final ShowArticleDisplaySpotlightView copy(SpotlightGeometry firstSpotlight, SpotlightGeometry secondSpotlight, float contentOffsetBottom) {
            Intrinsics.checkNotNullParameter(firstSpotlight, "firstSpotlight");
            Intrinsics.checkNotNullParameter(secondSpotlight, "secondSpotlight");
            return new ShowArticleDisplaySpotlightView(firstSpotlight, secondSpotlight, contentOffsetBottom);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ShowArticleDisplaySpotlightView)) {
                return false;
            }
            ShowArticleDisplaySpotlightView showArticleDisplaySpotlightView = (ShowArticleDisplaySpotlightView) other;
            return Intrinsics.areEqual(this.firstSpotlight, showArticleDisplaySpotlightView.firstSpotlight) && Intrinsics.areEqual(this.secondSpotlight, showArticleDisplaySpotlightView.secondSpotlight) && Float.compare(this.contentOffsetBottom, showArticleDisplaySpotlightView.contentOffsetBottom) == 0;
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
            StringBuilder sb = new StringBuilder("ShowArticleDisplaySpotlightView(firstSpotlight=");
            sb.append(spotlightGeometry);
            sb.append(", secondSpotlight=");
            sb.append(spotlightGeometry2);
            sb.append(", contentOffsetBottom=");
            return D$$ExternalSyntheticOutline1.m(sb, CrashDetailKeys.CLOSED_PARENTHESIS, f2);
        }
    }

    private LearningPortalArticleDisplayEvent() {
    }

    public /* synthetic */ LearningPortalArticleDisplayEvent(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}

package com.amazon.rabbit.activityhub.standingsV3.performanceInsight.modals;

import a.c$$ExternalSyntheticOutline0;
import androidx.appcompat.app.AppCompatDelegateImpl$$ExternalSyntheticOutline0;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.accesspointdx.common.constants.MetricsConstants;
import com.amazon.meridian.button.MeridianButton;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import defpackage.MetricSchema$$ExternalSyntheticOutline3;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PerformanceInsightModalsInteractor.kt */
/* JADX INFO: loaded from: classes26.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u001f\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001Bc\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u000e\u0012\u0006\u0010\u000f\u001a\u00020\u0010¢\u0006\u0004\b\u0011\u0010\u0012J\t\u0010!\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010#\u001a\u00020\u0003HÆ\u0003J\t\u0010$\u001a\u00020\u0003HÆ\u0003J\t\u0010%\u001a\u00020\u0003HÆ\u0003J\t\u0010&\u001a\u00020\u0003HÆ\u0003J\t\u0010'\u001a\u00020\u0003HÆ\u0003J\t\u0010(\u001a\u00020\u0003HÆ\u0003J\t\u0010)\u001a\u00020\fHÆ\u0003J\u000b\u0010*\u001a\u0004\u0018\u00010\u000eHÆ\u0003J\t\u0010+\u001a\u00020\u0010HÆ\u0003J{\u0010,\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\u0010HÆ\u0001J\u0014\u0010-\u001a\u00020\u00102\b\u0010.\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010/\u001a\u000200HÖ\u0081\u0004J\n\u00101\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0014R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0014R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0014R\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0014R\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0014R\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0014R\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0014R\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0013\u0010\r\u001a\u0004\u0018\u00010\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0011\u0010\u000f\u001a\u00020\u0010¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010 ¨\u00062"}, d2 = {"Lcom/amazon/rabbit/activityhub/standingsV3/performanceInsight/modals/LearningRecommendationViewState;", "", "titleKey", "", "progressText", "badgeText", "title", MetricsConstants.DESCRIPTION, "headerImage", "countryCode", "confirmButtonText", "confirmButtonType", "Lcom/amazon/meridian/button/MeridianButton$Type;", "relatedIssueSummaryViewState", "Lcom/amazon/rabbit/activityhub/standingsV3/performanceInsight/modals/RelatedIssueSummaryViewState;", "isLastItem", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/amazon/meridian/button/MeridianButton$Type;Lcom/amazon/rabbit/activityhub/standingsV3/performanceInsight/modals/RelatedIssueSummaryViewState;Z)V", "getTitleKey", "()Ljava/lang/String;", "getProgressText", "getBadgeText", "getTitle", "getDescription", "getHeaderImage", "getCountryCode", "getConfirmButtonText", "getConfirmButtonType", "()Lcom/amazon/meridian/button/MeridianButton$Type;", "getRelatedIssueSummaryViewState", "()Lcom/amazon/rabbit/activityhub/standingsV3/performanceInsight/modals/RelatedIssueSummaryViewState;", "()Z", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "copy", "equals", "other", "hashCode", "", "toString", "FlexDriverPerformanceActivityHub-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class LearningRecommendationViewState {
    public static final int $stable = 0;
    private final String badgeText;
    private final String confirmButtonText;
    private final MeridianButton.Type confirmButtonType;
    private final String countryCode;
    private final String description;
    private final String headerImage;
    private final boolean isLastItem;
    private final String progressText;
    private final RelatedIssueSummaryViewState relatedIssueSummaryViewState;
    private final String title;
    private final String titleKey;

    public LearningRecommendationViewState(String titleKey, String str, String badgeText, String title, String description, String headerImage, String countryCode, String confirmButtonText, MeridianButton.Type confirmButtonType, RelatedIssueSummaryViewState relatedIssueSummaryViewState, boolean z2) {
        Intrinsics.checkNotNullParameter(titleKey, "titleKey");
        Intrinsics.checkNotNullParameter(badgeText, "badgeText");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(description, "description");
        Intrinsics.checkNotNullParameter(headerImage, "headerImage");
        Intrinsics.checkNotNullParameter(countryCode, "countryCode");
        Intrinsics.checkNotNullParameter(confirmButtonText, "confirmButtonText");
        Intrinsics.checkNotNullParameter(confirmButtonType, "confirmButtonType");
        this.titleKey = titleKey;
        this.progressText = str;
        this.badgeText = badgeText;
        this.title = title;
        this.description = description;
        this.headerImage = headerImage;
        this.countryCode = countryCode;
        this.confirmButtonText = confirmButtonText;
        this.confirmButtonType = confirmButtonType;
        this.relatedIssueSummaryViewState = relatedIssueSummaryViewState;
        this.isLastItem = z2;
    }

    public static /* synthetic */ LearningRecommendationViewState copy$default(LearningRecommendationViewState learningRecommendationViewState, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, MeridianButton.Type type, RelatedIssueSummaryViewState relatedIssueSummaryViewState, boolean z2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = learningRecommendationViewState.titleKey;
        }
        if ((i2 & 2) != 0) {
            str2 = learningRecommendationViewState.progressText;
        }
        if ((i2 & 4) != 0) {
            str3 = learningRecommendationViewState.badgeText;
        }
        if ((i2 & 8) != 0) {
            str4 = learningRecommendationViewState.title;
        }
        if ((i2 & 16) != 0) {
            str5 = learningRecommendationViewState.description;
        }
        if ((i2 & 32) != 0) {
            str6 = learningRecommendationViewState.headerImage;
        }
        if ((i2 & 64) != 0) {
            str7 = learningRecommendationViewState.countryCode;
        }
        if ((i2 & 128) != 0) {
            str8 = learningRecommendationViewState.confirmButtonText;
        }
        if ((i2 & 256) != 0) {
            type = learningRecommendationViewState.confirmButtonType;
        }
        if ((i2 & 512) != 0) {
            relatedIssueSummaryViewState = learningRecommendationViewState.relatedIssueSummaryViewState;
        }
        if ((i2 & 1024) != 0) {
            z2 = learningRecommendationViewState.isLastItem;
        }
        RelatedIssueSummaryViewState relatedIssueSummaryViewState2 = relatedIssueSummaryViewState;
        boolean z3 = z2;
        String str9 = str8;
        MeridianButton.Type type2 = type;
        String str10 = str6;
        String str11 = str7;
        String str12 = str5;
        String str13 = str3;
        return learningRecommendationViewState.copy(str, str2, str13, str4, str12, str10, str11, str9, type2, relatedIssueSummaryViewState2, z3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getTitleKey() {
        return this.titleKey;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final RelatedIssueSummaryViewState getRelatedIssueSummaryViewState() {
        return this.relatedIssueSummaryViewState;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final boolean getIsLastItem() {
        return this.isLastItem;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getProgressText() {
        return this.progressText;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getBadgeText() {
        return this.badgeText;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getDescription() {
        return this.description;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getHeaderImage() {
        return this.headerImage;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getCountryCode() {
        return this.countryCode;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getConfirmButtonText() {
        return this.confirmButtonText;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final MeridianButton.Type getConfirmButtonType() {
        return this.confirmButtonType;
    }

    public final LearningRecommendationViewState copy(String titleKey, String progressText, String badgeText, String title, String description, String headerImage, String countryCode, String confirmButtonText, MeridianButton.Type confirmButtonType, RelatedIssueSummaryViewState relatedIssueSummaryViewState, boolean isLastItem) {
        Intrinsics.checkNotNullParameter(titleKey, "titleKey");
        Intrinsics.checkNotNullParameter(badgeText, "badgeText");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(description, "description");
        Intrinsics.checkNotNullParameter(headerImage, "headerImage");
        Intrinsics.checkNotNullParameter(countryCode, "countryCode");
        Intrinsics.checkNotNullParameter(confirmButtonText, "confirmButtonText");
        Intrinsics.checkNotNullParameter(confirmButtonType, "confirmButtonType");
        return new LearningRecommendationViewState(titleKey, progressText, badgeText, title, description, headerImage, countryCode, confirmButtonText, confirmButtonType, relatedIssueSummaryViewState, isLastItem);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LearningRecommendationViewState)) {
            return false;
        }
        LearningRecommendationViewState learningRecommendationViewState = (LearningRecommendationViewState) other;
        return Intrinsics.areEqual(this.titleKey, learningRecommendationViewState.titleKey) && Intrinsics.areEqual(this.progressText, learningRecommendationViewState.progressText) && Intrinsics.areEqual(this.badgeText, learningRecommendationViewState.badgeText) && Intrinsics.areEqual(this.title, learningRecommendationViewState.title) && Intrinsics.areEqual(this.description, learningRecommendationViewState.description) && Intrinsics.areEqual(this.headerImage, learningRecommendationViewState.headerImage) && Intrinsics.areEqual(this.countryCode, learningRecommendationViewState.countryCode) && Intrinsics.areEqual(this.confirmButtonText, learningRecommendationViewState.confirmButtonText) && this.confirmButtonType == learningRecommendationViewState.confirmButtonType && Intrinsics.areEqual(this.relatedIssueSummaryViewState, learningRecommendationViewState.relatedIssueSummaryViewState) && this.isLastItem == learningRecommendationViewState.isLastItem;
    }

    public final String getBadgeText() {
        return this.badgeText;
    }

    public final String getConfirmButtonText() {
        return this.confirmButtonText;
    }

    public final MeridianButton.Type getConfirmButtonType() {
        return this.confirmButtonType;
    }

    public final String getCountryCode() {
        return this.countryCode;
    }

    public final String getDescription() {
        return this.description;
    }

    public final String getHeaderImage() {
        return this.headerImage;
    }

    public final String getProgressText() {
        return this.progressText;
    }

    public final RelatedIssueSummaryViewState getRelatedIssueSummaryViewState() {
        return this.relatedIssueSummaryViewState;
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getTitleKey() {
        return this.titleKey;
    }

    public int hashCode() {
        int iHashCode = this.titleKey.hashCode() * 31;
        String str = this.progressText;
        int iHashCode2 = (this.confirmButtonType.hashCode() + c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m((iHashCode + (str == null ? 0 : str.hashCode())) * 31, 31, this.badgeText), 31, this.title), 31, this.description), 31, this.headerImage), 31, this.countryCode), 31, this.confirmButtonText)) * 31;
        RelatedIssueSummaryViewState relatedIssueSummaryViewState = this.relatedIssueSummaryViewState;
        return Boolean.hashCode(this.isLastItem) + ((iHashCode2 + (relatedIssueSummaryViewState != null ? relatedIssueSummaryViewState.hashCode() : 0)) * 31);
    }

    public final boolean isLastItem() {
        return this.isLastItem;
    }

    public String toString() {
        String str = this.titleKey;
        String str2 = this.progressText;
        String str3 = this.badgeText;
        String str4 = this.title;
        String str5 = this.description;
        String str6 = this.headerImage;
        String str7 = this.countryCode;
        String str8 = this.confirmButtonText;
        MeridianButton.Type type = this.confirmButtonType;
        RelatedIssueSummaryViewState relatedIssueSummaryViewState = this.relatedIssueSummaryViewState;
        boolean z2 = this.isLastItem;
        StringBuilder sbM = MetricSchema$$ExternalSyntheticOutline2.m("LearningRecommendationViewState(titleKey=", str, ", progressText=", str2, ", badgeText=");
        MetricSchema$$ExternalSyntheticOutline3.m(sbM, str3, ", title=", str4, ", description=");
        MetricSchema$$ExternalSyntheticOutline3.m(sbM, str5, ", headerImage=", str6, ", countryCode=");
        MetricSchema$$ExternalSyntheticOutline3.m(sbM, str7, ", confirmButtonText=", str8, ", confirmButtonType=");
        sbM.append(type);
        sbM.append(", relatedIssueSummaryViewState=");
        sbM.append(relatedIssueSummaryViewState);
        sbM.append(", isLastItem=");
        return AppCompatDelegateImpl$$ExternalSyntheticOutline0.m(sbM, z2, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}

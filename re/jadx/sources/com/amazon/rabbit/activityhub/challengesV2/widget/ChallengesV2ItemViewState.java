package com.amazon.rabbit.activityhub.challengesV2.widget;

import a.J$$ExternalSyntheticOutline0;
import a.c$$ExternalSyntheticOutline0;
import androidx.annotation.ColorInt;
import androidx.annotation.ColorRes;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.room.util.FtsTableInfo$$ExternalSyntheticOutline0;
import com.amazon.accesspointdx.common.constants.MetricsConstants;
import com.amazon.rabbit.activityhub.objectives.ObjectiveType;
import com.amazon.rabbit.activityhub.presentation.view.milestoneprogress.MilestonesProgressBarViewState;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.google.android.datatransport.runtime.TransportImpl$$ExternalSyntheticLambda0;
import defpackage.MetricSchema$$ExternalSyntheticOutline1;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import defpackage.MetricSchema$$ExternalSyntheticOutline3;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ChallengesV2WidgetViewState.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0006\f\r\u000e\u000f\u0010\u0011R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0012\u0010\u0006\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\u0005R\u0012\u0010\b\u001a\u00020\tX¦\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u000b\u0082\u0001\u0006\u0012\u0013\u0014\u0015\u0016\u0017¨\u0006\u0018À\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/activityhub/challengesV2/widget/ChallengesV2ItemViewState;", "", "id", "", "getId", "()Ljava/lang/String;", "title", "getTitle", "objectiveType", "Lcom/amazon/rabbit/activityhub/objectives/ObjectiveType;", "getObjectiveType", "()Lcom/amazon/rabbit/activityhub/objectives/ObjectiveType;", "ChallengesV2WidgetItemViewState", "DashboardSummaryViewState", "DetailedActiveViewState", "CompactViewState", "HistoryViewState", "AchievementViewState", "Lcom/amazon/rabbit/activityhub/challengesV2/widget/ChallengesV2ItemViewState$AchievementViewState;", "Lcom/amazon/rabbit/activityhub/challengesV2/widget/ChallengesV2ItemViewState$ChallengesV2WidgetItemViewState;", "Lcom/amazon/rabbit/activityhub/challengesV2/widget/ChallengesV2ItemViewState$CompactViewState;", "Lcom/amazon/rabbit/activityhub/challengesV2/widget/ChallengesV2ItemViewState$DashboardSummaryViewState;", "Lcom/amazon/rabbit/activityhub/challengesV2/widget/ChallengesV2ItemViewState$DetailedActiveViewState;", "Lcom/amazon/rabbit/activityhub/challengesV2/widget/ChallengesV2ItemViewState$HistoryViewState;", "FlexDriverPerformanceActivityHub-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface ChallengesV2ItemViewState {

    /* JADX INFO: compiled from: ChallengesV2WidgetViewState.kt */
    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B]\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\u0006\u0010\r\u001a\u00020\u000e\u0012\u0006\u0010\u000f\u001a\u00020\u0010¢\u0006\u0004\b\u0011\u0010\u0012J\t\u0010\"\u001a\u00020\u0003HÆ\u0003J\t\u0010#\u001a\u00020\u0003HÆ\u0003J\u000b\u0010$\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010%\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010&\u001a\u00020\bHÆ\u0003J\t\u0010'\u001a\u00020\u0003HÆ\u0003J\t\u0010(\u001a\u00020\u0003HÆ\u0003J\u000b\u0010)\u001a\u0004\u0018\u00010\fHÆ\u0003J\t\u0010*\u001a\u00020\u000eHÆ\u0003J\t\u0010+\u001a\u00020\u0010HÆ\u0003Js\u0010,\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f2\b\b\u0002\u0010\r\u001a\u00020\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\u0010HÆ\u0001J\u0014\u0010-\u001a\u00020\u000e2\b\u0010.\u001a\u0004\u0018\u00010/HÖ\u0083\u0004J\n\u00100\u001a\u000201HÖ\u0081\u0004J\n\u00102\u001a\u00020\u0003HÖ\u0081\u0004R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0004\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0014R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0014R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0014R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0014R\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0014R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0011\u0010\r\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0014\u0010\u000f\u001a\u00020\u0010X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b \u0010!¨\u00063"}, d2 = {"Lcom/amazon/rabbit/activityhub/challengesV2/widget/ChallengesV2ItemViewState$AchievementViewState;", "Lcom/amazon/rabbit/activityhub/challengesV2/widget/ChallengesV2ItemViewState;", "id", "", "title", MetricsConstants.DESCRIPTION, "imageResourceName", "imageResourceAlpha", "", "imageResourceSection", "countryCode", "progress", "Lcom/amazon/rabbit/activityhub/presentation/view/milestoneprogress/MilestonesProgressBarViewState;", "shouldShowProgress", "", "objectiveType", "Lcom/amazon/rabbit/activityhub/objectives/ObjectiveType;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;FLjava/lang/String;Ljava/lang/String;Lcom/amazon/rabbit/activityhub/presentation/view/milestoneprogress/MilestonesProgressBarViewState;ZLcom/amazon/rabbit/activityhub/objectives/ObjectiveType;)V", "getId", "()Ljava/lang/String;", "getTitle", "getDescription", "getImageResourceName", "getImageResourceAlpha", "()F", "getImageResourceSection", "getCountryCode", "getProgress", "()Lcom/amazon/rabbit/activityhub/presentation/view/milestoneprogress/MilestonesProgressBarViewState;", "getShouldShowProgress", "()Z", "getObjectiveType", "()Lcom/amazon/rabbit/activityhub/objectives/ObjectiveType;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "copy", "equals", "other", "", "hashCode", "", "toString", "FlexDriverPerformanceActivityHub-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class AchievementViewState implements ChallengesV2ItemViewState {
        public static final int $stable = 8;
        private final String countryCode;
        private final String description;
        private final String id;
        private final float imageResourceAlpha;
        private final String imageResourceName;
        private final String imageResourceSection;
        private final ObjectiveType objectiveType;
        private final MilestonesProgressBarViewState progress;
        private final boolean shouldShowProgress;
        private final String title;

        public AchievementViewState(String id, String title, String str, String str2, float f2, String imageResourceSection, String countryCode, MilestonesProgressBarViewState milestonesProgressBarViewState, boolean z2, ObjectiveType objectiveType) {
            Intrinsics.checkNotNullParameter(id, "id");
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(imageResourceSection, "imageResourceSection");
            Intrinsics.checkNotNullParameter(countryCode, "countryCode");
            Intrinsics.checkNotNullParameter(objectiveType, "objectiveType");
            this.id = id;
            this.title = title;
            this.description = str;
            this.imageResourceName = str2;
            this.imageResourceAlpha = f2;
            this.imageResourceSection = imageResourceSection;
            this.countryCode = countryCode;
            this.progress = milestonesProgressBarViewState;
            this.shouldShowProgress = z2;
            this.objectiveType = objectiveType;
        }

        public static /* synthetic */ AchievementViewState copy$default(AchievementViewState achievementViewState, String str, String str2, String str3, String str4, float f2, String str5, String str6, MilestonesProgressBarViewState milestonesProgressBarViewState, boolean z2, ObjectiveType objectiveType, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = achievementViewState.id;
            }
            if ((i2 & 2) != 0) {
                str2 = achievementViewState.title;
            }
            if ((i2 & 4) != 0) {
                str3 = achievementViewState.description;
            }
            if ((i2 & 8) != 0) {
                str4 = achievementViewState.imageResourceName;
            }
            if ((i2 & 16) != 0) {
                f2 = achievementViewState.imageResourceAlpha;
            }
            if ((i2 & 32) != 0) {
                str5 = achievementViewState.imageResourceSection;
            }
            if ((i2 & 64) != 0) {
                str6 = achievementViewState.countryCode;
            }
            if ((i2 & 128) != 0) {
                milestonesProgressBarViewState = achievementViewState.progress;
            }
            if ((i2 & 256) != 0) {
                z2 = achievementViewState.shouldShowProgress;
            }
            if ((i2 & 512) != 0) {
                objectiveType = achievementViewState.objectiveType;
            }
            boolean z3 = z2;
            ObjectiveType objectiveType2 = objectiveType;
            String str7 = str6;
            MilestonesProgressBarViewState milestonesProgressBarViewState2 = milestonesProgressBarViewState;
            float f3 = f2;
            String str8 = str5;
            return achievementViewState.copy(str, str2, str3, str4, f3, str8, str7, milestonesProgressBarViewState2, z3, objectiveType2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getId() {
            return this.id;
        }

        /* JADX INFO: renamed from: component10, reason: from getter */
        public final ObjectiveType getObjectiveType() {
            return this.objectiveType;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getTitle() {
            return this.title;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getDescription() {
            return this.description;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getImageResourceName() {
            return this.imageResourceName;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final float getImageResourceAlpha() {
            return this.imageResourceAlpha;
        }

        /* JADX INFO: renamed from: component6, reason: from getter */
        public final String getImageResourceSection() {
            return this.imageResourceSection;
        }

        /* JADX INFO: renamed from: component7, reason: from getter */
        public final String getCountryCode() {
            return this.countryCode;
        }

        /* JADX INFO: renamed from: component8, reason: from getter */
        public final MilestonesProgressBarViewState getProgress() {
            return this.progress;
        }

        /* JADX INFO: renamed from: component9, reason: from getter */
        public final boolean getShouldShowProgress() {
            return this.shouldShowProgress;
        }

        public final AchievementViewState copy(String id, String title, String description, String imageResourceName, float imageResourceAlpha, String imageResourceSection, String countryCode, MilestonesProgressBarViewState progress, boolean shouldShowProgress, ObjectiveType objectiveType) {
            Intrinsics.checkNotNullParameter(id, "id");
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(imageResourceSection, "imageResourceSection");
            Intrinsics.checkNotNullParameter(countryCode, "countryCode");
            Intrinsics.checkNotNullParameter(objectiveType, "objectiveType");
            return new AchievementViewState(id, title, description, imageResourceName, imageResourceAlpha, imageResourceSection, countryCode, progress, shouldShowProgress, objectiveType);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof AchievementViewState)) {
                return false;
            }
            AchievementViewState achievementViewState = (AchievementViewState) other;
            return Intrinsics.areEqual(this.id, achievementViewState.id) && Intrinsics.areEqual(this.title, achievementViewState.title) && Intrinsics.areEqual(this.description, achievementViewState.description) && Intrinsics.areEqual(this.imageResourceName, achievementViewState.imageResourceName) && Float.compare(this.imageResourceAlpha, achievementViewState.imageResourceAlpha) == 0 && Intrinsics.areEqual(this.imageResourceSection, achievementViewState.imageResourceSection) && Intrinsics.areEqual(this.countryCode, achievementViewState.countryCode) && Intrinsics.areEqual(this.progress, achievementViewState.progress) && this.shouldShowProgress == achievementViewState.shouldShowProgress && this.objectiveType == achievementViewState.objectiveType;
        }

        public final String getCountryCode() {
            return this.countryCode;
        }

        public final String getDescription() {
            return this.description;
        }

        @Override // com.amazon.rabbit.activityhub.challengesV2.widget.ChallengesV2ItemViewState
        public String getId() {
            return this.id;
        }

        public final float getImageResourceAlpha() {
            return this.imageResourceAlpha;
        }

        public final String getImageResourceName() {
            return this.imageResourceName;
        }

        public final String getImageResourceSection() {
            return this.imageResourceSection;
        }

        @Override // com.amazon.rabbit.activityhub.challengesV2.widget.ChallengesV2ItemViewState
        public ObjectiveType getObjectiveType() {
            return this.objectiveType;
        }

        public final MilestonesProgressBarViewState getProgress() {
            return this.progress;
        }

        public final boolean getShouldShowProgress() {
            return this.shouldShowProgress;
        }

        @Override // com.amazon.rabbit.activityhub.challengesV2.widget.ChallengesV2ItemViewState
        public String getTitle() {
            return this.title;
        }

        public int hashCode() {
            int iM = c$$ExternalSyntheticOutline0.m(this.id.hashCode() * 31, 31, this.title);
            String str = this.description;
            int iHashCode = (iM + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.imageResourceName;
            int iM2 = c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(MetricSchema$$ExternalSyntheticOutline1.m(this.imageResourceAlpha, (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31, 31), 31, this.imageResourceSection), 31, this.countryCode);
            MilestonesProgressBarViewState milestonesProgressBarViewState = this.progress;
            return this.objectiveType.hashCode() + J$$ExternalSyntheticOutline0.m((iM2 + (milestonesProgressBarViewState != null ? milestonesProgressBarViewState.hashCode() : 0)) * 31, 31, this.shouldShowProgress);
        }

        public String toString() {
            String str = this.id;
            String str2 = this.title;
            String str3 = this.description;
            String str4 = this.imageResourceName;
            float f2 = this.imageResourceAlpha;
            String str5 = this.imageResourceSection;
            String str6 = this.countryCode;
            MilestonesProgressBarViewState milestonesProgressBarViewState = this.progress;
            boolean z2 = this.shouldShowProgress;
            ObjectiveType objectiveType = this.objectiveType;
            StringBuilder sbM = MetricSchema$$ExternalSyntheticOutline2.m("AchievementViewState(id=", str, ", title=", str2, ", description=");
            MetricSchema$$ExternalSyntheticOutline3.m(sbM, str3, ", imageResourceName=", str4, ", imageResourceAlpha=");
            sbM.append(f2);
            sbM.append(", imageResourceSection=");
            sbM.append(str5);
            sbM.append(", countryCode=");
            sbM.append(str6);
            sbM.append(", progress=");
            sbM.append(milestonesProgressBarViewState);
            sbM.append(", shouldShowProgress=");
            sbM.append(z2);
            sbM.append(", objectiveType=");
            sbM.append(objectiveType);
            sbM.append(CrashDetailKeys.CLOSED_PARENTHESIS);
            return sbM.toString();
        }
    }

    /* JADX INFO: compiled from: ChallengesV2WidgetViewState.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b!\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001Be\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\u0006\u0010\r\u001a\u00020\u000e\u0012\u0006\u0010\u000f\u001a\u00020\u0010\u0012\u0006\u0010\u0011\u001a\u00020\u0012¢\u0006\u0004\b\u0013\u0010\u0014J\t\u0010&\u001a\u00020\u0003HÆ\u0003J\t\u0010'\u001a\u00020\u0003HÆ\u0003J\u000b\u0010(\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010)\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010*\u001a\u00020\bHÆ\u0003J\t\u0010+\u001a\u00020\u0003HÆ\u0003J\t\u0010,\u001a\u00020\u0003HÆ\u0003J\u000b\u0010-\u001a\u0004\u0018\u00010\fHÆ\u0003J\t\u0010.\u001a\u00020\u000eHÆ\u0003J\t\u0010/\u001a\u00020\u0010HÆ\u0003J\t\u00100\u001a\u00020\u0012HÆ\u0003J}\u00101\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f2\b\b\u0002\u0010\r\u001a\u00020\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\u00102\b\b\u0002\u0010\u0011\u001a\u00020\u0012HÆ\u0001J\u0014\u00102\u001a\u00020\u000e2\b\u00103\u001a\u0004\u0018\u000104HÖ\u0083\u0004J\n\u00105\u001a\u000206HÖ\u0081\u0004J\n\u00107\u001a\u00020\u0003HÖ\u0081\u0004R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0004\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0016R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0016R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0016R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0016R\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0016R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0011\u0010\r\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u0014\u0010\u000f\u001a\u00020\u0010X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010#R\u0011\u0010\u0011\u001a\u00020\u0012¢\u0006\b\n\u0000\u001a\u0004\b$\u0010%¨\u00068"}, d2 = {"Lcom/amazon/rabbit/activityhub/challengesV2/widget/ChallengesV2ItemViewState$ChallengesV2WidgetItemViewState;", "Lcom/amazon/rabbit/activityhub/challengesV2/widget/ChallengesV2ItemViewState;", "id", "", "title", MetricsConstants.DESCRIPTION, "imageResourceName", "imageResourceAlpha", "", "imageResourceSection", "countryCode", "progress", "Lcom/amazon/rabbit/activityhub/challengesV2/widget/ChallengesV2Progress;", "shouldShowProgress", "", "objectiveType", "Lcom/amazon/rabbit/activityhub/objectives/ObjectiveType;", "cellType", "Lcom/amazon/rabbit/activityhub/challengesV2/widget/ChallengesV2CellType;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;FLjava/lang/String;Ljava/lang/String;Lcom/amazon/rabbit/activityhub/challengesV2/widget/ChallengesV2Progress;ZLcom/amazon/rabbit/activityhub/objectives/ObjectiveType;Lcom/amazon/rabbit/activityhub/challengesV2/widget/ChallengesV2CellType;)V", "getId", "()Ljava/lang/String;", "getTitle", "getDescription", "getImageResourceName", "getImageResourceAlpha", "()F", "getImageResourceSection", "getCountryCode", "getProgress", "()Lcom/amazon/rabbit/activityhub/challengesV2/widget/ChallengesV2Progress;", "getShouldShowProgress", "()Z", "getObjectiveType", "()Lcom/amazon/rabbit/activityhub/objectives/ObjectiveType;", "getCellType", "()Lcom/amazon/rabbit/activityhub/challengesV2/widget/ChallengesV2CellType;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "copy", "equals", "other", "", "hashCode", "", "toString", "FlexDriverPerformanceActivityHub-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class ChallengesV2WidgetItemViewState implements ChallengesV2ItemViewState {
        public static final int $stable = 0;
        private final ChallengesV2CellType cellType;
        private final String countryCode;
        private final String description;
        private final String id;
        private final float imageResourceAlpha;
        private final String imageResourceName;
        private final String imageResourceSection;
        private final ObjectiveType objectiveType;
        private final ChallengesV2Progress progress;
        private final boolean shouldShowProgress;
        private final String title;

        public ChallengesV2WidgetItemViewState(String id, String title, String str, String str2, float f2, String imageResourceSection, String countryCode, ChallengesV2Progress challengesV2Progress, boolean z2, ObjectiveType objectiveType, ChallengesV2CellType cellType) {
            Intrinsics.checkNotNullParameter(id, "id");
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(imageResourceSection, "imageResourceSection");
            Intrinsics.checkNotNullParameter(countryCode, "countryCode");
            Intrinsics.checkNotNullParameter(objectiveType, "objectiveType");
            Intrinsics.checkNotNullParameter(cellType, "cellType");
            this.id = id;
            this.title = title;
            this.description = str;
            this.imageResourceName = str2;
            this.imageResourceAlpha = f2;
            this.imageResourceSection = imageResourceSection;
            this.countryCode = countryCode;
            this.progress = challengesV2Progress;
            this.shouldShowProgress = z2;
            this.objectiveType = objectiveType;
            this.cellType = cellType;
        }

        public static /* synthetic */ ChallengesV2WidgetItemViewState copy$default(ChallengesV2WidgetItemViewState challengesV2WidgetItemViewState, String str, String str2, String str3, String str4, float f2, String str5, String str6, ChallengesV2Progress challengesV2Progress, boolean z2, ObjectiveType objectiveType, ChallengesV2CellType challengesV2CellType, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = challengesV2WidgetItemViewState.id;
            }
            if ((i2 & 2) != 0) {
                str2 = challengesV2WidgetItemViewState.title;
            }
            if ((i2 & 4) != 0) {
                str3 = challengesV2WidgetItemViewState.description;
            }
            if ((i2 & 8) != 0) {
                str4 = challengesV2WidgetItemViewState.imageResourceName;
            }
            if ((i2 & 16) != 0) {
                f2 = challengesV2WidgetItemViewState.imageResourceAlpha;
            }
            if ((i2 & 32) != 0) {
                str5 = challengesV2WidgetItemViewState.imageResourceSection;
            }
            if ((i2 & 64) != 0) {
                str6 = challengesV2WidgetItemViewState.countryCode;
            }
            if ((i2 & 128) != 0) {
                challengesV2Progress = challengesV2WidgetItemViewState.progress;
            }
            if ((i2 & 256) != 0) {
                z2 = challengesV2WidgetItemViewState.shouldShowProgress;
            }
            if ((i2 & 512) != 0) {
                objectiveType = challengesV2WidgetItemViewState.objectiveType;
            }
            if ((i2 & 1024) != 0) {
                challengesV2CellType = challengesV2WidgetItemViewState.cellType;
            }
            ObjectiveType objectiveType2 = objectiveType;
            ChallengesV2CellType challengesV2CellType2 = challengesV2CellType;
            ChallengesV2Progress challengesV2Progress2 = challengesV2Progress;
            boolean z3 = z2;
            String str7 = str5;
            String str8 = str6;
            float f3 = f2;
            String str9 = str3;
            return challengesV2WidgetItemViewState.copy(str, str2, str9, str4, f3, str7, str8, challengesV2Progress2, z3, objectiveType2, challengesV2CellType2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getId() {
            return this.id;
        }

        /* JADX INFO: renamed from: component10, reason: from getter */
        public final ObjectiveType getObjectiveType() {
            return this.objectiveType;
        }

        /* JADX INFO: renamed from: component11, reason: from getter */
        public final ChallengesV2CellType getCellType() {
            return this.cellType;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getTitle() {
            return this.title;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getDescription() {
            return this.description;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getImageResourceName() {
            return this.imageResourceName;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final float getImageResourceAlpha() {
            return this.imageResourceAlpha;
        }

        /* JADX INFO: renamed from: component6, reason: from getter */
        public final String getImageResourceSection() {
            return this.imageResourceSection;
        }

        /* JADX INFO: renamed from: component7, reason: from getter */
        public final String getCountryCode() {
            return this.countryCode;
        }

        /* JADX INFO: renamed from: component8, reason: from getter */
        public final ChallengesV2Progress getProgress() {
            return this.progress;
        }

        /* JADX INFO: renamed from: component9, reason: from getter */
        public final boolean getShouldShowProgress() {
            return this.shouldShowProgress;
        }

        public final ChallengesV2WidgetItemViewState copy(String id, String title, String description, String imageResourceName, float imageResourceAlpha, String imageResourceSection, String countryCode, ChallengesV2Progress progress, boolean shouldShowProgress, ObjectiveType objectiveType, ChallengesV2CellType cellType) {
            Intrinsics.checkNotNullParameter(id, "id");
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(imageResourceSection, "imageResourceSection");
            Intrinsics.checkNotNullParameter(countryCode, "countryCode");
            Intrinsics.checkNotNullParameter(objectiveType, "objectiveType");
            Intrinsics.checkNotNullParameter(cellType, "cellType");
            return new ChallengesV2WidgetItemViewState(id, title, description, imageResourceName, imageResourceAlpha, imageResourceSection, countryCode, progress, shouldShowProgress, objectiveType, cellType);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ChallengesV2WidgetItemViewState)) {
                return false;
            }
            ChallengesV2WidgetItemViewState challengesV2WidgetItemViewState = (ChallengesV2WidgetItemViewState) other;
            return Intrinsics.areEqual(this.id, challengesV2WidgetItemViewState.id) && Intrinsics.areEqual(this.title, challengesV2WidgetItemViewState.title) && Intrinsics.areEqual(this.description, challengesV2WidgetItemViewState.description) && Intrinsics.areEqual(this.imageResourceName, challengesV2WidgetItemViewState.imageResourceName) && Float.compare(this.imageResourceAlpha, challengesV2WidgetItemViewState.imageResourceAlpha) == 0 && Intrinsics.areEqual(this.imageResourceSection, challengesV2WidgetItemViewState.imageResourceSection) && Intrinsics.areEqual(this.countryCode, challengesV2WidgetItemViewState.countryCode) && Intrinsics.areEqual(this.progress, challengesV2WidgetItemViewState.progress) && this.shouldShowProgress == challengesV2WidgetItemViewState.shouldShowProgress && this.objectiveType == challengesV2WidgetItemViewState.objectiveType && this.cellType == challengesV2WidgetItemViewState.cellType;
        }

        public final ChallengesV2CellType getCellType() {
            return this.cellType;
        }

        public final String getCountryCode() {
            return this.countryCode;
        }

        public final String getDescription() {
            return this.description;
        }

        @Override // com.amazon.rabbit.activityhub.challengesV2.widget.ChallengesV2ItemViewState
        public String getId() {
            return this.id;
        }

        public final float getImageResourceAlpha() {
            return this.imageResourceAlpha;
        }

        public final String getImageResourceName() {
            return this.imageResourceName;
        }

        public final String getImageResourceSection() {
            return this.imageResourceSection;
        }

        @Override // com.amazon.rabbit.activityhub.challengesV2.widget.ChallengesV2ItemViewState
        public ObjectiveType getObjectiveType() {
            return this.objectiveType;
        }

        public final ChallengesV2Progress getProgress() {
            return this.progress;
        }

        public final boolean getShouldShowProgress() {
            return this.shouldShowProgress;
        }

        @Override // com.amazon.rabbit.activityhub.challengesV2.widget.ChallengesV2ItemViewState
        public String getTitle() {
            return this.title;
        }

        public int hashCode() {
            int iM = c$$ExternalSyntheticOutline0.m(this.id.hashCode() * 31, 31, this.title);
            String str = this.description;
            int iHashCode = (iM + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.imageResourceName;
            int iM2 = c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(MetricSchema$$ExternalSyntheticOutline1.m(this.imageResourceAlpha, (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31, 31), 31, this.imageResourceSection), 31, this.countryCode);
            ChallengesV2Progress challengesV2Progress = this.progress;
            return this.cellType.hashCode() + ((this.objectiveType.hashCode() + J$$ExternalSyntheticOutline0.m((iM2 + (challengesV2Progress != null ? challengesV2Progress.hashCode() : 0)) * 31, 31, this.shouldShowProgress)) * 31);
        }

        public String toString() {
            String str = this.id;
            String str2 = this.title;
            String str3 = this.description;
            String str4 = this.imageResourceName;
            float f2 = this.imageResourceAlpha;
            String str5 = this.imageResourceSection;
            String str6 = this.countryCode;
            ChallengesV2Progress challengesV2Progress = this.progress;
            boolean z2 = this.shouldShowProgress;
            ObjectiveType objectiveType = this.objectiveType;
            ChallengesV2CellType challengesV2CellType = this.cellType;
            StringBuilder sbM = MetricSchema$$ExternalSyntheticOutline2.m("ChallengesV2WidgetItemViewState(id=", str, ", title=", str2, ", description=");
            MetricSchema$$ExternalSyntheticOutline3.m(sbM, str3, ", imageResourceName=", str4, ", imageResourceAlpha=");
            sbM.append(f2);
            sbM.append(", imageResourceSection=");
            sbM.append(str5);
            sbM.append(", countryCode=");
            sbM.append(str6);
            sbM.append(", progress=");
            sbM.append(challengesV2Progress);
            sbM.append(", shouldShowProgress=");
            sbM.append(z2);
            sbM.append(", objectiveType=");
            sbM.append(objectiveType);
            sbM.append(", cellType=");
            sbM.append(challengesV2CellType);
            sbM.append(CrashDetailKeys.CLOSED_PARENTHESIS);
            return sbM.toString();
        }
    }

    /* JADX INFO: compiled from: ChallengesV2WidgetViewState.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u001e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001B_\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\n\b\u0001\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\u0003\u0012\u0006\u0010\r\u001a\u00020\u0003\u0012\u0006\u0010\u000e\u001a\u00020\u000f¢\u0006\u0004\b\u0010\u0010\u0011J\t\u0010!\u001a\u00020\u0003HÆ\u0003J\t\u0010\"\u001a\u00020\u0003HÆ\u0003J\t\u0010#\u001a\u00020\u0003HÆ\u0003J\u0010\u0010$\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\u0017J\u000b\u0010%\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010&\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010'\u001a\u00020\u000bHÆ\u0003J\t\u0010(\u001a\u00020\u0003HÆ\u0003J\t\u0010)\u001a\u00020\u0003HÆ\u0003J\t\u0010*\u001a\u00020\u000fHÆ\u0003Jx\u0010+\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\u00032\b\b\u0002\u0010\r\u001a\u00020\u00032\b\b\u0002\u0010\u000e\u001a\u00020\u000fHÆ\u0001¢\u0006\u0002\u0010,J\u0014\u0010-\u001a\u00020.2\b\u0010/\u001a\u0004\u0018\u000100HÖ\u0083\u0004J\n\u00101\u001a\u00020\u0007HÖ\u0081\u0004J\n\u00102\u001a\u00020\u0003HÖ\u0081\u0004R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0004\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0013R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0013R\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\n\n\u0002\u0010\u0018\u001a\u0004\b\u0016\u0010\u0017R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0013R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0013R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0011\u0010\f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0013R\u0011\u0010\r\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0013R\u0014\u0010\u000e\u001a\u00020\u000fX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 ¨\u00063"}, d2 = {"Lcom/amazon/rabbit/activityhub/challengesV2/widget/ChallengesV2ItemViewState$CompactViewState;", "Lcom/amazon/rabbit/activityhub/challengesV2/widget/ChallengesV2ItemViewState;", "id", "", "title", MetricsConstants.DESCRIPTION, "descriptionColor", "", "outcome", "imageResourceName", "imageResourceAlpha", "", "imageResourceSection", "countryCode", "objectiveType", "Lcom/amazon/rabbit/activityhub/objectives/ObjectiveType;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;FLjava/lang/String;Ljava/lang/String;Lcom/amazon/rabbit/activityhub/objectives/ObjectiveType;)V", "getId", "()Ljava/lang/String;", "getTitle", "getDescription", "getDescriptionColor", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getOutcome", "getImageResourceName", "getImageResourceAlpha", "()F", "getImageResourceSection", "getCountryCode", "getObjectiveType", "()Lcom/amazon/rabbit/activityhub/objectives/ObjectiveType;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;FLjava/lang/String;Ljava/lang/String;Lcom/amazon/rabbit/activityhub/objectives/ObjectiveType;)Lcom/amazon/rabbit/activityhub/challengesV2/widget/ChallengesV2ItemViewState$CompactViewState;", "equals", "", "other", "", "hashCode", "toString", "FlexDriverPerformanceActivityHub-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class CompactViewState implements ChallengesV2ItemViewState {
        public static final int $stable = 0;
        private final String countryCode;
        private final String description;
        private final Integer descriptionColor;
        private final String id;
        private final float imageResourceAlpha;
        private final String imageResourceName;
        private final String imageResourceSection;
        private final ObjectiveType objectiveType;
        private final String outcome;
        private final String title;

        public CompactViewState(String id, String title, String description, @ColorInt Integer num, String str, String str2, float f2, String imageResourceSection, String countryCode, ObjectiveType objectiveType) {
            Intrinsics.checkNotNullParameter(id, "id");
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(description, "description");
            Intrinsics.checkNotNullParameter(imageResourceSection, "imageResourceSection");
            Intrinsics.checkNotNullParameter(countryCode, "countryCode");
            Intrinsics.checkNotNullParameter(objectiveType, "objectiveType");
            this.id = id;
            this.title = title;
            this.description = description;
            this.descriptionColor = num;
            this.outcome = str;
            this.imageResourceName = str2;
            this.imageResourceAlpha = f2;
            this.imageResourceSection = imageResourceSection;
            this.countryCode = countryCode;
            this.objectiveType = objectiveType;
        }

        public static /* synthetic */ CompactViewState copy$default(CompactViewState compactViewState, String str, String str2, String str3, Integer num, String str4, String str5, float f2, String str6, String str7, ObjectiveType objectiveType, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = compactViewState.id;
            }
            if ((i2 & 2) != 0) {
                str2 = compactViewState.title;
            }
            if ((i2 & 4) != 0) {
                str3 = compactViewState.description;
            }
            if ((i2 & 8) != 0) {
                num = compactViewState.descriptionColor;
            }
            if ((i2 & 16) != 0) {
                str4 = compactViewState.outcome;
            }
            if ((i2 & 32) != 0) {
                str5 = compactViewState.imageResourceName;
            }
            if ((i2 & 64) != 0) {
                f2 = compactViewState.imageResourceAlpha;
            }
            if ((i2 & 128) != 0) {
                str6 = compactViewState.imageResourceSection;
            }
            if ((i2 & 256) != 0) {
                str7 = compactViewState.countryCode;
            }
            if ((i2 & 512) != 0) {
                objectiveType = compactViewState.objectiveType;
            }
            String str8 = str7;
            ObjectiveType objectiveType2 = objectiveType;
            float f3 = f2;
            String str9 = str6;
            String str10 = str4;
            String str11 = str5;
            return compactViewState.copy(str, str2, str3, num, str10, str11, f3, str9, str8, objectiveType2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getId() {
            return this.id;
        }

        /* JADX INFO: renamed from: component10, reason: from getter */
        public final ObjectiveType getObjectiveType() {
            return this.objectiveType;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getTitle() {
            return this.title;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getDescription() {
            return this.description;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final Integer getDescriptionColor() {
            return this.descriptionColor;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final String getOutcome() {
            return this.outcome;
        }

        /* JADX INFO: renamed from: component6, reason: from getter */
        public final String getImageResourceName() {
            return this.imageResourceName;
        }

        /* JADX INFO: renamed from: component7, reason: from getter */
        public final float getImageResourceAlpha() {
            return this.imageResourceAlpha;
        }

        /* JADX INFO: renamed from: component8, reason: from getter */
        public final String getImageResourceSection() {
            return this.imageResourceSection;
        }

        /* JADX INFO: renamed from: component9, reason: from getter */
        public final String getCountryCode() {
            return this.countryCode;
        }

        public final CompactViewState copy(String id, String title, String description, @ColorInt Integer descriptionColor, String outcome, String imageResourceName, float imageResourceAlpha, String imageResourceSection, String countryCode, ObjectiveType objectiveType) {
            Intrinsics.checkNotNullParameter(id, "id");
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(description, "description");
            Intrinsics.checkNotNullParameter(imageResourceSection, "imageResourceSection");
            Intrinsics.checkNotNullParameter(countryCode, "countryCode");
            Intrinsics.checkNotNullParameter(objectiveType, "objectiveType");
            return new CompactViewState(id, title, description, descriptionColor, outcome, imageResourceName, imageResourceAlpha, imageResourceSection, countryCode, objectiveType);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof CompactViewState)) {
                return false;
            }
            CompactViewState compactViewState = (CompactViewState) other;
            return Intrinsics.areEqual(this.id, compactViewState.id) && Intrinsics.areEqual(this.title, compactViewState.title) && Intrinsics.areEqual(this.description, compactViewState.description) && Intrinsics.areEqual(this.descriptionColor, compactViewState.descriptionColor) && Intrinsics.areEqual(this.outcome, compactViewState.outcome) && Intrinsics.areEqual(this.imageResourceName, compactViewState.imageResourceName) && Float.compare(this.imageResourceAlpha, compactViewState.imageResourceAlpha) == 0 && Intrinsics.areEqual(this.imageResourceSection, compactViewState.imageResourceSection) && Intrinsics.areEqual(this.countryCode, compactViewState.countryCode) && this.objectiveType == compactViewState.objectiveType;
        }

        public final String getCountryCode() {
            return this.countryCode;
        }

        public final String getDescription() {
            return this.description;
        }

        public final Integer getDescriptionColor() {
            return this.descriptionColor;
        }

        @Override // com.amazon.rabbit.activityhub.challengesV2.widget.ChallengesV2ItemViewState
        public String getId() {
            return this.id;
        }

        public final float getImageResourceAlpha() {
            return this.imageResourceAlpha;
        }

        public final String getImageResourceName() {
            return this.imageResourceName;
        }

        public final String getImageResourceSection() {
            return this.imageResourceSection;
        }

        @Override // com.amazon.rabbit.activityhub.challengesV2.widget.ChallengesV2ItemViewState
        public ObjectiveType getObjectiveType() {
            return this.objectiveType;
        }

        public final String getOutcome() {
            return this.outcome;
        }

        @Override // com.amazon.rabbit.activityhub.challengesV2.widget.ChallengesV2ItemViewState
        public String getTitle() {
            return this.title;
        }

        public int hashCode() {
            int iM = c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(this.id.hashCode() * 31, 31, this.title), 31, this.description);
            Integer num = this.descriptionColor;
            int iHashCode = (iM + (num == null ? 0 : num.hashCode())) * 31;
            String str = this.outcome;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.imageResourceName;
            return this.objectiveType.hashCode() + c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(MetricSchema$$ExternalSyntheticOutline1.m(this.imageResourceAlpha, (iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31, 31), 31, this.imageResourceSection), 31, this.countryCode);
        }

        public String toString() {
            String str = this.id;
            String str2 = this.title;
            String str3 = this.description;
            Integer num = this.descriptionColor;
            String str4 = this.outcome;
            String str5 = this.imageResourceName;
            float f2 = this.imageResourceAlpha;
            String str6 = this.imageResourceSection;
            String str7 = this.countryCode;
            ObjectiveType objectiveType = this.objectiveType;
            StringBuilder sbM = MetricSchema$$ExternalSyntheticOutline2.m("CompactViewState(id=", str, ", title=", str2, ", description=");
            FtsTableInfo$$ExternalSyntheticOutline0.m(num, str3, ", descriptionColor=", ", outcome=", sbM);
            MetricSchema$$ExternalSyntheticOutline3.m(sbM, str4, ", imageResourceName=", str5, ", imageResourceAlpha=");
            sbM.append(f2);
            sbM.append(", imageResourceSection=");
            sbM.append(str6);
            sbM.append(", countryCode=");
            sbM.append(str7);
            sbM.append(", objectiveType=");
            sbM.append(objectiveType);
            sbM.append(CrashDetailKeys.CLOSED_PARENTHESIS);
            return sbM.toString();
        }
    }

    /* JADX INFO: compiled from: ChallengesV2WidgetViewState.kt */
    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001a\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BU\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\u0006\u0010\r\u001a\u00020\u000e¢\u0006\u0004\b\u000f\u0010\u0010J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\"\u001a\u00020\bHÆ\u0003J\t\u0010#\u001a\u00020\u0003HÆ\u0003J\t\u0010$\u001a\u00020\u0003HÆ\u0003J\u000b\u0010%\u001a\u0004\u0018\u00010\fHÆ\u0003J\t\u0010&\u001a\u00020\u000eHÆ\u0003Ji\u0010'\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f2\b\b\u0002\u0010\r\u001a\u00020\u000eHÆ\u0001J\u0014\u0010(\u001a\u00020)2\b\u0010*\u001a\u0004\u0018\u00010+HÖ\u0083\u0004J\n\u0010,\u001a\u00020-HÖ\u0081\u0004J\n\u0010.\u001a\u00020\u0003HÖ\u0081\u0004R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0004\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0012R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0012R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0012R\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0012R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0014\u0010\r\u001a\u00020\u000eX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001d¨\u0006/"}, d2 = {"Lcom/amazon/rabbit/activityhub/challengesV2/widget/ChallengesV2ItemViewState$DashboardSummaryViewState;", "Lcom/amazon/rabbit/activityhub/challengesV2/widget/ChallengesV2ItemViewState;", "id", "", "title", MetricsConstants.DESCRIPTION, "imageResourceName", "imageResourceAlpha", "", "imageResourceSection", "countryCode", "progress", "Lcom/amazon/rabbit/activityhub/presentation/view/milestoneprogress/MilestonesProgressBarViewState;", "objectiveType", "Lcom/amazon/rabbit/activityhub/objectives/ObjectiveType;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;FLjava/lang/String;Ljava/lang/String;Lcom/amazon/rabbit/activityhub/presentation/view/milestoneprogress/MilestonesProgressBarViewState;Lcom/amazon/rabbit/activityhub/objectives/ObjectiveType;)V", "getId", "()Ljava/lang/String;", "getTitle", "getDescription", "getImageResourceName", "getImageResourceAlpha", "()F", "getImageResourceSection", "getCountryCode", "getProgress", "()Lcom/amazon/rabbit/activityhub/presentation/view/milestoneprogress/MilestonesProgressBarViewState;", "getObjectiveType", "()Lcom/amazon/rabbit/activityhub/objectives/ObjectiveType;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "", "other", "", "hashCode", "", "toString", "FlexDriverPerformanceActivityHub-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class DashboardSummaryViewState implements ChallengesV2ItemViewState {
        public static final int $stable = 8;
        private final String countryCode;
        private final String description;
        private final String id;
        private final float imageResourceAlpha;
        private final String imageResourceName;
        private final String imageResourceSection;
        private final ObjectiveType objectiveType;
        private final MilestonesProgressBarViewState progress;
        private final String title;

        public DashboardSummaryViewState(String id, String title, String str, String str2, float f2, String imageResourceSection, String countryCode, MilestonesProgressBarViewState milestonesProgressBarViewState, ObjectiveType objectiveType) {
            Intrinsics.checkNotNullParameter(id, "id");
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(imageResourceSection, "imageResourceSection");
            Intrinsics.checkNotNullParameter(countryCode, "countryCode");
            Intrinsics.checkNotNullParameter(objectiveType, "objectiveType");
            this.id = id;
            this.title = title;
            this.description = str;
            this.imageResourceName = str2;
            this.imageResourceAlpha = f2;
            this.imageResourceSection = imageResourceSection;
            this.countryCode = countryCode;
            this.progress = milestonesProgressBarViewState;
            this.objectiveType = objectiveType;
        }

        public static /* synthetic */ DashboardSummaryViewState copy$default(DashboardSummaryViewState dashboardSummaryViewState, String str, String str2, String str3, String str4, float f2, String str5, String str6, MilestonesProgressBarViewState milestonesProgressBarViewState, ObjectiveType objectiveType, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = dashboardSummaryViewState.id;
            }
            if ((i2 & 2) != 0) {
                str2 = dashboardSummaryViewState.title;
            }
            if ((i2 & 4) != 0) {
                str3 = dashboardSummaryViewState.description;
            }
            if ((i2 & 8) != 0) {
                str4 = dashboardSummaryViewState.imageResourceName;
            }
            if ((i2 & 16) != 0) {
                f2 = dashboardSummaryViewState.imageResourceAlpha;
            }
            if ((i2 & 32) != 0) {
                str5 = dashboardSummaryViewState.imageResourceSection;
            }
            if ((i2 & 64) != 0) {
                str6 = dashboardSummaryViewState.countryCode;
            }
            if ((i2 & 128) != 0) {
                milestonesProgressBarViewState = dashboardSummaryViewState.progress;
            }
            if ((i2 & 256) != 0) {
                objectiveType = dashboardSummaryViewState.objectiveType;
            }
            MilestonesProgressBarViewState milestonesProgressBarViewState2 = milestonesProgressBarViewState;
            ObjectiveType objectiveType2 = objectiveType;
            String str7 = str5;
            String str8 = str6;
            float f3 = f2;
            String str9 = str3;
            return dashboardSummaryViewState.copy(str, str2, str9, str4, f3, str7, str8, milestonesProgressBarViewState2, objectiveType2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getId() {
            return this.id;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getTitle() {
            return this.title;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getDescription() {
            return this.description;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getImageResourceName() {
            return this.imageResourceName;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final float getImageResourceAlpha() {
            return this.imageResourceAlpha;
        }

        /* JADX INFO: renamed from: component6, reason: from getter */
        public final String getImageResourceSection() {
            return this.imageResourceSection;
        }

        /* JADX INFO: renamed from: component7, reason: from getter */
        public final String getCountryCode() {
            return this.countryCode;
        }

        /* JADX INFO: renamed from: component8, reason: from getter */
        public final MilestonesProgressBarViewState getProgress() {
            return this.progress;
        }

        /* JADX INFO: renamed from: component9, reason: from getter */
        public final ObjectiveType getObjectiveType() {
            return this.objectiveType;
        }

        public final DashboardSummaryViewState copy(String id, String title, String description, String imageResourceName, float imageResourceAlpha, String imageResourceSection, String countryCode, MilestonesProgressBarViewState progress, ObjectiveType objectiveType) {
            Intrinsics.checkNotNullParameter(id, "id");
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(imageResourceSection, "imageResourceSection");
            Intrinsics.checkNotNullParameter(countryCode, "countryCode");
            Intrinsics.checkNotNullParameter(objectiveType, "objectiveType");
            return new DashboardSummaryViewState(id, title, description, imageResourceName, imageResourceAlpha, imageResourceSection, countryCode, progress, objectiveType);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof DashboardSummaryViewState)) {
                return false;
            }
            DashboardSummaryViewState dashboardSummaryViewState = (DashboardSummaryViewState) other;
            return Intrinsics.areEqual(this.id, dashboardSummaryViewState.id) && Intrinsics.areEqual(this.title, dashboardSummaryViewState.title) && Intrinsics.areEqual(this.description, dashboardSummaryViewState.description) && Intrinsics.areEqual(this.imageResourceName, dashboardSummaryViewState.imageResourceName) && Float.compare(this.imageResourceAlpha, dashboardSummaryViewState.imageResourceAlpha) == 0 && Intrinsics.areEqual(this.imageResourceSection, dashboardSummaryViewState.imageResourceSection) && Intrinsics.areEqual(this.countryCode, dashboardSummaryViewState.countryCode) && Intrinsics.areEqual(this.progress, dashboardSummaryViewState.progress) && this.objectiveType == dashboardSummaryViewState.objectiveType;
        }

        public final String getCountryCode() {
            return this.countryCode;
        }

        public final String getDescription() {
            return this.description;
        }

        @Override // com.amazon.rabbit.activityhub.challengesV2.widget.ChallengesV2ItemViewState
        public String getId() {
            return this.id;
        }

        public final float getImageResourceAlpha() {
            return this.imageResourceAlpha;
        }

        public final String getImageResourceName() {
            return this.imageResourceName;
        }

        public final String getImageResourceSection() {
            return this.imageResourceSection;
        }

        @Override // com.amazon.rabbit.activityhub.challengesV2.widget.ChallengesV2ItemViewState
        public ObjectiveType getObjectiveType() {
            return this.objectiveType;
        }

        public final MilestonesProgressBarViewState getProgress() {
            return this.progress;
        }

        @Override // com.amazon.rabbit.activityhub.challengesV2.widget.ChallengesV2ItemViewState
        public String getTitle() {
            return this.title;
        }

        public int hashCode() {
            int iM = c$$ExternalSyntheticOutline0.m(this.id.hashCode() * 31, 31, this.title);
            String str = this.description;
            int iHashCode = (iM + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.imageResourceName;
            int iM2 = c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(MetricSchema$$ExternalSyntheticOutline1.m(this.imageResourceAlpha, (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31, 31), 31, this.imageResourceSection), 31, this.countryCode);
            MilestonesProgressBarViewState milestonesProgressBarViewState = this.progress;
            return this.objectiveType.hashCode() + ((iM2 + (milestonesProgressBarViewState != null ? milestonesProgressBarViewState.hashCode() : 0)) * 31);
        }

        public String toString() {
            String str = this.id;
            String str2 = this.title;
            String str3 = this.description;
            String str4 = this.imageResourceName;
            float f2 = this.imageResourceAlpha;
            String str5 = this.imageResourceSection;
            String str6 = this.countryCode;
            MilestonesProgressBarViewState milestonesProgressBarViewState = this.progress;
            ObjectiveType objectiveType = this.objectiveType;
            StringBuilder sbM = MetricSchema$$ExternalSyntheticOutline2.m("DashboardSummaryViewState(id=", str, ", title=", str2, ", description=");
            MetricSchema$$ExternalSyntheticOutline3.m(sbM, str3, ", imageResourceName=", str4, ", imageResourceAlpha=");
            sbM.append(f2);
            sbM.append(", imageResourceSection=");
            sbM.append(str5);
            sbM.append(", countryCode=");
            sbM.append(str6);
            sbM.append(", progress=");
            sbM.append(milestonesProgressBarViewState);
            sbM.append(", objectiveType=");
            sbM.append(objectiveType);
            sbM.append(CrashDetailKeys.CLOSED_PARENTHESIS);
            return sbM.toString();
        }
    }

    /* JADX INFO: compiled from: ChallengesV2WidgetViewState.kt */
    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001c\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B_\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\u0006\u0010\u000b\u001a\u00020\u0003\u0012\b\u0010\f\u001a\u0004\u0018\u00010\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f¢\u0006\u0004\b\u0010\u0010\u0011J\t\u0010 \u001a\u00020\u0003HÆ\u0003J\t\u0010!\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010#\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010$\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010%\u001a\u00020\tHÆ\u0003J\t\u0010&\u001a\u00020\u0003HÆ\u0003J\t\u0010'\u001a\u00020\u0003HÆ\u0003J\u000b\u0010(\u001a\u0004\u0018\u00010\rHÆ\u0003J\t\u0010)\u001a\u00020\u000fHÆ\u0003Ju\u0010*\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\u00032\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r2\b\b\u0002\u0010\u000e\u001a\u00020\u000fHÆ\u0001J\u0014\u0010+\u001a\u00020,2\b\u0010-\u001a\u0004\u0018\u00010.HÖ\u0083\u0004J\n\u0010/\u001a\u000200HÖ\u0081\u0004J\n\u00101\u001a\u00020\u0003HÖ\u0081\u0004R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0004\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0013R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0013R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0013R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0013R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0013R\u0011\u0010\u000b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0013R\u0013\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0014\u0010\u000e\u001a\u00020\u000fX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001f¨\u00062"}, d2 = {"Lcom/amazon/rabbit/activityhub/challengesV2/widget/ChallengesV2ItemViewState$DetailedActiveViewState;", "Lcom/amazon/rabbit/activityhub/challengesV2/widget/ChallengesV2ItemViewState;", "id", "", "title", "badgeContent", MetricsConstants.DESCRIPTION, "imageResourceName", "imageResourceAlpha", "", "imageResourceSection", "countryCode", "progress", "Lcom/amazon/rabbit/activityhub/presentation/view/milestoneprogress/MilestonesProgressBarViewState;", "objectiveType", "Lcom/amazon/rabbit/activityhub/objectives/ObjectiveType;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;FLjava/lang/String;Ljava/lang/String;Lcom/amazon/rabbit/activityhub/presentation/view/milestoneprogress/MilestonesProgressBarViewState;Lcom/amazon/rabbit/activityhub/objectives/ObjectiveType;)V", "getId", "()Ljava/lang/String;", "getTitle", "getBadgeContent", "getDescription", "getImageResourceName", "getImageResourceAlpha", "()F", "getImageResourceSection", "getCountryCode", "getProgress", "()Lcom/amazon/rabbit/activityhub/presentation/view/milestoneprogress/MilestonesProgressBarViewState;", "getObjectiveType", "()Lcom/amazon/rabbit/activityhub/objectives/ObjectiveType;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "copy", "equals", "", "other", "", "hashCode", "", "toString", "FlexDriverPerformanceActivityHub-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class DetailedActiveViewState implements ChallengesV2ItemViewState {
        public static final int $stable = 8;
        private final String badgeContent;
        private final String countryCode;
        private final String description;
        private final String id;
        private final float imageResourceAlpha;
        private final String imageResourceName;
        private final String imageResourceSection;
        private final ObjectiveType objectiveType;
        private final MilestonesProgressBarViewState progress;
        private final String title;

        public DetailedActiveViewState(String id, String title, String str, String str2, String str3, float f2, String imageResourceSection, String countryCode, MilestonesProgressBarViewState milestonesProgressBarViewState, ObjectiveType objectiveType) {
            Intrinsics.checkNotNullParameter(id, "id");
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(imageResourceSection, "imageResourceSection");
            Intrinsics.checkNotNullParameter(countryCode, "countryCode");
            Intrinsics.checkNotNullParameter(objectiveType, "objectiveType");
            this.id = id;
            this.title = title;
            this.badgeContent = str;
            this.description = str2;
            this.imageResourceName = str3;
            this.imageResourceAlpha = f2;
            this.imageResourceSection = imageResourceSection;
            this.countryCode = countryCode;
            this.progress = milestonesProgressBarViewState;
            this.objectiveType = objectiveType;
        }

        public static /* synthetic */ DetailedActiveViewState copy$default(DetailedActiveViewState detailedActiveViewState, String str, String str2, String str3, String str4, String str5, float f2, String str6, String str7, MilestonesProgressBarViewState milestonesProgressBarViewState, ObjectiveType objectiveType, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = detailedActiveViewState.id;
            }
            if ((i2 & 2) != 0) {
                str2 = detailedActiveViewState.title;
            }
            if ((i2 & 4) != 0) {
                str3 = detailedActiveViewState.badgeContent;
            }
            if ((i2 & 8) != 0) {
                str4 = detailedActiveViewState.description;
            }
            if ((i2 & 16) != 0) {
                str5 = detailedActiveViewState.imageResourceName;
            }
            if ((i2 & 32) != 0) {
                f2 = detailedActiveViewState.imageResourceAlpha;
            }
            if ((i2 & 64) != 0) {
                str6 = detailedActiveViewState.imageResourceSection;
            }
            if ((i2 & 128) != 0) {
                str7 = detailedActiveViewState.countryCode;
            }
            if ((i2 & 256) != 0) {
                milestonesProgressBarViewState = detailedActiveViewState.progress;
            }
            if ((i2 & 512) != 0) {
                objectiveType = detailedActiveViewState.objectiveType;
            }
            MilestonesProgressBarViewState milestonesProgressBarViewState2 = milestonesProgressBarViewState;
            ObjectiveType objectiveType2 = objectiveType;
            String str8 = str6;
            String str9 = str7;
            String str10 = str5;
            float f3 = f2;
            return detailedActiveViewState.copy(str, str2, str3, str4, str10, f3, str8, str9, milestonesProgressBarViewState2, objectiveType2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getId() {
            return this.id;
        }

        /* JADX INFO: renamed from: component10, reason: from getter */
        public final ObjectiveType getObjectiveType() {
            return this.objectiveType;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getTitle() {
            return this.title;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getBadgeContent() {
            return this.badgeContent;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getDescription() {
            return this.description;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final String getImageResourceName() {
            return this.imageResourceName;
        }

        /* JADX INFO: renamed from: component6, reason: from getter */
        public final float getImageResourceAlpha() {
            return this.imageResourceAlpha;
        }

        /* JADX INFO: renamed from: component7, reason: from getter */
        public final String getImageResourceSection() {
            return this.imageResourceSection;
        }

        /* JADX INFO: renamed from: component8, reason: from getter */
        public final String getCountryCode() {
            return this.countryCode;
        }

        /* JADX INFO: renamed from: component9, reason: from getter */
        public final MilestonesProgressBarViewState getProgress() {
            return this.progress;
        }

        public final DetailedActiveViewState copy(String id, String title, String badgeContent, String description, String imageResourceName, float imageResourceAlpha, String imageResourceSection, String countryCode, MilestonesProgressBarViewState progress, ObjectiveType objectiveType) {
            Intrinsics.checkNotNullParameter(id, "id");
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(imageResourceSection, "imageResourceSection");
            Intrinsics.checkNotNullParameter(countryCode, "countryCode");
            Intrinsics.checkNotNullParameter(objectiveType, "objectiveType");
            return new DetailedActiveViewState(id, title, badgeContent, description, imageResourceName, imageResourceAlpha, imageResourceSection, countryCode, progress, objectiveType);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof DetailedActiveViewState)) {
                return false;
            }
            DetailedActiveViewState detailedActiveViewState = (DetailedActiveViewState) other;
            return Intrinsics.areEqual(this.id, detailedActiveViewState.id) && Intrinsics.areEqual(this.title, detailedActiveViewState.title) && Intrinsics.areEqual(this.badgeContent, detailedActiveViewState.badgeContent) && Intrinsics.areEqual(this.description, detailedActiveViewState.description) && Intrinsics.areEqual(this.imageResourceName, detailedActiveViewState.imageResourceName) && Float.compare(this.imageResourceAlpha, detailedActiveViewState.imageResourceAlpha) == 0 && Intrinsics.areEqual(this.imageResourceSection, detailedActiveViewState.imageResourceSection) && Intrinsics.areEqual(this.countryCode, detailedActiveViewState.countryCode) && Intrinsics.areEqual(this.progress, detailedActiveViewState.progress) && this.objectiveType == detailedActiveViewState.objectiveType;
        }

        public final String getBadgeContent() {
            return this.badgeContent;
        }

        public final String getCountryCode() {
            return this.countryCode;
        }

        public final String getDescription() {
            return this.description;
        }

        @Override // com.amazon.rabbit.activityhub.challengesV2.widget.ChallengesV2ItemViewState
        public String getId() {
            return this.id;
        }

        public final float getImageResourceAlpha() {
            return this.imageResourceAlpha;
        }

        public final String getImageResourceName() {
            return this.imageResourceName;
        }

        public final String getImageResourceSection() {
            return this.imageResourceSection;
        }

        @Override // com.amazon.rabbit.activityhub.challengesV2.widget.ChallengesV2ItemViewState
        public ObjectiveType getObjectiveType() {
            return this.objectiveType;
        }

        public final MilestonesProgressBarViewState getProgress() {
            return this.progress;
        }

        @Override // com.amazon.rabbit.activityhub.challengesV2.widget.ChallengesV2ItemViewState
        public String getTitle() {
            return this.title;
        }

        public int hashCode() {
            int iM = c$$ExternalSyntheticOutline0.m(this.id.hashCode() * 31, 31, this.title);
            String str = this.badgeContent;
            int iHashCode = (iM + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.description;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.imageResourceName;
            int iM2 = c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(MetricSchema$$ExternalSyntheticOutline1.m(this.imageResourceAlpha, (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31, 31), 31, this.imageResourceSection), 31, this.countryCode);
            MilestonesProgressBarViewState milestonesProgressBarViewState = this.progress;
            return this.objectiveType.hashCode() + ((iM2 + (milestonesProgressBarViewState != null ? milestonesProgressBarViewState.hashCode() : 0)) * 31);
        }

        public String toString() {
            String str = this.id;
            String str2 = this.title;
            String str3 = this.badgeContent;
            String str4 = this.description;
            String str5 = this.imageResourceName;
            float f2 = this.imageResourceAlpha;
            String str6 = this.imageResourceSection;
            String str7 = this.countryCode;
            MilestonesProgressBarViewState milestonesProgressBarViewState = this.progress;
            ObjectiveType objectiveType = this.objectiveType;
            StringBuilder sbM = MetricSchema$$ExternalSyntheticOutline2.m("DetailedActiveViewState(id=", str, ", title=", str2, ", badgeContent=");
            MetricSchema$$ExternalSyntheticOutline3.m(sbM, str3, ", description=", str4, ", imageResourceName=");
            sbM.append(str5);
            sbM.append(", imageResourceAlpha=");
            sbM.append(f2);
            sbM.append(", imageResourceSection=");
            MetricSchema$$ExternalSyntheticOutline3.m(sbM, str6, ", countryCode=", str7, ", progress=");
            sbM.append(milestonesProgressBarViewState);
            sbM.append(", objectiveType=");
            sbM.append(objectiveType);
            sbM.append(CrashDetailKeys.CLOSED_PARENTHESIS);
            return sbM.toString();
        }
    }

    /* JADX INFO: compiled from: ChallengesV2WidgetViewState.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u001f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001B_\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\n\b\u0001\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\u0006\u0010\f\u001a\u00020\u0003\u0012\u0006\u0010\r\u001a\u00020\u0003\u0012\u0006\u0010\u000e\u001a\u00020\u000f¢\u0006\u0004\b\u0010\u0010\u0011J\t\u0010\"\u001a\u00020\u0003HÆ\u0003J\t\u0010#\u001a\u00020\u0003HÆ\u0003J\t\u0010$\u001a\u00020\u0003HÆ\u0003J\t\u0010%\u001a\u00020\u0003HÆ\u0003J\u0010\u0010&\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0002\u0010\u0018J\u000b\u0010'\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010(\u001a\u0004\u0018\u00010\u000bHÆ\u0003¢\u0006\u0002\u0010\u001cJ\t\u0010)\u001a\u00020\u0003HÆ\u0003J\t\u0010*\u001a\u00020\u0003HÆ\u0003J\t\u0010+\u001a\u00020\u000fHÆ\u0003Jx\u0010,\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\b\b\u0002\u0010\f\u001a\u00020\u00032\b\b\u0002\u0010\r\u001a\u00020\u00032\b\b\u0002\u0010\u000e\u001a\u00020\u000fHÆ\u0001¢\u0006\u0002\u0010-J\u0014\u0010.\u001a\u00020/2\b\u00100\u001a\u0004\u0018\u000101HÖ\u0083\u0004J\n\u00102\u001a\u00020\bHÖ\u0081\u0004J\n\u00103\u001a\u00020\u0003HÖ\u0081\u0004R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0004\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0013R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0013R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0013R\u0015\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\n\n\u0002\u0010\u0019\u001a\u0004\b\u0017\u0010\u0018R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0013R\u0015\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\n\n\u0002\u0010\u001d\u001a\u0004\b\u001b\u0010\u001cR\u0011\u0010\f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0013R\u0011\u0010\r\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0013R\u0014\u0010\u000e\u001a\u00020\u000fX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b \u0010!¨\u00064"}, d2 = {"Lcom/amazon/rabbit/activityhub/challengesV2/widget/ChallengesV2ItemViewState$HistoryViewState;", "Lcom/amazon/rabbit/activityhub/challengesV2/widget/ChallengesV2ItemViewState;", "id", "", "title", MetricsConstants.DESCRIPTION, "completeStatusText", "completeStatusColor", "", "imageResourceName", "imageResourceAlpha", "", "imageResourceSection", "countryCode", "objectiveType", "Lcom/amazon/rabbit/activityhub/objectives/ObjectiveType;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Float;Ljava/lang/String;Ljava/lang/String;Lcom/amazon/rabbit/activityhub/objectives/ObjectiveType;)V", "getId", "()Ljava/lang/String;", "getTitle", "getDescription", "getCompleteStatusText", "getCompleteStatusColor", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getImageResourceName", "getImageResourceAlpha", "()Ljava/lang/Float;", "Ljava/lang/Float;", "getImageResourceSection", "getCountryCode", "getObjectiveType", "()Lcom/amazon/rabbit/activityhub/objectives/ObjectiveType;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Float;Ljava/lang/String;Ljava/lang/String;Lcom/amazon/rabbit/activityhub/objectives/ObjectiveType;)Lcom/amazon/rabbit/activityhub/challengesV2/widget/ChallengesV2ItemViewState$HistoryViewState;", "equals", "", "other", "", "hashCode", "toString", "FlexDriverPerformanceActivityHub-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class HistoryViewState implements ChallengesV2ItemViewState {
        public static final int $stable = 0;
        private final Integer completeStatusColor;
        private final String completeStatusText;
        private final String countryCode;
        private final String description;
        private final String id;
        private final Float imageResourceAlpha;
        private final String imageResourceName;
        private final String imageResourceSection;
        private final ObjectiveType objectiveType;
        private final String title;

        public HistoryViewState(String id, String title, String description, String completeStatusText, @ColorRes Integer num, String str, Float f2, String imageResourceSection, String countryCode, ObjectiveType objectiveType) {
            Intrinsics.checkNotNullParameter(id, "id");
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(description, "description");
            Intrinsics.checkNotNullParameter(completeStatusText, "completeStatusText");
            Intrinsics.checkNotNullParameter(imageResourceSection, "imageResourceSection");
            Intrinsics.checkNotNullParameter(countryCode, "countryCode");
            Intrinsics.checkNotNullParameter(objectiveType, "objectiveType");
            this.id = id;
            this.title = title;
            this.description = description;
            this.completeStatusText = completeStatusText;
            this.completeStatusColor = num;
            this.imageResourceName = str;
            this.imageResourceAlpha = f2;
            this.imageResourceSection = imageResourceSection;
            this.countryCode = countryCode;
            this.objectiveType = objectiveType;
        }

        public static /* synthetic */ HistoryViewState copy$default(HistoryViewState historyViewState, String str, String str2, String str3, String str4, Integer num, String str5, Float f2, String str6, String str7, ObjectiveType objectiveType, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = historyViewState.id;
            }
            if ((i2 & 2) != 0) {
                str2 = historyViewState.title;
            }
            if ((i2 & 4) != 0) {
                str3 = historyViewState.description;
            }
            if ((i2 & 8) != 0) {
                str4 = historyViewState.completeStatusText;
            }
            if ((i2 & 16) != 0) {
                num = historyViewState.completeStatusColor;
            }
            if ((i2 & 32) != 0) {
                str5 = historyViewState.imageResourceName;
            }
            if ((i2 & 64) != 0) {
                f2 = historyViewState.imageResourceAlpha;
            }
            if ((i2 & 128) != 0) {
                str6 = historyViewState.imageResourceSection;
            }
            if ((i2 & 256) != 0) {
                str7 = historyViewState.countryCode;
            }
            if ((i2 & 512) != 0) {
                objectiveType = historyViewState.objectiveType;
            }
            String str8 = str7;
            ObjectiveType objectiveType2 = objectiveType;
            Float f3 = f2;
            String str9 = str6;
            Integer num2 = num;
            String str10 = str5;
            return historyViewState.copy(str, str2, str3, str4, num2, str10, f3, str9, str8, objectiveType2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getId() {
            return this.id;
        }

        /* JADX INFO: renamed from: component10, reason: from getter */
        public final ObjectiveType getObjectiveType() {
            return this.objectiveType;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getTitle() {
            return this.title;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getDescription() {
            return this.description;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getCompleteStatusText() {
            return this.completeStatusText;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final Integer getCompleteStatusColor() {
            return this.completeStatusColor;
        }

        /* JADX INFO: renamed from: component6, reason: from getter */
        public final String getImageResourceName() {
            return this.imageResourceName;
        }

        /* JADX INFO: renamed from: component7, reason: from getter */
        public final Float getImageResourceAlpha() {
            return this.imageResourceAlpha;
        }

        /* JADX INFO: renamed from: component8, reason: from getter */
        public final String getImageResourceSection() {
            return this.imageResourceSection;
        }

        /* JADX INFO: renamed from: component9, reason: from getter */
        public final String getCountryCode() {
            return this.countryCode;
        }

        public final HistoryViewState copy(String id, String title, String description, String completeStatusText, @ColorRes Integer completeStatusColor, String imageResourceName, Float imageResourceAlpha, String imageResourceSection, String countryCode, ObjectiveType objectiveType) {
            Intrinsics.checkNotNullParameter(id, "id");
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(description, "description");
            Intrinsics.checkNotNullParameter(completeStatusText, "completeStatusText");
            Intrinsics.checkNotNullParameter(imageResourceSection, "imageResourceSection");
            Intrinsics.checkNotNullParameter(countryCode, "countryCode");
            Intrinsics.checkNotNullParameter(objectiveType, "objectiveType");
            return new HistoryViewState(id, title, description, completeStatusText, completeStatusColor, imageResourceName, imageResourceAlpha, imageResourceSection, countryCode, objectiveType);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof HistoryViewState)) {
                return false;
            }
            HistoryViewState historyViewState = (HistoryViewState) other;
            return Intrinsics.areEqual(this.id, historyViewState.id) && Intrinsics.areEqual(this.title, historyViewState.title) && Intrinsics.areEqual(this.description, historyViewState.description) && Intrinsics.areEqual(this.completeStatusText, historyViewState.completeStatusText) && Intrinsics.areEqual(this.completeStatusColor, historyViewState.completeStatusColor) && Intrinsics.areEqual(this.imageResourceName, historyViewState.imageResourceName) && Intrinsics.areEqual((Object) this.imageResourceAlpha, (Object) historyViewState.imageResourceAlpha) && Intrinsics.areEqual(this.imageResourceSection, historyViewState.imageResourceSection) && Intrinsics.areEqual(this.countryCode, historyViewState.countryCode) && this.objectiveType == historyViewState.objectiveType;
        }

        public final Integer getCompleteStatusColor() {
            return this.completeStatusColor;
        }

        public final String getCompleteStatusText() {
            return this.completeStatusText;
        }

        public final String getCountryCode() {
            return this.countryCode;
        }

        public final String getDescription() {
            return this.description;
        }

        @Override // com.amazon.rabbit.activityhub.challengesV2.widget.ChallengesV2ItemViewState
        public String getId() {
            return this.id;
        }

        public final Float getImageResourceAlpha() {
            return this.imageResourceAlpha;
        }

        public final String getImageResourceName() {
            return this.imageResourceName;
        }

        public final String getImageResourceSection() {
            return this.imageResourceSection;
        }

        @Override // com.amazon.rabbit.activityhub.challengesV2.widget.ChallengesV2ItemViewState
        public ObjectiveType getObjectiveType() {
            return this.objectiveType;
        }

        @Override // com.amazon.rabbit.activityhub.challengesV2.widget.ChallengesV2ItemViewState
        public String getTitle() {
            return this.title;
        }

        public int hashCode() {
            int iM = c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(this.id.hashCode() * 31, 31, this.title), 31, this.description), 31, this.completeStatusText);
            Integer num = this.completeStatusColor;
            int iHashCode = (iM + (num == null ? 0 : num.hashCode())) * 31;
            String str = this.imageResourceName;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            Float f2 = this.imageResourceAlpha;
            return this.objectiveType.hashCode() + c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m((iHashCode2 + (f2 != null ? f2.hashCode() : 0)) * 31, 31, this.imageResourceSection), 31, this.countryCode);
        }

        public String toString() {
            String str = this.id;
            String str2 = this.title;
            String str3 = this.description;
            String str4 = this.completeStatusText;
            Integer num = this.completeStatusColor;
            String str5 = this.imageResourceName;
            Float f2 = this.imageResourceAlpha;
            String str6 = this.imageResourceSection;
            String str7 = this.countryCode;
            ObjectiveType objectiveType = this.objectiveType;
            StringBuilder sbM = MetricSchema$$ExternalSyntheticOutline2.m("HistoryViewState(id=", str, ", title=", str2, ", description=");
            MetricSchema$$ExternalSyntheticOutline3.m(sbM, str3, ", completeStatusText=", str4, ", completeStatusColor=");
            TransportImpl$$ExternalSyntheticLambda0.m(num, ", imageResourceName=", str5, ", imageResourceAlpha=", sbM);
            sbM.append(f2);
            sbM.append(", imageResourceSection=");
            sbM.append(str6);
            sbM.append(", countryCode=");
            sbM.append(str7);
            sbM.append(", objectiveType=");
            sbM.append(objectiveType);
            sbM.append(CrashDetailKeys.CLOSED_PARENTHESIS);
            return sbM.toString();
        }
    }

    String getId();

    ObjectiveType getObjectiveType();

    String getTitle();
}

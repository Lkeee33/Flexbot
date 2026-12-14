package com.amazon.rabbit.activityhub.standingsV3.performanceInsight.modals;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.identity.auth.device.token.j$a$$ExternalSyntheticOutline1;
import com.amazon.rabbit.android.lasthundredyards.overview.taskhandlers.DetermineFulfillmentStateMachineOutcomeTask;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PerformanceInsightModalsInteractor.kt */
/* JADX INFO: loaded from: classes26.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, d2 = {"Lcom/amazon/rabbit/activityhub/standingsV3/performanceInsight/modals/PerformanceInsightModalViewState;", "", "<init>", "()V", DetermineFulfillmentStateMachineOutcomeTask.DEFAULT, "LearningRecommendationModalsViewState", "Lcom/amazon/rabbit/activityhub/standingsV3/performanceInsight/modals/PerformanceInsightModalViewState$Default;", "Lcom/amazon/rabbit/activityhub/standingsV3/performanceInsight/modals/PerformanceInsightModalViewState$LearningRecommendationModalsViewState;", "FlexDriverPerformanceActivityHub-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class PerformanceInsightModalViewState {
    public static final int $stable = 0;

    /* JADX INFO: compiled from: PerformanceInsightModalsInteractor.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, d2 = {"Lcom/amazon/rabbit/activityhub/standingsV3/performanceInsight/modals/PerformanceInsightModalViewState$Default;", "Lcom/amazon/rabbit/activityhub/standingsV3/performanceInsight/modals/PerformanceInsightModalViewState;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "FlexDriverPerformanceActivityHub-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Default extends PerformanceInsightModalViewState {
        public static final int $stable = 0;
        public static final Default INSTANCE = new Default();

        private Default() {
            super(null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof Default);
        }

        public int hashCode() {
            return 617468453;
        }

        public String toString() {
            return DetermineFulfillmentStateMachineOutcomeTask.DEFAULT;
        }
    }

    /* JADX INFO: compiled from: PerformanceInsightModalsInteractor.kt */
    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u0019\u0010\n\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0014\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eHÖ\u0083\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004J\n\u0010\u0011\u001a\u00020\u0012HÖ\u0081\u0004R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/amazon/rabbit/activityhub/standingsV3/performanceInsight/modals/PerformanceInsightModalViewState$LearningRecommendationModalsViewState;", "Lcom/amazon/rabbit/activityhub/standingsV3/performanceInsight/modals/PerformanceInsightModalViewState;", "learningRecommendationModalViewStates", "", "Lcom/amazon/rabbit/activityhub/standingsV3/performanceInsight/modals/LearningRecommendationViewState;", "<init>", "(Ljava/util/List;)V", "getLearningRecommendationModalViewStates", "()Ljava/util/List;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "FlexDriverPerformanceActivityHub-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class LearningRecommendationModalsViewState extends PerformanceInsightModalViewState {
        public static final int $stable = 8;
        private final List<LearningRecommendationViewState> learningRecommendationModalViewStates;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public LearningRecommendationModalsViewState(List<LearningRecommendationViewState> learningRecommendationModalViewStates) {
            super(null);
            Intrinsics.checkNotNullParameter(learningRecommendationModalViewStates, "learningRecommendationModalViewStates");
            this.learningRecommendationModalViewStates = learningRecommendationModalViewStates;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ LearningRecommendationModalsViewState copy$default(LearningRecommendationModalsViewState learningRecommendationModalsViewState, List list, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                list = learningRecommendationModalsViewState.learningRecommendationModalViewStates;
            }
            return learningRecommendationModalsViewState.copy(list);
        }

        public final List<LearningRecommendationViewState> component1() {
            return this.learningRecommendationModalViewStates;
        }

        public final LearningRecommendationModalsViewState copy(List<LearningRecommendationViewState> learningRecommendationModalViewStates) {
            Intrinsics.checkNotNullParameter(learningRecommendationModalViewStates, "learningRecommendationModalViewStates");
            return new LearningRecommendationModalsViewState(learningRecommendationModalViewStates);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof LearningRecommendationModalsViewState) && Intrinsics.areEqual(this.learningRecommendationModalViewStates, ((LearningRecommendationModalsViewState) other).learningRecommendationModalViewStates);
        }

        public final List<LearningRecommendationViewState> getLearningRecommendationModalViewStates() {
            return this.learningRecommendationModalViewStates;
        }

        public int hashCode() {
            return this.learningRecommendationModalViewStates.hashCode();
        }

        public String toString() {
            return j$a$$ExternalSyntheticOutline1.m("LearningRecommendationModalsViewState(learningRecommendationModalViewStates=", CrashDetailKeys.CLOSED_PARENTHESIS, this.learningRecommendationModalViewStates);
        }
    }

    private PerformanceInsightModalViewState() {
    }

    public /* synthetic */ PerformanceInsightModalViewState(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}

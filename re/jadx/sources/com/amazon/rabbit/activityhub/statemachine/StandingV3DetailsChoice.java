package com.amazon.rabbit.activityhub.statemachine;

import a.c$$ExternalSyntheticOutline0;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.activityhub.standingsV3.model.Severity;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: StandingV3DetailsChoice.kt */
/* JADX INFO: loaded from: classes26.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\b7\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0006"}, d2 = {"Lcom/amazon/rabbit/activityhub/statemachine/StandingV3DetailsChoice;", "", "<init>", "()V", "CategoryChoice", "StandingFaqsChoice", "FlexDriverPerformanceActivityHub-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class StandingV3DetailsChoice {
    public static final int $stable = 0;

    /* JADX INFO: compiled from: StandingV3DetailsChoice.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010\u0015\u001a\u00020\bHÆ\u0003J3\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0007\u001a\u00020\bHÆ\u0001J\u0014\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001a\u001a\u00020\u001bHÖ\u0081\u0004J\n\u0010\u001c\u001a\u00020\u0005HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u001d"}, d2 = {"Lcom/amazon/rabbit/activityhub/statemachine/StandingV3DetailsChoice$CategoryChoice;", "", "workflowType", "Lcom/amazon/rabbit/activityhub/statemachine/StandingV3DetailsChoiceWorkflowType;", "categoryId", "", "expandedFactorTitleKey", "severity", "Lcom/amazon/rabbit/activityhub/standingsV3/model/Severity;", "<init>", "(Lcom/amazon/rabbit/activityhub/statemachine/StandingV3DetailsChoiceWorkflowType;Ljava/lang/String;Ljava/lang/String;Lcom/amazon/rabbit/activityhub/standingsV3/model/Severity;)V", "getWorkflowType", "()Lcom/amazon/rabbit/activityhub/statemachine/StandingV3DetailsChoiceWorkflowType;", "getCategoryId", "()Ljava/lang/String;", "getExpandedFactorTitleKey", "getSeverity", "()Lcom/amazon/rabbit/activityhub/standingsV3/model/Severity;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "FlexDriverPerformanceActivityHub-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class CategoryChoice {
        public static final int $stable = 0;
        private final String categoryId;
        private final String expandedFactorTitleKey;
        private final Severity severity;
        private final StandingV3DetailsChoiceWorkflowType workflowType;

        public CategoryChoice(StandingV3DetailsChoiceWorkflowType workflowType, String categoryId, String str, Severity severity) {
            Intrinsics.checkNotNullParameter(workflowType, "workflowType");
            Intrinsics.checkNotNullParameter(categoryId, "categoryId");
            Intrinsics.checkNotNullParameter(severity, "severity");
            this.workflowType = workflowType;
            this.categoryId = categoryId;
            this.expandedFactorTitleKey = str;
            this.severity = severity;
        }

        public static /* synthetic */ CategoryChoice copy$default(CategoryChoice categoryChoice, StandingV3DetailsChoiceWorkflowType standingV3DetailsChoiceWorkflowType, String str, String str2, Severity severity, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                standingV3DetailsChoiceWorkflowType = categoryChoice.workflowType;
            }
            if ((i2 & 2) != 0) {
                str = categoryChoice.categoryId;
            }
            if ((i2 & 4) != 0) {
                str2 = categoryChoice.expandedFactorTitleKey;
            }
            if ((i2 & 8) != 0) {
                severity = categoryChoice.severity;
            }
            return categoryChoice.copy(standingV3DetailsChoiceWorkflowType, str, str2, severity);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final StandingV3DetailsChoiceWorkflowType getWorkflowType() {
            return this.workflowType;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getCategoryId() {
            return this.categoryId;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getExpandedFactorTitleKey() {
            return this.expandedFactorTitleKey;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final Severity getSeverity() {
            return this.severity;
        }

        public final CategoryChoice copy(StandingV3DetailsChoiceWorkflowType workflowType, String categoryId, String expandedFactorTitleKey, Severity severity) {
            Intrinsics.checkNotNullParameter(workflowType, "workflowType");
            Intrinsics.checkNotNullParameter(categoryId, "categoryId");
            Intrinsics.checkNotNullParameter(severity, "severity");
            return new CategoryChoice(workflowType, categoryId, expandedFactorTitleKey, severity);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof CategoryChoice)) {
                return false;
            }
            CategoryChoice categoryChoice = (CategoryChoice) other;
            return this.workflowType == categoryChoice.workflowType && Intrinsics.areEqual(this.categoryId, categoryChoice.categoryId) && Intrinsics.areEqual(this.expandedFactorTitleKey, categoryChoice.expandedFactorTitleKey) && this.severity == categoryChoice.severity;
        }

        public final String getCategoryId() {
            return this.categoryId;
        }

        public final String getExpandedFactorTitleKey() {
            return this.expandedFactorTitleKey;
        }

        public final Severity getSeverity() {
            return this.severity;
        }

        public final StandingV3DetailsChoiceWorkflowType getWorkflowType() {
            return this.workflowType;
        }

        public int hashCode() {
            int iM = c$$ExternalSyntheticOutline0.m(this.workflowType.hashCode() * 31, 31, this.categoryId);
            String str = this.expandedFactorTitleKey;
            return this.severity.hashCode() + ((iM + (str == null ? 0 : str.hashCode())) * 31);
        }

        public String toString() {
            return "CategoryChoice(workflowType=" + this.workflowType + ", categoryId=" + this.categoryId + ", expandedFactorTitleKey=" + this.expandedFactorTitleKey + ", severity=" + this.severity + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: StandingV3DetailsChoice.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\r\u001a\u00020\u000eHÖ\u0081\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/amazon/rabbit/activityhub/statemachine/StandingV3DetailsChoice$StandingFaqsChoice;", "", "workflowType", "Lcom/amazon/rabbit/activityhub/statemachine/StandingV3DetailsChoiceWorkflowType;", "<init>", "(Lcom/amazon/rabbit/activityhub/statemachine/StandingV3DetailsChoiceWorkflowType;)V", "getWorkflowType", "()Lcom/amazon/rabbit/activityhub/statemachine/StandingV3DetailsChoiceWorkflowType;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "", "FlexDriverPerformanceActivityHub-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class StandingFaqsChoice {
        public static final int $stable = 0;
        private final StandingV3DetailsChoiceWorkflowType workflowType;

        public StandingFaqsChoice(StandingV3DetailsChoiceWorkflowType workflowType) {
            Intrinsics.checkNotNullParameter(workflowType, "workflowType");
            this.workflowType = workflowType;
        }

        public static /* synthetic */ StandingFaqsChoice copy$default(StandingFaqsChoice standingFaqsChoice, StandingV3DetailsChoiceWorkflowType standingV3DetailsChoiceWorkflowType, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                standingV3DetailsChoiceWorkflowType = standingFaqsChoice.workflowType;
            }
            return standingFaqsChoice.copy(standingV3DetailsChoiceWorkflowType);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final StandingV3DetailsChoiceWorkflowType getWorkflowType() {
            return this.workflowType;
        }

        public final StandingFaqsChoice copy(StandingV3DetailsChoiceWorkflowType workflowType) {
            Intrinsics.checkNotNullParameter(workflowType, "workflowType");
            return new StandingFaqsChoice(workflowType);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof StandingFaqsChoice) && this.workflowType == ((StandingFaqsChoice) other).workflowType;
        }

        public final StandingV3DetailsChoiceWorkflowType getWorkflowType() {
            return this.workflowType;
        }

        public int hashCode() {
            return this.workflowType.hashCode();
        }

        public String toString() {
            return "StandingFaqsChoice(workflowType=" + this.workflowType + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    private StandingV3DetailsChoice() {
    }

    public /* synthetic */ StandingV3DetailsChoice(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}

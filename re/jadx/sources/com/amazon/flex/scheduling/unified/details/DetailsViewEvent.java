package com.amazon.flex.scheduling.unified.details;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.flex.scheduling.analytics.metrics.UIMetric;
import com.amazon.flex.scheduling.unified.models.ChallengeValidationResult;
import com.amazon.flex.scheduling.vegas.presentation.VegasViewEvent;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DetailsViewEvent.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0003\u0002\u0003\u0004\u0082\u0001\u0003\u0005\u0006\u0007¨\u0006\bÀ\u0006\u0003"}, d2 = {"Lcom/amazon/flex/scheduling/unified/details/DetailsViewEvent;", "Lcom/amazon/flex/scheduling/vegas/presentation/VegasViewEvent;", "Accept", "Decline", "OnChallengeResult", "Lcom/amazon/flex/scheduling/unified/details/DetailsViewEvent$Accept;", "Lcom/amazon/flex/scheduling/unified/details/DetailsViewEvent$Decline;", "Lcom/amazon/flex/scheduling/unified/details/DetailsViewEvent$OnChallengeResult;", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface DetailsViewEvent extends VegasViewEvent {

    /* JADX INFO: compiled from: DetailsViewEvent.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u001f\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0083\u0004J\n\u0010\u0013\u001a\u00020\u0014HÖ\u0081\u0004J\n\u0010\u0015\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/amazon/flex/scheduling/unified/details/DetailsViewEvent$Accept;", "Lcom/amazon/flex/scheduling/unified/details/DetailsViewEvent;", "id", "", "uiMetric", "Lcom/amazon/flex/scheduling/analytics/metrics/UIMetric;", "<init>", "(Ljava/lang/String;Lcom/amazon/flex/scheduling/analytics/metrics/UIMetric;)V", "getId", "()Ljava/lang/String;", "getUiMetric", "()Lcom/amazon/flex/scheduling/analytics/metrics/UIMetric;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Accept implements DetailsViewEvent {
        public static final int $stable = 0;
        private final String id;
        private final UIMetric uiMetric;

        public Accept(String id, UIMetric uIMetric) {
            Intrinsics.checkNotNullParameter(id, "id");
            this.id = id;
            this.uiMetric = uIMetric;
        }

        public static /* synthetic */ Accept copy$default(Accept accept, String str, UIMetric uIMetric, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = accept.id;
            }
            if ((i2 & 2) != 0) {
                uIMetric = accept.uiMetric;
            }
            return accept.copy(str, uIMetric);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getId() {
            return this.id;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final UIMetric getUiMetric() {
            return this.uiMetric;
        }

        public final Accept copy(String id, UIMetric uiMetric) {
            Intrinsics.checkNotNullParameter(id, "id");
            return new Accept(id, uiMetric);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Accept)) {
                return false;
            }
            Accept accept = (Accept) other;
            return Intrinsics.areEqual(this.id, accept.id) && Intrinsics.areEqual(this.uiMetric, accept.uiMetric);
        }

        public final String getId() {
            return this.id;
        }

        public final UIMetric getUiMetric() {
            return this.uiMetric;
        }

        public int hashCode() {
            int iHashCode = this.id.hashCode() * 31;
            UIMetric uIMetric = this.uiMetric;
            return iHashCode + (uIMetric == null ? 0 : uIMetric.hashCode());
        }

        public String toString() {
            return "Accept(id=" + this.id + ", uiMetric=" + this.uiMetric + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: DetailsViewEvent.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u001f\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0083\u0004J\n\u0010\u0013\u001a\u00020\u0014HÖ\u0081\u0004J\n\u0010\u0015\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/amazon/flex/scheduling/unified/details/DetailsViewEvent$Decline;", "Lcom/amazon/flex/scheduling/unified/details/DetailsViewEvent;", "id", "", "uiMetric", "Lcom/amazon/flex/scheduling/analytics/metrics/UIMetric;", "<init>", "(Ljava/lang/String;Lcom/amazon/flex/scheduling/analytics/metrics/UIMetric;)V", "getId", "()Ljava/lang/String;", "getUiMetric", "()Lcom/amazon/flex/scheduling/analytics/metrics/UIMetric;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Decline implements DetailsViewEvent {
        public static final int $stable = 0;
        private final String id;
        private final UIMetric uiMetric;

        public Decline(String id, UIMetric uIMetric) {
            Intrinsics.checkNotNullParameter(id, "id");
            this.id = id;
            this.uiMetric = uIMetric;
        }

        public static /* synthetic */ Decline copy$default(Decline decline, String str, UIMetric uIMetric, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = decline.id;
            }
            if ((i2 & 2) != 0) {
                uIMetric = decline.uiMetric;
            }
            return decline.copy(str, uIMetric);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getId() {
            return this.id;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final UIMetric getUiMetric() {
            return this.uiMetric;
        }

        public final Decline copy(String id, UIMetric uiMetric) {
            Intrinsics.checkNotNullParameter(id, "id");
            return new Decline(id, uiMetric);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Decline)) {
                return false;
            }
            Decline decline = (Decline) other;
            return Intrinsics.areEqual(this.id, decline.id) && Intrinsics.areEqual(this.uiMetric, decline.uiMetric);
        }

        public final String getId() {
            return this.id;
        }

        public final UIMetric getUiMetric() {
            return this.uiMetric;
        }

        public int hashCode() {
            int iHashCode = this.id.hashCode() * 31;
            UIMetric uIMetric = this.uiMetric;
            return iHashCode + (uIMetric == null ? 0 : uIMetric.hashCode());
        }

        public String toString() {
            return "Decline(id=" + this.id + ", uiMetric=" + this.uiMetric + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: DetailsViewEvent.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/amazon/flex/scheduling/unified/details/DetailsViewEvent$OnChallengeResult;", "Lcom/amazon/flex/scheduling/unified/details/DetailsViewEvent;", "result", "Lcom/amazon/flex/scheduling/unified/models/ChallengeValidationResult;", "<init>", "(Lcom/amazon/flex/scheduling/unified/models/ChallengeValidationResult;)V", "getResult", "()Lcom/amazon/flex/scheduling/unified/models/ChallengeValidationResult;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class OnChallengeResult implements DetailsViewEvent {
        public static final int $stable = 0;
        private final ChallengeValidationResult result;

        public OnChallengeResult(ChallengeValidationResult result) {
            Intrinsics.checkNotNullParameter(result, "result");
            this.result = result;
        }

        public static /* synthetic */ OnChallengeResult copy$default(OnChallengeResult onChallengeResult, ChallengeValidationResult challengeValidationResult, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                challengeValidationResult = onChallengeResult.result;
            }
            return onChallengeResult.copy(challengeValidationResult);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final ChallengeValidationResult getResult() {
            return this.result;
        }

        public final OnChallengeResult copy(ChallengeValidationResult result) {
            Intrinsics.checkNotNullParameter(result, "result");
            return new OnChallengeResult(result);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof OnChallengeResult) && Intrinsics.areEqual(this.result, ((OnChallengeResult) other).result);
        }

        public final ChallengeValidationResult getResult() {
            return this.result;
        }

        public int hashCode() {
            return this.result.hashCode();
        }

        public String toString() {
            return "OnChallengeResult(result=" + this.result + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }
}

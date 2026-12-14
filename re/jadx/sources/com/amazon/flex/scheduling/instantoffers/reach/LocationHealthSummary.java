package com.amazon.flex.scheduling.instantoffers.reach;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.constraintlayout.core.state.Transition$$ExternalSyntheticLambda2;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;

/* JADX INFO: compiled from: LocationHealthEvaluator.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0003\u0002\u0003\u0004\u0082\u0001\u0003\u0005\u0006\u0007¨\u0006\bÀ\u0006\u0003"}, d2 = {"Lcom/amazon/flex/scheduling/instantoffers/reach/LocationHealthSummary;", "", "AllClear", "Issues", "Checking", "Lcom/amazon/flex/scheduling/instantoffers/reach/LocationHealthSummary$AllClear;", "Lcom/amazon/flex/scheduling/instantoffers/reach/LocationHealthSummary$Checking;", "Lcom/amazon/flex/scheduling/instantoffers/reach/LocationHealthSummary$Issues;", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface LocationHealthSummary {

    /* JADX INFO: compiled from: LocationHealthEvaluator.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/flex/scheduling/instantoffers/reach/LocationHealthSummary$AllClear;", "Lcom/amazon/flex/scheduling/instantoffers/reach/LocationHealthSummary;", "<init>", "()V", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class AllClear implements LocationHealthSummary {
        public static final int $stable = 0;
        public static final AllClear INSTANCE = new AllClear();

        private AllClear() {
        }
    }

    /* JADX INFO: compiled from: LocationHealthEvaluator.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/flex/scheduling/instantoffers/reach/LocationHealthSummary$Checking;", "Lcom/amazon/flex/scheduling/instantoffers/reach/LocationHealthSummary;", "<init>", "()V", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Checking implements LocationHealthSummary {
        public static final int $stable = 0;
        public static final Checking INSTANCE = new Checking();

        private Checking() {
        }
    }

    /* JADX INFO: compiled from: LocationHealthEvaluator.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/amazon/flex/scheduling/instantoffers/reach/LocationHealthSummary$Issues;", "Lcom/amazon/flex/scheduling/instantoffers/reach/LocationHealthSummary;", "count", "", "<init>", "(I)V", "getCount", "()I", "component1", "copy", "equals", "", "other", "", "hashCode", "toString", "", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Issues implements LocationHealthSummary {
        public static final int $stable = 0;
        private final int count;

        public Issues(int i2) {
            this.count = i2;
        }

        public static /* synthetic */ Issues copy$default(Issues issues, int i2, int i3, Object obj) {
            if ((i3 & 1) != 0) {
                i2 = issues.count;
            }
            return issues.copy(i2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final int getCount() {
            return this.count;
        }

        public final Issues copy(int count) {
            return new Issues(count);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Issues) && this.count == ((Issues) other).count;
        }

        public final int getCount() {
            return this.count;
        }

        public int hashCode() {
            return Integer.hashCode(this.count);
        }

        public String toString() {
            return Transition$$ExternalSyntheticLambda2.m(this.count, "Issues(count=", CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }
}

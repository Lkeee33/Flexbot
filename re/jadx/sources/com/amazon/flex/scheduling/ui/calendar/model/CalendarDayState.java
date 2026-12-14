package com.amazon.flex.scheduling.ui.calendar.model;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.constraintlayout.core.state.Transition$$ExternalSyntheticLambda2;
import com.amazon.flex.scheduling.shared.models.DataFailure;
import com.amazon.rabbit.android.bunny.DeltaItinerarySyncManager;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CalendarDayState.kt */
/* JADX INFO: loaded from: classes24.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b1\u0018\u00002\u00020\u0001:\u0005\u0004\u0005\u0006\u0007\bB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0005\t\n\u000b\f\r¨\u0006\u000e"}, d2 = {"Lcom/amazon/flex/scheduling/ui/calendar/model/CalendarDayState;", "", "<init>", "()V", "Loading", "DataAvailable", "DataError", "Unavailable", "Locked", "Lcom/amazon/flex/scheduling/ui/calendar/model/CalendarDayState$DataAvailable;", "Lcom/amazon/flex/scheduling/ui/calendar/model/CalendarDayState$DataError;", "Lcom/amazon/flex/scheduling/ui/calendar/model/CalendarDayState$Loading;", "Lcom/amazon/flex/scheduling/ui/calendar/model/CalendarDayState$Locked;", "Lcom/amazon/flex/scheduling/ui/calendar/model/CalendarDayState$Unavailable;", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class CalendarDayState {
    public static final int $stable = 0;

    /* JADX INFO: compiled from: CalendarDayState.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/amazon/flex/scheduling/ui/calendar/model/CalendarDayState$DataAvailable;", "Lcom/amazon/flex/scheduling/ui/calendar/model/CalendarDayState;", "dataCount", "", "<init>", "(I)V", "getDataCount", "()I", "component1", "copy", "equals", "", "other", "", "hashCode", "toString", "", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class DataAvailable extends CalendarDayState {
        public static final int $stable = 0;
        private final int dataCount;

        public DataAvailable(int i2) {
            super(null);
            this.dataCount = i2;
        }

        public static /* synthetic */ DataAvailable copy$default(DataAvailable dataAvailable, int i2, int i3, Object obj) {
            if ((i3 & 1) != 0) {
                i2 = dataAvailable.dataCount;
            }
            return dataAvailable.copy(i2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final int getDataCount() {
            return this.dataCount;
        }

        public final DataAvailable copy(int dataCount) {
            return new DataAvailable(dataCount);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof DataAvailable) && this.dataCount == ((DataAvailable) other).dataCount;
        }

        public final int getDataCount() {
            return this.dataCount;
        }

        public int hashCode() {
            return Integer.hashCode(this.dataCount);
        }

        public String toString() {
            return Transition$$ExternalSyntheticLambda2.m(this.dataCount, "DataAvailable(dataCount=", CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    /* JADX INFO: compiled from: CalendarDayState.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/amazon/flex/scheduling/ui/calendar/model/CalendarDayState$DataError;", "Lcom/amazon/flex/scheduling/ui/calendar/model/CalendarDayState;", DeltaItinerarySyncManager.METRIC_ITINERARY_SYNC_ATTEMPT_FAILURE, "Lcom/amazon/flex/scheduling/shared/models/DataFailure;", "<init>", "(Lcom/amazon/flex/scheduling/shared/models/DataFailure;)V", "getFailure", "()Lcom/amazon/flex/scheduling/shared/models/DataFailure;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class DataError extends CalendarDayState {
        public static final int $stable = 0;
        private final DataFailure failure;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public DataError(DataFailure failure) {
            super(null);
            Intrinsics.checkNotNullParameter(failure, "failure");
            this.failure = failure;
        }

        public static /* synthetic */ DataError copy$default(DataError dataError, DataFailure dataFailure, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                dataFailure = dataError.failure;
            }
            return dataError.copy(dataFailure);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final DataFailure getFailure() {
            return this.failure;
        }

        public final DataError copy(DataFailure failure) {
            Intrinsics.checkNotNullParameter(failure, "failure");
            return new DataError(failure);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof DataError) && Intrinsics.areEqual(this.failure, ((DataError) other).failure);
        }

        public final DataFailure getFailure() {
            return this.failure;
        }

        public int hashCode() {
            return this.failure.hashCode();
        }

        public String toString() {
            return "DataError(failure=" + this.failure + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: CalendarDayState.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, d2 = {"Lcom/amazon/flex/scheduling/ui/calendar/model/CalendarDayState$Loading;", "Lcom/amazon/flex/scheduling/ui/calendar/model/CalendarDayState;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Loading extends CalendarDayState {
        public static final int $stable = 0;
        public static final Loading INSTANCE = new Loading();

        private Loading() {
            super(null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof Loading);
        }

        public int hashCode() {
            return 1033146846;
        }

        public String toString() {
            return "Loading";
        }
    }

    /* JADX INFO: compiled from: CalendarDayState.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, d2 = {"Lcom/amazon/flex/scheduling/ui/calendar/model/CalendarDayState$Locked;", "Lcom/amazon/flex/scheduling/ui/calendar/model/CalendarDayState;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Locked extends CalendarDayState {
        public static final int $stable = 0;
        public static final Locked INSTANCE = new Locked();

        private Locked() {
            super(null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof Locked);
        }

        public int hashCode() {
            return -1352079832;
        }

        public String toString() {
            return "Locked";
        }
    }

    /* JADX INFO: compiled from: CalendarDayState.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, d2 = {"Lcom/amazon/flex/scheduling/ui/calendar/model/CalendarDayState$Unavailable;", "Lcom/amazon/flex/scheduling/ui/calendar/model/CalendarDayState;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Unavailable extends CalendarDayState {
        public static final int $stable = 0;
        public static final Unavailable INSTANCE = new Unavailable();

        private Unavailable() {
            super(null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof Unavailable);
        }

        public int hashCode() {
            return 1097623538;
        }

        public String toString() {
            return "Unavailable";
        }
    }

    private CalendarDayState() {
    }

    public /* synthetic */ CalendarDayState(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}

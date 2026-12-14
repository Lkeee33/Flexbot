package com.amazon.rabbit.android.dvic.presentation.vehicleinspection.newsummary;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: NewSummaryContract.kt */
/* JADX INFO: loaded from: classes4.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, d2 = {"Lcom/amazon/rabbit/android/dvic/presentation/vehicleinspection/newsummary/SummaryViewState;", "", "<init>", "()V", "Setup", "NetworkError", "Lcom/amazon/rabbit/android/dvic/presentation/vehicleinspection/newsummary/SummaryViewState$NetworkError;", "Lcom/amazon/rabbit/android/dvic/presentation/vehicleinspection/newsummary/SummaryViewState$Setup;", "RabbitDriverToVehicle-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class SummaryViewState {
    public static final int $stable = 0;

    /* JADX INFO: compiled from: NewSummaryContract.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/dvic/presentation/vehicleinspection/newsummary/SummaryViewState$NetworkError;", "Lcom/amazon/rabbit/android/dvic/presentation/vehicleinspection/newsummary/SummaryViewState;", "<init>", "()V", "RabbitDriverToVehicle-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class NetworkError extends SummaryViewState {
        public static final int $stable = 0;
        public static final NetworkError INSTANCE = new NetworkError();

        private NetworkError() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: NewSummaryContract.kt */
    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/amazon/rabbit/android/dvic/presentation/vehicleinspection/newsummary/SummaryViewState$Setup;", "Lcom/amazon/rabbit/android/dvic/presentation/vehicleinspection/newsummary/SummaryViewState;", "summaryContract", "Lcom/amazon/rabbit/android/dvic/presentation/vehicleinspection/newsummary/NewSummaryContract;", "<init>", "(Lcom/amazon/rabbit/android/dvic/presentation/vehicleinspection/newsummary/NewSummaryContract;)V", "getSummaryContract", "()Lcom/amazon/rabbit/android/dvic/presentation/vehicleinspection/newsummary/NewSummaryContract;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitDriverToVehicle-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Setup extends SummaryViewState {
        public static final int $stable = 8;
        private final NewSummaryContract summaryContract;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Setup(NewSummaryContract summaryContract) {
            super(null);
            Intrinsics.checkNotNullParameter(summaryContract, "summaryContract");
            this.summaryContract = summaryContract;
        }

        public static /* synthetic */ Setup copy$default(Setup setup, NewSummaryContract newSummaryContract, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                newSummaryContract = setup.summaryContract;
            }
            return setup.copy(newSummaryContract);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final NewSummaryContract getSummaryContract() {
            return this.summaryContract;
        }

        public final Setup copy(NewSummaryContract summaryContract) {
            Intrinsics.checkNotNullParameter(summaryContract, "summaryContract");
            return new Setup(summaryContract);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Setup) && Intrinsics.areEqual(this.summaryContract, ((Setup) other).summaryContract);
        }

        public final NewSummaryContract getSummaryContract() {
            return this.summaryContract;
        }

        public int hashCode() {
            return this.summaryContract.hashCode();
        }

        public String toString() {
            return "Setup(summaryContract=" + this.summaryContract + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    private SummaryViewState() {
    }

    public /* synthetic */ SummaryViewState(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}

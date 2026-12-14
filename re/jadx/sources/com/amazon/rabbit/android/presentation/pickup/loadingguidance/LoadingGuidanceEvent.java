package com.amazon.rabbit.android.presentation.pickup.loadingguidance;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.business.metrics.PickupPreReqMetricsDelegateImpl;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LoadingGuidanceInteractor.kt */
/* JADX INFO: loaded from: classes9.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\b\u0004\u0005\u0006\u0007\b\t\n\u000bB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\b\f\r\u000e\u000f\u0010\u0011\u0012\u0013¨\u0006\u0014"}, d2 = {"Lcom/amazon/rabbit/android/presentation/pickup/loadingguidance/LoadingGuidanceEvent;", "", "<init>", "()V", "InitialSetup", PickupPreReqMetricsDelegateImpl.FINISH, PickupPreReqMetricsDelegateImpl.START, "SwipedToFinish", "SortPackages", "ReturnToItinerary", "RefreshTriggered", "RefreshCompleted", "Lcom/amazon/rabbit/android/presentation/pickup/loadingguidance/LoadingGuidanceEvent$Finish;", "Lcom/amazon/rabbit/android/presentation/pickup/loadingguidance/LoadingGuidanceEvent$InitialSetup;", "Lcom/amazon/rabbit/android/presentation/pickup/loadingguidance/LoadingGuidanceEvent$RefreshCompleted;", "Lcom/amazon/rabbit/android/presentation/pickup/loadingguidance/LoadingGuidanceEvent$RefreshTriggered;", "Lcom/amazon/rabbit/android/presentation/pickup/loadingguidance/LoadingGuidanceEvent$ReturnToItinerary;", "Lcom/amazon/rabbit/android/presentation/pickup/loadingguidance/LoadingGuidanceEvent$SortPackages;", "Lcom/amazon/rabbit/android/presentation/pickup/loadingguidance/LoadingGuidanceEvent$Start;", "Lcom/amazon/rabbit/android/presentation/pickup/loadingguidance/LoadingGuidanceEvent$SwipedToFinish;", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class LoadingGuidanceEvent {
    public static final int $stable = 0;

    /* JADX INFO: compiled from: LoadingGuidanceInteractor.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, d2 = {"Lcom/amazon/rabbit/android/presentation/pickup/loadingguidance/LoadingGuidanceEvent$Finish;", "Lcom/amazon/rabbit/android/presentation/pickup/loadingguidance/LoadingGuidanceEvent;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Finish extends LoadingGuidanceEvent {
        public static final int $stable = 0;
        public static final Finish INSTANCE = new Finish();

        private Finish() {
            super(null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof Finish);
        }

        public int hashCode() {
            return 1510651117;
        }

        public String toString() {
            return PickupPreReqMetricsDelegateImpl.FINISH;
        }
    }

    /* JADX INFO: compiled from: LoadingGuidanceInteractor.kt */
    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/amazon/rabbit/android/presentation/pickup/loadingguidance/LoadingGuidanceEvent$InitialSetup;", "Lcom/amazon/rabbit/android/presentation/pickup/loadingguidance/LoadingGuidanceEvent;", "contract", "Lcom/amazon/rabbit/android/presentation/pickup/loadingguidance/LoadingGuidanceContract;", "<init>", "(Lcom/amazon/rabbit/android/presentation/pickup/loadingguidance/LoadingGuidanceContract;)V", "getContract", "()Lcom/amazon/rabbit/android/presentation/pickup/loadingguidance/LoadingGuidanceContract;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class InitialSetup extends LoadingGuidanceEvent {
        public static final int $stable = 8;
        private final LoadingGuidanceContract contract;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public InitialSetup(LoadingGuidanceContract contract) {
            super(null);
            Intrinsics.checkNotNullParameter(contract, "contract");
            this.contract = contract;
        }

        public static /* synthetic */ InitialSetup copy$default(InitialSetup initialSetup, LoadingGuidanceContract loadingGuidanceContract, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                loadingGuidanceContract = initialSetup.contract;
            }
            return initialSetup.copy(loadingGuidanceContract);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final LoadingGuidanceContract getContract() {
            return this.contract;
        }

        public final InitialSetup copy(LoadingGuidanceContract contract) {
            Intrinsics.checkNotNullParameter(contract, "contract");
            return new InitialSetup(contract);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof InitialSetup) && Intrinsics.areEqual(this.contract, ((InitialSetup) other).contract);
        }

        public final LoadingGuidanceContract getContract() {
            return this.contract;
        }

        public int hashCode() {
            return this.contract.hashCode();
        }

        public String toString() {
            return "InitialSetup(contract=" + this.contract + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: LoadingGuidanceInteractor.kt */
    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000b\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\t\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/amazon/rabbit/android/presentation/pickup/loadingguidance/LoadingGuidanceEvent$RefreshCompleted;", "Lcom/amazon/rabbit/android/presentation/pickup/loadingguidance/LoadingGuidanceEvent;", "newContract", "Lcom/amazon/rabbit/android/presentation/pickup/loadingguidance/LoadingGuidanceContract;", "<init>", "(Lcom/amazon/rabbit/android/presentation/pickup/loadingguidance/LoadingGuidanceContract;)V", "getNewContract", "()Lcom/amazon/rabbit/android/presentation/pickup/loadingguidance/LoadingGuidanceContract;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class RefreshCompleted extends LoadingGuidanceEvent {
        public static final int $stable = 8;
        private final LoadingGuidanceContract newContract;

        public RefreshCompleted(LoadingGuidanceContract loadingGuidanceContract) {
            super(null);
            this.newContract = loadingGuidanceContract;
        }

        public static /* synthetic */ RefreshCompleted copy$default(RefreshCompleted refreshCompleted, LoadingGuidanceContract loadingGuidanceContract, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                loadingGuidanceContract = refreshCompleted.newContract;
            }
            return refreshCompleted.copy(loadingGuidanceContract);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final LoadingGuidanceContract getNewContract() {
            return this.newContract;
        }

        public final RefreshCompleted copy(LoadingGuidanceContract newContract) {
            return new RefreshCompleted(newContract);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof RefreshCompleted) && Intrinsics.areEqual(this.newContract, ((RefreshCompleted) other).newContract);
        }

        public final LoadingGuidanceContract getNewContract() {
            return this.newContract;
        }

        public int hashCode() {
            LoadingGuidanceContract loadingGuidanceContract = this.newContract;
            if (loadingGuidanceContract == null) {
                return 0;
            }
            return loadingGuidanceContract.hashCode();
        }

        public String toString() {
            return "RefreshCompleted(newContract=" + this.newContract + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: LoadingGuidanceInteractor.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, d2 = {"Lcom/amazon/rabbit/android/presentation/pickup/loadingguidance/LoadingGuidanceEvent$RefreshTriggered;", "Lcom/amazon/rabbit/android/presentation/pickup/loadingguidance/LoadingGuidanceEvent;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class RefreshTriggered extends LoadingGuidanceEvent {
        public static final int $stable = 0;
        public static final RefreshTriggered INSTANCE = new RefreshTriggered();

        private RefreshTriggered() {
            super(null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof RefreshTriggered);
        }

        public int hashCode() {
            return -2101188714;
        }

        public String toString() {
            return "RefreshTriggered";
        }
    }

    /* JADX INFO: compiled from: LoadingGuidanceInteractor.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, d2 = {"Lcom/amazon/rabbit/android/presentation/pickup/loadingguidance/LoadingGuidanceEvent$ReturnToItinerary;", "Lcom/amazon/rabbit/android/presentation/pickup/loadingguidance/LoadingGuidanceEvent;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class ReturnToItinerary extends LoadingGuidanceEvent {
        public static final int $stable = 0;
        public static final ReturnToItinerary INSTANCE = new ReturnToItinerary();

        private ReturnToItinerary() {
            super(null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof ReturnToItinerary);
        }

        public int hashCode() {
            return -1431747354;
        }

        public String toString() {
            return "ReturnToItinerary";
        }
    }

    /* JADX INFO: compiled from: LoadingGuidanceInteractor.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, d2 = {"Lcom/amazon/rabbit/android/presentation/pickup/loadingguidance/LoadingGuidanceEvent$SortPackages;", "Lcom/amazon/rabbit/android/presentation/pickup/loadingguidance/LoadingGuidanceEvent;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class SortPackages extends LoadingGuidanceEvent {
        public static final int $stable = 0;
        public static final SortPackages INSTANCE = new SortPackages();

        private SortPackages() {
            super(null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof SortPackages);
        }

        public int hashCode() {
            return 532491653;
        }

        public String toString() {
            return "SortPackages";
        }
    }

    /* JADX INFO: compiled from: LoadingGuidanceInteractor.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, d2 = {"Lcom/amazon/rabbit/android/presentation/pickup/loadingguidance/LoadingGuidanceEvent$Start;", "Lcom/amazon/rabbit/android/presentation/pickup/loadingguidance/LoadingGuidanceEvent;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Start extends LoadingGuidanceEvent {
        public static final int $stable = 0;
        public static final Start INSTANCE = new Start();

        private Start() {
            super(null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof Start);
        }

        public int hashCode() {
            return 1307977928;
        }

        public String toString() {
            return PickupPreReqMetricsDelegateImpl.START;
        }
    }

    /* JADX INFO: compiled from: LoadingGuidanceInteractor.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, d2 = {"Lcom/amazon/rabbit/android/presentation/pickup/loadingguidance/LoadingGuidanceEvent$SwipedToFinish;", "Lcom/amazon/rabbit/android/presentation/pickup/loadingguidance/LoadingGuidanceEvent;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class SwipedToFinish extends LoadingGuidanceEvent {
        public static final int $stable = 0;
        public static final SwipedToFinish INSTANCE = new SwipedToFinish();

        private SwipedToFinish() {
            super(null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof SwipedToFinish);
        }

        public int hashCode() {
            return 1454813138;
        }

        public String toString() {
            return "SwipedToFinish";
        }
    }

    private LoadingGuidanceEvent() {
    }

    public /* synthetic */ LoadingGuidanceEvent(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}

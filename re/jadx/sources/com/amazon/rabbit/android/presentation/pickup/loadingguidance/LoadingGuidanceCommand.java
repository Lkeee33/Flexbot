package com.amazon.rabbit.android.presentation.pickup.loadingguidance;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LoadingGuidanceInteractor.kt */
/* JADX INFO: loaded from: classes9.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0006\u0004\u0005\u0006\u0007\b\tB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0006\n\u000b\f\r\u000e\u000f¨\u0006\u0010"}, d2 = {"Lcom/amazon/rabbit/android/presentation/pickup/loadingguidance/LoadingGuidanceCommand;", "", "<init>", "()V", "Complete", "SwipeToFinish", "ShowLoadingDialog", "SortPackagesCompleted", "OpenItinerary", "StartRefresh", "Lcom/amazon/rabbit/android/presentation/pickup/loadingguidance/LoadingGuidanceCommand$Complete;", "Lcom/amazon/rabbit/android/presentation/pickup/loadingguidance/LoadingGuidanceCommand$OpenItinerary;", "Lcom/amazon/rabbit/android/presentation/pickup/loadingguidance/LoadingGuidanceCommand$ShowLoadingDialog;", "Lcom/amazon/rabbit/android/presentation/pickup/loadingguidance/LoadingGuidanceCommand$SortPackagesCompleted;", "Lcom/amazon/rabbit/android/presentation/pickup/loadingguidance/LoadingGuidanceCommand$StartRefresh;", "Lcom/amazon/rabbit/android/presentation/pickup/loadingguidance/LoadingGuidanceCommand$SwipeToFinish;", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class LoadingGuidanceCommand {
    public static final int $stable = 0;

    /* JADX INFO: compiled from: LoadingGuidanceInteractor.kt */
    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\b\u001a\u00020\u0003HÀ\u0003¢\u0006\u0002\b\tJ\u0013\u0010\n\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eHÖ\u0083\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004J\n\u0010\u0011\u001a\u00020\u0012HÖ\u0081\u0004R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0013"}, d2 = {"Lcom/amazon/rabbit/android/presentation/pickup/loadingguidance/LoadingGuidanceCommand$Complete;", "Lcom/amazon/rabbit/android/presentation/pickup/loadingguidance/LoadingGuidanceCommand;", "contract", "Lcom/amazon/rabbit/android/presentation/pickup/loadingguidance/LoadingGuidanceContract;", "<init>", "(Lcom/amazon/rabbit/android/presentation/pickup/loadingguidance/LoadingGuidanceContract;)V", "getContract$app_StandaloneDefaultPermProdRelease", "()Lcom/amazon/rabbit/android/presentation/pickup/loadingguidance/LoadingGuidanceContract;", "component1", "component1$app_StandaloneDefaultPermProdRelease", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Complete extends LoadingGuidanceCommand {
        public static final int $stable = 8;
        private final LoadingGuidanceContract contract;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Complete(LoadingGuidanceContract contract) {
            super(null);
            Intrinsics.checkNotNullParameter(contract, "contract");
            this.contract = contract;
        }

        public static /* synthetic */ Complete copy$default(Complete complete, LoadingGuidanceContract loadingGuidanceContract, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                loadingGuidanceContract = complete.contract;
            }
            return complete.copy(loadingGuidanceContract);
        }

        /* JADX INFO: renamed from: component1$app_StandaloneDefaultPermProdRelease, reason: from getter */
        public final LoadingGuidanceContract getContract() {
            return this.contract;
        }

        public final Complete copy(LoadingGuidanceContract contract) {
            Intrinsics.checkNotNullParameter(contract, "contract");
            return new Complete(contract);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Complete) && Intrinsics.areEqual(this.contract, ((Complete) other).contract);
        }

        public final LoadingGuidanceContract getContract$app_StandaloneDefaultPermProdRelease() {
            return this.contract;
        }

        public int hashCode() {
            return this.contract.hashCode();
        }

        public String toString() {
            return "Complete(contract=" + this.contract + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: LoadingGuidanceInteractor.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, d2 = {"Lcom/amazon/rabbit/android/presentation/pickup/loadingguidance/LoadingGuidanceCommand$OpenItinerary;", "Lcom/amazon/rabbit/android/presentation/pickup/loadingguidance/LoadingGuidanceCommand;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class OpenItinerary extends LoadingGuidanceCommand {
        public static final int $stable = 0;
        public static final OpenItinerary INSTANCE = new OpenItinerary();

        private OpenItinerary() {
            super(null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof OpenItinerary);
        }

        public int hashCode() {
            return -285380424;
        }

        public String toString() {
            return "OpenItinerary";
        }
    }

    /* JADX INFO: compiled from: LoadingGuidanceInteractor.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, d2 = {"Lcom/amazon/rabbit/android/presentation/pickup/loadingguidance/LoadingGuidanceCommand$ShowLoadingDialog;", "Lcom/amazon/rabbit/android/presentation/pickup/loadingguidance/LoadingGuidanceCommand;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class ShowLoadingDialog extends LoadingGuidanceCommand {
        public static final int $stable = 0;
        public static final ShowLoadingDialog INSTANCE = new ShowLoadingDialog();

        private ShowLoadingDialog() {
            super(null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof ShowLoadingDialog);
        }

        public int hashCode() {
            return 422163710;
        }

        public String toString() {
            return "ShowLoadingDialog";
        }
    }

    /* JADX INFO: compiled from: LoadingGuidanceInteractor.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, d2 = {"Lcom/amazon/rabbit/android/presentation/pickup/loadingguidance/LoadingGuidanceCommand$SortPackagesCompleted;", "Lcom/amazon/rabbit/android/presentation/pickup/loadingguidance/LoadingGuidanceCommand;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class SortPackagesCompleted extends LoadingGuidanceCommand {
        public static final int $stable = 0;
        public static final SortPackagesCompleted INSTANCE = new SortPackagesCompleted();

        private SortPackagesCompleted() {
            super(null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof SortPackagesCompleted);
        }

        public int hashCode() {
            return 2051924407;
        }

        public String toString() {
            return "SortPackagesCompleted";
        }
    }

    /* JADX INFO: compiled from: LoadingGuidanceInteractor.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, d2 = {"Lcom/amazon/rabbit/android/presentation/pickup/loadingguidance/LoadingGuidanceCommand$StartRefresh;", "Lcom/amazon/rabbit/android/presentation/pickup/loadingguidance/LoadingGuidanceCommand;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class StartRefresh extends LoadingGuidanceCommand {
        public static final int $stable = 0;
        public static final StartRefresh INSTANCE = new StartRefresh();

        private StartRefresh() {
            super(null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof StartRefresh);
        }

        public int hashCode() {
            return -1731614110;
        }

        public String toString() {
            return "StartRefresh";
        }
    }

    /* JADX INFO: compiled from: LoadingGuidanceInteractor.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, d2 = {"Lcom/amazon/rabbit/android/presentation/pickup/loadingguidance/LoadingGuidanceCommand$SwipeToFinish;", "Lcom/amazon/rabbit/android/presentation/pickup/loadingguidance/LoadingGuidanceCommand;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class SwipeToFinish extends LoadingGuidanceCommand {
        public static final int $stable = 0;
        public static final SwipeToFinish INSTANCE = new SwipeToFinish();

        private SwipeToFinish() {
            super(null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof SwipeToFinish);
        }

        public int hashCode() {
            return 1337686815;
        }

        public String toString() {
            return "SwipeToFinish";
        }
    }

    private LoadingGuidanceCommand() {
    }

    public /* synthetic */ LoadingGuidanceCommand(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}

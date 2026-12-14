package com.amazon.rabbit.pickup.purf.loadingguidance;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LoadingGuidanceInteractor.kt */
/* JADX INFO: loaded from: classes16.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t¨\u0006\n"}, d2 = {"Lcom/amazon/rabbit/pickup/purf/loadingguidance/LoadingGuidanceViewState;", "", "<init>", "()V", "Empty", "Initialize", "LoadingGuidancePackagesSorted", "Lcom/amazon/rabbit/pickup/purf/loadingguidance/LoadingGuidanceViewState$Empty;", "Lcom/amazon/rabbit/pickup/purf/loadingguidance/LoadingGuidanceViewState$Initialize;", "Lcom/amazon/rabbit/pickup/purf/loadingguidance/LoadingGuidanceViewState$LoadingGuidancePackagesSorted;", "RabbitPickup-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class LoadingGuidanceViewState {

    /* JADX INFO: compiled from: LoadingGuidanceInteractor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/pickup/purf/loadingguidance/LoadingGuidanceViewState$Empty;", "Lcom/amazon/rabbit/pickup/purf/loadingguidance/LoadingGuidanceViewState;", "<init>", "()V", "RabbitPickup-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Empty extends LoadingGuidanceViewState {
        public static final Empty INSTANCE = new Empty();

        private Empty() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: LoadingGuidanceInteractor.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/amazon/rabbit/pickup/purf/loadingguidance/LoadingGuidanceViewState$Initialize;", "Lcom/amazon/rabbit/pickup/purf/loadingguidance/LoadingGuidanceViewState;", "contract", "Lcom/amazon/rabbit/pickup/purf/loadingguidance/LoadingGuidanceContract;", "<init>", "(Lcom/amazon/rabbit/pickup/purf/loadingguidance/LoadingGuidanceContract;)V", "getContract", "()Lcom/amazon/rabbit/pickup/purf/loadingguidance/LoadingGuidanceContract;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitPickup-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Initialize extends LoadingGuidanceViewState {
        private final LoadingGuidanceContract contract;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Initialize(LoadingGuidanceContract contract) {
            super(null);
            Intrinsics.checkNotNullParameter(contract, "contract");
            this.contract = contract;
        }

        public static /* synthetic */ Initialize copy$default(Initialize initialize, LoadingGuidanceContract loadingGuidanceContract, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                loadingGuidanceContract = initialize.contract;
            }
            return initialize.copy(loadingGuidanceContract);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final LoadingGuidanceContract getContract() {
            return this.contract;
        }

        public final Initialize copy(LoadingGuidanceContract contract) {
            Intrinsics.checkNotNullParameter(contract, "contract");
            return new Initialize(contract);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Initialize) && Intrinsics.areEqual(this.contract, ((Initialize) other).contract);
        }

        public final LoadingGuidanceContract getContract() {
            return this.contract;
        }

        public int hashCode() {
            return this.contract.hashCode();
        }

        public String toString() {
            return "Initialize(contract=" + this.contract + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: LoadingGuidanceInteractor.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/amazon/rabbit/pickup/purf/loadingguidance/LoadingGuidanceViewState$LoadingGuidancePackagesSorted;", "Lcom/amazon/rabbit/pickup/purf/loadingguidance/LoadingGuidanceViewState;", "contract", "Lcom/amazon/rabbit/pickup/purf/loadingguidance/LoadingGuidanceContract;", "<init>", "(Lcom/amazon/rabbit/pickup/purf/loadingguidance/LoadingGuidanceContract;)V", "getContract", "()Lcom/amazon/rabbit/pickup/purf/loadingguidance/LoadingGuidanceContract;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitPickup-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class LoadingGuidancePackagesSorted extends LoadingGuidanceViewState {
        private final LoadingGuidanceContract contract;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public LoadingGuidancePackagesSorted(LoadingGuidanceContract contract) {
            super(null);
            Intrinsics.checkNotNullParameter(contract, "contract");
            this.contract = contract;
        }

        public static /* synthetic */ LoadingGuidancePackagesSorted copy$default(LoadingGuidancePackagesSorted loadingGuidancePackagesSorted, LoadingGuidanceContract loadingGuidanceContract, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                loadingGuidanceContract = loadingGuidancePackagesSorted.contract;
            }
            return loadingGuidancePackagesSorted.copy(loadingGuidanceContract);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final LoadingGuidanceContract getContract() {
            return this.contract;
        }

        public final LoadingGuidancePackagesSorted copy(LoadingGuidanceContract contract) {
            Intrinsics.checkNotNullParameter(contract, "contract");
            return new LoadingGuidancePackagesSorted(contract);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof LoadingGuidancePackagesSorted) && Intrinsics.areEqual(this.contract, ((LoadingGuidancePackagesSorted) other).contract);
        }

        public final LoadingGuidanceContract getContract() {
            return this.contract;
        }

        public int hashCode() {
            return this.contract.hashCode();
        }

        public String toString() {
            return "LoadingGuidancePackagesSorted(contract=" + this.contract + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    private LoadingGuidanceViewState() {
    }

    public /* synthetic */ LoadingGuidanceViewState(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}

package com.amazon.rabbit.pickup.purf.loadingguidance;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LoadingGuidanceInteractor.kt */
/* JADX INFO: loaded from: classes16.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t¨\u0006\n"}, d2 = {"Lcom/amazon/rabbit/pickup/purf/loadingguidance/LoadingGuidanceEvent;", "", "<init>", "()V", "InitialSetup", "SwipedToFinish", "SortPackages", "Lcom/amazon/rabbit/pickup/purf/loadingguidance/LoadingGuidanceEvent$InitialSetup;", "Lcom/amazon/rabbit/pickup/purf/loadingguidance/LoadingGuidanceEvent$SortPackages;", "Lcom/amazon/rabbit/pickup/purf/loadingguidance/LoadingGuidanceEvent$SwipedToFinish;", "RabbitPickup-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class LoadingGuidanceEvent {

    /* JADX INFO: compiled from: LoadingGuidanceInteractor.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/amazon/rabbit/pickup/purf/loadingguidance/LoadingGuidanceEvent$InitialSetup;", "Lcom/amazon/rabbit/pickup/purf/loadingguidance/LoadingGuidanceEvent;", "contract", "Lcom/amazon/rabbit/pickup/purf/loadingguidance/LoadingGuidanceContract;", "<init>", "(Lcom/amazon/rabbit/pickup/purf/loadingguidance/LoadingGuidanceContract;)V", "getContract", "()Lcom/amazon/rabbit/pickup/purf/loadingguidance/LoadingGuidanceContract;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitPickup-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class InitialSetup extends LoadingGuidanceEvent {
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
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/pickup/purf/loadingguidance/LoadingGuidanceEvent$SortPackages;", "Lcom/amazon/rabbit/pickup/purf/loadingguidance/LoadingGuidanceEvent;", "<init>", "()V", "RabbitPickup-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class SortPackages extends LoadingGuidanceEvent {
        public static final SortPackages INSTANCE = new SortPackages();

        private SortPackages() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: LoadingGuidanceInteractor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/pickup/purf/loadingguidance/LoadingGuidanceEvent$SwipedToFinish;", "Lcom/amazon/rabbit/pickup/purf/loadingguidance/LoadingGuidanceEvent;", "<init>", "()V", "RabbitPickup-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class SwipedToFinish extends LoadingGuidanceEvent {
        public static final SwipedToFinish INSTANCE = new SwipedToFinish();

        private SwipedToFinish() {
            super(null);
        }
    }

    private LoadingGuidanceEvent() {
    }

    public /* synthetic */ LoadingGuidanceEvent(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}

package com.amazon.flex.rabbit.sentinel.statemachine.states.blockedScreen.bric;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: BlockedScreenInteractor.kt */
/* JADX INFO: loaded from: classes23.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\r\u001a\u00020\u000eHÖ\u0081\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/amazon/flex/rabbit/sentinel/statemachine/states/blockedScreen/bric/BlockedScreenViewState;", "", "contract", "Lcom/amazon/flex/rabbit/sentinel/statemachine/states/blockedScreen/bric/BlockedScreenContract;", "<init>", "(Lcom/amazon/flex/rabbit/sentinel/statemachine/states/blockedScreen/bric/BlockedScreenContract;)V", "getContract", "()Lcom/amazon/flex/rabbit/sentinel/statemachine/states/blockedScreen/bric/BlockedScreenContract;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "", "RabbitSentinelAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class BlockedScreenViewState {
    public static final int $stable = 8;
    private final BlockedScreenContract contract;

    public BlockedScreenViewState(BlockedScreenContract contract) {
        Intrinsics.checkNotNullParameter(contract, "contract");
        this.contract = contract;
    }

    public static /* synthetic */ BlockedScreenViewState copy$default(BlockedScreenViewState blockedScreenViewState, BlockedScreenContract blockedScreenContract, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            blockedScreenContract = blockedScreenViewState.contract;
        }
        return blockedScreenViewState.copy(blockedScreenContract);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final BlockedScreenContract getContract() {
        return this.contract;
    }

    public final BlockedScreenViewState copy(BlockedScreenContract contract) {
        Intrinsics.checkNotNullParameter(contract, "contract");
        return new BlockedScreenViewState(contract);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof BlockedScreenViewState) && Intrinsics.areEqual(this.contract, ((BlockedScreenViewState) other).contract);
    }

    public final BlockedScreenContract getContract() {
        return this.contract;
    }

    public int hashCode() {
        return this.contract.hashCode();
    }

    public String toString() {
        return "BlockedScreenViewState(contract=" + this.contract + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}

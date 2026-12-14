package com.amazon.flex.rabbit.sentinel.statemachine.states.takeSelfieManual.bric;

import android.graphics.Bitmap;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TakeSelfieSMInteractor.kt */
/* JADX INFO: loaded from: classes23.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\b\b\t\n\u000b\f\r\u000e\u000fB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0004\u001a\u0004\u0018\u00010\u0005X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007\u0082\u0001\b\u0010\u0011\u0012\u0013\u0014\u0015\u0016\u0017¨\u0006\u0018"}, d2 = {"Lcom/amazon/flex/rabbit/sentinel/statemachine/states/takeSelfieManual/bric/TakeSelfieSMViewState;", "", "<init>", "()V", "contract", "Lcom/amazon/flex/rabbit/sentinel/statemachine/states/takeSelfieManual/bric/TakeSelfieSMContract;", "getContract", "()Lcom/amazon/flex/rabbit/sentinel/statemachine/states/takeSelfieManual/bric/TakeSelfieSMContract;", "Idle", "RequestingPermission", "Setup", "TakingSelfie", "PassingSanityCheck", "FailingSanityCheck", "SelfieFinished", "Done", "Lcom/amazon/flex/rabbit/sentinel/statemachine/states/takeSelfieManual/bric/TakeSelfieSMViewState$Done;", "Lcom/amazon/flex/rabbit/sentinel/statemachine/states/takeSelfieManual/bric/TakeSelfieSMViewState$FailingSanityCheck;", "Lcom/amazon/flex/rabbit/sentinel/statemachine/states/takeSelfieManual/bric/TakeSelfieSMViewState$Idle;", "Lcom/amazon/flex/rabbit/sentinel/statemachine/states/takeSelfieManual/bric/TakeSelfieSMViewState$PassingSanityCheck;", "Lcom/amazon/flex/rabbit/sentinel/statemachine/states/takeSelfieManual/bric/TakeSelfieSMViewState$RequestingPermission;", "Lcom/amazon/flex/rabbit/sentinel/statemachine/states/takeSelfieManual/bric/TakeSelfieSMViewState$SelfieFinished;", "Lcom/amazon/flex/rabbit/sentinel/statemachine/states/takeSelfieManual/bric/TakeSelfieSMViewState$Setup;", "Lcom/amazon/flex/rabbit/sentinel/statemachine/states/takeSelfieManual/bric/TakeSelfieSMViewState$TakingSelfie;", "RabbitSentinelAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class TakeSelfieSMViewState {
    public static final int $stable = 0;

    /* JADX INFO: compiled from: TakeSelfieSMInteractor.kt */
    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0013\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000b\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\t\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0016\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/amazon/flex/rabbit/sentinel/statemachine/states/takeSelfieManual/bric/TakeSelfieSMViewState$Done;", "Lcom/amazon/flex/rabbit/sentinel/statemachine/states/takeSelfieManual/bric/TakeSelfieSMViewState;", "contract", "Lcom/amazon/flex/rabbit/sentinel/statemachine/states/takeSelfieManual/bric/TakeSelfieSMContract;", "<init>", "(Lcom/amazon/flex/rabbit/sentinel/statemachine/states/takeSelfieManual/bric/TakeSelfieSMContract;)V", "getContract", "()Lcom/amazon/flex/rabbit/sentinel/statemachine/states/takeSelfieManual/bric/TakeSelfieSMContract;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitSentinelAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Done extends TakeSelfieSMViewState {
        public static final int $stable = 8;
        private final TakeSelfieSMContract contract;

        /* JADX WARN: Multi-variable type inference failed */
        public Done() {
            this(null, 1, 0 == true ? 1 : 0);
        }

        public Done(TakeSelfieSMContract takeSelfieSMContract) {
            super(null);
            this.contract = takeSelfieSMContract;
        }

        public /* synthetic */ Done(TakeSelfieSMContract takeSelfieSMContract, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this((i2 & 1) != 0 ? null : takeSelfieSMContract);
        }

        public static /* synthetic */ Done copy$default(Done done, TakeSelfieSMContract takeSelfieSMContract, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                takeSelfieSMContract = done.contract;
            }
            return done.copy(takeSelfieSMContract);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final TakeSelfieSMContract getContract() {
            return this.contract;
        }

        public final Done copy(TakeSelfieSMContract contract) {
            return new Done(contract);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Done) && Intrinsics.areEqual(this.contract, ((Done) other).contract);
        }

        @Override // com.amazon.flex.rabbit.sentinel.statemachine.states.takeSelfieManual.bric.TakeSelfieSMViewState
        public TakeSelfieSMContract getContract() {
            return this.contract;
        }

        public int hashCode() {
            TakeSelfieSMContract takeSelfieSMContract = this.contract;
            if (takeSelfieSMContract == null) {
                return 0;
            }
            return takeSelfieSMContract.hashCode();
        }

        public String toString() {
            return "Done(contract=" + this.contract + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: TakeSelfieSMInteractor.kt */
    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0083\u0004J\n\u0010\u0013\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010\u0014\u001a\u00020\u0015HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/amazon/flex/rabbit/sentinel/statemachine/states/takeSelfieManual/bric/TakeSelfieSMViewState$FailingSanityCheck;", "Lcom/amazon/flex/rabbit/sentinel/statemachine/states/takeSelfieManual/bric/TakeSelfieSMViewState;", "problem", "", "contract", "Lcom/amazon/flex/rabbit/sentinel/statemachine/states/takeSelfieManual/bric/TakeSelfieSMContract;", "<init>", "(ILcom/amazon/flex/rabbit/sentinel/statemachine/states/takeSelfieManual/bric/TakeSelfieSMContract;)V", "getProblem", "()I", "getContract", "()Lcom/amazon/flex/rabbit/sentinel/statemachine/states/takeSelfieManual/bric/TakeSelfieSMContract;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "toString", "", "RabbitSentinelAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class FailingSanityCheck extends TakeSelfieSMViewState {
        public static final int $stable = 8;
        private final TakeSelfieSMContract contract;
        private final int problem;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public FailingSanityCheck(int i2, TakeSelfieSMContract contract) {
            super(null);
            Intrinsics.checkNotNullParameter(contract, "contract");
            this.problem = i2;
            this.contract = contract;
        }

        public static /* synthetic */ FailingSanityCheck copy$default(FailingSanityCheck failingSanityCheck, int i2, TakeSelfieSMContract takeSelfieSMContract, int i3, Object obj) {
            if ((i3 & 1) != 0) {
                i2 = failingSanityCheck.problem;
            }
            if ((i3 & 2) != 0) {
                takeSelfieSMContract = failingSanityCheck.contract;
            }
            return failingSanityCheck.copy(i2, takeSelfieSMContract);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final int getProblem() {
            return this.problem;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final TakeSelfieSMContract getContract() {
            return this.contract;
        }

        public final FailingSanityCheck copy(int problem, TakeSelfieSMContract contract) {
            Intrinsics.checkNotNullParameter(contract, "contract");
            return new FailingSanityCheck(problem, contract);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof FailingSanityCheck)) {
                return false;
            }
            FailingSanityCheck failingSanityCheck = (FailingSanityCheck) other;
            return this.problem == failingSanityCheck.problem && Intrinsics.areEqual(this.contract, failingSanityCheck.contract);
        }

        @Override // com.amazon.flex.rabbit.sentinel.statemachine.states.takeSelfieManual.bric.TakeSelfieSMViewState
        public TakeSelfieSMContract getContract() {
            return this.contract;
        }

        public final int getProblem() {
            return this.problem;
        }

        public int hashCode() {
            return this.contract.hashCode() + (Integer.hashCode(this.problem) * 31);
        }

        public String toString() {
            return "FailingSanityCheck(problem=" + this.problem + ", contract=" + this.contract + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: TakeSelfieSMInteractor.kt */
    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0013\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000b\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\t\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0016\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/amazon/flex/rabbit/sentinel/statemachine/states/takeSelfieManual/bric/TakeSelfieSMViewState$Idle;", "Lcom/amazon/flex/rabbit/sentinel/statemachine/states/takeSelfieManual/bric/TakeSelfieSMViewState;", "contract", "Lcom/amazon/flex/rabbit/sentinel/statemachine/states/takeSelfieManual/bric/TakeSelfieSMContract;", "<init>", "(Lcom/amazon/flex/rabbit/sentinel/statemachine/states/takeSelfieManual/bric/TakeSelfieSMContract;)V", "getContract", "()Lcom/amazon/flex/rabbit/sentinel/statemachine/states/takeSelfieManual/bric/TakeSelfieSMContract;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitSentinelAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Idle extends TakeSelfieSMViewState {
        public static final int $stable = 8;
        private final TakeSelfieSMContract contract;

        /* JADX WARN: Multi-variable type inference failed */
        public Idle() {
            this(null, 1, 0 == true ? 1 : 0);
        }

        public Idle(TakeSelfieSMContract takeSelfieSMContract) {
            super(null);
            this.contract = takeSelfieSMContract;
        }

        public /* synthetic */ Idle(TakeSelfieSMContract takeSelfieSMContract, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this((i2 & 1) != 0 ? null : takeSelfieSMContract);
        }

        public static /* synthetic */ Idle copy$default(Idle idle, TakeSelfieSMContract takeSelfieSMContract, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                takeSelfieSMContract = idle.contract;
            }
            return idle.copy(takeSelfieSMContract);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final TakeSelfieSMContract getContract() {
            return this.contract;
        }

        public final Idle copy(TakeSelfieSMContract contract) {
            return new Idle(contract);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Idle) && Intrinsics.areEqual(this.contract, ((Idle) other).contract);
        }

        @Override // com.amazon.flex.rabbit.sentinel.statemachine.states.takeSelfieManual.bric.TakeSelfieSMViewState
        public TakeSelfieSMContract getContract() {
            return this.contract;
        }

        public int hashCode() {
            TakeSelfieSMContract takeSelfieSMContract = this.contract;
            if (takeSelfieSMContract == null) {
                return 0;
            }
            return takeSelfieSMContract.hashCode();
        }

        public String toString() {
            return "Idle(contract=" + this.contract + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: TakeSelfieSMInteractor.kt */
    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/amazon/flex/rabbit/sentinel/statemachine/states/takeSelfieManual/bric/TakeSelfieSMViewState$PassingSanityCheck;", "Lcom/amazon/flex/rabbit/sentinel/statemachine/states/takeSelfieManual/bric/TakeSelfieSMViewState;", "contract", "Lcom/amazon/flex/rabbit/sentinel/statemachine/states/takeSelfieManual/bric/TakeSelfieSMContract;", "<init>", "(Lcom/amazon/flex/rabbit/sentinel/statemachine/states/takeSelfieManual/bric/TakeSelfieSMContract;)V", "getContract", "()Lcom/amazon/flex/rabbit/sentinel/statemachine/states/takeSelfieManual/bric/TakeSelfieSMContract;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitSentinelAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class PassingSanityCheck extends TakeSelfieSMViewState {
        public static final int $stable = 8;
        private final TakeSelfieSMContract contract;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public PassingSanityCheck(TakeSelfieSMContract contract) {
            super(null);
            Intrinsics.checkNotNullParameter(contract, "contract");
            this.contract = contract;
        }

        public static /* synthetic */ PassingSanityCheck copy$default(PassingSanityCheck passingSanityCheck, TakeSelfieSMContract takeSelfieSMContract, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                takeSelfieSMContract = passingSanityCheck.contract;
            }
            return passingSanityCheck.copy(takeSelfieSMContract);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final TakeSelfieSMContract getContract() {
            return this.contract;
        }

        public final PassingSanityCheck copy(TakeSelfieSMContract contract) {
            Intrinsics.checkNotNullParameter(contract, "contract");
            return new PassingSanityCheck(contract);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof PassingSanityCheck) && Intrinsics.areEqual(this.contract, ((PassingSanityCheck) other).contract);
        }

        @Override // com.amazon.flex.rabbit.sentinel.statemachine.states.takeSelfieManual.bric.TakeSelfieSMViewState
        public TakeSelfieSMContract getContract() {
            return this.contract;
        }

        public int hashCode() {
            return this.contract.hashCode();
        }

        public String toString() {
            return "PassingSanityCheck(contract=" + this.contract + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: TakeSelfieSMInteractor.kt */
    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0013\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000b\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\t\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0016\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/amazon/flex/rabbit/sentinel/statemachine/states/takeSelfieManual/bric/TakeSelfieSMViewState$RequestingPermission;", "Lcom/amazon/flex/rabbit/sentinel/statemachine/states/takeSelfieManual/bric/TakeSelfieSMViewState;", "contract", "Lcom/amazon/flex/rabbit/sentinel/statemachine/states/takeSelfieManual/bric/TakeSelfieSMContract;", "<init>", "(Lcom/amazon/flex/rabbit/sentinel/statemachine/states/takeSelfieManual/bric/TakeSelfieSMContract;)V", "getContract", "()Lcom/amazon/flex/rabbit/sentinel/statemachine/states/takeSelfieManual/bric/TakeSelfieSMContract;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitSentinelAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class RequestingPermission extends TakeSelfieSMViewState {
        public static final int $stable = 8;
        private final TakeSelfieSMContract contract;

        /* JADX WARN: Multi-variable type inference failed */
        public RequestingPermission() {
            this(null, 1, 0 == true ? 1 : 0);
        }

        public RequestingPermission(TakeSelfieSMContract takeSelfieSMContract) {
            super(null);
            this.contract = takeSelfieSMContract;
        }

        public /* synthetic */ RequestingPermission(TakeSelfieSMContract takeSelfieSMContract, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this((i2 & 1) != 0 ? null : takeSelfieSMContract);
        }

        public static /* synthetic */ RequestingPermission copy$default(RequestingPermission requestingPermission, TakeSelfieSMContract takeSelfieSMContract, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                takeSelfieSMContract = requestingPermission.contract;
            }
            return requestingPermission.copy(takeSelfieSMContract);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final TakeSelfieSMContract getContract() {
            return this.contract;
        }

        public final RequestingPermission copy(TakeSelfieSMContract contract) {
            return new RequestingPermission(contract);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof RequestingPermission) && Intrinsics.areEqual(this.contract, ((RequestingPermission) other).contract);
        }

        @Override // com.amazon.flex.rabbit.sentinel.statemachine.states.takeSelfieManual.bric.TakeSelfieSMViewState
        public TakeSelfieSMContract getContract() {
            return this.contract;
        }

        public int hashCode() {
            TakeSelfieSMContract takeSelfieSMContract = this.contract;
            if (takeSelfieSMContract == null) {
                return 0;
            }
            return takeSelfieSMContract.hashCode();
        }

        public String toString() {
            return "RequestingPermission(contract=" + this.contract + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: TakeSelfieSMInteractor.kt */
    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010\u0014\u001a\u00020\bHÆ\u0003J5\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0007\u001a\u00020\bHÆ\u0001J\u0014\u0010\u0016\u001a\u00020\b2\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018HÖ\u0083\u0004J\n\u0010\u0019\u001a\u00020\u001aHÖ\u0081\u0004J\n\u0010\u001b\u001a\u00020\u001cHÖ\u0081\u0004R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\u0010¨\u0006\u001d"}, d2 = {"Lcom/amazon/flex/rabbit/sentinel/statemachine/states/takeSelfieManual/bric/TakeSelfieSMViewState$SelfieFinished;", "Lcom/amazon/flex/rabbit/sentinel/statemachine/states/takeSelfieManual/bric/TakeSelfieSMViewState;", "contract", "Lcom/amazon/flex/rabbit/sentinel/statemachine/states/takeSelfieManual/bric/TakeSelfieSMContract;", "formattedBitmap", "Landroid/graphics/Bitmap;", "uploadBitmap", "isSanityCheckPassing", "", "<init>", "(Lcom/amazon/flex/rabbit/sentinel/statemachine/states/takeSelfieManual/bric/TakeSelfieSMContract;Landroid/graphics/Bitmap;Landroid/graphics/Bitmap;Z)V", "getContract", "()Lcom/amazon/flex/rabbit/sentinel/statemachine/states/takeSelfieManual/bric/TakeSelfieSMContract;", "getFormattedBitmap", "()Landroid/graphics/Bitmap;", "getUploadBitmap", "()Z", "component1", "component2", "component3", "component4", "copy", "equals", "other", "", "hashCode", "", "toString", "", "RabbitSentinelAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class SelfieFinished extends TakeSelfieSMViewState {
        public static final int $stable = 8;
        private final TakeSelfieSMContract contract;
        private final Bitmap formattedBitmap;
        private final boolean isSanityCheckPassing;
        private final Bitmap uploadBitmap;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SelfieFinished(TakeSelfieSMContract contract, Bitmap bitmap, Bitmap bitmap2, boolean z2) {
            super(null);
            Intrinsics.checkNotNullParameter(contract, "contract");
            this.contract = contract;
            this.formattedBitmap = bitmap;
            this.uploadBitmap = bitmap2;
            this.isSanityCheckPassing = z2;
        }

        public static /* synthetic */ SelfieFinished copy$default(SelfieFinished selfieFinished, TakeSelfieSMContract takeSelfieSMContract, Bitmap bitmap, Bitmap bitmap2, boolean z2, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                takeSelfieSMContract = selfieFinished.contract;
            }
            if ((i2 & 2) != 0) {
                bitmap = selfieFinished.formattedBitmap;
            }
            if ((i2 & 4) != 0) {
                bitmap2 = selfieFinished.uploadBitmap;
            }
            if ((i2 & 8) != 0) {
                z2 = selfieFinished.isSanityCheckPassing;
            }
            return selfieFinished.copy(takeSelfieSMContract, bitmap, bitmap2, z2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final TakeSelfieSMContract getContract() {
            return this.contract;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final Bitmap getFormattedBitmap() {
            return this.formattedBitmap;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final Bitmap getUploadBitmap() {
            return this.uploadBitmap;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final boolean getIsSanityCheckPassing() {
            return this.isSanityCheckPassing;
        }

        public final SelfieFinished copy(TakeSelfieSMContract contract, Bitmap formattedBitmap, Bitmap uploadBitmap, boolean isSanityCheckPassing) {
            Intrinsics.checkNotNullParameter(contract, "contract");
            return new SelfieFinished(contract, formattedBitmap, uploadBitmap, isSanityCheckPassing);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof SelfieFinished)) {
                return false;
            }
            SelfieFinished selfieFinished = (SelfieFinished) other;
            return Intrinsics.areEqual(this.contract, selfieFinished.contract) && Intrinsics.areEqual(this.formattedBitmap, selfieFinished.formattedBitmap) && Intrinsics.areEqual(this.uploadBitmap, selfieFinished.uploadBitmap) && this.isSanityCheckPassing == selfieFinished.isSanityCheckPassing;
        }

        @Override // com.amazon.flex.rabbit.sentinel.statemachine.states.takeSelfieManual.bric.TakeSelfieSMViewState
        public TakeSelfieSMContract getContract() {
            return this.contract;
        }

        public final Bitmap getFormattedBitmap() {
            return this.formattedBitmap;
        }

        public final Bitmap getUploadBitmap() {
            return this.uploadBitmap;
        }

        public int hashCode() {
            int iHashCode = this.contract.hashCode() * 31;
            Bitmap bitmap = this.formattedBitmap;
            int iHashCode2 = (iHashCode + (bitmap == null ? 0 : bitmap.hashCode())) * 31;
            Bitmap bitmap2 = this.uploadBitmap;
            return Boolean.hashCode(this.isSanityCheckPassing) + ((iHashCode2 + (bitmap2 != null ? bitmap2.hashCode() : 0)) * 31);
        }

        public final boolean isSanityCheckPassing() {
            return this.isSanityCheckPassing;
        }

        public String toString() {
            return "SelfieFinished(contract=" + this.contract + ", formattedBitmap=" + this.formattedBitmap + ", uploadBitmap=" + this.uploadBitmap + ", isSanityCheckPassing=" + this.isSanityCheckPassing + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: TakeSelfieSMInteractor.kt */
    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/amazon/flex/rabbit/sentinel/statemachine/states/takeSelfieManual/bric/TakeSelfieSMViewState$Setup;", "Lcom/amazon/flex/rabbit/sentinel/statemachine/states/takeSelfieManual/bric/TakeSelfieSMViewState;", "contract", "Lcom/amazon/flex/rabbit/sentinel/statemachine/states/takeSelfieManual/bric/TakeSelfieSMContract;", "<init>", "(Lcom/amazon/flex/rabbit/sentinel/statemachine/states/takeSelfieManual/bric/TakeSelfieSMContract;)V", "getContract", "()Lcom/amazon/flex/rabbit/sentinel/statemachine/states/takeSelfieManual/bric/TakeSelfieSMContract;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitSentinelAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Setup extends TakeSelfieSMViewState {
        public static final int $stable = 8;
        private final TakeSelfieSMContract contract;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Setup(TakeSelfieSMContract contract) {
            super(null);
            Intrinsics.checkNotNullParameter(contract, "contract");
            this.contract = contract;
        }

        public static /* synthetic */ Setup copy$default(Setup setup, TakeSelfieSMContract takeSelfieSMContract, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                takeSelfieSMContract = setup.contract;
            }
            return setup.copy(takeSelfieSMContract);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final TakeSelfieSMContract getContract() {
            return this.contract;
        }

        public final Setup copy(TakeSelfieSMContract contract) {
            Intrinsics.checkNotNullParameter(contract, "contract");
            return new Setup(contract);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Setup) && Intrinsics.areEqual(this.contract, ((Setup) other).contract);
        }

        @Override // com.amazon.flex.rabbit.sentinel.statemachine.states.takeSelfieManual.bric.TakeSelfieSMViewState
        public TakeSelfieSMContract getContract() {
            return this.contract;
        }

        public int hashCode() {
            return this.contract.hashCode();
        }

        public String toString() {
            return "Setup(contract=" + this.contract + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: TakeSelfieSMInteractor.kt */
    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/amazon/flex/rabbit/sentinel/statemachine/states/takeSelfieManual/bric/TakeSelfieSMViewState$TakingSelfie;", "Lcom/amazon/flex/rabbit/sentinel/statemachine/states/takeSelfieManual/bric/TakeSelfieSMViewState;", "contract", "Lcom/amazon/flex/rabbit/sentinel/statemachine/states/takeSelfieManual/bric/TakeSelfieSMContract;", "<init>", "(Lcom/amazon/flex/rabbit/sentinel/statemachine/states/takeSelfieManual/bric/TakeSelfieSMContract;)V", "getContract", "()Lcom/amazon/flex/rabbit/sentinel/statemachine/states/takeSelfieManual/bric/TakeSelfieSMContract;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitSentinelAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class TakingSelfie extends TakeSelfieSMViewState {
        public static final int $stable = 8;
        private final TakeSelfieSMContract contract;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public TakingSelfie(TakeSelfieSMContract contract) {
            super(null);
            Intrinsics.checkNotNullParameter(contract, "contract");
            this.contract = contract;
        }

        public static /* synthetic */ TakingSelfie copy$default(TakingSelfie takingSelfie, TakeSelfieSMContract takeSelfieSMContract, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                takeSelfieSMContract = takingSelfie.contract;
            }
            return takingSelfie.copy(takeSelfieSMContract);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final TakeSelfieSMContract getContract() {
            return this.contract;
        }

        public final TakingSelfie copy(TakeSelfieSMContract contract) {
            Intrinsics.checkNotNullParameter(contract, "contract");
            return new TakingSelfie(contract);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof TakingSelfie) && Intrinsics.areEqual(this.contract, ((TakingSelfie) other).contract);
        }

        @Override // com.amazon.flex.rabbit.sentinel.statemachine.states.takeSelfieManual.bric.TakeSelfieSMViewState
        public TakeSelfieSMContract getContract() {
            return this.contract;
        }

        public int hashCode() {
            return this.contract.hashCode();
        }

        public String toString() {
            return "TakingSelfie(contract=" + this.contract + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    private TakeSelfieSMViewState() {
    }

    public /* synthetic */ TakeSelfieSMViewState(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public abstract TakeSelfieSMContract getContract();
}

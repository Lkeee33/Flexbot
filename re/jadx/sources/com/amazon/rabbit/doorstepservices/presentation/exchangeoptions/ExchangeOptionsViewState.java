package com.amazon.rabbit.doorstepservices.presentation.exchangeoptions;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ExchangeOptionsInteractor.kt */
/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, d2 = {"Lcom/amazon/rabbit/doorstepservices/presentation/exchangeoptions/ExchangeOptionsViewState;", "", "<init>", "()V", "Idle", "Setup", "Lcom/amazon/rabbit/doorstepservices/presentation/exchangeoptions/ExchangeOptionsViewState$Idle;", "Lcom/amazon/rabbit/doorstepservices/presentation/exchangeoptions/ExchangeOptionsViewState$Setup;", "RabbitAndroidDoorStepServices_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class ExchangeOptionsViewState {

    /* JADX INFO: compiled from: ExchangeOptionsInteractor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/doorstepservices/presentation/exchangeoptions/ExchangeOptionsViewState$Idle;", "Lcom/amazon/rabbit/doorstepservices/presentation/exchangeoptions/ExchangeOptionsViewState;", "<init>", "()V", "RabbitAndroidDoorStepServices_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Idle extends ExchangeOptionsViewState {
        public static final Idle INSTANCE = new Idle();

        private Idle() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: ExchangeOptionsInteractor.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\t\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\n\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eHÖ\u0083\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004J\n\u0010\u0011\u001a\u00020\u0012HÖ\u0081\u0004R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\u0005¨\u0006\u0013"}, d2 = {"Lcom/amazon/rabbit/doorstepservices/presentation/exchangeoptions/ExchangeOptionsViewState$Setup;", "Lcom/amazon/rabbit/doorstepservices/presentation/exchangeoptions/ExchangeOptionsViewState;", "contract", "Lcom/amazon/rabbit/doorstepservices/presentation/exchangeoptions/ExchangeOptionsContract;", "<init>", "(Lcom/amazon/rabbit/doorstepservices/presentation/exchangeoptions/ExchangeOptionsContract;)V", "getContract", "()Lcom/amazon/rabbit/doorstepservices/presentation/exchangeoptions/ExchangeOptionsContract;", "setContract", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitAndroidDoorStepServices_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Setup extends ExchangeOptionsViewState {
        private ExchangeOptionsContract contract;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Setup(ExchangeOptionsContract contract) {
            super(null);
            Intrinsics.checkNotNullParameter(contract, "contract");
            this.contract = contract;
        }

        public static /* synthetic */ Setup copy$default(Setup setup, ExchangeOptionsContract exchangeOptionsContract, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                exchangeOptionsContract = setup.contract;
            }
            return setup.copy(exchangeOptionsContract);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final ExchangeOptionsContract getContract() {
            return this.contract;
        }

        public final Setup copy(ExchangeOptionsContract contract) {
            Intrinsics.checkNotNullParameter(contract, "contract");
            return new Setup(contract);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Setup) && Intrinsics.areEqual(this.contract, ((Setup) other).contract);
        }

        public final ExchangeOptionsContract getContract() {
            return this.contract;
        }

        public int hashCode() {
            return this.contract.hashCode();
        }

        public final void setContract(ExchangeOptionsContract exchangeOptionsContract) {
            Intrinsics.checkNotNullParameter(exchangeOptionsContract, "<set-?>");
            this.contract = exchangeOptionsContract;
        }

        public String toString() {
            return "Setup(contract=" + this.contract + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    private ExchangeOptionsViewState() {
    }

    public /* synthetic */ ExchangeOptionsViewState(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}

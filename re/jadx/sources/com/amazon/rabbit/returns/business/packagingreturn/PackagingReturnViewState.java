package com.amazon.rabbit.returns.business.packagingreturn;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PackagingReturnInteractor.kt */
/* JADX INFO: loaded from: classes17.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, d2 = {"Lcom/amazon/rabbit/returns/business/packagingreturn/PackagingReturnViewState;", "", "<init>", "()V", "Idle", "Init", "Lcom/amazon/rabbit/returns/business/packagingreturn/PackagingReturnViewState$Idle;", "Lcom/amazon/rabbit/returns/business/packagingreturn/PackagingReturnViewState$Init;", "RabbitReturns-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class PackagingReturnViewState {

    /* JADX INFO: compiled from: PackagingReturnInteractor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/returns/business/packagingreturn/PackagingReturnViewState$Idle;", "Lcom/amazon/rabbit/returns/business/packagingreturn/PackagingReturnViewState;", "<init>", "()V", "RabbitReturns-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Idle extends PackagingReturnViewState {
        public static final Idle INSTANCE = new Idle();

        private Idle() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: PackagingReturnInteractor.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/amazon/rabbit/returns/business/packagingreturn/PackagingReturnViewState$Init;", "Lcom/amazon/rabbit/returns/business/packagingreturn/PackagingReturnViewState;", "contract", "Lcom/amazon/rabbit/returns/business/packagingreturn/PackagingReturnContract;", "<init>", "(Lcom/amazon/rabbit/returns/business/packagingreturn/PackagingReturnContract;)V", "getContract", "()Lcom/amazon/rabbit/returns/business/packagingreturn/PackagingReturnContract;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitReturns-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Init extends PackagingReturnViewState {
        private final PackagingReturnContract contract;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Init(PackagingReturnContract contract) {
            super(null);
            Intrinsics.checkNotNullParameter(contract, "contract");
            this.contract = contract;
        }

        public static /* synthetic */ Init copy$default(Init init, PackagingReturnContract packagingReturnContract, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                packagingReturnContract = init.contract;
            }
            return init.copy(packagingReturnContract);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final PackagingReturnContract getContract() {
            return this.contract;
        }

        public final Init copy(PackagingReturnContract contract) {
            Intrinsics.checkNotNullParameter(contract, "contract");
            return new Init(contract);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Init) && Intrinsics.areEqual(this.contract, ((Init) other).contract);
        }

        public final PackagingReturnContract getContract() {
            return this.contract;
        }

        public int hashCode() {
            return this.contract.hashCode();
        }

        public String toString() {
            return "Init(contract=" + this.contract + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    private PackagingReturnViewState() {
    }

    public /* synthetic */ PackagingReturnViewState(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}

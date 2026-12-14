package com.amazon.rabbit.android.accesspoints.business.elockers.base;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.android.presentation.toolbarlayout.ToolbarFunctionalBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ELockerTaskHandlerBuilder.kt */
/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B\u001d\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004\u0012\u0006\u0010\u0005\u001a\u00028\u0000¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004HÆ\u0003J\u000e\u0010\u000e\u001a\u00028\u0000HÆ\u0003¢\u0006\u0002\u0010\u000bJ.\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\u000e\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u00042\b\b\u0002\u0010\u0005\u001a\u00028\u0000HÆ\u0001¢\u0006\u0002\u0010\u0010J\u0014\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0002HÖ\u0083\u0004J\n\u0010\u0014\u001a\u00020\u0015HÖ\u0081\u0004J\n\u0010\u0016\u001a\u00020\u0017HÖ\u0081\u0004R\u0017\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0005\u001a\u00028\u0000¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\n\u0010\u000b¨\u0006\u0018"}, d2 = {"Lcom/amazon/rabbit/android/accesspoints/business/elockers/base/ELockerWrapperContract;", "C", "", "builder", "Lcom/amazon/rabbit/android/presentation/toolbarlayout/ToolbarFunctionalBuilder;", "contract", "<init>", "(Lcom/amazon/rabbit/android/presentation/toolbarlayout/ToolbarFunctionalBuilder;Ljava/lang/Object;)V", "getBuilder", "()Lcom/amazon/rabbit/android/presentation/toolbarlayout/ToolbarFunctionalBuilder;", "getContract", "()Ljava/lang/Object;", "Ljava/lang/Object;", "component1", "component2", "copy", "(Lcom/amazon/rabbit/android/presentation/toolbarlayout/ToolbarFunctionalBuilder;Ljava/lang/Object;)Lcom/amazon/rabbit/android/accesspoints/business/elockers/base/ELockerWrapperContract;", "equals", "", "other", "hashCode", "", "toString", "", "RabbitAndroidAccessPoints_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class ELockerWrapperContract<C> {
    private final ToolbarFunctionalBuilder<C> builder;
    private final C contract;

    public ELockerWrapperContract(ToolbarFunctionalBuilder<C> builder, C c2) {
        Intrinsics.checkNotNullParameter(builder, "builder");
        this.builder = builder;
        this.contract = c2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ELockerWrapperContract copy$default(ELockerWrapperContract eLockerWrapperContract, ToolbarFunctionalBuilder toolbarFunctionalBuilder, Object obj, int i2, Object obj2) {
        if ((i2 & 1) != 0) {
            toolbarFunctionalBuilder = eLockerWrapperContract.builder;
        }
        if ((i2 & 2) != 0) {
            obj = eLockerWrapperContract.contract;
        }
        return eLockerWrapperContract.copy(toolbarFunctionalBuilder, obj);
    }

    public final ToolbarFunctionalBuilder<C> component1() {
        return this.builder;
    }

    public final C component2() {
        return this.contract;
    }

    public final ELockerWrapperContract<C> copy(ToolbarFunctionalBuilder<C> builder, C contract) {
        Intrinsics.checkNotNullParameter(builder, "builder");
        return new ELockerWrapperContract<>(builder, contract);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ELockerWrapperContract)) {
            return false;
        }
        ELockerWrapperContract eLockerWrapperContract = (ELockerWrapperContract) other;
        return Intrinsics.areEqual(this.builder, eLockerWrapperContract.builder) && Intrinsics.areEqual(this.contract, eLockerWrapperContract.contract);
    }

    public final ToolbarFunctionalBuilder<C> getBuilder() {
        return this.builder;
    }

    public final C getContract() {
        return this.contract;
    }

    public int hashCode() {
        int iHashCode = this.builder.hashCode() * 31;
        C c2 = this.contract;
        return iHashCode + (c2 == null ? 0 : c2.hashCode());
    }

    public String toString() {
        return "ELockerWrapperContract(builder=" + this.builder + ", contract=" + this.contract + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}

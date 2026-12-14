package com.amazon.rabbit.lmp.earnings.presentation.common.model;

import com.amazon.identity.auth.device.token.j$a$$ExternalSyntheticOutline1;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ItemizedEarningsDetailInternal.kt */
/* JADX INFO: loaded from: classes16.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0080\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0011\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J\u001b\u0010\n\u001a\u00020\u00002\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0001J\u0014\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0019\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0012"}, d2 = {"Lcom/amazon/rabbit/lmp/earnings/presentation/common/model/ItemizedEarningsDetailInternal;", "", "blocksInDeposit", "", "Lcom/amazon/rabbit/lmp/earnings/presentation/common/model/ProviderEarningsInternal;", "<init>", "(Ljava/util/List;)V", "getBlocksInDeposit", "()Ljava/util/List;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "", "LMPEarningsViewAndroidLibrary_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class ItemizedEarningsDetailInternal {
    private final List<ProviderEarningsInternal> blocksInDeposit;

    /* JADX WARN: Multi-variable type inference failed */
    public ItemizedEarningsDetailInternal() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ItemizedEarningsDetailInternal(List<? extends ProviderEarningsInternal> list) {
        this.blocksInDeposit = list;
    }

    public /* synthetic */ ItemizedEarningsDetailInternal(List list, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : list);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ItemizedEarningsDetailInternal copy$default(ItemizedEarningsDetailInternal itemizedEarningsDetailInternal, List list, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            list = itemizedEarningsDetailInternal.blocksInDeposit;
        }
        return itemizedEarningsDetailInternal.copy(list);
    }

    public final List<ProviderEarningsInternal> component1() {
        return this.blocksInDeposit;
    }

    public final ItemizedEarningsDetailInternal copy(List<? extends ProviderEarningsInternal> blocksInDeposit) {
        return new ItemizedEarningsDetailInternal(blocksInDeposit);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof ItemizedEarningsDetailInternal) && Intrinsics.areEqual(this.blocksInDeposit, ((ItemizedEarningsDetailInternal) other).blocksInDeposit);
    }

    public final List<ProviderEarningsInternal> getBlocksInDeposit() {
        return this.blocksInDeposit;
    }

    public int hashCode() {
        List<ProviderEarningsInternal> list = this.blocksInDeposit;
        if (list == null) {
            return 0;
        }
        return list.hashCode();
    }

    public String toString() {
        return j$a$$ExternalSyntheticOutline1.m("ItemizedEarningsDetailInternal(blocksInDeposit=", CrashDetailKeys.CLOSED_PARENTHESIS, this.blocksInDeposit);
    }
}

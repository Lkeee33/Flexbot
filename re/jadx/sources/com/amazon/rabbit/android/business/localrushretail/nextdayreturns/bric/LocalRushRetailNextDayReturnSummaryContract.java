package com.amazon.rabbit.android.business.localrushretail.nextdayreturns.bric;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.identity.auth.device.token.j$a$$ExternalSyntheticOutline1;
import com.amazon.rabbit.android.business.localrushretail.nextdayreturns.LocalRushRetailReturnStopData;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LocalRushRetailNextDayReturnSummaryBuilder.kt */
/* JADX INFO: loaded from: classes28.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u0019\u0010\n\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0014\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0012"}, d2 = {"Lcom/amazon/rabbit/android/business/localrushretail/nextdayreturns/bric/LocalRushRetailNextDayReturnSummaryContract;", "", "stopDataList", "", "Lcom/amazon/rabbit/android/business/localrushretail/nextdayreturns/LocalRushRetailReturnStopData;", "<init>", "(Ljava/util/List;)V", "getStopDataList", "()Ljava/util/List;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class LocalRushRetailNextDayReturnSummaryContract {
    public static final int $stable = 8;
    private final List<LocalRushRetailReturnStopData> stopDataList;

    public LocalRushRetailNextDayReturnSummaryContract(List<LocalRushRetailReturnStopData> stopDataList) {
        Intrinsics.checkNotNullParameter(stopDataList, "stopDataList");
        this.stopDataList = stopDataList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ LocalRushRetailNextDayReturnSummaryContract copy$default(LocalRushRetailNextDayReturnSummaryContract localRushRetailNextDayReturnSummaryContract, List list, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            list = localRushRetailNextDayReturnSummaryContract.stopDataList;
        }
        return localRushRetailNextDayReturnSummaryContract.copy(list);
    }

    public final List<LocalRushRetailReturnStopData> component1() {
        return this.stopDataList;
    }

    public final LocalRushRetailNextDayReturnSummaryContract copy(List<LocalRushRetailReturnStopData> stopDataList) {
        Intrinsics.checkNotNullParameter(stopDataList, "stopDataList");
        return new LocalRushRetailNextDayReturnSummaryContract(stopDataList);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof LocalRushRetailNextDayReturnSummaryContract) && Intrinsics.areEqual(this.stopDataList, ((LocalRushRetailNextDayReturnSummaryContract) other).stopDataList);
    }

    public final List<LocalRushRetailReturnStopData> getStopDataList() {
        return this.stopDataList;
    }

    public int hashCode() {
        return this.stopDataList.hashCode();
    }

    public String toString() {
        return j$a$$ExternalSyntheticOutline1.m("LocalRushRetailNextDayReturnSummaryContract(stopDataList=", CrashDetailKeys.CLOSED_PARENTHESIS, this.stopDataList);
    }
}

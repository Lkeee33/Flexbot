package com.amazon.rabbit.android.amxl.onroad.amazonbusinessservices.replenishments.replenishmentresult;

import a.B$$ExternalSyntheticOutline0;
import a.D$$ExternalSyntheticOutline0;
import androidx.compose.runtime.CompositionImpl$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.amxl.onroad.amazonbusinessservices.replenishments.replenishmentschecklist.ReplenishmentsChecklistOutput;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PrepareReplenishmentResultContract.kt */
/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B1\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003HÆ\u0003J\u000f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003HÆ\u0003J9\u0010\u0011\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u00032\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003HÆ\u0001J\u0014\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0015\u001a\u00020\u0016HÖ\u0081\u0004J\n\u0010\u0017\u001a\u00020\u0004HÖ\u0081\u0004R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000b¨\u0006\u0018"}, d2 = {"Lcom/amazon/rabbit/android/amxl/onroad/amazonbusinessservices/replenishments/replenishmentresult/PrepareReplenishmentResultContract;", "", "fulfillmentIds", "", "", "restockResult", "Lcom/amazon/rabbit/android/amxl/onroad/amazonbusinessservices/replenishments/replenishmentschecklist/ReplenishmentsChecklistOutput;", "auditResult", "<init>", "(Ljava/util/List;Ljava/util/List;Ljava/util/List;)V", "getFulfillmentIds", "()Ljava/util/List;", "getRestockResult", "getAuditResult", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "RabbitAMXLOnroad-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class PrepareReplenishmentResultContract {
    private final List<ReplenishmentsChecklistOutput> auditResult;
    private final List<String> fulfillmentIds;
    private final List<ReplenishmentsChecklistOutput> restockResult;

    public PrepareReplenishmentResultContract(List<String> fulfillmentIds, List<ReplenishmentsChecklistOutput> restockResult, List<ReplenishmentsChecklistOutput> auditResult) {
        Intrinsics.checkNotNullParameter(fulfillmentIds, "fulfillmentIds");
        Intrinsics.checkNotNullParameter(restockResult, "restockResult");
        Intrinsics.checkNotNullParameter(auditResult, "auditResult");
        this.fulfillmentIds = fulfillmentIds;
        this.restockResult = restockResult;
        this.auditResult = auditResult;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PrepareReplenishmentResultContract copy$default(PrepareReplenishmentResultContract prepareReplenishmentResultContract, List list, List list2, List list3, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            list = prepareReplenishmentResultContract.fulfillmentIds;
        }
        if ((i2 & 2) != 0) {
            list2 = prepareReplenishmentResultContract.restockResult;
        }
        if ((i2 & 4) != 0) {
            list3 = prepareReplenishmentResultContract.auditResult;
        }
        return prepareReplenishmentResultContract.copy(list, list2, list3);
    }

    public final List<String> component1() {
        return this.fulfillmentIds;
    }

    public final List<ReplenishmentsChecklistOutput> component2() {
        return this.restockResult;
    }

    public final List<ReplenishmentsChecklistOutput> component3() {
        return this.auditResult;
    }

    public final PrepareReplenishmentResultContract copy(List<String> fulfillmentIds, List<ReplenishmentsChecklistOutput> restockResult, List<ReplenishmentsChecklistOutput> auditResult) {
        Intrinsics.checkNotNullParameter(fulfillmentIds, "fulfillmentIds");
        Intrinsics.checkNotNullParameter(restockResult, "restockResult");
        Intrinsics.checkNotNullParameter(auditResult, "auditResult");
        return new PrepareReplenishmentResultContract(fulfillmentIds, restockResult, auditResult);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PrepareReplenishmentResultContract)) {
            return false;
        }
        PrepareReplenishmentResultContract prepareReplenishmentResultContract = (PrepareReplenishmentResultContract) other;
        return Intrinsics.areEqual(this.fulfillmentIds, prepareReplenishmentResultContract.fulfillmentIds) && Intrinsics.areEqual(this.restockResult, prepareReplenishmentResultContract.restockResult) && Intrinsics.areEqual(this.auditResult, prepareReplenishmentResultContract.auditResult);
    }

    public final List<ReplenishmentsChecklistOutput> getAuditResult() {
        return this.auditResult;
    }

    public final List<String> getFulfillmentIds() {
        return this.fulfillmentIds;
    }

    public final List<ReplenishmentsChecklistOutput> getRestockResult() {
        return this.restockResult;
    }

    public int hashCode() {
        return this.auditResult.hashCode() + B$$ExternalSyntheticOutline0.m(this.fulfillmentIds.hashCode() * 31, 31, this.restockResult);
    }

    public String toString() {
        List<String> list = this.fulfillmentIds;
        List<ReplenishmentsChecklistOutput> list2 = this.restockResult;
        return D$$ExternalSyntheticOutline0.m(CompositionImpl$$ExternalSyntheticOutline0.m("PrepareReplenishmentResultContract(fulfillmentIds=", ", restockResult=", ", auditResult=", list, list2), this.auditResult, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}

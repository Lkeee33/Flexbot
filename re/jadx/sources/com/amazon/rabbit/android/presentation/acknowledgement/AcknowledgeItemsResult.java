package com.amazon.rabbit.android.presentation.acknowledgement;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.identity.auth.device.token.j$a$$ExternalSyntheticOutline1;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AcknowledgeItemsContract.kt */
/* JADX INFO: loaded from: classes9.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0014\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÀ\u0003¢\u0006\u0002\b\nJ\u0019\u0010\u000b\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0014\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004J\n\u0010\u0011\u001a\u00020\u0012HÖ\u0081\u0004R\u001a\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/amazon/rabbit/android/presentation/acknowledgement/AcknowledgeItemsResult;", "", "acknowledgedItems", "", "Lcom/amazon/rabbit/android/presentation/acknowledgement/AcknowledgeItemRow;", "<init>", "(Ljava/util/List;)V", "getAcknowledgedItems$app_StandaloneDefaultPermProdRelease", "()Ljava/util/List;", "component1", "component1$app_StandaloneDefaultPermProdRelease", "copy", "equals", "", "other", "hashCode", "", "toString", "", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class AcknowledgeItemsResult {
    public static final int $stable = 8;
    private final List<AcknowledgeItemRow> acknowledgedItems;

    /* JADX WARN: Multi-variable type inference failed */
    public AcknowledgeItemsResult(List<? extends AcknowledgeItemRow> acknowledgedItems) {
        Intrinsics.checkNotNullParameter(acknowledgedItems, "acknowledgedItems");
        this.acknowledgedItems = acknowledgedItems;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ AcknowledgeItemsResult copy$default(AcknowledgeItemsResult acknowledgeItemsResult, List list, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            list = acknowledgeItemsResult.acknowledgedItems;
        }
        return acknowledgeItemsResult.copy(list);
    }

    public final List<AcknowledgeItemRow> component1$app_StandaloneDefaultPermProdRelease() {
        return this.acknowledgedItems;
    }

    public final AcknowledgeItemsResult copy(List<? extends AcknowledgeItemRow> acknowledgedItems) {
        Intrinsics.checkNotNullParameter(acknowledgedItems, "acknowledgedItems");
        return new AcknowledgeItemsResult(acknowledgedItems);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof AcknowledgeItemsResult) && Intrinsics.areEqual(this.acknowledgedItems, ((AcknowledgeItemsResult) other).acknowledgedItems);
    }

    public final List<AcknowledgeItemRow> getAcknowledgedItems$app_StandaloneDefaultPermProdRelease() {
        return this.acknowledgedItems;
    }

    public int hashCode() {
        return this.acknowledgedItems.hashCode();
    }

    public String toString() {
        return j$a$$ExternalSyntheticOutline1.m("AcknowledgeItemsResult(acknowledgedItems=", CrashDetailKeys.CLOSED_PARENTHESIS, this.acknowledgedItems);
    }
}

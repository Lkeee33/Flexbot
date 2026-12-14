package com.amazon.rabbit.android.guidance.retrievependingguidances;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.identity.auth.device.token.j$a$$ExternalSyntheticOutline1;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.instruction.client.kotlin.Content;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RetrievePendingGuidancesTaskHandlerInteractor.kt */
/* JADX INFO: loaded from: classes5.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B5\u0012,\u0010\u0002\u001a(\u0012$\u0012\"\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0004j\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u0006`\u00070\u0003¢\u0006\u0004\b\b\u0010\tJ/\u0010\f\u001a(\u0012$\u0012\"\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0004j\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u0006`\u00070\u0003HÆ\u0003J9\u0010\r\u001a\u00020\u00002.\b\u0002\u0010\u0002\u001a(\u0012$\u0012\"\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0004j\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u0006`\u00070\u0003HÆ\u0001J\u0014\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0011\u001a\u00020\u0012HÖ\u0081\u0004J\n\u0010\u0013\u001a\u00020\u0005HÖ\u0081\u0004R7\u0010\u0002\u001a(\u0012$\u0012\"\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0004j\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u0006`\u00070\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0014"}, d2 = {"Lcom/amazon/rabbit/android/guidance/retrievependingguidances/RetrievePendingGuidancesOutput;", "", "pendingGuidances", "", "Ljava/util/HashMap;", "", "Lcom/amazon/rabbit/instruction/client/kotlin/Content;", "Lkotlin/collections/HashMap;", "<init>", "(Ljava/util/List;)V", "getPendingGuidances", "()Ljava/util/List;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class RetrievePendingGuidancesOutput {
    public static final int $stable = 8;
    private final List<HashMap<String, Content>> pendingGuidances;

    /* JADX WARN: Multi-variable type inference failed */
    public RetrievePendingGuidancesOutput(List<? extends HashMap<String, Content>> pendingGuidances) {
        Intrinsics.checkNotNullParameter(pendingGuidances, "pendingGuidances");
        this.pendingGuidances = pendingGuidances;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ RetrievePendingGuidancesOutput copy$default(RetrievePendingGuidancesOutput retrievePendingGuidancesOutput, List list, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            list = retrievePendingGuidancesOutput.pendingGuidances;
        }
        return retrievePendingGuidancesOutput.copy(list);
    }

    public final List<HashMap<String, Content>> component1() {
        return this.pendingGuidances;
    }

    public final RetrievePendingGuidancesOutput copy(List<? extends HashMap<String, Content>> pendingGuidances) {
        Intrinsics.checkNotNullParameter(pendingGuidances, "pendingGuidances");
        return new RetrievePendingGuidancesOutput(pendingGuidances);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof RetrievePendingGuidancesOutput) && Intrinsics.areEqual(this.pendingGuidances, ((RetrievePendingGuidancesOutput) other).pendingGuidances);
    }

    public final List<HashMap<String, Content>> getPendingGuidances() {
        return this.pendingGuidances;
    }

    public int hashCode() {
        return this.pendingGuidances.hashCode();
    }

    public String toString() {
        return j$a$$ExternalSyntheticOutline1.m("RetrievePendingGuidancesOutput(pendingGuidances=", CrashDetailKeys.CLOSED_PARENTHESIS, this.pendingGuidances);
    }
}

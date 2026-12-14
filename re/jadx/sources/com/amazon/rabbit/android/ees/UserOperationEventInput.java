package com.amazon.rabbit.android.ees;

import a.B$$ExternalSyntheticOutline0;
import androidx.collection.ArraySet$$ExternalSyntheticOutline0;
import androidx.collection.DoubleList$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.android.presentation.LaunchSecureDeliveryWorkflowStateMachineActivity;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: EESEventModel.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BE\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u0006\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u0015\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u0006HÆ\u0003J\u000f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003JO\u0010\u0015\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0014\b\u0002\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u00062\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0014\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019HÖ\u0083\u0004J\n\u0010\u001a\u001a\u00020\u001bHÖ\u0081\u0004J\n\u0010\u001c\u001a\u00020\u0004HÖ\u0081\u0004R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u001d\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u0006¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\fR\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\f¨\u0006\u001d"}, d2 = {"Lcom/amazon/rabbit/android/ees/UserOperationEventInput;", "Lcom/amazon/rabbit/android/ees/EESEventModel;", "fulfillmentIds", "", "", "dependencyMap", "", "scannableId", LaunchSecureDeliveryWorkflowStateMachineActivity.TR_IDS_EXTRA, "<init>", "(Ljava/util/List;Ljava/util/Map;Ljava/util/List;Ljava/util/List;)V", "getFulfillmentIds", "()Ljava/util/List;", "getDependencyMap", "()Ljava/util/Map;", "getScannableId", "getTrIds", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "", "hashCode", "", "toString", "RabbitExecutionEventsService-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class UserOperationEventInput implements EESEventModel {
    private final Map<String, String> dependencyMap;
    private final List<String> fulfillmentIds;
    private final List<String> scannableId;
    private final List<String> trIds;

    public UserOperationEventInput(List<String> fulfillmentIds, Map<String, String> dependencyMap, List<String> scannableId, List<String> trIds) {
        Intrinsics.checkNotNullParameter(fulfillmentIds, "fulfillmentIds");
        Intrinsics.checkNotNullParameter(dependencyMap, "dependencyMap");
        Intrinsics.checkNotNullParameter(scannableId, "scannableId");
        Intrinsics.checkNotNullParameter(trIds, "trIds");
        this.fulfillmentIds = fulfillmentIds;
        this.dependencyMap = dependencyMap;
        this.scannableId = scannableId;
        this.trIds = trIds;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ UserOperationEventInput copy$default(UserOperationEventInput userOperationEventInput, List list, Map map, List list2, List list3, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            list = userOperationEventInput.fulfillmentIds;
        }
        if ((i2 & 2) != 0) {
            map = userOperationEventInput.dependencyMap;
        }
        if ((i2 & 4) != 0) {
            list2 = userOperationEventInput.scannableId;
        }
        if ((i2 & 8) != 0) {
            list3 = userOperationEventInput.trIds;
        }
        return userOperationEventInput.copy(list, map, list2, list3);
    }

    public final List<String> component1() {
        return this.fulfillmentIds;
    }

    public final Map<String, String> component2() {
        return this.dependencyMap;
    }

    public final List<String> component3() {
        return this.scannableId;
    }

    public final List<String> component4() {
        return this.trIds;
    }

    public final UserOperationEventInput copy(List<String> fulfillmentIds, Map<String, String> dependencyMap, List<String> scannableId, List<String> trIds) {
        Intrinsics.checkNotNullParameter(fulfillmentIds, "fulfillmentIds");
        Intrinsics.checkNotNullParameter(dependencyMap, "dependencyMap");
        Intrinsics.checkNotNullParameter(scannableId, "scannableId");
        Intrinsics.checkNotNullParameter(trIds, "trIds");
        return new UserOperationEventInput(fulfillmentIds, dependencyMap, scannableId, trIds);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UserOperationEventInput)) {
            return false;
        }
        UserOperationEventInput userOperationEventInput = (UserOperationEventInput) other;
        return Intrinsics.areEqual(this.fulfillmentIds, userOperationEventInput.fulfillmentIds) && Intrinsics.areEqual(this.dependencyMap, userOperationEventInput.dependencyMap) && Intrinsics.areEqual(this.scannableId, userOperationEventInput.scannableId) && Intrinsics.areEqual(this.trIds, userOperationEventInput.trIds);
    }

    public final Map<String, String> getDependencyMap() {
        return this.dependencyMap;
    }

    public final List<String> getFulfillmentIds() {
        return this.fulfillmentIds;
    }

    public final List<String> getScannableId() {
        return this.scannableId;
    }

    public final List<String> getTrIds() {
        return this.trIds;
    }

    public int hashCode() {
        return this.trIds.hashCode() + B$$ExternalSyntheticOutline0.m(DoubleList$$ExternalSyntheticOutline0.m(this.dependencyMap, this.fulfillmentIds.hashCode() * 31, 31), 31, this.scannableId);
    }

    public String toString() {
        List<String> list = this.fulfillmentIds;
        Map<String, String> map = this.dependencyMap;
        List<String> list2 = this.scannableId;
        List<String> list3 = this.trIds;
        StringBuilder sb = new StringBuilder("UserOperationEventInput(fulfillmentIds=");
        sb.append(list);
        sb.append(", dependencyMap=");
        sb.append(map);
        sb.append(", scannableId=");
        return ArraySet$$ExternalSyntheticOutline0.m(sb, list2, ", trIds=", list3, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}

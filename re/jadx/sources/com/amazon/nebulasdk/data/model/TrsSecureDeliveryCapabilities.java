package com.amazon.nebulasdk.data.model;

import androidx.appcompat.view.menu.CascadingMenuPopup$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.android.presentation.LaunchSecureDeliveryWorkflowStateMachineActivity;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TrsSecureDeliveryCapabilities.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u000e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u0011\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J-\u0010\r\u001a\u00020\u00002\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0001J\u0014\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0011\u001a\u00020\u0012HÖ\u0081\u0004J\n\u0010\u0013\u001a\u00020\u0004HÖ\u0081\u0004R\u0019\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0019\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\t¨\u0006\u0014"}, d2 = {"Lcom/amazon/nebulasdk/data/model/TrsSecureDeliveryCapabilities;", "", LaunchSecureDeliveryWorkflowStateMachineActivity.TR_IDS_EXTRA, "", "", "secureDeliveryCapabilities", "<init>", "(Ljava/util/List;Ljava/util/List;)V", "getTrIds", "()Ljava/util/List;", "getSecureDeliveryCapabilities", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "NebulaSDKApi_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class TrsSecureDeliveryCapabilities {
    private final List<String> secureDeliveryCapabilities;
    private final List<String> trIds;

    public TrsSecureDeliveryCapabilities(List<String> list, List<String> list2) {
        this.trIds = list;
        this.secureDeliveryCapabilities = list2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ TrsSecureDeliveryCapabilities copy$default(TrsSecureDeliveryCapabilities trsSecureDeliveryCapabilities, List list, List list2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            list = trsSecureDeliveryCapabilities.trIds;
        }
        if ((i2 & 2) != 0) {
            list2 = trsSecureDeliveryCapabilities.secureDeliveryCapabilities;
        }
        return trsSecureDeliveryCapabilities.copy(list, list2);
    }

    public final List<String> component1() {
        return this.trIds;
    }

    public final List<String> component2() {
        return this.secureDeliveryCapabilities;
    }

    public final TrsSecureDeliveryCapabilities copy(List<String> trIds, List<String> secureDeliveryCapabilities) {
        return new TrsSecureDeliveryCapabilities(trIds, secureDeliveryCapabilities);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TrsSecureDeliveryCapabilities)) {
            return false;
        }
        TrsSecureDeliveryCapabilities trsSecureDeliveryCapabilities = (TrsSecureDeliveryCapabilities) other;
        return Intrinsics.areEqual(this.trIds, trsSecureDeliveryCapabilities.trIds) && Intrinsics.areEqual(this.secureDeliveryCapabilities, trsSecureDeliveryCapabilities.secureDeliveryCapabilities);
    }

    public final List<String> getSecureDeliveryCapabilities() {
        return this.secureDeliveryCapabilities;
    }

    public final List<String> getTrIds() {
        return this.trIds;
    }

    public int hashCode() {
        List<String> list = this.trIds;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        List<String> list2 = this.secureDeliveryCapabilities;
        return iHashCode + (list2 != null ? list2.hashCode() : 0);
    }

    public String toString() {
        return CascadingMenuPopup$$ExternalSyntheticOutline0.m("TrsSecureDeliveryCapabilities(trIds=", ", secureDeliveryCapabilities=", CrashDetailKeys.CLOSED_PARENTHESIS, this.trIds, this.secureDeliveryCapabilities);
    }
}

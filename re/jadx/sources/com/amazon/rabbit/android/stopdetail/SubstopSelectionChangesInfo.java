package com.amazon.rabbit.android.stopdetail;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PresentStopDetailContract.kt */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J)\u0010\r\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0014\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0011\u001a\u00020\u0012HÖ\u0081\u0004J\n\u0010\u0013\u001a\u00020\u0004HÖ\u0081\u0004R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\t¨\u0006\u0014"}, d2 = {"Lcom/amazon/rabbit/android/stopdetail/SubstopSelectionChangesInfo;", "", "selectedSubstopIds", "", "", "enabledSubstopIds", "<init>", "(Ljava/util/Set;Ljava/util/Set;)V", "getSelectedSubstopIds", "()Ljava/util/Set;", "getEnabledSubstopIds", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "LastHundredYardsStopDetailAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class SubstopSelectionChangesInfo {
    private final Set<String> enabledSubstopIds;
    private final Set<String> selectedSubstopIds;

    public SubstopSelectionChangesInfo(Set<String> selectedSubstopIds, Set<String> enabledSubstopIds) {
        Intrinsics.checkNotNullParameter(selectedSubstopIds, "selectedSubstopIds");
        Intrinsics.checkNotNullParameter(enabledSubstopIds, "enabledSubstopIds");
        this.selectedSubstopIds = selectedSubstopIds;
        this.enabledSubstopIds = enabledSubstopIds;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ SubstopSelectionChangesInfo copy$default(SubstopSelectionChangesInfo substopSelectionChangesInfo, Set set, Set set2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            set = substopSelectionChangesInfo.selectedSubstopIds;
        }
        if ((i2 & 2) != 0) {
            set2 = substopSelectionChangesInfo.enabledSubstopIds;
        }
        return substopSelectionChangesInfo.copy(set, set2);
    }

    public final Set<String> component1() {
        return this.selectedSubstopIds;
    }

    public final Set<String> component2() {
        return this.enabledSubstopIds;
    }

    public final SubstopSelectionChangesInfo copy(Set<String> selectedSubstopIds, Set<String> enabledSubstopIds) {
        Intrinsics.checkNotNullParameter(selectedSubstopIds, "selectedSubstopIds");
        Intrinsics.checkNotNullParameter(enabledSubstopIds, "enabledSubstopIds");
        return new SubstopSelectionChangesInfo(selectedSubstopIds, enabledSubstopIds);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SubstopSelectionChangesInfo)) {
            return false;
        }
        SubstopSelectionChangesInfo substopSelectionChangesInfo = (SubstopSelectionChangesInfo) other;
        return Intrinsics.areEqual(this.selectedSubstopIds, substopSelectionChangesInfo.selectedSubstopIds) && Intrinsics.areEqual(this.enabledSubstopIds, substopSelectionChangesInfo.enabledSubstopIds);
    }

    public final Set<String> getEnabledSubstopIds() {
        return this.enabledSubstopIds;
    }

    public final Set<String> getSelectedSubstopIds() {
        return this.selectedSubstopIds;
    }

    public int hashCode() {
        return this.enabledSubstopIds.hashCode() + (this.selectedSubstopIds.hashCode() * 31);
    }

    public String toString() {
        return "SubstopSelectionChangesInfo(selectedSubstopIds=" + this.selectedSubstopIds + ", enabledSubstopIds=" + this.enabledSubstopIds + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}

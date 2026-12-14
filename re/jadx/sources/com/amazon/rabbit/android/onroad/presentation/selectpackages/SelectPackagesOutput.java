package com.amazon.rabbit.android.onroad.presentation.selectpackages;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SelectPackagesContract.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u0011\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\fJ,\u0010\u0010\u001a\u00020\u00002\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006HÆ\u0001¢\u0006\u0002\u0010\u0011J\u0014\u0010\u0012\u001a\u00020\u00062\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0014\u001a\u00020\u0015HÖ\u0081\u0004J\n\u0010\u0016\u001a\u00020\u0004HÖ\u0081\u0004R\u0019\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0015\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\n\n\u0002\u0010\r\u001a\u0004\b\u000b\u0010\f¨\u0006\u0017"}, d2 = {"Lcom/amazon/rabbit/android/onroad/presentation/selectpackages/SelectPackagesOutput;", "", "selectedIds", "", "", "shouldCallSDS", "", "<init>", "(Ljava/util/Set;Ljava/lang/Boolean;)V", "getSelectedIds", "()Ljava/util/Set;", "getShouldCallSDS", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "component1", "component2", "copy", "(Ljava/util/Set;Ljava/lang/Boolean;)Lcom/amazon/rabbit/android/onroad/presentation/selectpackages/SelectPackagesOutput;", "equals", "other", "hashCode", "", "toString", "RabbitAndroidOnRoad_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class SelectPackagesOutput {
    private final Set<String> selectedIds;
    private final Boolean shouldCallSDS;

    /* JADX WARN: Multi-variable type inference failed */
    public SelectPackagesOutput() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    public SelectPackagesOutput(Set<String> set, Boolean bool) {
        this.selectedIds = set;
        this.shouldCallSDS = bool;
    }

    public /* synthetic */ SelectPackagesOutput(Set set, Boolean bool, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : set, (i2 & 2) != 0 ? null : bool);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ SelectPackagesOutput copy$default(SelectPackagesOutput selectPackagesOutput, Set set, Boolean bool, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            set = selectPackagesOutput.selectedIds;
        }
        if ((i2 & 2) != 0) {
            bool = selectPackagesOutput.shouldCallSDS;
        }
        return selectPackagesOutput.copy(set, bool);
    }

    public final Set<String> component1() {
        return this.selectedIds;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Boolean getShouldCallSDS() {
        return this.shouldCallSDS;
    }

    public final SelectPackagesOutput copy(Set<String> selectedIds, Boolean shouldCallSDS) {
        return new SelectPackagesOutput(selectedIds, shouldCallSDS);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SelectPackagesOutput)) {
            return false;
        }
        SelectPackagesOutput selectPackagesOutput = (SelectPackagesOutput) other;
        return Intrinsics.areEqual(this.selectedIds, selectPackagesOutput.selectedIds) && Intrinsics.areEqual(this.shouldCallSDS, selectPackagesOutput.shouldCallSDS);
    }

    public final Set<String> getSelectedIds() {
        return this.selectedIds;
    }

    public final Boolean getShouldCallSDS() {
        return this.shouldCallSDS;
    }

    public int hashCode() {
        Set<String> set = this.selectedIds;
        int iHashCode = (set == null ? 0 : set.hashCode()) * 31;
        Boolean bool = this.shouldCallSDS;
        return iHashCode + (bool != null ? bool.hashCode() : 0);
    }

    public String toString() {
        return "SelectPackagesOutput(selectedIds=" + this.selectedIds + ", shouldCallSDS=" + this.shouldCallSDS + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}

package com.amazon.rabbit.android.stopdetail.handler;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SubstopSelectionsHelper.kt */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0006HÆ\u0003J#\u0010\u000e\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00062\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0011\u001a\u00020\u0012HÖ\u0081\u0004J\n\u0010\u0013\u001a\u00020\u0004HÖ\u0081\u0004R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u000b¨\u0006\u0014"}, d2 = {"Lcom/amazon/rabbit/android/stopdetail/handler/SubstopSelections;", "", "selectedSubstopIds", "", "", "isImplicitlySelected", "", "<init>", "(Ljava/util/Set;Z)V", "getSelectedSubstopIds", "()Ljava/util/Set;", "()Z", "component1", "component2", "copy", "equals", "other", "hashCode", "", "toString", "LastHundredYardsStopDetailAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class SubstopSelections {
    private final boolean isImplicitlySelected;
    private final Set<String> selectedSubstopIds;

    public SubstopSelections(Set<String> selectedSubstopIds, boolean z2) {
        Intrinsics.checkNotNullParameter(selectedSubstopIds, "selectedSubstopIds");
        this.selectedSubstopIds = selectedSubstopIds;
        this.isImplicitlySelected = z2;
    }

    public /* synthetic */ SubstopSelections(Set set, boolean z2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(set, (i2 & 2) != 0 ? false : z2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ SubstopSelections copy$default(SubstopSelections substopSelections, Set set, boolean z2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            set = substopSelections.selectedSubstopIds;
        }
        if ((i2 & 2) != 0) {
            z2 = substopSelections.isImplicitlySelected;
        }
        return substopSelections.copy(set, z2);
    }

    public final Set<String> component1() {
        return this.selectedSubstopIds;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getIsImplicitlySelected() {
        return this.isImplicitlySelected;
    }

    public final SubstopSelections copy(Set<String> selectedSubstopIds, boolean isImplicitlySelected) {
        Intrinsics.checkNotNullParameter(selectedSubstopIds, "selectedSubstopIds");
        return new SubstopSelections(selectedSubstopIds, isImplicitlySelected);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SubstopSelections)) {
            return false;
        }
        SubstopSelections substopSelections = (SubstopSelections) other;
        return Intrinsics.areEqual(this.selectedSubstopIds, substopSelections.selectedSubstopIds) && this.isImplicitlySelected == substopSelections.isImplicitlySelected;
    }

    public final Set<String> getSelectedSubstopIds() {
        return this.selectedSubstopIds;
    }

    public int hashCode() {
        return Boolean.hashCode(this.isImplicitlySelected) + (this.selectedSubstopIds.hashCode() * 31);
    }

    public final boolean isImplicitlySelected() {
        return this.isImplicitlySelected;
    }

    public String toString() {
        return "SubstopSelections(selectedSubstopIds=" + this.selectedSubstopIds + ", isImplicitlySelected=" + this.isImplicitlySelected + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}

package com.amazon.rabbit.android.stopdetail;

import androidx.appcompat.app.AppCompatDelegateImpl$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.android.onroad.core.notes.LocationNoteDetailsViewState;
import com.amazon.treeadapter.TreeNodeValue;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PresentStopDetailViewState.kt */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0002\b\u0080\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u0010\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u0012H\u0016J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0007HÆ\u0003J'\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0014\u0010\u0017\u001a\u00020\u00072\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0083\u0004J\n\u0010\u0018\u001a\u00020\u0019HÖ\u0081\u0004J\n\u0010\u001a\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001b"}, d2 = {"Lcom/amazon/rabbit/android/stopdetail/LocationNotesRow;", "Lcom/amazon/treeadapter/TreeNodeValue;", "stopId", "", "notesViewState", "Lcom/amazon/rabbit/android/onroad/core/notes/LocationNoteDetailsViewState;", "notesExpanded", "", "<init>", "(Ljava/lang/String;Lcom/amazon/rabbit/android/onroad/core/notes/LocationNoteDetailsViewState;Z)V", "getStopId", "()Ljava/lang/String;", "getNotesViewState", "()Lcom/amazon/rabbit/android/onroad/core/notes/LocationNoteDetailsViewState;", "getNotesExpanded", "()Z", "isSameItemAs", "other", "", "component1", "component2", "component3", "copy", "equals", "hashCode", "", "toString", "LastHundredYardsStopDetailAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class LocationNotesRow implements TreeNodeValue {
    private final boolean notesExpanded;
    private final LocationNoteDetailsViewState notesViewState;
    private final String stopId;

    public LocationNotesRow(String stopId, LocationNoteDetailsViewState notesViewState, boolean z2) {
        Intrinsics.checkNotNullParameter(stopId, "stopId");
        Intrinsics.checkNotNullParameter(notesViewState, "notesViewState");
        this.stopId = stopId;
        this.notesViewState = notesViewState;
        this.notesExpanded = z2;
    }

    public static /* synthetic */ LocationNotesRow copy$default(LocationNotesRow locationNotesRow, String str, LocationNoteDetailsViewState locationNoteDetailsViewState, boolean z2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = locationNotesRow.stopId;
        }
        if ((i2 & 2) != 0) {
            locationNoteDetailsViewState = locationNotesRow.notesViewState;
        }
        if ((i2 & 4) != 0) {
            z2 = locationNotesRow.notesExpanded;
        }
        return locationNotesRow.copy(str, locationNoteDetailsViewState, z2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getStopId() {
        return this.stopId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final LocationNoteDetailsViewState getNotesViewState() {
        return this.notesViewState;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getNotesExpanded() {
        return this.notesExpanded;
    }

    public final LocationNotesRow copy(String stopId, LocationNoteDetailsViewState notesViewState, boolean notesExpanded) {
        Intrinsics.checkNotNullParameter(stopId, "stopId");
        Intrinsics.checkNotNullParameter(notesViewState, "notesViewState");
        return new LocationNotesRow(stopId, notesViewState, notesExpanded);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LocationNotesRow)) {
            return false;
        }
        LocationNotesRow locationNotesRow = (LocationNotesRow) other;
        return Intrinsics.areEqual(this.stopId, locationNotesRow.stopId) && Intrinsics.areEqual(this.notesViewState, locationNotesRow.notesViewState) && this.notesExpanded == locationNotesRow.notesExpanded;
    }

    public final boolean getNotesExpanded() {
        return this.notesExpanded;
    }

    public final LocationNoteDetailsViewState getNotesViewState() {
        return this.notesViewState;
    }

    public final String getStopId() {
        return this.stopId;
    }

    public int hashCode() {
        return Boolean.hashCode(this.notesExpanded) + ((this.notesViewState.hashCode() + (this.stopId.hashCode() * 31)) * 31);
    }

    @Override // com.amazon.treeadapter.TreeNodeValue
    public boolean isSameItemAs(Object other) {
        Intrinsics.checkNotNullParameter(other, "other");
        return (other instanceof LocationNotesRow) && Intrinsics.areEqual(this.stopId, ((LocationNotesRow) other).stopId);
    }

    public String toString() {
        String str = this.stopId;
        LocationNoteDetailsViewState locationNoteDetailsViewState = this.notesViewState;
        boolean z2 = this.notesExpanded;
        StringBuilder sb = new StringBuilder("LocationNotesRow(stopId=");
        sb.append(str);
        sb.append(", notesViewState=");
        sb.append(locationNoteDetailsViewState);
        sb.append(", notesExpanded=");
        return AppCompatDelegateImpl$$ExternalSyntheticOutline0.m(sb, z2, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}

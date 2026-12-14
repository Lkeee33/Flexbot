package com.amazon.rabbit.android.stopdetail;

import a.G$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.data.deg.PlaceEnrichmentDaoImpl;
import com.amazon.rabbit.android.lasthundredyards.models.notes.StructuredNote;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.treeadapter.TreeNodeValue;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PresentStopDetailViewState.kt */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0002\b\u0080\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011H\u0016J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J'\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u0016\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011HÖ\u0083\u0004J\n\u0010\u0017\u001a\u00020\u0018HÖ\u0081\u0004J\n\u0010\u0019\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006\u001a"}, d2 = {"Lcom/amazon/rabbit/android/stopdetail/DropPointRow;", "Lcom/amazon/treeadapter/TreeNodeValue;", "title", "", PlaceEnrichmentDaoImpl.COL_PLACE_NOTES, "Lcom/amazon/rabbit/android/lasthundredyards/models/notes/StructuredNote;", "hostScreenTag", "<init>", "(Ljava/lang/String;Lcom/amazon/rabbit/android/lasthundredyards/models/notes/StructuredNote;Ljava/lang/String;)V", "getTitle", "()Ljava/lang/String;", "getNotes", "()Lcom/amazon/rabbit/android/lasthundredyards/models/notes/StructuredNote;", "getHostScreenTag", "isSameItemAs", "", "other", "", "component1", "component2", "component3", "copy", "equals", "hashCode", "", "toString", "LastHundredYardsStopDetailAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class DropPointRow implements TreeNodeValue {
    private final String hostScreenTag;
    private final StructuredNote notes;
    private final String title;

    public DropPointRow(String title, StructuredNote notes, String hostScreenTag) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(notes, "notes");
        Intrinsics.checkNotNullParameter(hostScreenTag, "hostScreenTag");
        this.title = title;
        this.notes = notes;
        this.hostScreenTag = hostScreenTag;
    }

    public static /* synthetic */ DropPointRow copy$default(DropPointRow dropPointRow, String str, StructuredNote structuredNote, String str2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = dropPointRow.title;
        }
        if ((i2 & 2) != 0) {
            structuredNote = dropPointRow.notes;
        }
        if ((i2 & 4) != 0) {
            str2 = dropPointRow.hostScreenTag;
        }
        return dropPointRow.copy(str, structuredNote, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final StructuredNote getNotes() {
        return this.notes;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getHostScreenTag() {
        return this.hostScreenTag;
    }

    public final DropPointRow copy(String title, StructuredNote notes, String hostScreenTag) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(notes, "notes");
        Intrinsics.checkNotNullParameter(hostScreenTag, "hostScreenTag");
        return new DropPointRow(title, notes, hostScreenTag);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DropPointRow)) {
            return false;
        }
        DropPointRow dropPointRow = (DropPointRow) other;
        return Intrinsics.areEqual(this.title, dropPointRow.title) && Intrinsics.areEqual(this.notes, dropPointRow.notes) && Intrinsics.areEqual(this.hostScreenTag, dropPointRow.hostScreenTag);
    }

    public final String getHostScreenTag() {
        return this.hostScreenTag;
    }

    public final StructuredNote getNotes() {
        return this.notes;
    }

    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        return this.hostScreenTag.hashCode() + ((this.notes.hashCode() + (this.title.hashCode() * 31)) * 31);
    }

    @Override // com.amazon.treeadapter.TreeNodeValue
    public boolean isSameItemAs(Object other) {
        Intrinsics.checkNotNullParameter(other, "other");
        return other instanceof DropPointRow;
    }

    public String toString() {
        String str = this.title;
        StructuredNote structuredNote = this.notes;
        String str2 = this.hostScreenTag;
        StringBuilder sb = new StringBuilder("DropPointRow(title=");
        sb.append(str);
        sb.append(", notes=");
        sb.append(structuredNote);
        sb.append(", hostScreenTag=");
        return G$$ExternalSyntheticOutline0.m(sb, str2, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}

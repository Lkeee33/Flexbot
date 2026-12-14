package com.amazon.rabbit.android.lasthundredyards.shared.notes.ui;

import com.amazon.rabbit.android.lasthundredyards.models.notes.StructuredNote;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: NotesInfoRow.kt */
/* JADX INFO: loaded from: classes28.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001f\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0012\u001a\u00020\u0013HÖ\u0081\u0004J\n\u0010\u0014\u001a\u00020\u0003HÖ\u0081\u0004R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/amazon/rabbit/android/lasthundredyards/shared/notes/ui/DropPointHeaderRow;", "", "title", "", "note", "Lcom/amazon/rabbit/android/lasthundredyards/models/notes/StructuredNote;", "<init>", "(Ljava/lang/String;Lcom/amazon/rabbit/android/lasthundredyards/models/notes/StructuredNote;)V", "getTitle", "()Ljava/lang/String;", "getNote", "()Lcom/amazon/rabbit/android/lasthundredyards/models/notes/StructuredNote;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "LastHundredYardsAndroid-Shared_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class DropPointHeaderRow {
    private final StructuredNote note;
    private final String title;

    public DropPointHeaderRow(String str, StructuredNote note) {
        Intrinsics.checkNotNullParameter(note, "note");
        this.title = str;
        this.note = note;
    }

    public static /* synthetic */ DropPointHeaderRow copy$default(DropPointHeaderRow dropPointHeaderRow, String str, StructuredNote structuredNote, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = dropPointHeaderRow.title;
        }
        if ((i2 & 2) != 0) {
            structuredNote = dropPointHeaderRow.note;
        }
        return dropPointHeaderRow.copy(str, structuredNote);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final StructuredNote getNote() {
        return this.note;
    }

    public final DropPointHeaderRow copy(String title, StructuredNote note) {
        Intrinsics.checkNotNullParameter(note, "note");
        return new DropPointHeaderRow(title, note);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DropPointHeaderRow)) {
            return false;
        }
        DropPointHeaderRow dropPointHeaderRow = (DropPointHeaderRow) other;
        return Intrinsics.areEqual(this.title, dropPointHeaderRow.title) && Intrinsics.areEqual(this.note, dropPointHeaderRow.note);
    }

    public final StructuredNote getNote() {
        return this.note;
    }

    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        String str = this.title;
        return this.note.hashCode() + ((str == null ? 0 : str.hashCode()) * 31);
    }

    public String toString() {
        return "DropPointHeaderRow(title=" + this.title + ", note=" + this.note + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}

package com.amazon.rabbit.android.lasthundredyards.models.notes;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.lasthundredyards.models.AccessInfo;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: StructuredNote.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0012\u001a\u00020\u0013HÖ\u0081\u0004J\n\u0010\u0014\u001a\u00020\u0015HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/amazon/rabbit/android/lasthundredyards/models/notes/NoteAccessInfo;", "", "locationAccessInfo", "Lcom/amazon/rabbit/lasthundredyards/models/AccessInfo;", "notesLevel", "Lcom/amazon/rabbit/android/lasthundredyards/models/notes/NotesLevel;", "<init>", "(Lcom/amazon/rabbit/lasthundredyards/models/AccessInfo;Lcom/amazon/rabbit/android/lasthundredyards/models/notes/NotesLevel;)V", "getLocationAccessInfo", "()Lcom/amazon/rabbit/lasthundredyards/models/AccessInfo;", "getNotesLevel", "()Lcom/amazon/rabbit/android/lasthundredyards/models/notes/NotesLevel;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "LastHundredYardsAndroid-Shared_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class NoteAccessInfo {
    private final AccessInfo locationAccessInfo;
    private final NotesLevel notesLevel;

    /* JADX WARN: Multi-variable type inference failed */
    public NoteAccessInfo() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    public NoteAccessInfo(AccessInfo locationAccessInfo, NotesLevel notesLevel) {
        Intrinsics.checkNotNullParameter(locationAccessInfo, "locationAccessInfo");
        Intrinsics.checkNotNullParameter(notesLevel, "notesLevel");
        this.locationAccessInfo = locationAccessInfo;
        this.notesLevel = notesLevel;
    }

    public /* synthetic */ NoteAccessInfo(AccessInfo accessInfo, NotesLevel notesLevel, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? new AccessInfo(CollectionsKt__CollectionsKt.emptyList(), false) : accessInfo, (i2 & 2) != 0 ? NotesLevel.Other.INSTANCE : notesLevel);
    }

    public static /* synthetic */ NoteAccessInfo copy$default(NoteAccessInfo noteAccessInfo, AccessInfo accessInfo, NotesLevel notesLevel, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            accessInfo = noteAccessInfo.locationAccessInfo;
        }
        if ((i2 & 2) != 0) {
            notesLevel = noteAccessInfo.notesLevel;
        }
        return noteAccessInfo.copy(accessInfo, notesLevel);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final AccessInfo getLocationAccessInfo() {
        return this.locationAccessInfo;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final NotesLevel getNotesLevel() {
        return this.notesLevel;
    }

    public final NoteAccessInfo copy(AccessInfo locationAccessInfo, NotesLevel notesLevel) {
        Intrinsics.checkNotNullParameter(locationAccessInfo, "locationAccessInfo");
        Intrinsics.checkNotNullParameter(notesLevel, "notesLevel");
        return new NoteAccessInfo(locationAccessInfo, notesLevel);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof NoteAccessInfo)) {
            return false;
        }
        NoteAccessInfo noteAccessInfo = (NoteAccessInfo) other;
        return Intrinsics.areEqual(this.locationAccessInfo, noteAccessInfo.locationAccessInfo) && Intrinsics.areEqual(this.notesLevel, noteAccessInfo.notesLevel);
    }

    public final AccessInfo getLocationAccessInfo() {
        return this.locationAccessInfo;
    }

    public final NotesLevel getNotesLevel() {
        return this.notesLevel;
    }

    public int hashCode() {
        return this.notesLevel.hashCode() + (this.locationAccessInfo.hashCode() * 31);
    }

    public String toString() {
        return "NoteAccessInfo(locationAccessInfo=" + this.locationAccessInfo + ", notesLevel=" + this.notesLevel + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}

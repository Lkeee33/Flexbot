package com.amazon.rabbit.android.lasthundredyards.models.notes;

import a.G$$ExternalSyntheticOutline0;
import a.c$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: StructuredNote.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0005HÆ\u0003J)\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0014\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0015\u001a\u00020\u0016HÖ\u0081\u0004J\n\u0010\u0017\u001a\u00020\u0005HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\f¨\u0006\u0018"}, d2 = {"Lcom/amazon/rabbit/android/lasthundredyards/models/notes/UnstructuredNote;", "", "type", "Lcom/amazon/rabbit/android/lasthundredyards/models/notes/UnstructuredNoteType;", "content", "", "translatedContent", "<init>", "(Lcom/amazon/rabbit/android/lasthundredyards/models/notes/UnstructuredNoteType;Ljava/lang/String;Ljava/lang/String;)V", "getType", "()Lcom/amazon/rabbit/android/lasthundredyards/models/notes/UnstructuredNoteType;", "getContent", "()Ljava/lang/String;", "getTranslatedContent", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "LastHundredYardsAndroid-Shared_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class UnstructuredNote {
    private final String content;
    private final String translatedContent;
    private final UnstructuredNoteType type;

    public UnstructuredNote(UnstructuredNoteType type, String content, String str) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(content, "content");
        this.type = type;
        this.content = content;
        this.translatedContent = str;
    }

    public /* synthetic */ UnstructuredNote(UnstructuredNoteType unstructuredNoteType, String str, String str2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(unstructuredNoteType, str, (i2 & 4) != 0 ? null : str2);
    }

    public static /* synthetic */ UnstructuredNote copy$default(UnstructuredNote unstructuredNote, UnstructuredNoteType unstructuredNoteType, String str, String str2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            unstructuredNoteType = unstructuredNote.type;
        }
        if ((i2 & 2) != 0) {
            str = unstructuredNote.content;
        }
        if ((i2 & 4) != 0) {
            str2 = unstructuredNote.translatedContent;
        }
        return unstructuredNote.copy(unstructuredNoteType, str, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final UnstructuredNoteType getType() {
        return this.type;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getContent() {
        return this.content;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getTranslatedContent() {
        return this.translatedContent;
    }

    public final UnstructuredNote copy(UnstructuredNoteType type, String content, String translatedContent) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(content, "content");
        return new UnstructuredNote(type, content, translatedContent);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UnstructuredNote)) {
            return false;
        }
        UnstructuredNote unstructuredNote = (UnstructuredNote) other;
        return this.type == unstructuredNote.type && Intrinsics.areEqual(this.content, unstructuredNote.content) && Intrinsics.areEqual(this.translatedContent, unstructuredNote.translatedContent);
    }

    public final String getContent() {
        return this.content;
    }

    public final String getTranslatedContent() {
        return this.translatedContent;
    }

    public final UnstructuredNoteType getType() {
        return this.type;
    }

    public int hashCode() {
        int iM = c$$ExternalSyntheticOutline0.m(this.type.hashCode() * 31, 31, this.content);
        String str = this.translatedContent;
        return iM + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        UnstructuredNoteType unstructuredNoteType = this.type;
        String str = this.content;
        String str2 = this.translatedContent;
        StringBuilder sb = new StringBuilder("UnstructuredNote(type=");
        sb.append(unstructuredNoteType);
        sb.append(", content=");
        sb.append(str);
        sb.append(", translatedContent=");
        return G$$ExternalSyntheticOutline0.m(sb, str2, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}

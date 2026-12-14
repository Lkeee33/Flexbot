package com.amazon.maps.engagement.widget.annotation;

import kotlin.Metadata;
import kotlin.collections.ArrayDeque;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AnnotationEditHistoryManager.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0006J\b\u0010\u000b\u001a\u0004\u0018\u00010\u0006J\b\u0010\f\u001a\u0004\u0018\u00010\u0006J\b\u0010\r\u001a\u00020\tH\u0002J\u0006\u0010\u000e\u001a\u00020\u000fJ\u0006\u0010\u0010\u001a\u00020\u000fJ\u0006\u0010\u0011\u001a\u00020\u0012J\u0006\u0010\u0013\u001a\u00020\u0012J\u0006\u0010\u0014\u001a\u00020\tR\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0015"}, d2 = {"Lcom/amazon/maps/engagement/widget/annotation/AnnotationEditHistoryManager;", "", "<init>", "()V", "editHistory", "Lkotlin/collections/ArrayDeque;", "Lcom/amazon/maps/engagement/widget/annotation/Edit;", "redoHistory", "addEdit", "", "edit", "popLastEdit", "popLastRedo", "clearRedoHistory", "canUndo", "", "canRedo", "getEditCount", "", "getRedoCount", "clearAllHistory", "MapsEngagementAndroidSDK_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class AnnotationEditHistoryManager {
    private ArrayDeque<Edit> editHistory = new ArrayDeque<>();
    private ArrayDeque<Edit> redoHistory = new ArrayDeque<>();

    private final void clearRedoHistory() {
        this.redoHistory.clear();
    }

    public final void addEdit(Edit edit) {
        Intrinsics.checkNotNullParameter(edit, "edit");
        clearRedoHistory();
        this.editHistory.addLast(edit);
    }

    public final boolean canRedo() {
        return !this.redoHistory.isEmpty();
    }

    public final boolean canUndo() {
        return !this.editHistory.isEmpty();
    }

    public final void clearAllHistory() {
        this.editHistory.clear();
        this.redoHistory.clear();
    }

    public final int getEditCount() {
        return this.editHistory.size();
    }

    public final int getRedoCount() {
        return this.redoHistory.size();
    }

    public final Edit popLastEdit() {
        Edit editRemoveLastOrNull = this.editHistory.removeLastOrNull();
        if (editRemoveLastOrNull != null) {
            this.redoHistory.addLast(editRemoveLastOrNull);
        }
        return editRemoveLastOrNull;
    }

    public final Edit popLastRedo() {
        Edit editRemoveLastOrNull = this.redoHistory.removeLastOrNull();
        if (editRemoveLastOrNull != null) {
            this.editHistory.addLast(editRemoveLastOrNull);
        }
        return editRemoveLastOrNull;
    }
}

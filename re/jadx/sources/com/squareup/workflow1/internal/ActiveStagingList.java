package com.squareup.workflow1.internal;

import androidx.exifinterface.media.ExifInterface;
import com.squareup.workflow1.internal.InlineLinkedList.InlineListNode;
import kotlin.Metadata;

/* JADX INFO: compiled from: ActiveStagingList.kt */
/* JADX INFO: loaded from: classes19.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0000\u0018\u0000*\u000e\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u00028\u00000\u00012\u00020\u0003B\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/squareup/workflow1/internal/ActiveStagingList;", "Lcom/squareup/workflow1/internal/InlineLinkedList$InlineListNode;", ExifInterface.GPS_DIRECTION_TRUE, "", "<init>", "()V", "wf1-workflow-runtime"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class ActiveStagingList<T extends InlineLinkedList.InlineListNode<T>> {
    public InlineLinkedList<T> active = new InlineLinkedList<>();
    public InlineLinkedList<T> staging = new InlineLinkedList<>();
}

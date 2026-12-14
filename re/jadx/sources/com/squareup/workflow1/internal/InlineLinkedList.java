package com.squareup.workflow1.internal;

import androidx.exifinterface.media.ExifInterface;
import com.squareup.workflow1.internal.InlineLinkedList.InlineListNode;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: InlineLinkedList.kt */
/* JADX INFO: loaded from: classes19.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0004\b\u0000\u0018\u0000*\u000e\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u00028\u00000\u00012\u00020\u0003:\u0001\u0006B\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0007"}, d2 = {"Lcom/squareup/workflow1/internal/InlineLinkedList;", "Lcom/squareup/workflow1/internal/InlineLinkedList$InlineListNode;", ExifInterface.GPS_DIRECTION_TRUE, "", "<init>", "()V", "InlineListNode", "wf1-workflow-runtime"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class InlineLinkedList<T extends InlineListNode<T>> {
    public T head;
    public T tail;

    /* JADX INFO: compiled from: InlineLinkedList.kt */
    public interface InlineListNode<T extends InlineListNode<T>> {
        T getNextListNode();

        void setNextListNode(T t2);
    }

    public final void plusAssign(T node) {
        Intrinsics.checkNotNullParameter(node, "node");
        if (node.getNextListNode() != null) {
            throw new IllegalArgumentException("Expected node to not be linked.");
        }
        T t2 = this.tail;
        if (t2 != null) {
            this.tail = node;
            t2.setNextListNode(node);
        } else {
            if (this.head != null) {
                throw new IllegalStateException("Check failed.");
            }
            this.head = node;
            this.tail = node;
        }
    }
}

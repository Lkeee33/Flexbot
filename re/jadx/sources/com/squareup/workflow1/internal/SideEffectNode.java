package com.squareup.workflow1.internal;

import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.Job;

/* JADX INFO: compiled from: SideEffectNode.kt */
/* JADX INFO: loaded from: classes19.dex */
public final class SideEffectNode implements InlineLinkedList.InlineListNode<SideEffectNode> {
    public final Job job;
    public final String key;
    public SideEffectNode nextListNode;

    public SideEffectNode(String key, Job job) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(job, "job");
        this.key = key;
        this.job = job;
    }

    @Override // com.squareup.workflow1.internal.InlineLinkedList.InlineListNode
    public final InlineLinkedList.InlineListNode getNextListNode() {
        return this.nextListNode;
    }

    @Override // com.squareup.workflow1.internal.InlineLinkedList.InlineListNode
    public final void setNextListNode(InlineLinkedList.InlineListNode inlineListNode) {
        this.nextListNode = (SideEffectNode) inlineListNode;
    }
}

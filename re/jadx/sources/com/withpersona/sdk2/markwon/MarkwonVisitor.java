package com.withpersona.sdk2.markwon;

import androidx.annotation.NonNull;
import com.withpersona.sdk2.commonmark.node.Node;

/* JADX INFO: loaded from: classes19.dex */
public interface MarkwonVisitor {

    public interface Builder {
    }

    public interface NodeVisitor<N extends Node> {
        void visit(@NonNull MarkwonVisitorImpl markwonVisitorImpl, @NonNull Node node);
    }
}

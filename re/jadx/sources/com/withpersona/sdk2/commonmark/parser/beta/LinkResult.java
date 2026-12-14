package com.withpersona.sdk2.commonmark.parser.beta;

import com.withpersona.sdk2.commonmark.internal.inline.LinkResultImpl;
import com.withpersona.sdk2.commonmark.node.Node;

/* JADX INFO: loaded from: classes19.dex */
public interface LinkResult {
    static LinkResult none() {
        return null;
    }

    static LinkResult replaceWith(Node node, Position position) {
        return new LinkResultImpl(LinkResultImpl.Type.REPLACE, node, position);
    }

    static LinkResult wrapTextIn(Node node, Position position) {
        return new LinkResultImpl(LinkResultImpl.Type.WRAP, node, position);
    }
}

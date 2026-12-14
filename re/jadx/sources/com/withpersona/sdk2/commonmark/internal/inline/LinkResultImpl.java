package com.withpersona.sdk2.commonmark.internal.inline;

import com.withpersona.sdk2.commonmark.node.Node;
import com.withpersona.sdk2.commonmark.parser.beta.LinkResult;
import com.withpersona.sdk2.commonmark.parser.beta.Position;

/* JADX INFO: loaded from: classes19.dex */
public final class LinkResultImpl implements LinkResult {
    public boolean includeMarker = false;
    public final Node node;
    public final Position position;
    public final Type type;

    public enum Type {
        WRAP,
        REPLACE
    }

    public LinkResultImpl(Type type, Node node, Position position) {
        this.type = type;
        this.node = node;
        this.position = position;
    }
}

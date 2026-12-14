package com.withpersona.sdk2.commonmark.internal.inline;

import com.withpersona.sdk2.commonmark.node.Node;
import com.withpersona.sdk2.commonmark.parser.beta.ParsedInline;
import com.withpersona.sdk2.commonmark.parser.beta.Position;

/* JADX INFO: loaded from: classes19.dex */
public final class ParsedInlineImpl implements ParsedInline {
    public final Node node;
    public final Position position;

    public ParsedInlineImpl(Node node, Position position) {
        this.node = node;
        this.position = position;
    }
}

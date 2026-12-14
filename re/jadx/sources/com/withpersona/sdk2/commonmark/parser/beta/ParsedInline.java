package com.withpersona.sdk2.commonmark.parser.beta;

import com.withpersona.sdk2.commonmark.internal.inline.ParsedInlineImpl;
import com.withpersona.sdk2.commonmark.node.Node;
import java.util.Objects;

/* JADX INFO: loaded from: classes19.dex */
public interface ParsedInline {
    static ParsedInline none() {
        return null;
    }

    static ParsedInline of(Node node, Position position) {
        Objects.requireNonNull(node, "node must not be null");
        Objects.requireNonNull(position, "position must not be null");
        return new ParsedInlineImpl(node, position);
    }
}

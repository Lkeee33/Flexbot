package com.withpersona.sdk2.markwon;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.withpersona.sdk2.commonmark.node.Node;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes19.dex */
public final class MarkwonVisitorImpl implements MarkwonVisitor {
    public final SpannableBuilder builder;
    public final MarkwonConfiguration configuration;
    public final Map<Class<? extends Node>, MarkwonVisitor.NodeVisitor<? extends Node>> nodes;
    public final RenderPropsImpl renderProps;

    public static class BuilderImpl implements MarkwonVisitor.Builder {
        public final HashMap nodes = new HashMap();

        @NonNull
        public final BuilderImpl on(@NonNull Class cls, @Nullable MarkwonVisitor.NodeVisitor nodeVisitor) {
            this.nodes.put(cls, nodeVisitor);
            return this;
        }
    }

    public MarkwonVisitorImpl(@NonNull MarkwonConfiguration markwonConfiguration, @NonNull RenderPropsImpl renderPropsImpl, @NonNull SpannableBuilder spannableBuilder, @NonNull Map map, @NonNull BlockHandlerDef blockHandlerDef) {
        this.configuration = markwonConfiguration;
        this.renderProps = renderPropsImpl;
        this.builder = spannableBuilder;
        this.nodes = map;
    }

    public final void blockEnd(@NonNull Node node) {
        if (node.next != null) {
            ensureNewLine();
            this.builder.append('\n');
        }
    }

    public final void ensureNewLine() {
        SpannableBuilder spannableBuilder = this.builder;
        StringBuilder sb = spannableBuilder.builder;
        if (sb.length() <= 0 || '\n' == sb.charAt(sb.length() - 1)) {
            return;
        }
        spannableBuilder.append('\n');
    }

    public final int length() {
        return this.builder.builder.length();
    }

    public final <N extends Node> void setSpansForNodeOptional(@NonNull N n2, int i2) {
        Class<?> cls = n2.getClass();
        MarkwonConfiguration markwonConfiguration = this.configuration;
        SpanFactory spanFactory = markwonConfiguration.spansFactory.factories.get(cls);
        if (spanFactory != null) {
            Object spans = spanFactory.getSpans(markwonConfiguration, this.renderProps);
            SpannableBuilder spannableBuilder = this.builder;
            SpannableBuilder.setSpans(spannableBuilder, spans, i2, spannableBuilder.builder.length());
        }
    }

    public final void visit(@NonNull Node node) {
        MarkwonVisitor.NodeVisitor<? extends Node> nodeVisitor = this.nodes.get(node.getClass());
        if (nodeVisitor != null) {
            nodeVisitor.visit(this, node);
        } else {
            visitChildren(node);
        }
    }

    public final void visitChildren(@NonNull Node node) {
        Node node2 = node.firstChild;
        while (node2 != null) {
            Node node3 = node2.next;
            node2.accept(this);
            node2 = node3;
        }
    }
}

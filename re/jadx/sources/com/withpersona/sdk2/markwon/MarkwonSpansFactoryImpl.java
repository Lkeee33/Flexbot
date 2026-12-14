package com.withpersona.sdk2.markwon;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.withpersona.sdk2.commonmark.node.Node;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes19.dex */
public final class MarkwonSpansFactoryImpl {
    public final Map<Class<? extends Node>, SpanFactory> factories;

    public static class BuilderImpl {
        public final HashMap factories = new HashMap(3);

        @NonNull
        public final BuilderImpl setFactory(@NonNull Class cls, @Nullable SpanFactory spanFactory) {
            this.factories.put(cls, spanFactory);
            return this;
        }
    }

    public MarkwonSpansFactoryImpl(@NonNull Map<Class<? extends Node>, SpanFactory> map) {
        this.factories = map;
    }
}

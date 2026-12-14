package com.withpersona.sdk2.markwon;

import androidx.annotation.NonNull;
import java.util.Collections;

/* JADX INFO: loaded from: classes19.dex */
public abstract class MarkwonVisitorFactory {
    @NonNull
    public static MarkwonVisitorFactory create(@NonNull final MarkwonVisitor.Builder builder, @NonNull final MarkwonConfiguration markwonConfiguration) {
        return new MarkwonVisitorFactory() { // from class: com.withpersona.sdk2.markwon.MarkwonVisitorFactory.1
            @Override // com.withpersona.sdk2.markwon.MarkwonVisitorFactory
            @NonNull
            public final MarkwonVisitorImpl create() {
                RenderPropsImpl renderPropsImpl = new RenderPropsImpl();
                MarkwonVisitorImpl.BuilderImpl builderImpl = (MarkwonVisitorImpl.BuilderImpl) builder;
                builderImpl.getClass();
                BlockHandlerDef blockHandlerDef = new BlockHandlerDef();
                return new MarkwonVisitorImpl(markwonConfiguration, renderPropsImpl, new SpannableBuilder(), Collections.unmodifiableMap(builderImpl.nodes), blockHandlerDef);
            }
        };
    }

    @NonNull
    public abstract MarkwonVisitorImpl create();
}

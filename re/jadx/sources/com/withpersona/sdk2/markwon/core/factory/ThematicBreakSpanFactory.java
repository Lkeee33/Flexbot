package com.withpersona.sdk2.markwon.core.factory;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.withpersona.sdk2.markwon.MarkwonConfiguration;
import com.withpersona.sdk2.markwon.RenderPropsImpl;
import com.withpersona.sdk2.markwon.SpanFactory;
import com.withpersona.sdk2.markwon.core.spans.ThematicBreakSpan;

/* JADX INFO: loaded from: classes19.dex */
public class ThematicBreakSpanFactory implements SpanFactory {
    @Override // com.withpersona.sdk2.markwon.SpanFactory
    @Nullable
    public final Object getSpans(@NonNull MarkwonConfiguration markwonConfiguration, @NonNull RenderPropsImpl renderPropsImpl) {
        return new ThematicBreakSpan(markwonConfiguration.theme);
    }
}

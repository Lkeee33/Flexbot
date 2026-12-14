package com.withpersona.sdk2.markwon;

import androidx.annotation.NonNull;
import com.withpersona.sdk2.markwon.core.MarkwonTheme;
import com.withpersona.sdk2.markwon.image.AsyncDrawableLoader;
import com.withpersona.sdk2.markwon.image.ImageSizeResolverDef;
import com.withpersona.sdk2.markwon.image.destination.ImageDestinationProcessor;
import com.withpersona.sdk2.markwon.syntax.SyntaxHighlightNoOp;

/* JADX INFO: loaded from: classes19.dex */
public final class MarkwonConfiguration {
    public final ImageDestinationProcessor imageDestinationProcessor;
    public final LinkResolverDef linkResolver;
    public final MarkwonSpansFactoryImpl spansFactory;
    public final SyntaxHighlightNoOp syntaxHighlight;
    public final MarkwonTheme theme;

    public static class Builder {
        public AsyncDrawableLoader asyncDrawableLoader;
        public ImageDestinationProcessor imageDestinationProcessor;
        public ImageSizeResolverDef imageSizeResolver;
        public LinkResolverDef linkResolver;
        public MarkwonSpansFactoryImpl spansFactory;
        public SyntaxHighlightNoOp syntaxHighlight;
        public MarkwonTheme theme;
    }

    public MarkwonConfiguration(Builder builder) {
        this.theme = builder.theme;
        this.syntaxHighlight = builder.syntaxHighlight;
        this.linkResolver = builder.linkResolver;
        this.imageDestinationProcessor = builder.imageDestinationProcessor;
        this.spansFactory = builder.spansFactory;
    }

    @NonNull
    public static Builder builder() {
        return new Builder();
    }
}

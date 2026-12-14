package com.withpersona.sdk2.commonmark.internal;

import com.withpersona.sdk2.commonmark.parser.beta.InlineContentParserFactory;
import com.withpersona.sdk2.commonmark.parser.beta.LinkProcessor;
import com.withpersona.sdk2.commonmark.parser.delimiter.DelimiterProcessor;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes19.dex */
public final class InlineParserContextImpl {
    public final Definitions definitions;
    public final List<DelimiterProcessor> delimiterProcessors;
    public final List<InlineContentParserFactory> inlineContentParserFactories;
    public final Set<Character> linkMarkers;
    public final List<LinkProcessor> linkProcessors;

    public InlineParserContextImpl(List<InlineContentParserFactory> list, List<DelimiterProcessor> list2, List<LinkProcessor> list3, Set<Character> set, Definitions definitions) {
        this.inlineContentParserFactories = list;
        this.delimiterProcessors = list2;
        this.linkProcessors = list3;
        this.linkMarkers = set;
        this.definitions = definitions;
    }
}

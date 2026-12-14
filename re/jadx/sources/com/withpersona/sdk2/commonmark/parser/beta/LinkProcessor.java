package com.withpersona.sdk2.commonmark.parser.beta;

import com.withpersona.sdk2.commonmark.internal.InlineParserContextImpl;
import com.withpersona.sdk2.commonmark.internal.InlineParserImpl;

/* JADX INFO: loaded from: classes19.dex */
public interface LinkProcessor {
    LinkResult process(InlineParserImpl.LinkInfoImpl linkInfoImpl, Scanner scanner, InlineParserContextImpl inlineParserContextImpl);
}

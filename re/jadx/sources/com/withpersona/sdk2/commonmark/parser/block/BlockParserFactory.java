package com.withpersona.sdk2.commonmark.parser.block;

import com.withpersona.sdk2.commonmark.internal.DocumentParser;

/* JADX INFO: loaded from: classes19.dex */
public interface BlockParserFactory {
    BlockStart tryStart(DocumentParser documentParser, DocumentParser.MatchedBlockParserImpl matchedBlockParserImpl);
}

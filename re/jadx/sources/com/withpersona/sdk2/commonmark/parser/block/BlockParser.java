package com.withpersona.sdk2.commonmark.parser.block;

import com.withpersona.sdk2.commonmark.internal.DocumentParser;
import com.withpersona.sdk2.commonmark.internal.InlineParserImpl;
import com.withpersona.sdk2.commonmark.node.Block;
import com.withpersona.sdk2.commonmark.node.DefinitionMap;
import com.withpersona.sdk2.commonmark.node.SourceSpan;
import com.withpersona.sdk2.commonmark.parser.SourceLine;
import java.util.List;

/* JADX INFO: loaded from: classes19.dex */
public interface BlockParser {
    void addLine(SourceLine sourceLine);

    void addSourceSpan(SourceSpan sourceSpan);

    boolean canContain(Block block);

    boolean canHaveLazyContinuationLines();

    void closeBlock();

    Block getBlock();

    List<DefinitionMap<?>> getDefinitions();

    boolean isContainer();

    void parseInlines(InlineParserImpl inlineParserImpl);

    BlockContinue tryContinue(DocumentParser documentParser);
}

package com.withpersona.sdk2.commonmark.internal;

import com.withpersona.sdk2.commonmark.parser.block.BlockParser;
import com.withpersona.sdk2.commonmark.parser.block.BlockStart;

/* JADX INFO: loaded from: classes19.dex */
public final class BlockStartImpl extends BlockStart {
    public final BlockParser[] blockParsers;
    public int newIndex = -1;
    public int newColumn = -1;
    public int replaceParagraphLines = 0;

    public BlockStartImpl(BlockParser... blockParserArr) {
        this.blockParsers = blockParserArr;
    }

    @Override // com.withpersona.sdk2.commonmark.parser.block.BlockStart
    public final BlockStartImpl atColumn(int i2) {
        this.newColumn = i2;
        return this;
    }

    @Override // com.withpersona.sdk2.commonmark.parser.block.BlockStart
    public final BlockStartImpl atIndex(int i2) {
        this.newIndex = i2;
        return this;
    }
}

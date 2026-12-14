package com.withpersona.sdk2.commonmark.parser.block;

import com.withpersona.sdk2.commonmark.internal.BlockStartImpl;

/* JADX INFO: loaded from: classes19.dex */
public abstract class BlockStart {
    public static BlockStart none() {
        return null;
    }

    public static BlockStart of(BlockParser... blockParserArr) {
        return new BlockStartImpl(blockParserArr);
    }

    public abstract BlockStartImpl atColumn(int i2);

    public abstract BlockStartImpl atIndex(int i2);
}

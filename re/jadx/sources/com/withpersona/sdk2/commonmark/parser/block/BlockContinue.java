package com.withpersona.sdk2.commonmark.parser.block;

import com.withpersona.sdk2.commonmark.internal.BlockContinueImpl;

/* JADX INFO: loaded from: classes19.dex */
public class BlockContinue {
    public static BlockContinue atColumn(int i2) {
        return new BlockContinueImpl(-1, i2, false);
    }

    public static BlockContinue atIndex(int i2) {
        return new BlockContinueImpl(i2, -1, false);
    }

    public static BlockContinue finished() {
        return new BlockContinueImpl(-1, -1, true);
    }

    public static BlockContinue none() {
        return null;
    }
}

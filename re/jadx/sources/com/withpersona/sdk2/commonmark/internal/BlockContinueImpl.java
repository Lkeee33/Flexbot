package com.withpersona.sdk2.commonmark.internal;

import com.withpersona.sdk2.commonmark.parser.block.BlockContinue;

/* JADX INFO: loaded from: classes19.dex */
public final class BlockContinueImpl extends BlockContinue {
    public final boolean finalize;
    public final int newColumn;
    public final int newIndex;

    public BlockContinueImpl(int i2, int i3, boolean z2) {
        this.newIndex = i2;
        this.newColumn = i3;
        this.finalize = z2;
    }
}

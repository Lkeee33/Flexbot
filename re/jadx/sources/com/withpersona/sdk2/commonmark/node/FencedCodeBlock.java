package com.withpersona.sdk2.commonmark.node;

import com.withpersona.sdk2.markwon.MarkwonVisitor;
import com.withpersona.sdk2.markwon.MarkwonVisitorImpl;

/* JADX INFO: loaded from: classes19.dex */
public class FencedCodeBlock extends Block {
    public Integer closingFenceLength;
    public int fenceIndent;
    public String info;
    public String literal;
    public Integer openingFenceLength;

    private static void checkFenceLengths(Integer num, Integer num2) {
        if (num != null && num2 != null && num2.intValue() < num.intValue()) {
            throw new IllegalArgumentException("fence lengths required to be: closingFenceLength >= openingFenceLength");
        }
    }

    @Override // com.withpersona.sdk2.commonmark.node.Node
    public final void accept(MarkwonVisitor markwonVisitor) {
        ((MarkwonVisitorImpl) markwonVisitor).visit(this);
    }

    public final void setClosingFenceLength(Integer num) {
        if (num.intValue() < 3) {
            throw new IllegalArgumentException("closingFenceLength needs to be >= 3");
        }
        checkFenceLengths(this.openingFenceLength, num);
        this.closingFenceLength = num;
    }

    public final void setOpeningFenceLength(Integer num) {
        if (num.intValue() < 3) {
            throw new IllegalArgumentException("openingFenceLength needs to be >= 3");
        }
        checkFenceLengths(num, this.closingFenceLength);
        this.openingFenceLength = num;
    }
}

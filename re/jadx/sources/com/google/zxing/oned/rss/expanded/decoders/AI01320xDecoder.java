package com.google.zxing.oned.rss.expanded.decoders;

/* JADX INFO: loaded from: classes15.dex */
public final class AI01320xDecoder extends AI013x0xDecoder {
    @Override // com.google.zxing.oned.rss.expanded.decoders.AI01weightDecoder
    public final void addWeightCode(int i2, StringBuilder sb) {
        if (i2 < 10000) {
            sb.append("(3202)");
        } else {
            sb.append("(3203)");
        }
    }

    @Override // com.google.zxing.oned.rss.expanded.decoders.AI01weightDecoder
    public final int checkWeight(int i2) {
        return i2 < 10000 ? i2 : i2 - 10000;
    }
}

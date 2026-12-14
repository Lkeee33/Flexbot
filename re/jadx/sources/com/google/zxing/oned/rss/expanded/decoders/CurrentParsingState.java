package com.google.zxing.oned.rss.expanded.decoders;

/* JADX INFO: loaded from: classes15.dex */
public final class CurrentParsingState {
    public int position = 0;
    public State encoding = State.NUMERIC;

    public enum State {
        NUMERIC,
        ALPHA,
        ISO_IEC_646
    }
}

package com.squareup.okhttp.internal.spdy;

import java.util.concurrent.CountDownLatch;

/* JADX INFO: loaded from: classes19.dex */
public final class Ping {
    public final CountDownLatch latch = new CountDownLatch(1);
    public long sent = -1;
    public long received = -1;
}

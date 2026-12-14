package com.amazon.identity.auth.device;

import androidx.media3.common.util.CodecSpecificDataUtil$$ExternalSyntheticOutline1;
import java.util.Locale;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: DCP */
/* JADX INFO: loaded from: classes24.dex */
public final class f8 implements ThreadFactory {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f1579a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final AtomicInteger f1580b = new AtomicInteger(1);

    public f8(String str) {
        this.f1579a = str;
    }

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        Locale locale = Locale.US;
        return new Thread(runnable, CodecSpecificDataUtil$$ExternalSyntheticOutline1.m(this.f1580b.getAndIncrement(), this.f1579a, "#"));
    }
}

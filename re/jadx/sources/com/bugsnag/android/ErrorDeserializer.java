package com.bugsnag.android;

/* JADX INFO: loaded from: classes27.dex */
public final class ErrorDeserializer {
    public final Logger logger;
    public final NativeStackDeserializer nativeStackDeserializer;

    public ErrorDeserializer(StackframeDeserializer stackframeDeserializer, NativeStackDeserializer nativeStackDeserializer, Logger logger) {
        this.nativeStackDeserializer = nativeStackDeserializer;
        this.logger = logger;
    }
}

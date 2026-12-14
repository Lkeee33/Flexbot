package com.withpersona.sdk2.inquiry.fallbackmode;

import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: compiled from: FallbackModeManager.kt */
/* JADX INFO: loaded from: classes19.dex */
public interface FallbackModeManager {
    boolean isFallbackModeActive();

    Object transition(String str, Object obj, ContinuationImpl continuationImpl);
}

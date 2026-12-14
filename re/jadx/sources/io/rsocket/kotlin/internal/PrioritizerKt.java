package io.rsocket.kotlin.internal;

import io.rsocket.kotlin.frame.Frame;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: Prioritizer.kt */
/* JADX INFO: loaded from: classes20.dex */
public final class PrioritizerKt {
    private static final Function2<Frame, Continuation<? super Frame>, Object> selectFrame = new PrioritizerKt$selectFrame$1(2, null);
}

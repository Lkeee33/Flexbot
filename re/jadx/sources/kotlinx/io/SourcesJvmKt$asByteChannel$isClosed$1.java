package kotlinx.io;

import kotlin.jvm.internal.MutablePropertyReference0Impl;

/* JADX INFO: compiled from: SourcesJvm.kt */
/* JADX INFO: loaded from: classes20.dex */
public final /* synthetic */ class SourcesJvmKt$asByteChannel$isClosed$1 extends MutablePropertyReference0Impl {
    @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KProperty0
    public final Object get() {
        return Boolean.valueOf(((RealSource) this.receiver).closed);
    }

    @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KMutableProperty0
    public final void set(Object obj) {
        ((RealSource) this.receiver).closed = ((Boolean) obj).booleanValue();
    }
}

package kotlinx.datetime.format;

import kotlin.jvm.internal.MutablePropertyReference0Impl;

/* JADX INFO: compiled from: DateTimeComponents.kt */
/* JADX INFO: loaded from: classes20.dex */
public /* synthetic */ class DateTimeComponents$second$2 extends MutablePropertyReference0Impl {
    @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KProperty0
    public final Object get() {
        return ((IncompleteLocalTime) this.receiver).second;
    }

    @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KMutableProperty0
    public final void set(Object obj) {
        ((IncompleteLocalTime) this.receiver).second = (Integer) obj;
    }
}

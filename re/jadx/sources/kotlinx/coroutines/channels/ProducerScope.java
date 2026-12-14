package kotlinx.coroutines.channels;

import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: Produce.kt */
/* JADX INFO: loaded from: classes20.dex */
public interface ProducerScope<E> extends CoroutineScope, SendChannel<E> {
    ProducerCoroutine getChannel();
}

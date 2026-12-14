package kotlinx.coroutines.channels;

import kotlin.Deprecated;

/* JADX INFO: compiled from: BroadcastChannel.kt */
/* JADX INFO: loaded from: classes20.dex */
@Deprecated
public interface BroadcastChannel<E> extends SendChannel<E> {
    BufferedChannel openSubscription();
}

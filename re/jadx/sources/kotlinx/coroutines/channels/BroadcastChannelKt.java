package kotlinx.coroutines.channels;

import kotlin.Deprecated;
import kotlinx.coroutines.internal.Symbol;

/* JADX INFO: compiled from: BroadcastChannel.kt */
/* JADX INFO: loaded from: classes20.dex */
public final class BroadcastChannelKt {
    private static final Symbol NO_ELEMENT = new Symbol("NO_ELEMENT");

    @Deprecated
    public static final <E> BroadcastChannel<E> BroadcastChannel(int i2) {
        if (i2 == -2) {
            Channel.Factory.getClass();
            return new BroadcastChannelImpl(Channel.Factory.CHANNEL_DEFAULT_CAPACITY);
        }
        if (i2 == -1) {
            return new ConflatedBroadcastChannel();
        }
        if (i2 == 0) {
            throw new IllegalArgumentException("Unsupported 0 capacity for BroadcastChannel");
        }
        if (i2 != Integer.MAX_VALUE) {
            return new BroadcastChannelImpl(i2);
        }
        throw new IllegalArgumentException("Unsupported UNLIMITED capacity for BroadcastChannel");
    }
}

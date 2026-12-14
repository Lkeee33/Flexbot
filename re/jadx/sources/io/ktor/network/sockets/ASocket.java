package io.ktor.network.sockets;

import java.io.Closeable;
import kotlinx.coroutines.DisposableHandle;
import kotlinx.coroutines.Job;

/* JADX INFO: compiled from: Sockets.kt */
/* JADX INFO: loaded from: classes19.dex */
public interface ASocket extends Closeable, DisposableHandle {

    /* JADX INFO: compiled from: Sockets.kt */
    public static final class DefaultImpls {
        public static void dispose(ASocket aSocket) {
            try {
                aSocket.close();
            } catch (Throwable unused) {
            }
        }
    }

    Job getSocketContext();
}

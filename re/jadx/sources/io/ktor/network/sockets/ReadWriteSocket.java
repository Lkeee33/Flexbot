package io.ktor.network.sockets;

/* JADX INFO: compiled from: Sockets.kt */
/* JADX INFO: loaded from: classes19.dex */
public interface ReadWriteSocket extends ASocket, AReadable, AWritable {

    /* JADX INFO: compiled from: Sockets.kt */
    public static final class DefaultImpls {
        public static void dispose(ReadWriteSocket readWriteSocket) {
            ASocket.DefaultImpls.dispose(readWriteSocket);
        }
    }
}

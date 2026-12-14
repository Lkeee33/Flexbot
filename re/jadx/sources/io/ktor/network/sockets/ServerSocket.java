package io.ktor.network.sockets;

/* JADX INFO: compiled from: Sockets.kt */
/* JADX INFO: loaded from: classes19.dex */
public interface ServerSocket extends ASocket, ABoundSocket, Acceptable<Socket> {

    /* JADX INFO: compiled from: Sockets.kt */
    public static final class DefaultImpls {
        public static void dispose(ServerSocket serverSocket) {
            ASocket.DefaultImpls.dispose(serverSocket);
        }
    }
}

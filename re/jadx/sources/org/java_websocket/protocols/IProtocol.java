package org.java_websocket.protocols;

/* JADX INFO: loaded from: classes21.dex */
public interface IProtocol {
    boolean acceptProvidedProtocol(String str);

    Protocol copyInstance();

    String getProvidedProtocol();

    String toString();
}

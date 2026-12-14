package org.java_websocket.protocols;

import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes21.dex */
public final class Protocol implements IProtocol {
    private static final Pattern patternSpace = Pattern.compile(" ");
    private static final Pattern patternComma = Pattern.compile(",");

    @Override // org.java_websocket.protocols.IProtocol
    public final boolean acceptProvidedProtocol(String str) {
        return true;
    }

    @Override // org.java_websocket.protocols.IProtocol
    public final Protocol copyInstance() {
        return new Protocol();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || Protocol.class != obj.getClass()) {
            return false;
        }
        return true;
    }

    @Override // org.java_websocket.protocols.IProtocol
    public final String getProvidedProtocol() {
        return "";
    }

    public final int hashCode() {
        return 0;
    }

    @Override // org.java_websocket.protocols.IProtocol
    public final String toString() {
        return "";
    }
}

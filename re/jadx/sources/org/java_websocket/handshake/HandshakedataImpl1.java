package org.java_websocket.handshake;

import java.util.Collections;
import java.util.Iterator;
import java.util.TreeMap;

/* JADX INFO: loaded from: classes21.dex */
public class HandshakedataImpl1 implements HandshakeBuilder {
    public final TreeMap<String, String> map = new TreeMap<>(String.CASE_INSENSITIVE_ORDER);

    @Override // org.java_websocket.handshake.Handshakedata
    public final String getFieldValue(String str) {
        String str2 = this.map.get(str);
        return str2 == null ? "" : str2;
    }

    @Override // org.java_websocket.handshake.Handshakedata
    public final boolean hasFieldValue(String str) {
        return this.map.containsKey(str);
    }

    @Override // org.java_websocket.handshake.Handshakedata
    public final Iterator<String> iterateHttpFields() {
        return Collections.unmodifiableSet(this.map.keySet()).iterator();
    }

    @Override // org.java_websocket.handshake.HandshakeBuilder
    public final void put(String str, String str2) {
        this.map.put(str, str2);
    }
}

package org.java_websocket.handshake;

import java.util.Iterator;

/* JADX INFO: loaded from: classes21.dex */
public interface Handshakedata {
    String getFieldValue(String str);

    boolean hasFieldValue(String str);

    Iterator<String> iterateHttpFields();
}

package org.java_websocket.extensions;

import org.java_websocket.exceptions.InvalidDataException;
import org.java_websocket.framing.FramedataImpl1;

/* JADX INFO: loaded from: classes21.dex */
public interface IExtension {
    DefaultExtension copyInstance();

    void isFrameValid(FramedataImpl1 framedataImpl1) throws InvalidDataException;

    String toString();
}

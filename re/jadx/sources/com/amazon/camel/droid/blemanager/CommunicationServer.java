package com.amazon.camel.droid.blemanager;

import com.amazon.camel.droid.blemanager.exceptions.CommunicationException;

/* JADX INFO: loaded from: classes23.dex */
public interface CommunicationServer<T> {
    void connect(T t2) throws CommunicationException;

    void disconnect() throws CommunicationException;
}

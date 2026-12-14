package com.google.android.datatransport;

import com.google.android.datatransport.runtime.TransportImpl;

/* JADX INFO: loaded from: classes5.dex */
public interface TransportFactory {
    TransportImpl getTransport(String str, Encoding encoding, Transformer transformer);
}

package org.apache.http.message;

import org.apache.http.params.HttpParams;

/* JADX INFO: loaded from: classes20.dex */
public abstract class AbstractHttpMessage {
    public HeaderGroup headergroup = new HeaderGroup();

    @Deprecated
    public HttpParams params = null;
}

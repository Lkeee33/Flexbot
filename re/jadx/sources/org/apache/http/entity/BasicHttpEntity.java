package org.apache.http.entity;

import java.io.InputStream;

/* JADX INFO: loaded from: classes20.dex */
public class BasicHttpEntity extends AbstractHttpEntity {
    public InputStream content;
    public long length = -1;

    @Override // org.apache.http.HttpEntity
    public final long getContentLength() {
        return this.length;
    }
}

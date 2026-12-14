package org.apache.http.client.methods;

import org.apache.http.HttpEntity;
import org.apache.http.annotation.NotThreadSafe;
import org.apache.http.client.utils.CloneUtils;

/* JADX INFO: loaded from: classes20.dex */
@NotThreadSafe
public abstract class HttpEntityEnclosingRequestBase extends HttpRequestBase {
    public HttpEntity entity;

    @Override // org.apache.http.client.methods.AbstractExecutionAwareRequest
    public final Object clone() throws CloneNotSupportedException {
        HttpEntityEnclosingRequestBase httpEntityEnclosingRequestBase = (HttpEntityEnclosingRequestBase) super.clone();
        HttpEntity httpEntity = this.entity;
        if (httpEntity != null) {
            httpEntityEnclosingRequestBase.entity = (HttpEntity) CloneUtils.cloneObject(httpEntity);
        }
        return httpEntityEnclosingRequestBase;
    }
}

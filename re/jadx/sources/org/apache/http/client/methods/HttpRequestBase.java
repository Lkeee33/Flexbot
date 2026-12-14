package org.apache.http.client.methods;

import org.apache.http.annotation.NotThreadSafe;
import org.apache.http.params.BasicHttpParams;
import org.apache.http.params.HttpProtocolParams;

/* JADX INFO: loaded from: classes20.dex */
@NotThreadSafe
public abstract class HttpRequestBase extends AbstractExecutionAwareRequest {
    public abstract String getMethod();

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(getMethod());
        sb.append(" ");
        sb.append((Object) null);
        sb.append(" ");
        if (this.params == null) {
            this.params = new BasicHttpParams();
        }
        sb.append(HttpProtocolParams.getVersion(this.params));
        return sb.toString();
    }
}

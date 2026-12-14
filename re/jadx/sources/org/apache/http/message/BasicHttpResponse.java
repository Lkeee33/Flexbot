package org.apache.http.message;

import org.apache.http.HttpResponse;
import org.apache.http.HttpVersion;
import org.apache.http.ProtocolVersion;
import org.apache.http.StatusLine;
import org.apache.http.entity.BasicHttpEntity;

/* JADX INFO: loaded from: classes20.dex */
public final class BasicHttpResponse extends AbstractHttpMessage implements HttpResponse {
    public int code;
    public BasicHttpEntity entity;
    public String reasonPhrase;
    public StatusLine statusline;
    public ProtocolVersion ver;

    public final StatusLine getStatusLine() {
        if (this.statusline == null) {
            ProtocolVersion protocolVersion = this.ver;
            if (protocolVersion == null) {
                protocolVersion = HttpVersion.HTTP_1_1;
            }
            int i2 = this.code;
            String str = this.reasonPhrase;
            if (str == null) {
                str = null;
            }
            this.statusline = new BasicStatusLine(protocolVersion, i2, str);
        }
        return this.statusline;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(getStatusLine());
        sb.append(' ');
        sb.append(this.headergroup);
        if (this.entity != null) {
            sb.append(' ');
            sb.append(this.entity);
        }
        return sb.toString();
    }
}

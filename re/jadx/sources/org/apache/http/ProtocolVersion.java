package org.apache.http;

import java.io.Serializable;
import org.apache.http.util.Args;

/* JADX INFO: loaded from: classes20.dex */
public class ProtocolVersion implements Serializable, Cloneable {
    private static final long serialVersionUID = 8950662842175091068L;
    public final int major;
    public final int minor;
    public final String protocol = (String) Args.notNull(HttpVersion.HTTP, "Protocol name");

    public ProtocolVersion(int i2, int i3) {
        this.major = Args.notNegative(i2, "Protocol major version");
        this.minor = Args.notNegative(i3, "Protocol minor version");
    }

    public final Object clone() throws CloneNotSupportedException {
        return super.clone();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ProtocolVersion)) {
            return false;
        }
        ProtocolVersion protocolVersion = (ProtocolVersion) obj;
        return this.protocol.equals(protocolVersion.protocol) && this.major == protocolVersion.major && this.minor == protocolVersion.minor;
    }

    public final int hashCode() {
        return this.minor ^ (this.protocol.hashCode() ^ (this.major * 100000));
    }

    public final String toString() {
        return this.protocol + '/' + Integer.toString(this.major) + '.' + Integer.toString(this.minor);
    }
}

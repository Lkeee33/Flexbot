package org.apache.http.message;

import java.io.Serializable;
import java.util.ArrayList;
import org.apache.http.Header;

/* JADX INFO: loaded from: classes20.dex */
public class HeaderGroup implements Cloneable, Serializable {
    private static final Header[] EMPTY = new Header[0];
    private static final long serialVersionUID = 2608834160639271617L;
    public final ArrayList headers = new ArrayList(16);

    public final Object clone() throws CloneNotSupportedException {
        return super.clone();
    }

    public final String toString() {
        return this.headers.toString();
    }
}

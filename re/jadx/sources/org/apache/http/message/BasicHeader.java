package org.apache.http.message;

import com.amazon.rabbit.android.delivery.util.StandardDeliveryMetrics;
import java.io.Serializable;
import org.apache.http.Header;
import org.apache.http.HeaderElement;
import org.apache.http.util.Args;

/* JADX INFO: loaded from: classes20.dex */
public final class BasicHeader implements Header, Cloneable, Serializable {
    private static final HeaderElement[] EMPTY_HEADER_ELEMENTS = new HeaderElement[0];
    private static final long serialVersionUID = -5427236326487562174L;
    public final String name;
    public final String value;

    public BasicHeader(String str, String str2) {
        this.name = (String) Args.notNull(str, StandardDeliveryMetrics.NAME);
        this.value = str2;
    }

    public final Object clone() throws CloneNotSupportedException {
        return super.clone();
    }

    @Override // org.apache.http.Header
    public final String getName() {
        return this.name;
    }

    @Override // org.apache.http.Header
    public final String getValue() {
        return this.value;
    }

    public final String toString() {
        return BasicLineFormatter.INSTANCE.formatHeader(this).toString();
    }
}

package org.apache.http.params;

import java.io.Serializable;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes20.dex */
@Deprecated
public class BasicHttpParams extends AbstractHttpParams implements Serializable, Cloneable {
    private static final long serialVersionUID = -7086398485908701455L;
    public final ConcurrentHashMap parameters = new ConcurrentHashMap();

    public final Object clone() throws CloneNotSupportedException {
        BasicHttpParams basicHttpParams = (BasicHttpParams) super.clone();
        for (Map.Entry entry : this.parameters.entrySet()) {
            basicHttpParams.setParameter(entry.getValue(), (String) entry.getKey());
        }
        return basicHttpParams;
    }

    @Override // org.apache.http.params.HttpParams
    public final Object getParameter(String str) {
        return this.parameters.get(str);
    }

    @Override // org.apache.http.params.HttpParams
    public final BasicHttpParams setParameter(Object obj, String str) {
        if (str == null) {
            return this;
        }
        ConcurrentHashMap concurrentHashMap = this.parameters;
        if (obj != null) {
            concurrentHashMap.put(str, obj);
            return this;
        }
        concurrentHashMap.remove(str);
        return this;
    }

    public final String toString() {
        return "[parameters=" + this.parameters + "]";
    }
}

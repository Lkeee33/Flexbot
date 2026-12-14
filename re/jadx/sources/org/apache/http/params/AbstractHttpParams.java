package org.apache.http.params;

/* JADX INFO: loaded from: classes20.dex */
@Deprecated
public abstract class AbstractHttpParams implements HttpParams {
    @Override // org.apache.http.params.HttpParams
    public final boolean getBooleanParameter(String str, boolean z2) {
        Object obj = ((BasicHttpParams) this).parameters.get(str);
        return obj == null ? z2 : ((Boolean) obj).booleanValue();
    }

    @Override // org.apache.http.params.HttpParams
    public final BasicHttpParams setBooleanParameter(String str, boolean z2) {
        BasicHttpParams basicHttpParams = (BasicHttpParams) this;
        basicHttpParams.setParameter(z2 ? Boolean.TRUE : Boolean.FALSE, str);
        return basicHttpParams;
    }
}

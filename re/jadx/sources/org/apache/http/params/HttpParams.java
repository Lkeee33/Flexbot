package org.apache.http.params;

/* JADX INFO: loaded from: classes20.dex */
@Deprecated
public interface HttpParams {
    boolean getBooleanParameter(String str, boolean z2);

    Object getParameter(String str);

    BasicHttpParams setBooleanParameter(String str, boolean z2);

    BasicHttpParams setParameter(Object obj, String str);
}

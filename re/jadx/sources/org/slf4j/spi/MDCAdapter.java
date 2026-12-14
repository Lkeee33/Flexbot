package org.slf4j.spi;

import java.util.Map;

/* JADX INFO: loaded from: classes21.dex */
public interface MDCAdapter {
    void clear();

    String get(String str);

    Map<String, String> getCopyOfContextMap();

    String popByKey(String str);

    void pushByKey(String str, String str2);

    void put(String str, String str2);

    void remove(String str);

    void setContextMap(Map<String, String> map);
}

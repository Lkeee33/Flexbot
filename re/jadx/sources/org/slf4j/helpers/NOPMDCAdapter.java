package org.slf4j.helpers;

import java.util.Map;
import org.slf4j.spi.MDCAdapter;

/* JADX INFO: loaded from: classes21.dex */
public class NOPMDCAdapter implements MDCAdapter {
    @Override // org.slf4j.spi.MDCAdapter
    public final void clear() {
    }

    @Override // org.slf4j.spi.MDCAdapter
    public final String get(String str) {
        return null;
    }

    @Override // org.slf4j.spi.MDCAdapter
    public final Map<String, String> getCopyOfContextMap() {
        return null;
    }

    @Override // org.slf4j.spi.MDCAdapter
    public final String popByKey(String str) {
        return null;
    }

    @Override // org.slf4j.spi.MDCAdapter
    public final void pushByKey(String str, String str2) {
    }

    @Override // org.slf4j.spi.MDCAdapter
    public final void put(String str, String str2) {
    }

    @Override // org.slf4j.spi.MDCAdapter
    public final void remove(String str) {
    }

    @Override // org.slf4j.spi.MDCAdapter
    public final void setContextMap(Map<String, String> map) {
    }
}

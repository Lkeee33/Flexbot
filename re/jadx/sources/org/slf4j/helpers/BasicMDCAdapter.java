package org.slf4j.helpers;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.HashMap;
import java.util.Map;
import org.slf4j.spi.MDCAdapter;

/* JADX INFO: loaded from: classes21.dex */
public class BasicMDCAdapter implements MDCAdapter {
    public final ThreadLocalMapOfStacks threadLocalMapOfDeques = new ThreadLocalMapOfStacks();
    public final AnonymousClass1 inheritableThreadLocalMap = new AnonymousClass1();

    /* JADX INFO: renamed from: org.slf4j.helpers.BasicMDCAdapter$1, reason: invalid class name */
    public class AnonymousClass1 extends InheritableThreadLocal<Map<String, String>> {
        @Override // java.lang.InheritableThreadLocal
        public final Map<String, String> childValue(Map<String, String> map) {
            Map<String, String> map2 = map;
            if (map2 == null) {
                return null;
            }
            return new HashMap(map2);
        }
    }

    @Override // org.slf4j.spi.MDCAdapter
    public final void clear() {
        AnonymousClass1 anonymousClass1 = this.inheritableThreadLocalMap;
        Map<String, String> map = anonymousClass1.get();
        if (map != null) {
            map.clear();
            anonymousClass1.remove();
        }
    }

    @Override // org.slf4j.spi.MDCAdapter
    public final String get(String str) {
        Map<String, String> map = this.inheritableThreadLocalMap.get();
        if (map != null) {
            return map.get(str);
        }
        return null;
    }

    @Override // org.slf4j.spi.MDCAdapter
    public final Map<String, String> getCopyOfContextMap() {
        Map<String, String> map = this.inheritableThreadLocalMap.get();
        if (map != null) {
            return new HashMap(map);
        }
        return null;
    }

    @Override // org.slf4j.spi.MDCAdapter
    public final String popByKey(String str) {
        Deque<String> deque;
        ThreadLocalMapOfStacks threadLocalMapOfStacks = this.threadLocalMapOfDeques;
        if (str == null) {
            threadLocalMapOfStacks.getClass();
            return null;
        }
        Map<String, Deque<String>> map = threadLocalMapOfStacks.tlMapOfStacks.get();
        if (map == null || (deque = map.get(str)) == null) {
            return null;
        }
        return deque.pop();
    }

    @Override // org.slf4j.spi.MDCAdapter
    public final void pushByKey(String str, String str2) {
        ThreadLocal<Map<String, Deque<String>>> threadLocal = this.threadLocalMapOfDeques.tlMapOfStacks;
        if (str == null) {
            return;
        }
        Map<String, Deque<String>> map = threadLocal.get();
        if (map == null) {
            map = new HashMap<>();
            threadLocal.set(map);
        }
        Deque<String> arrayDeque = map.get(str);
        if (arrayDeque == null) {
            arrayDeque = new ArrayDeque<>();
        }
        arrayDeque.push(str2);
        map.put(str, arrayDeque);
    }

    @Override // org.slf4j.spi.MDCAdapter
    public final void put(String str, String str2) {
        AnonymousClass1 anonymousClass1 = this.inheritableThreadLocalMap;
        Map<String, String> map = anonymousClass1.get();
        if (map == null) {
            map = new HashMap<>();
            anonymousClass1.set(map);
        }
        map.put(str, str2);
    }

    @Override // org.slf4j.spi.MDCAdapter
    public final void remove(String str) {
        Map<String, String> map = this.inheritableThreadLocalMap.get();
        if (map != null) {
            map.remove(str);
        }
    }

    @Override // org.slf4j.spi.MDCAdapter
    public final void setContextMap(Map<String, String> map) {
        this.inheritableThreadLocalMap.set(map != null ? new HashMap(map) : null);
    }
}

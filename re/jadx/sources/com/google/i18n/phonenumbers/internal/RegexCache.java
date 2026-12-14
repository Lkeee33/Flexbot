package com.google.i18n.phonenumbers.internal;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes15.dex */
public final class RegexCache {
    public final LRUCache<String, Pattern> cache;

    public static class LRUCache<K, V> {
        public AnonymousClass1 map;

        public static /* synthetic */ int access$000(LRUCache lRUCache) {
            lRUCache.getClass();
            return 100;
        }
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [com.google.i18n.phonenumbers.internal.RegexCache$LRUCache$1] */
    public RegexCache() {
        final LRUCache<String, Pattern> lRUCache = new LRUCache<>();
        lRUCache.map = new LinkedHashMap<Object, Object>(134) { // from class: com.google.i18n.phonenumbers.internal.RegexCache.LRUCache.1
            @Override // java.util.LinkedHashMap
            public final boolean removeEldestEntry(Map.Entry<Object, Object> entry) {
                return size() > LRUCache.access$000(LRUCache.this);
            }
        };
        this.cache = lRUCache;
    }

    public final Pattern getPatternForRegex(String str) {
        Object obj;
        LRUCache<String, Pattern> lRUCache = this.cache;
        synchronized (lRUCache) {
            obj = lRUCache.map.get(str);
        }
        Pattern pattern = (Pattern) obj;
        if (pattern != null) {
            return pattern;
        }
        Pattern patternCompile = Pattern.compile(str);
        LRUCache<String, Pattern> lRUCache2 = this.cache;
        synchronized (lRUCache2) {
            lRUCache2.map.put(str, patternCompile);
        }
        return patternCompile;
    }
}

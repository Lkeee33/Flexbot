package com.jayway.jsonpath.internal;

import com.jayway.jsonpath.Configuration;
import com.jayway.jsonpath.DocumentContext;
import com.jayway.jsonpath.JsonPath;
import com.jayway.jsonpath.Predicate;
import com.jayway.jsonpath.spi.cache.Cache;
import com.jayway.jsonpath.spi.cache.CacheProvider;
import com.jayway.jsonpath.spi.cache.LRUCache;
import java.util.Arrays;
import java.util.LinkedList;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.locks.ReentrantLock;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/* JADX INFO: loaded from: classes16.dex */
public final class JsonContext implements DocumentContext {
    private static final Logger logger = LoggerFactory.getLogger((Class<?>) JsonContext.class);
    public final Configuration configuration;
    public final Object json;

    public JsonContext(Object obj, Configuration configuration) {
        Utils.notNull(obj, "json can not be null", new Object[0]);
        Utils.notNull(configuration, "configuration can not be null", new Object[0]);
        this.configuration = configuration;
        this.json = obj;
    }

    public final <T> T read(String str, Predicate... predicateArr) {
        Utils.notEmpty(str, "path can not be null or empty", new Object[0]);
        Cache cache = CacheProvider.getCache();
        String strConcat = Utils.concat(str, new LinkedList(Arrays.asList(predicateArr)).toString());
        LRUCache lRUCache = (LRUCache) cache;
        JsonPath jsonPathCompile = (JsonPath) lRUCache.map.get(strConcat);
        if (jsonPathCompile != null) {
            lRUCache.removeThenAddKey(strConcat);
        }
        if (jsonPathCompile == null) {
            jsonPathCompile = JsonPath.compile(str, predicateArr);
            LinkedList linkedList = lRUCache.queue;
            ReentrantLock reentrantLock = lRUCache.lock;
            ConcurrentHashMap concurrentHashMap = lRUCache.map;
            if (((JsonPath) concurrentHashMap.put(strConcat, jsonPathCompile)) != null) {
                lRUCache.removeThenAddKey(strConcat);
            } else {
                reentrantLock.lock();
                try {
                    linkedList.addFirst(strConcat);
                    reentrantLock.unlock();
                } catch (Throwable th) {
                    reentrantLock.unlock();
                    throw th;
                }
            }
            if (concurrentHashMap.size() > lRUCache.limit) {
                reentrantLock.lock();
                try {
                    String str2 = (String) linkedList.removeLast();
                    reentrantLock.unlock();
                    concurrentHashMap.remove(str2);
                } catch (Throwable th2) {
                    reentrantLock.unlock();
                    throw th2;
                }
            }
        }
        Utils.notNull(jsonPathCompile, "path can not be null", new Object[0]);
        return (T) jsonPathCompile.read(this.json, this.configuration);
    }
}

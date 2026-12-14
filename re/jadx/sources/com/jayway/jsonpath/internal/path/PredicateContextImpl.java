package com.jayway.jsonpath.internal.path;

import com.jayway.jsonpath.Configuration;
import com.jayway.jsonpath.internal.Path;
import java.util.HashMap;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/* JADX INFO: loaded from: classes16.dex */
public final class PredicateContextImpl {
    private static final Logger logger = LoggerFactory.getLogger((Class<?>) PredicateContextImpl.class);
    public final Configuration configuration;
    public final Object contextDocument;
    public final HashMap<Path, Object> documentPathCache;
    public final Object rootDocument;

    public PredicateContextImpl(Object obj, Object obj2, Configuration configuration, HashMap<Path, Object> map) {
        this.contextDocument = obj;
        this.rootDocument = obj2;
        this.configuration = configuration;
        this.documentPathCache = map;
    }

    public final Object evaluate(Path path) {
        CompiledPath compiledPath = (CompiledPath) path;
        boolean z2 = compiledPath.isRootPath;
        Configuration configuration = this.configuration;
        Object obj = this.rootDocument;
        if (!z2) {
            return compiledPath.evaluate(this.contextDocument, obj, configuration, false).getValue(true);
        }
        HashMap<Path, Object> map = this.documentPathCache;
        if (!map.containsKey(path)) {
            Object value = compiledPath.evaluate(obj, obj, configuration, false).getValue(true);
            map.put(path, value);
            return value;
        }
        logger.debug("Using cached result for root path: " + compiledPath.root.toString());
        return map.get(path);
    }
}

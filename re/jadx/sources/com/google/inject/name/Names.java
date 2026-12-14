package com.google.inject.name;

import com.google.inject.Binder;
import com.google.inject.Key;
import java.lang.annotation.Annotation;
import java.util.Enumeration;
import java.util.Iterator;
import java.util.Map;
import java.util.Properties;

/* JADX INFO: loaded from: classes15.dex */
public class Names {
    private Names() {
    }

    public static void bindProperties(Binder binder, Map<String, String> map) {
        binder.skipSources();
        Iterator<Map.Entry<String, String>> it = map.entrySet().iterator();
        if (it.hasNext()) {
            Map.Entry<String, String> next = it.next();
            String key = next.getKey();
            next.getValue();
            Key.get(String.class, (Annotation) new NamedImpl(key));
            throw null;
        }
    }

    public static void bindProperties(Binder binder, Properties properties) {
        binder.skipSources();
        Enumeration<?> enumerationPropertyNames = properties.propertyNames();
        if (enumerationPropertyNames.hasMoreElements()) {
            String str = (String) enumerationPropertyNames.nextElement();
            properties.getProperty(str);
            Key.get(String.class, (Annotation) new NamedImpl(str));
            throw null;
        }
    }

    public static Named named(String str) {
        return new NamedImpl(str);
    }
}

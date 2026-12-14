package com.squareup.otto;

import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline0;
import defpackage.MetricSchema$$ExternalSyntheticOutline3;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes19.dex */
public final class AnnotatedHandlerFinder {
    private static final Map<Class<?>, Map<Class<?>, Method>> PRODUCERS_CACHE = new HashMap();
    private static final Map<Class<?>, Map<Class<?>, Set<Method>>> SUBSCRIBERS_CACHE = new HashMap();

    private AnnotatedHandlerFinder() {
    }

    public static Map<Class<?>, EventProducer> findAllProducers(Object obj) {
        Class<?> cls = obj.getClass();
        HashMap map = new HashMap();
        Map<Class<?>, Map<Class<?>, Method>> map2 = PRODUCERS_CACHE;
        if (!map2.containsKey(cls)) {
            loadAnnotatedMethods(cls);
        }
        Map<Class<?>, Method> map3 = map2.get(cls);
        if (!map3.isEmpty()) {
            for (Map.Entry<Class<?>, Method> entry : map3.entrySet()) {
                map.put(entry.getKey(), new EventProducer(obj, entry.getValue()));
            }
        }
        return map;
    }

    public static Map<Class<?>, Set<EventHandler>> findAllSubscribers(Object obj) {
        Class<?> cls = obj.getClass();
        HashMap map = new HashMap();
        Map<Class<?>, Map<Class<?>, Set<Method>>> map2 = SUBSCRIBERS_CACHE;
        if (!map2.containsKey(cls)) {
            loadAnnotatedMethods(cls);
        }
        Map<Class<?>, Set<Method>> map3 = map2.get(cls);
        if (!map3.isEmpty()) {
            for (Map.Entry<Class<?>, Set<Method>> entry : map3.entrySet()) {
                HashSet hashSet = new HashSet();
                Iterator<Method> it = entry.getValue().iterator();
                while (it.hasNext()) {
                    hashSet.add(new EventHandler(obj, it.next()));
                }
                map.put(entry.getKey(), hashSet);
            }
        }
        return map;
    }

    private static void loadAnnotatedMethods(Class<?> cls) {
        HashMap map = new HashMap();
        HashMap map2 = new HashMap();
        for (Method method : cls.getDeclaredMethods()) {
            if (method.isAnnotationPresent(Subscribe.class)) {
                Class<?>[] parameterTypes = method.getParameterTypes();
                if (parameterTypes.length != 1) {
                    StringBuilder sb = new StringBuilder("Method ");
                    sb.append(method);
                    sb.append(" has @Subscribe annotation but requires ");
                    throw new IllegalArgumentException(ExifInterface$$ExternalSyntheticOutline0.m(" arguments.  Methods must require a single argument.", parameterTypes.length, sb));
                }
                Class<?> cls2 = parameterTypes[0];
                if (cls2.isInterface()) {
                    throw new IllegalArgumentException("Method " + method + " has @Subscribe annotation on " + cls2 + " which is an interface.  Subscription must be on a concrete class type.");
                }
                if ((1 & method.getModifiers()) == 0) {
                    throw new IllegalArgumentException("Method " + method + " has @Subscribe annotation on " + cls2 + " but is not 'public'.");
                }
                Set hashSet = (Set) map.get(cls2);
                if (hashSet == null) {
                    hashSet = new HashSet();
                    map.put(cls2, hashSet);
                }
                hashSet.add(method);
            } else if (method.isAnnotationPresent(Produce.class)) {
                Class<?>[] parameterTypes2 = method.getParameterTypes();
                if (parameterTypes2.length != 0) {
                    StringBuilder sb2 = new StringBuilder("Method ");
                    sb2.append(method);
                    sb2.append("has @Produce annotation but requires ");
                    throw new IllegalArgumentException(ExifInterface$$ExternalSyntheticOutline0.m(" arguments.  Methods must require zero arguments.", parameterTypes2.length, sb2));
                }
                if (method.getReturnType() == Void.class) {
                    throw new IllegalArgumentException("Method " + method + " has a return type of void.  Must declare a non-void type.");
                }
                Class<?> returnType = method.getReturnType();
                if (returnType.isInterface()) {
                    throw new IllegalArgumentException("Method " + method + " has @Produce annotation on " + returnType + " which is an interface.  Producers must return a concrete class type.");
                }
                if ((1 & method.getModifiers()) == 0) {
                    throw new IllegalArgumentException("Method " + method + " has @Produce annotation on " + returnType + " but is not 'public'.");
                }
                if (map2.containsKey(returnType)) {
                    throw new IllegalArgumentException(MetricSchema$$ExternalSyntheticOutline3.m(returnType, "Producer for type ", " has already been registered."));
                }
                map2.put(returnType, method);
            } else {
                continue;
            }
        }
        PRODUCERS_CACHE.put(cls, map2);
        SUBSCRIBERS_CACHE.put(cls, map);
    }
}

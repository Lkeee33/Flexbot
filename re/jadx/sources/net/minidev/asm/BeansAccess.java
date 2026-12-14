package net.minidev.asm;

import androidx.browser.trusted.TrustedWebActivityServiceConnection$$ExternalSyntheticOutline0;
import defpackage.GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.LinkedList;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes20.dex */
public abstract class BeansAccess<T> {
    private static ConcurrentHashMap<Class<?>, BeansAccess<?>> cache = new ConcurrentHashMap<>();
    public Accessor[] accs;
    public HashMap<String, Accessor> map;

    private static void addAlias(BeansAccess<?> beansAccess, HashMap<String, String> map) {
        if (map == null) {
            return;
        }
        HashMap map2 = new HashMap();
        for (Map.Entry<String, String> entry : map.entrySet()) {
            Accessor accessor = beansAccess.map.get(entry.getValue());
            if (accessor != null) {
                map2.put(entry.getValue(), accessor);
            }
        }
        beansAccess.map.putAll(map2);
    }

    public static <P> BeansAccess<P> get(Class<P> cls) {
        return get(cls, null);
    }

    public static <P> BeansAccess<P> get(Class<P> cls, FieldFilter fieldFilter) {
        Class<?> clsBulid;
        BeansAccess<P> beansAccess = (BeansAccess) cache.get(cls);
        if (beansAccess != null) {
            return beansAccess;
        }
        Accessor[] accessors = ASMUtil.getAccessors(cls, fieldFilter);
        String name = cls.getName();
        String strM = name.startsWith("java.util.") ? GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0.m("net.minidev.asm.", name, "AccAccess") : name.concat("AccAccess");
        DynamicClassLoader dynamicClassLoader = new DynamicClassLoader(cls.getClassLoader());
        try {
            clsBulid = dynamicClassLoader.loadClass(strM);
        } catch (ClassNotFoundException unused) {
            clsBulid = null;
        }
        LinkedList<Class<?>> parents = getParents(cls);
        int i2 = 0;
        if (clsBulid == null) {
            BeansAccessBuilder beansAccessBuilder = new BeansAccessBuilder(cls, accessors, dynamicClassLoader);
            Iterator<Class<?>> it = parents.iterator();
            while (it.hasNext()) {
                LinkedHashSet<Class<?>> linkedHashSet = BeansAccessConfig.classMapper.get(it.next());
                if (linkedHashSet != null) {
                    Iterator<T> it2 = linkedHashSet.iterator();
                    while (it2.hasNext()) {
                        Class cls2 = (Class) it2.next();
                        if (cls2 != null) {
                            for (Method method : cls2.getMethods()) {
                                if ((method.getModifiers() & 8) != 0) {
                                    Class<?>[] parameterTypes = method.getParameterTypes();
                                    if (parameterTypes.length == 1 && parameterTypes[0].equals(Object.class)) {
                                        Class<?> returnType = method.getReturnType();
                                        if (!returnType.equals(Void.TYPE)) {
                                            beansAccessBuilder.convMtds.put(returnType, method);
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
            clsBulid = beansAccessBuilder.bulid();
        }
        try {
            BeansAccess<P> beansAccess2 = (BeansAccess) clsBulid.newInstance();
            beansAccess2.accs = accessors;
            beansAccess2.map = new HashMap<>();
            int length = accessors.length;
            int i3 = 0;
            while (i2 < length) {
                Accessor accessor = accessors[i2];
                accessor.index = i3;
                beansAccess2.map.put(accessor.fieldName, accessor);
                i2++;
                i3++;
            }
            cache.putIfAbsent(cls, beansAccess2);
            Iterator<Class<?>> it3 = parents.iterator();
            while (it3.hasNext()) {
                addAlias(beansAccess2, BeansAccessConfig.classFiledNameMapper.get(it3.next()));
            }
            return beansAccess2;
        } catch (Exception e2) {
            throw new RuntimeException(TrustedWebActivityServiceConnection$$ExternalSyntheticOutline0.m("Error constructing accessor class: ", strM), e2);
        }
    }

    private static LinkedList<Class<?>> getParents(Class<?> cls) {
        LinkedList<Class<?>> linkedList = new LinkedList<>();
        while (cls != null && !cls.equals(Object.class)) {
            linkedList.addLast(cls);
            for (Class<?> cls2 : cls.getInterfaces()) {
                linkedList.addLast(cls2);
            }
            cls = cls.getSuperclass();
        }
        linkedList.addLast(Object.class);
        return linkedList;
    }

    public abstract Object get();

    public abstract T newInstance();

    public abstract void set();
}

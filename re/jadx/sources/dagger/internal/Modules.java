package dagger.internal;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes19.dex */
public final class Modules {
    private Modules() {
    }

    private static void collectIncludedModulesRecursively(Loader loader, ModuleAdapter<?> moduleAdapter, Map<Class<?>, ModuleAdapter<?>> map) {
        for (Class<?> cls : moduleAdapter.includes) {
            if (!map.containsKey(cls)) {
                ModuleAdapter<?> moduleAdapter2 = loader.getModuleAdapter(cls);
                map.put(cls, moduleAdapter2);
                collectIncludedModulesRecursively(loader, moduleAdapter2, map);
            }
        }
    }

    public static Map<ModuleAdapter<?>, Object> loadModules(Loader loader, Object[] objArr) {
        LinkedHashMap linkedHashMap = new LinkedHashMap(objArr.length);
        for (int i2 = 0; i2 < objArr.length; i2++) {
            Object obj = objArr[i2];
            if (obj instanceof Class) {
                ModuleAdapter moduleAdapter = loader.getModuleAdapter((Class) obj);
                linkedHashMap.put(moduleAdapter, moduleAdapter.newModule());
            } else {
                linkedHashMap.put(loader.getModuleAdapter(obj.getClass()), objArr[i2]);
            }
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(linkedHashMap);
        LinkedHashMap linkedHashMap3 = new LinkedHashMap();
        Iterator it = linkedHashMap.keySet().iterator();
        while (it.hasNext()) {
            collectIncludedModulesRecursively(loader, (ModuleAdapter) it.next(), linkedHashMap3);
        }
        for (ModuleAdapter moduleAdapter2 : linkedHashMap3.values()) {
            if (!linkedHashMap2.containsKey(moduleAdapter2)) {
                linkedHashMap2.put(moduleAdapter2, moduleAdapter2.newModule());
            }
        }
        return linkedHashMap2;
    }
}

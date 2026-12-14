package lombok.launch;

import java.lang.reflect.InvocationTargetException;
import java.util.Arrays;

/* JADX INFO: loaded from: classes20.dex */
public class Main {
    private static ShadowClassLoader classLoader;

    public static synchronized ClassLoader getShadowClassLoader() {
        try {
            if (classLoader == null) {
                classLoader = new ShadowClassLoader(Main.class.getClassLoader(), Arrays.asList(new String[0]), Arrays.asList("lombok.patcher.Symbols"));
            }
        } catch (Throwable th) {
            throw th;
        }
        return classLoader;
    }

    public static void main(String[] strArr) throws Throwable {
        try {
            getShadowClassLoader().loadClass("lombok.core.Main").getMethod("main", String[].class).invoke(null, strArr);
        } catch (InvocationTargetException e2) {
            throw e2.getCause();
        }
    }

    public static synchronized void prependClassLoader(ClassLoader classLoader2) {
        getShadowClassLoader();
        ShadowClassLoader shadowClassLoader = classLoader;
        if (classLoader2 == null) {
            shadowClassLoader.getClass();
        } else if (classLoader2 != shadowClassLoader.getParent()) {
            shadowClassLoader.prependedParentLoaders.add(classLoader2);
        }
    }
}

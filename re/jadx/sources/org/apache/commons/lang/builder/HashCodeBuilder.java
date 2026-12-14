package org.apache.commons.lang.builder;

import java.lang.reflect.AccessibleObject;
import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.util.Collection;
import java.util.HashSet;
import java.util.Set;
import org.apache.commons.lang.ArrayUtils;

/* JADX INFO: loaded from: classes20.dex */
public class HashCodeBuilder {
    private static final ThreadLocal REGISTRY = new ThreadLocal();
    static /* synthetic */ Class class$org$apache$commons$lang$builder$HashCodeBuilder;
    public final int iConstant;
    public int iTotal;

    public HashCodeBuilder() {
        this.iConstant = 37;
        this.iTotal = 17;
    }

    public HashCodeBuilder(int i2, int i3) {
        this.iTotal = 0;
        if (i2 == 0) {
            throw new IllegalArgumentException("HashCodeBuilder requires a non zero initial value");
        }
        if (i2 % 2 == 0) {
            throw new IllegalArgumentException("HashCodeBuilder requires an odd initial value");
        }
        if (i3 == 0) {
            throw new IllegalArgumentException("HashCodeBuilder requires a non zero multiplier");
        }
        if (i3 % 2 == 0) {
            throw new IllegalArgumentException("HashCodeBuilder requires an odd multiplier");
        }
        this.iConstant = i3;
        this.iTotal = i2;
    }

    public static /* synthetic */ Class class$(String str) {
        try {
            return Class.forName(str);
        } catch (ClassNotFoundException e2) {
            throw new NoClassDefFoundError(e2.getMessage());
        }
    }

    public static Set getRegistry() {
        return (Set) REGISTRY.get();
    }

    public static boolean isRegistered(Object obj) {
        Set registry = getRegistry();
        return registry != null && registry.contains(new IDKey(obj));
    }

    private static void reflectionAppend(Object obj, Class cls, HashCodeBuilder hashCodeBuilder, boolean z2, String[] strArr) {
        if (isRegistered(obj)) {
            return;
        }
        try {
            register(obj);
            Field[] declaredFields = cls.getDeclaredFields();
            AccessibleObject.setAccessible(declaredFields, true);
            for (Field field : declaredFields) {
                if (!ArrayUtils.contains(strArr, field.getName()) && field.getName().indexOf(36) == -1 && (z2 || !Modifier.isTransient(field.getModifiers()))) {
                    if (Modifier.isStatic(field.getModifiers())) {
                        continue;
                    } else {
                        try {
                            hashCodeBuilder.append(field.get(obj));
                        } catch (IllegalAccessException unused) {
                            throw new InternalError("Unexpected IllegalAccessException");
                        }
                    }
                }
            }
            unregister(obj);
        } catch (Throwable th) {
            unregister(obj);
            throw th;
        }
    }

    public static int reflectionHashCode(int i2, int i3, Object obj) {
        return reflectionHashCode(i2, i3, obj, false, null, null);
    }

    public static int reflectionHashCode(int i2, int i3, Object obj, boolean z2) {
        return reflectionHashCode(i2, i3, obj, z2, null, null);
    }

    public static int reflectionHashCode(int i2, int i3, Object obj, boolean z2, Class cls) {
        return reflectionHashCode(i2, i3, obj, z2, cls, null);
    }

    public static int reflectionHashCode(int i2, int i3, Object obj, boolean z2, Class cls, String[] strArr) {
        if (obj == null) {
            throw new IllegalArgumentException("The object to build a hash code for must not be null");
        }
        HashCodeBuilder hashCodeBuilder = new HashCodeBuilder(i2, i3);
        Class<?> superclass = obj.getClass();
        reflectionAppend(obj, superclass, hashCodeBuilder, z2, strArr);
        while (superclass.getSuperclass() != null && superclass != cls) {
            superclass = superclass.getSuperclass();
            reflectionAppend(obj, superclass, hashCodeBuilder, z2, strArr);
        }
        return hashCodeBuilder.iTotal;
    }

    public static int reflectionHashCode(Object obj) {
        return reflectionHashCode(17, 37, obj, false, null, null);
    }

    public static int reflectionHashCode(Object obj, Collection collection) {
        return reflectionHashCode(obj, ReflectionToStringBuilder.toNoNullStringArray(collection));
    }

    public static int reflectionHashCode(Object obj, boolean z2) {
        return reflectionHashCode(17, 37, obj, z2, null, null);
    }

    public static int reflectionHashCode(Object obj, String[] strArr) {
        return reflectionHashCode(17, 37, obj, false, null, strArr);
    }

    public static void register(Object obj) {
        Class clsClass$ = class$org$apache$commons$lang$builder$HashCodeBuilder;
        if (clsClass$ == null) {
            clsClass$ = class$("org.apache.commons.lang.builder.HashCodeBuilder");
            class$org$apache$commons$lang$builder$HashCodeBuilder = clsClass$;
        }
        synchronized (clsClass$) {
            try {
                if (getRegistry() == null) {
                    REGISTRY.set(new HashSet());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        getRegistry().add(new IDKey(obj));
    }

    public static void unregister(Object obj) {
        Set registry = getRegistry();
        if (registry != null) {
            registry.remove(new IDKey(obj));
            Class clsClass$ = class$org$apache$commons$lang$builder$HashCodeBuilder;
            if (clsClass$ == null) {
                clsClass$ = class$("org.apache.commons.lang.builder.HashCodeBuilder");
                class$org$apache$commons$lang$builder$HashCodeBuilder = clsClass$;
            }
            synchronized (clsClass$) {
                try {
                    Set registry2 = getRegistry();
                    if (registry2 != null && registry2.isEmpty()) {
                        REGISTRY.set(null);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public final void append(Object obj) {
        int i2 = this.iConstant;
        if (obj == null) {
            this.iTotal *= i2;
            return;
        }
        if (!obj.getClass().isArray()) {
            this.iTotal = obj.hashCode() + (this.iTotal * i2);
            return;
        }
        int i3 = 0;
        if (obj instanceof long[]) {
            long[] jArr = (long[]) obj;
            while (i3 < jArr.length) {
                long j2 = jArr[i3];
                this.iTotal = (this.iTotal * i2) + ((int) (j2 ^ (j2 >> 32)));
                i3++;
            }
            return;
        }
        if (obj instanceof int[]) {
            int[] iArr = (int[]) obj;
            while (i3 < iArr.length) {
                this.iTotal = (this.iTotal * i2) + iArr[i3];
                i3++;
            }
            return;
        }
        if (obj instanceof short[]) {
            short[] sArr = (short[]) obj;
            while (i3 < sArr.length) {
                this.iTotal = (this.iTotal * i2) + sArr[i3];
                i3++;
            }
            return;
        }
        if (obj instanceof char[]) {
            char[] cArr = (char[]) obj;
            while (i3 < cArr.length) {
                this.iTotal = (this.iTotal * i2) + cArr[i3];
                i3++;
            }
            return;
        }
        if (obj instanceof byte[]) {
            byte[] bArr = (byte[]) obj;
            while (i3 < bArr.length) {
                this.iTotal = (this.iTotal * i2) + bArr[i3];
                i3++;
            }
            return;
        }
        if (obj instanceof double[]) {
            double[] dArr = (double[]) obj;
            while (i3 < dArr.length) {
                long jDoubleToLongBits = Double.doubleToLongBits(dArr[i3]);
                this.iTotal = (this.iTotal * i2) + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >> 32)));
                i3++;
            }
            return;
        }
        if (obj instanceof float[]) {
            float[] fArr = (float[]) obj;
            while (i3 < fArr.length) {
                this.iTotal = Float.floatToIntBits(fArr[i3]) + (this.iTotal * i2);
                i3++;
            }
            return;
        }
        if (!(obj instanceof boolean[])) {
            Object[] objArr = (Object[]) obj;
            while (i3 < objArr.length) {
                append(objArr[i3]);
                i3++;
            }
            return;
        }
        boolean[] zArr = (boolean[]) obj;
        while (i3 < zArr.length) {
            this.iTotal = (this.iTotal * i2) + (!zArr[i3] ? 1 : 0);
            i3++;
        }
    }

    public final int hashCode() {
        return this.iTotal;
    }
}

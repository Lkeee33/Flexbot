package org.apache.commons.lang;

import androidx.media3.common.audio.DefaultGainProvider$$ExternalSyntheticLambda0;
import java.io.Serializable;
import java.lang.reflect.Array;
import java.lang.reflect.InvocationTargetException;
import org.apache.commons.lang.exception.CloneFailedException;
import org.apache.commons.lang.reflect.MethodUtils;

/* JADX INFO: loaded from: classes20.dex */
public class ObjectUtils {
    public static final Null NULL = new Null();

    public static class Null implements Serializable {
        private static final long serialVersionUID = 7092611880189329093L;
    }

    public static StringBuffer appendIdentityToString(StringBuffer stringBuffer, Object obj) {
        if (obj == null) {
            return null;
        }
        if (stringBuffer == null) {
            stringBuffer = new StringBuffer();
        }
        stringBuffer.append(obj.getClass().getName());
        stringBuffer.append('@');
        stringBuffer.append(Integer.toHexString(System.identityHashCode(obj)));
        return stringBuffer;
    }

    public static Object clone(Object obj) {
        if (!(obj instanceof Cloneable)) {
            return null;
        }
        if (!obj.getClass().isArray()) {
            try {
                return MethodUtils.invokeMethod(obj, "clone", (Object[]) null);
            } catch (IllegalAccessException e2) {
                throw new CloneFailedException(DefaultGainProvider$$ExternalSyntheticLambda0.m(obj, "Cannot clone Cloneable type "), e2);
            } catch (NoSuchMethodException e3) {
                StringBuffer stringBuffer = new StringBuffer("Cloneable type ");
                stringBuffer.append(obj.getClass().getName());
                stringBuffer.append(" has no clone method");
                throw new CloneFailedException(stringBuffer.toString(), e3);
            } catch (InvocationTargetException e4) {
                throw new CloneFailedException(DefaultGainProvider$$ExternalSyntheticLambda0.m(obj, "Exception cloning Cloneable type "), e4.getTargetException());
            }
        }
        Class<?> componentType = obj.getClass().getComponentType();
        if (!componentType.isPrimitive()) {
            return ((Object[]) obj).clone();
        }
        int length = Array.getLength(obj);
        Object objNewInstance = Array.newInstance(componentType, length);
        while (true) {
            int i2 = length - 1;
            if (length <= 0) {
                return objNewInstance;
            }
            Array.set(objNewInstance, i2, Array.get(obj, i2));
            length = i2;
        }
    }

    public static Object cloneIfPossible(Object obj) {
        Object objClone = clone(obj);
        return objClone == null ? obj : objClone;
    }

    public static int compare(Comparable comparable, Comparable comparable2) {
        return compare(comparable, comparable2, false);
    }

    public static int compare(Comparable comparable, Comparable comparable2, boolean z2) {
        if (comparable == comparable2) {
            return 0;
        }
        if (comparable == null) {
            return z2 ? 1 : -1;
        }
        if (comparable2 == null) {
            return z2 ? -1 : 1;
        }
        return comparable.compareTo(comparable2);
    }

    public static Object defaultIfNull(Object obj, Object obj2) {
        return obj != null ? obj : obj2;
    }

    public static boolean equals(Object obj, Object obj2) {
        if (obj == obj2) {
            return true;
        }
        if (obj == null || obj2 == null) {
            return false;
        }
        return obj.equals(obj2);
    }

    public static int hashCode(Object obj) {
        if (obj == null) {
            return 0;
        }
        return obj.hashCode();
    }

    public static String identityToString(Object obj) {
        if (obj == null) {
            return null;
        }
        StringBuffer stringBuffer = new StringBuffer();
        identityToString(stringBuffer, obj);
        return stringBuffer.toString();
    }

    public static void identityToString(StringBuffer stringBuffer, Object obj) {
        if (obj == null) {
            throw new NullPointerException("Cannot get the toString of a null identity");
        }
        stringBuffer.append(obj.getClass().getName());
        stringBuffer.append('@');
        stringBuffer.append(Integer.toHexString(System.identityHashCode(obj)));
    }

    public static Object max(Comparable comparable, Comparable comparable2) {
        return compare(comparable, comparable2, false) >= 0 ? comparable : comparable2;
    }

    public static Object min(Comparable comparable, Comparable comparable2) {
        return compare(comparable, comparable2, true) <= 0 ? comparable : comparable2;
    }

    public static boolean notEqual(Object obj, Object obj2) {
        return !equals(obj, obj2);
    }

    public static String toString(Object obj) {
        return obj == null ? "" : obj.toString();
    }

    public static String toString(Object obj, String str) {
        return obj == null ? str : obj.toString();
    }
}

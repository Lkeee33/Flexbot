package org.apache.commons.lang3;

import androidx.constraintlayout.core.state.Transition$$ExternalSyntheticLambda2;
import androidx.media3.common.audio.DefaultGainProvider$$ExternalSyntheticLambda0;
import androidx.navigation.NavType$$ExternalSyntheticOutline0;
import java.io.IOException;
import java.io.Serializable;
import java.lang.reflect.Array;
import java.lang.reflect.InvocationTargetException;
import java.time.Duration;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.TreeSet;
import java.util.function.Supplier;
import org.apache.commons.lang3.exception.CloneFailedException;
import org.apache.commons.lang3.mutable.MutableInt;
import org.apache.commons.lang3.text.StrBuilder;
import org.apache.commons.lang3.time.DurationUtils;

/* JADX INFO: loaded from: classes20.dex */
public class ObjectUtils {
    private static final char AT_SIGN = '@';
    public static final Null NULL = new Null();

    public static class Null implements Serializable {
        private static final long serialVersionUID = 7092611880189329093L;
    }

    public static byte CONST(byte b2) {
        return b2;
    }

    public static char CONST(char c2) {
        return c2;
    }

    public static double CONST(double d2) {
        return d2;
    }

    public static float CONST(float f2) {
        return f2;
    }

    public static int CONST(int i2) {
        return i2;
    }

    public static long CONST(long j2) {
        return j2;
    }

    public static <T> T CONST(T t2) {
        return t2;
    }

    public static short CONST(short s2) {
        return s2;
    }

    public static boolean CONST(boolean z2) {
        return z2;
    }

    public static byte CONST_BYTE(int i2) {
        if (i2 < -128 || i2 > 127) {
            throw new IllegalArgumentException(Transition$$ExternalSyntheticLambda2.m(i2, "Supplied value must be a valid byte literal between -128 and 127: [", "]"));
        }
        return (byte) i2;
    }

    public static short CONST_SHORT(int i2) {
        if (i2 < -32768 || i2 > 32767) {
            throw new IllegalArgumentException(Transition$$ExternalSyntheticLambda2.m(i2, "Supplied value must be a valid byte literal between -32768 and 32767: [", "]"));
        }
        return (short) i2;
    }

    public static boolean allNotNull(Object... objArr) {
        if (objArr == null) {
            return false;
        }
        for (Object obj : objArr) {
            if (obj == null) {
                return false;
            }
        }
        return true;
    }

    public static boolean allNull(Object... objArr) {
        return !anyNotNull(objArr);
    }

    public static boolean anyNotNull(Object... objArr) {
        return firstNonNull(objArr) != null;
    }

    public static boolean anyNull(Object... objArr) {
        return !allNotNull(objArr);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static <T> T clone(T t2) {
        if (!(t2 instanceof Cloneable)) {
            return null;
        }
        if (!t2.getClass().isArray()) {
            try {
                return (T) t2.getClass().getMethod("clone", null).invoke(t2, null);
            } catch (IllegalAccessException e2) {
                throw new CloneFailedException(DefaultGainProvider$$ExternalSyntheticLambda0.m(t2, "Cannot clone Cloneable type "), e2);
            } catch (NoSuchMethodException e3) {
                throw new CloneFailedException(NavType$$ExternalSyntheticOutline0.m(new StringBuilder("Cloneable type "), t2, " has no clone method"), e3);
            } catch (InvocationTargetException e4) {
                throw new CloneFailedException(DefaultGainProvider$$ExternalSyntheticLambda0.m(t2, "Exception cloning Cloneable type "), e4.getCause());
            }
        }
        Class<?> componentType = t2.getClass().getComponentType();
        if (!componentType.isPrimitive()) {
            return (T) ((Object[]) t2).clone();
        }
        int length = Array.getLength(t2);
        T t3 = (T) Array.newInstance(componentType, length);
        while (true) {
            int i2 = length - 1;
            if (length <= 0) {
                return t3;
            }
            Array.set(t3, i2, Array.get(t2, i2));
            length = i2;
        }
    }

    public static <T> T cloneIfPossible(T t2) {
        T t3 = (T) clone(t2);
        return t3 == null ? t2 : t3;
    }

    public static <T extends Comparable<? super T>> int compare(T t2, T t3) {
        return compare(t2, t3, false);
    }

    public static <T extends Comparable<? super T>> int compare(T t2, T t3, boolean z2) {
        if (t2 == t3) {
            return 0;
        }
        if (t2 == null) {
            return z2 ? 1 : -1;
        }
        if (t3 == null) {
            return z2 ? -1 : 1;
        }
        return t2.compareTo(t3);
    }

    public static <T> T defaultIfNull(T t2, T t3) {
        return t2 != null ? t2 : t3;
    }

    @Deprecated
    public static boolean equals(Object obj, Object obj2) {
        if (obj == obj2) {
            return true;
        }
        if (obj == null || obj2 == null) {
            return false;
        }
        return obj.equals(obj2);
    }

    @SafeVarargs
    public static <T> T firstNonNull(T... tArr) {
        if (tArr == null) {
            return null;
        }
        for (T t2 : tArr) {
            if (t2 != null) {
                return t2;
            }
        }
        return null;
    }

    @SafeVarargs
    public static <T> T getFirstNonNull(Supplier<T>... supplierArr) {
        T t2;
        if (supplierArr == null) {
            return null;
        }
        for (Supplier<T> supplier : supplierArr) {
            if (supplier != null && (t2 = supplier.get()) != null) {
                return t2;
            }
        }
        return null;
    }

    public static <T> T getIfNull(T t2, Supplier<T> supplier) {
        if (t2 != null) {
            return t2;
        }
        if (supplier == null) {
            return null;
        }
        return supplier.get();
    }

    @Deprecated
    public static int hashCode(Object obj) {
        if (obj == null) {
            return 0;
        }
        return obj.hashCode();
    }

    @Deprecated
    public static int hashCodeMulti(Object... objArr) {
        int iHashCode = 1;
        if (objArr != null) {
            for (Object obj : objArr) {
                iHashCode = (iHashCode * 31) + hashCode(obj);
            }
        }
        return iHashCode;
    }

    public static String identityToString(Object obj) {
        if (obj == null) {
            return null;
        }
        String name = obj.getClass().getName();
        String hexString = Integer.toHexString(System.identityHashCode(obj));
        StringBuilder sb = new StringBuilder(hexString.length() + name.length() + 1);
        sb.append(name);
        sb.append(AT_SIGN);
        sb.append(hexString);
        return sb.toString();
    }

    public static void identityToString(Appendable appendable, Object obj) throws IOException {
        Validate.notNull(obj, "object", new Object[0]);
        appendable.append(obj.getClass().getName()).append(AT_SIGN).append(Integer.toHexString(System.identityHashCode(obj)));
    }

    public static void identityToString(StringBuffer stringBuffer, Object obj) {
        Validate.notNull(obj, "object", new Object[0]);
        String name = obj.getClass().getName();
        String hexString = Integer.toHexString(System.identityHashCode(obj));
        stringBuffer.ensureCapacity(hexString.length() + name.length() + stringBuffer.length() + 1);
        stringBuffer.append(name);
        stringBuffer.append(AT_SIGN);
        stringBuffer.append(hexString);
    }

    public static void identityToString(StringBuilder sb, Object obj) {
        Validate.notNull(obj, "object", new Object[0]);
        String name = obj.getClass().getName();
        String hexString = Integer.toHexString(System.identityHashCode(obj));
        sb.ensureCapacity(hexString.length() + name.length() + sb.length() + 1);
        sb.append(name);
        sb.append(AT_SIGN);
        sb.append(hexString);
    }

    @Deprecated
    public static void identityToString(StrBuilder strBuilder, Object obj) {
        Validate.notNull(obj, "object", new Object[0]);
        String name = obj.getClass().getName();
        String hexString = Integer.toHexString(System.identityHashCode(obj));
        strBuilder.ensureCapacity(hexString.length() + name.length() + strBuilder.size + 1);
        strBuilder.append(name);
        strBuilder.ensureCapacity(strBuilder.size + 1);
        char[] cArr = strBuilder.buffer;
        int i2 = strBuilder.size;
        strBuilder.size = i2 + 1;
        cArr[i2] = AT_SIGN;
        strBuilder.append(hexString);
    }

    public static boolean isEmpty(Object obj) {
        if (obj == null) {
            return true;
        }
        if (obj instanceof CharSequence) {
            return ((CharSequence) obj).length() == 0;
        }
        if (obj.getClass().isArray()) {
            return Array.getLength(obj) == 0;
        }
        if (obj instanceof Collection) {
            return ((Collection) obj).isEmpty();
        }
        if (obj instanceof Map) {
            return ((Map) obj).isEmpty();
        }
        return false;
    }

    public static boolean isNotEmpty(Object obj) {
        return !isEmpty(obj);
    }

    @SafeVarargs
    public static <T extends Comparable<? super T>> T max(T... tArr) {
        T t2 = null;
        if (tArr != null) {
            for (T t3 : tArr) {
                if (compare(t3, t2, false) > 0) {
                    t2 = t3;
                }
            }
        }
        return t2;
    }

    @SafeVarargs
    public static <T extends Comparable<? super T>> T median(T... tArr) {
        Validate.notEmpty(tArr);
        Validate.noNullElements(tArr);
        TreeSet treeSet = new TreeSet();
        Collections.addAll(treeSet, tArr);
        return (T) treeSet.toArray()[(treeSet.size() - 1) / 2];
    }

    @SafeVarargs
    public static <T> T median(Comparator<T> comparator, T... tArr) {
        Validate.notEmpty(tArr, "null/empty items", new Object[0]);
        Validate.noNullElements(tArr);
        Validate.notNull(comparator, "comparator", new Object[0]);
        TreeSet treeSet = new TreeSet(comparator);
        Collections.addAll(treeSet, tArr);
        return (T) treeSet.toArray()[(treeSet.size() - 1) / 2];
    }

    @SafeVarargs
    public static <T extends Comparable<? super T>> T min(T... tArr) {
        T t2 = null;
        if (tArr != null) {
            for (T t3 : tArr) {
                if (compare(t3, t2, true) < 0) {
                    t2 = t3;
                }
            }
        }
        return t2;
    }

    @SafeVarargs
    public static <T> T mode(T... tArr) {
        if (!ArrayUtils.isNotEmpty(tArr)) {
            return null;
        }
        HashMap map = new HashMap(tArr.length);
        int i2 = 0;
        for (T t2 : tArr) {
            MutableInt mutableInt = (MutableInt) map.get(t2);
            if (mutableInt == null) {
                map.put(t2, new MutableInt(0));
            } else {
                mutableInt.increment();
            }
        }
        while (true) {
            T t3 = null;
            for (Map.Entry entry : map.entrySet()) {
                int i3 = ((MutableInt) entry.getValue()).value;
                if (i3 != i2) {
                    if (i3 > i2) {
                        t3 = (T) entry.getKey();
                        i2 = i3;
                    }
                }
            }
            return t3;
        }
    }

    public static boolean notEqual(Object obj, Object obj2) {
        return !equals(obj, obj2);
    }

    public static <T> T requireNonEmpty(T t2) {
        return (T) requireNonEmpty(t2, "object");
    }

    public static <T> T requireNonEmpty(T t2, String str) {
        Objects.requireNonNull(t2, str);
        if (isEmpty(t2)) {
            throw new IllegalArgumentException(str);
        }
        return t2;
    }

    @Deprecated
    public static String toString(Object obj) {
        return obj == null ? "" : obj.toString();
    }

    @Deprecated
    public static String toString(Object obj, String str) {
        return obj == null ? str : obj.toString();
    }

    public static String toString(Object obj, Supplier<String> supplier) {
        if (obj != null) {
            return obj.toString();
        }
        if (supplier == null) {
            return null;
        }
        return supplier.get();
    }

    public static void wait(Object obj, Duration duration) throws Throwable {
        obj.getClass();
        DurationUtils.accept(new ObjectUtils$$ExternalSyntheticLambda0(obj), DurationUtils.zeroIfNull(duration));
    }
}

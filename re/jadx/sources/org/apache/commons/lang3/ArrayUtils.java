package org.apache.commons.lang3;

import androidx.camera.video.Recorder$$ExternalSyntheticLambda17;
import androidx.constraintlayout.core.state.Transition$$ExternalSyntheticLambda2;
import coil3.EventListener$Factory$$ExternalSyntheticLambda0;
import java.lang.reflect.Array;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Type;
import java.util.BitSet;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Map;
import java.util.Random;
import org.apache.commons.lang3.builder.EqualsBuilder;
import org.apache.commons.lang3.builder.HashCodeBuilder;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import org.apache.commons.lang3.math.NumberUtils;
import org.apache.commons.lang3.mutable.MutableInt;

/* JADX INFO: loaded from: classes20.dex */
public class ArrayUtils {
    public static final int INDEX_NOT_FOUND = -1;
    public static final boolean[] EMPTY_BOOLEAN_ARRAY = new boolean[0];
    public static final Boolean[] EMPTY_BOOLEAN_OBJECT_ARRAY = new Boolean[0];
    public static final byte[] EMPTY_BYTE_ARRAY = new byte[0];
    public static final Byte[] EMPTY_BYTE_OBJECT_ARRAY = new Byte[0];
    public static final char[] EMPTY_CHAR_ARRAY = new char[0];
    public static final Character[] EMPTY_CHARACTER_OBJECT_ARRAY = new Character[0];
    public static final Class<?>[] EMPTY_CLASS_ARRAY = new Class[0];
    public static final double[] EMPTY_DOUBLE_ARRAY = new double[0];
    public static final Double[] EMPTY_DOUBLE_OBJECT_ARRAY = new Double[0];
    public static final Field[] EMPTY_FIELD_ARRAY = new Field[0];
    public static final float[] EMPTY_FLOAT_ARRAY = new float[0];
    public static final Float[] EMPTY_FLOAT_OBJECT_ARRAY = new Float[0];
    public static final int[] EMPTY_INT_ARRAY = new int[0];
    public static final Integer[] EMPTY_INTEGER_OBJECT_ARRAY = new Integer[0];
    public static final long[] EMPTY_LONG_ARRAY = new long[0];
    public static final Long[] EMPTY_LONG_OBJECT_ARRAY = new Long[0];
    public static final Method[] EMPTY_METHOD_ARRAY = new Method[0];
    public static final Object[] EMPTY_OBJECT_ARRAY = new Object[0];
    public static final short[] EMPTY_SHORT_ARRAY = new short[0];
    public static final Short[] EMPTY_SHORT_OBJECT_ARRAY = new Short[0];
    public static final String[] EMPTY_STRING_ARRAY = new String[0];
    public static final Throwable[] EMPTY_THROWABLE_ARRAY = new Throwable[0];
    public static final Type[] EMPTY_TYPE_ARRAY = new Type[0];

    private static Object add(Object obj, int i2, Object obj2, Class<?> cls) {
        if (obj == null) {
            if (i2 != 0) {
                throw new IndexOutOfBoundsException(Transition$$ExternalSyntheticLambda2.m(i2, "Index: ", ", Length: 0"));
            }
            Object objNewInstance = Array.newInstance(cls, 1);
            Array.set(objNewInstance, 0, obj2);
            return objNewInstance;
        }
        int length = Array.getLength(obj);
        if (i2 > length || i2 < 0) {
            throw new IndexOutOfBoundsException(EventListener$Factory$$ExternalSyntheticLambda0.m(i2, length, "Index: ", ", Length: "));
        }
        Object objNewInstance2 = Array.newInstance(cls, length + 1);
        System.arraycopy(obj, 0, objNewInstance2, 0, i2);
        Array.set(objNewInstance2, i2, obj2);
        if (i2 < length) {
            System.arraycopy(obj, i2, objNewInstance2, i2 + 1, length - i2);
        }
        return objNewInstance2;
    }

    public static byte[] add(byte[] bArr, byte b2) {
        byte[] bArr2 = (byte[]) copyArrayGrow1(bArr, Byte.TYPE);
        bArr2[bArr2.length - 1] = b2;
        return bArr2;
    }

    @Deprecated
    public static byte[] add(byte[] bArr, int i2, byte b2) {
        return (byte[]) add(bArr, i2, Byte.valueOf(b2), Byte.TYPE);
    }

    public static char[] add(char[] cArr, char c2) {
        char[] cArr2 = (char[]) copyArrayGrow1(cArr, Character.TYPE);
        cArr2[cArr2.length - 1] = c2;
        return cArr2;
    }

    @Deprecated
    public static char[] add(char[] cArr, int i2, char c2) {
        return (char[]) add(cArr, i2, Character.valueOf(c2), Character.TYPE);
    }

    public static double[] add(double[] dArr, double d2) {
        double[] dArr2 = (double[]) copyArrayGrow1(dArr, Double.TYPE);
        dArr2[dArr2.length - 1] = d2;
        return dArr2;
    }

    @Deprecated
    public static double[] add(double[] dArr, int i2, double d2) {
        return (double[]) add(dArr, i2, Double.valueOf(d2), Double.TYPE);
    }

    public static float[] add(float[] fArr, float f2) {
        float[] fArr2 = (float[]) copyArrayGrow1(fArr, Float.TYPE);
        fArr2[fArr2.length - 1] = f2;
        return fArr2;
    }

    @Deprecated
    public static float[] add(float[] fArr, int i2, float f2) {
        return (float[]) add(fArr, i2, Float.valueOf(f2), Float.TYPE);
    }

    public static int[] add(int[] iArr, int i2) {
        int[] iArr2 = (int[]) copyArrayGrow1(iArr, Integer.TYPE);
        iArr2[iArr2.length - 1] = i2;
        return iArr2;
    }

    @Deprecated
    public static int[] add(int[] iArr, int i2, int i3) {
        return (int[]) add(iArr, i2, Integer.valueOf(i3), Integer.TYPE);
    }

    @Deprecated
    public static long[] add(long[] jArr, int i2, long j2) {
        return (long[]) add(jArr, i2, Long.valueOf(j2), Long.TYPE);
    }

    public static long[] add(long[] jArr, long j2) {
        long[] jArr2 = (long[]) copyArrayGrow1(jArr, Long.TYPE);
        jArr2[jArr2.length - 1] = j2;
        return jArr2;
    }

    @Deprecated
    public static <T> T[] add(T[] tArr, int i2, T t2) {
        Class<?> componentType;
        if (tArr != null) {
            componentType = tArr.getClass().getComponentType();
        } else {
            if (t2 == null) {
                throw new IllegalArgumentException("Array and element cannot both be null");
            }
            componentType = t2.getClass();
        }
        return (T[]) ((Object[]) add(tArr, i2, t2, componentType));
    }

    public static <T> T[] add(T[] tArr, T t2) {
        Class<?> componentType;
        if (tArr != null) {
            componentType = tArr.getClass().getComponentType();
        } else {
            if (t2 == null) {
                throw new IllegalArgumentException("Arguments cannot both be null");
            }
            componentType = t2.getClass();
        }
        T[] tArr2 = (T[]) ((Object[]) copyArrayGrow1(tArr, componentType));
        tArr2[tArr2.length - 1] = t2;
        return tArr2;
    }

    @Deprecated
    public static short[] add(short[] sArr, int i2, short s2) {
        return (short[]) add(sArr, i2, Short.valueOf(s2), Short.TYPE);
    }

    public static short[] add(short[] sArr, short s2) {
        short[] sArr2 = (short[]) copyArrayGrow1(sArr, Short.TYPE);
        sArr2[sArr2.length - 1] = s2;
        return sArr2;
    }

    @Deprecated
    public static boolean[] add(boolean[] zArr, int i2, boolean z2) {
        return (boolean[]) add(zArr, i2, Boolean.valueOf(z2), Boolean.TYPE);
    }

    public static boolean[] add(boolean[] zArr, boolean z2) {
        boolean[] zArr2 = (boolean[]) copyArrayGrow1(zArr, Boolean.TYPE);
        zArr2[zArr2.length - 1] = z2;
        return zArr2;
    }

    public static byte[] addAll(byte[] bArr, byte... bArr2) {
        if (bArr == null) {
            return clone(bArr2);
        }
        if (bArr2 == null) {
            return clone(bArr);
        }
        byte[] bArr3 = new byte[bArr.length + bArr2.length];
        System.arraycopy(bArr, 0, bArr3, 0, bArr.length);
        System.arraycopy(bArr2, 0, bArr3, bArr.length, bArr2.length);
        return bArr3;
    }

    public static char[] addAll(char[] cArr, char... cArr2) {
        if (cArr == null) {
            return clone(cArr2);
        }
        if (cArr2 == null) {
            return clone(cArr);
        }
        char[] cArr3 = new char[cArr.length + cArr2.length];
        System.arraycopy(cArr, 0, cArr3, 0, cArr.length);
        System.arraycopy(cArr2, 0, cArr3, cArr.length, cArr2.length);
        return cArr3;
    }

    public static double[] addAll(double[] dArr, double... dArr2) {
        if (dArr == null) {
            return clone(dArr2);
        }
        if (dArr2 == null) {
            return clone(dArr);
        }
        double[] dArr3 = new double[dArr.length + dArr2.length];
        System.arraycopy(dArr, 0, dArr3, 0, dArr.length);
        System.arraycopy(dArr2, 0, dArr3, dArr.length, dArr2.length);
        return dArr3;
    }

    public static float[] addAll(float[] fArr, float... fArr2) {
        if (fArr == null) {
            return clone(fArr2);
        }
        if (fArr2 == null) {
            return clone(fArr);
        }
        float[] fArr3 = new float[fArr.length + fArr2.length];
        System.arraycopy(fArr, 0, fArr3, 0, fArr.length);
        System.arraycopy(fArr2, 0, fArr3, fArr.length, fArr2.length);
        return fArr3;
    }

    public static int[] addAll(int[] iArr, int... iArr2) {
        if (iArr == null) {
            return clone(iArr2);
        }
        if (iArr2 == null) {
            return clone(iArr);
        }
        int[] iArr3 = new int[iArr.length + iArr2.length];
        System.arraycopy(iArr, 0, iArr3, 0, iArr.length);
        System.arraycopy(iArr2, 0, iArr3, iArr.length, iArr2.length);
        return iArr3;
    }

    public static long[] addAll(long[] jArr, long... jArr2) {
        if (jArr == null) {
            return clone(jArr2);
        }
        if (jArr2 == null) {
            return clone(jArr);
        }
        long[] jArr3 = new long[jArr.length + jArr2.length];
        System.arraycopy(jArr, 0, jArr3, 0, jArr.length);
        System.arraycopy(jArr2, 0, jArr3, jArr.length, jArr2.length);
        return jArr3;
    }

    public static <T> T[] addAll(T[] tArr, T... tArr2) {
        if (tArr == null) {
            return (T[]) clone(tArr2);
        }
        if (tArr2 == null) {
            return (T[]) clone(tArr);
        }
        Class<?> componentType = tArr.getClass().getComponentType();
        T[] tArr3 = (T[]) ((Object[]) Array.newInstance(componentType, tArr.length + tArr2.length));
        System.arraycopy(tArr, 0, tArr3, 0, tArr.length);
        try {
            System.arraycopy(tArr2, 0, tArr3, tArr.length, tArr2.length);
            return tArr3;
        } catch (ArrayStoreException e2) {
            Class<?> componentType2 = tArr2.getClass().getComponentType();
            if (componentType.isAssignableFrom(componentType2)) {
                throw e2;
            }
            throw new IllegalArgumentException("Cannot store " + componentType2.getName() + " in an array of " + componentType.getName(), e2);
        }
    }

    public static short[] addAll(short[] sArr, short... sArr2) {
        if (sArr == null) {
            return clone(sArr2);
        }
        if (sArr2 == null) {
            return clone(sArr);
        }
        short[] sArr3 = new short[sArr.length + sArr2.length];
        System.arraycopy(sArr, 0, sArr3, 0, sArr.length);
        System.arraycopy(sArr2, 0, sArr3, sArr.length, sArr2.length);
        return sArr3;
    }

    public static boolean[] addAll(boolean[] zArr, boolean... zArr2) {
        if (zArr == null) {
            return clone(zArr2);
        }
        if (zArr2 == null) {
            return clone(zArr);
        }
        boolean[] zArr3 = new boolean[zArr.length + zArr2.length];
        System.arraycopy(zArr, 0, zArr3, 0, zArr.length);
        System.arraycopy(zArr2, 0, zArr3, zArr.length, zArr2.length);
        return zArr3;
    }

    public static byte[] addFirst(byte[] bArr, byte b2) {
        return bArr == null ? add(bArr, b2) : insert(0, bArr, b2);
    }

    public static char[] addFirst(char[] cArr, char c2) {
        return cArr == null ? add(cArr, c2) : insert(0, cArr, c2);
    }

    public static double[] addFirst(double[] dArr, double d2) {
        return dArr == null ? add(dArr, d2) : insert(0, dArr, d2);
    }

    public static float[] addFirst(float[] fArr, float f2) {
        return fArr == null ? add(fArr, f2) : insert(0, fArr, f2);
    }

    public static int[] addFirst(int[] iArr, int i2) {
        return iArr == null ? add(iArr, i2) : insert(0, iArr, i2);
    }

    public static long[] addFirst(long[] jArr, long j2) {
        return jArr == null ? add(jArr, j2) : insert(0, jArr, j2);
    }

    public static <T> T[] addFirst(T[] tArr, T t2) {
        return tArr == null ? (T[]) add(tArr, t2) : (T[]) insert(0, tArr, t2);
    }

    public static short[] addFirst(short[] sArr, short s2) {
        return sArr == null ? add(sArr, s2) : insert(0, sArr, s2);
    }

    public static boolean[] addFirst(boolean[] zArr, boolean z2) {
        return zArr == null ? add(zArr, z2) : insert(0, zArr, z2);
    }

    public static byte[] clone(byte[] bArr) {
        if (bArr == null) {
            return null;
        }
        return (byte[]) bArr.clone();
    }

    public static char[] clone(char[] cArr) {
        if (cArr == null) {
            return null;
        }
        return (char[]) cArr.clone();
    }

    public static double[] clone(double[] dArr) {
        if (dArr == null) {
            return null;
        }
        return (double[]) dArr.clone();
    }

    public static float[] clone(float[] fArr) {
        if (fArr == null) {
            return null;
        }
        return (float[]) fArr.clone();
    }

    public static int[] clone(int[] iArr) {
        if (iArr == null) {
            return null;
        }
        return (int[]) iArr.clone();
    }

    public static long[] clone(long[] jArr) {
        if (jArr == null) {
            return null;
        }
        return (long[]) jArr.clone();
    }

    public static <T> T[] clone(T[] tArr) {
        if (tArr == null) {
            return null;
        }
        return (T[]) ((Object[]) tArr.clone());
    }

    public static short[] clone(short[] sArr) {
        if (sArr == null) {
            return null;
        }
        return (short[]) sArr.clone();
    }

    public static boolean[] clone(boolean[] zArr) {
        if (zArr == null) {
            return null;
        }
        return (boolean[]) zArr.clone();
    }

    public static boolean contains(byte[] bArr, byte b2) {
        return indexOf(bArr, b2) != -1;
    }

    public static boolean contains(char[] cArr, char c2) {
        return indexOf(cArr, c2) != -1;
    }

    public static boolean contains(double[] dArr, double d2) {
        return indexOf(dArr, d2) != -1;
    }

    public static boolean contains(double[] dArr, double d2, double d3) {
        return indexOf(dArr, d2, 0, d3) != -1;
    }

    public static boolean contains(float[] fArr, float f2) {
        return indexOf(fArr, f2) != -1;
    }

    public static boolean contains(int[] iArr, int i2) {
        return indexOf(iArr, i2) != -1;
    }

    public static boolean contains(long[] jArr, long j2) {
        return indexOf(jArr, j2) != -1;
    }

    public static boolean contains(Object[] objArr, Object obj) {
        return indexOf(objArr, obj) != -1;
    }

    public static boolean contains(short[] sArr, short s2) {
        return indexOf(sArr, s2) != -1;
    }

    public static boolean contains(boolean[] zArr, boolean z2) {
        return indexOf(zArr, z2) != -1;
    }

    private static Object copyArrayGrow1(Object obj, Class<?> cls) {
        if (obj == null) {
            return Array.newInstance(cls, 1);
        }
        int length = Array.getLength(obj);
        Object objNewInstance = Array.newInstance(obj.getClass().getComponentType(), length + 1);
        System.arraycopy(obj, 0, objNewInstance, 0, length);
        return objNewInstance;
    }

    public static <T> T get(T[] tArr, int i2) {
        return (T) get(tArr, i2, null);
    }

    public static <T> T get(T[] tArr, int i2, T t2) {
        return isArrayIndexValid(tArr, i2) ? tArr[i2] : t2;
    }

    public static int getLength(Object obj) {
        if (obj == null) {
            return 0;
        }
        return Array.getLength(obj);
    }

    public static int hashCode(Object obj) {
        HashCodeBuilder hashCodeBuilder = new HashCodeBuilder();
        hashCodeBuilder.append(obj);
        return hashCodeBuilder.iTotal;
    }

    public static int indexOf(byte[] bArr, byte b2) {
        return indexOf(bArr, b2, 0);
    }

    public static int indexOf(byte[] bArr, byte b2, int i2) {
        if (bArr == null) {
            return -1;
        }
        if (i2 < 0) {
            i2 = 0;
        }
        while (i2 < bArr.length) {
            if (b2 == bArr[i2]) {
                return i2;
            }
            i2++;
        }
        return -1;
    }

    public static int indexOf(char[] cArr, char c2) {
        return indexOf(cArr, c2, 0);
    }

    public static int indexOf(char[] cArr, char c2, int i2) {
        if (cArr == null) {
            return -1;
        }
        if (i2 < 0) {
            i2 = 0;
        }
        while (i2 < cArr.length) {
            if (c2 == cArr[i2]) {
                return i2;
            }
            i2++;
        }
        return -1;
    }

    public static int indexOf(double[] dArr, double d2) {
        return indexOf(dArr, d2, 0);
    }

    public static int indexOf(double[] dArr, double d2, double d3) {
        return indexOf(dArr, d2, 0, d3);
    }

    public static int indexOf(double[] dArr, double d2, int i2) {
        if (isEmpty(dArr)) {
            return -1;
        }
        if (i2 < 0) {
            i2 = 0;
        }
        boolean zIsNaN = Double.isNaN(d2);
        while (i2 < dArr.length) {
            double d3 = dArr[i2];
            if (d2 == d3 || (zIsNaN && Double.isNaN(d3))) {
                return i2;
            }
            i2++;
        }
        return -1;
    }

    public static int indexOf(double[] dArr, double d2, int i2, double d3) {
        if (isEmpty(dArr)) {
            return -1;
        }
        if (i2 < 0) {
            i2 = 0;
        }
        double d4 = d2 - d3;
        double d5 = d2 + d3;
        while (i2 < dArr.length) {
            double d6 = dArr[i2];
            if (d6 >= d4 && d6 <= d5) {
                return i2;
            }
            i2++;
        }
        return -1;
    }

    public static int indexOf(float[] fArr, float f2) {
        return indexOf(fArr, f2, 0);
    }

    public static int indexOf(float[] fArr, float f2, int i2) {
        if (isEmpty(fArr)) {
            return -1;
        }
        if (i2 < 0) {
            i2 = 0;
        }
        boolean zIsNaN = Float.isNaN(f2);
        while (i2 < fArr.length) {
            float f3 = fArr[i2];
            if (f2 == f3 || (zIsNaN && Float.isNaN(f3))) {
                return i2;
            }
            i2++;
        }
        return -1;
    }

    public static int indexOf(int[] iArr, int i2) {
        return indexOf(iArr, i2, 0);
    }

    public static int indexOf(int[] iArr, int i2, int i3) {
        if (iArr == null) {
            return -1;
        }
        if (i3 < 0) {
            i3 = 0;
        }
        while (i3 < iArr.length) {
            if (i2 == iArr[i3]) {
                return i3;
            }
            i3++;
        }
        return -1;
    }

    public static int indexOf(long[] jArr, long j2) {
        return indexOf(jArr, j2, 0);
    }

    public static int indexOf(long[] jArr, long j2, int i2) {
        if (jArr == null) {
            return -1;
        }
        if (i2 < 0) {
            i2 = 0;
        }
        while (i2 < jArr.length) {
            if (j2 == jArr[i2]) {
                return i2;
            }
            i2++;
        }
        return -1;
    }

    public static int indexOf(Object[] objArr, Object obj) {
        return indexOf(objArr, obj, 0);
    }

    public static int indexOf(Object[] objArr, Object obj, int i2) {
        if (objArr == null) {
            return -1;
        }
        if (i2 < 0) {
            i2 = 0;
        }
        if (obj == null) {
            while (i2 < objArr.length) {
                if (objArr[i2] == null) {
                    return i2;
                }
                i2++;
            }
        } else {
            while (i2 < objArr.length) {
                if (obj.equals(objArr[i2])) {
                    return i2;
                }
                i2++;
            }
        }
        return -1;
    }

    public static int indexOf(short[] sArr, short s2) {
        return indexOf(sArr, s2, 0);
    }

    public static int indexOf(short[] sArr, short s2, int i2) {
        if (sArr == null) {
            return -1;
        }
        if (i2 < 0) {
            i2 = 0;
        }
        while (i2 < sArr.length) {
            if (s2 == sArr[i2]) {
                return i2;
            }
            i2++;
        }
        return -1;
    }

    public static int indexOf(boolean[] zArr, boolean z2) {
        return indexOf(zArr, z2, 0);
    }

    public static int indexOf(boolean[] zArr, boolean z2, int i2) {
        if (isEmpty(zArr)) {
            return -1;
        }
        if (i2 < 0) {
            i2 = 0;
        }
        while (i2 < zArr.length) {
            if (z2 == zArr[i2]) {
                return i2;
            }
            i2++;
        }
        return -1;
    }

    public static BitSet indexesOf(byte[] bArr, byte b2) {
        return indexesOf(bArr, b2, 0);
    }

    public static BitSet indexesOf(byte[] bArr, byte b2, int i2) {
        int iIndexOf;
        BitSet bitSet = new BitSet();
        if (bArr != null) {
            while (i2 < bArr.length && (iIndexOf = indexOf(bArr, b2, i2)) != -1) {
                bitSet.set(iIndexOf);
                i2 = iIndexOf + 1;
            }
        }
        return bitSet;
    }

    public static BitSet indexesOf(char[] cArr, char c2) {
        return indexesOf(cArr, c2, 0);
    }

    public static BitSet indexesOf(char[] cArr, char c2, int i2) {
        int iIndexOf;
        BitSet bitSet = new BitSet();
        if (cArr != null) {
            while (i2 < cArr.length && (iIndexOf = indexOf(cArr, c2, i2)) != -1) {
                bitSet.set(iIndexOf);
                i2 = iIndexOf + 1;
            }
        }
        return bitSet;
    }

    public static BitSet indexesOf(double[] dArr, double d2) {
        return indexesOf(dArr, d2, 0);
    }

    public static BitSet indexesOf(double[] dArr, double d2, double d3) {
        return indexesOf(dArr, d2, 0, d3);
    }

    public static BitSet indexesOf(double[] dArr, double d2, int i2) {
        int iIndexOf;
        BitSet bitSet = new BitSet();
        if (dArr != null) {
            while (i2 < dArr.length && (iIndexOf = indexOf(dArr, d2, i2)) != -1) {
                bitSet.set(iIndexOf);
                i2 = iIndexOf + 1;
            }
        }
        return bitSet;
    }

    public static BitSet indexesOf(double[] dArr, double d2, int i2, double d3) {
        int iIndexOf;
        BitSet bitSet = new BitSet();
        if (dArr != null) {
            while (i2 < dArr.length && (iIndexOf = indexOf(dArr, d2, i2, d3)) != -1) {
                bitSet.set(iIndexOf);
                i2 = iIndexOf + 1;
            }
        }
        return bitSet;
    }

    public static BitSet indexesOf(float[] fArr, float f2) {
        return indexesOf(fArr, f2, 0);
    }

    public static BitSet indexesOf(float[] fArr, float f2, int i2) {
        int iIndexOf;
        BitSet bitSet = new BitSet();
        if (fArr != null) {
            while (i2 < fArr.length && (iIndexOf = indexOf(fArr, f2, i2)) != -1) {
                bitSet.set(iIndexOf);
                i2 = iIndexOf + 1;
            }
        }
        return bitSet;
    }

    public static BitSet indexesOf(int[] iArr, int i2) {
        return indexesOf(iArr, i2, 0);
    }

    public static BitSet indexesOf(int[] iArr, int i2, int i3) {
        int iIndexOf;
        BitSet bitSet = new BitSet();
        if (iArr != null) {
            while (i3 < iArr.length && (iIndexOf = indexOf(iArr, i2, i3)) != -1) {
                bitSet.set(iIndexOf);
                i3 = iIndexOf + 1;
            }
        }
        return bitSet;
    }

    public static BitSet indexesOf(long[] jArr, long j2) {
        return indexesOf(jArr, j2, 0);
    }

    public static BitSet indexesOf(long[] jArr, long j2, int i2) {
        int iIndexOf;
        BitSet bitSet = new BitSet();
        if (jArr != null) {
            while (i2 < jArr.length && (iIndexOf = indexOf(jArr, j2, i2)) != -1) {
                bitSet.set(iIndexOf);
                i2 = iIndexOf + 1;
            }
        }
        return bitSet;
    }

    public static BitSet indexesOf(Object[] objArr, Object obj) {
        return indexesOf(objArr, obj, 0);
    }

    public static BitSet indexesOf(Object[] objArr, Object obj, int i2) {
        int iIndexOf;
        BitSet bitSet = new BitSet();
        if (objArr != null) {
            while (i2 < objArr.length && (iIndexOf = indexOf(objArr, obj, i2)) != -1) {
                bitSet.set(iIndexOf);
                i2 = iIndexOf + 1;
            }
        }
        return bitSet;
    }

    public static BitSet indexesOf(short[] sArr, short s2) {
        return indexesOf(sArr, s2, 0);
    }

    public static BitSet indexesOf(short[] sArr, short s2, int i2) {
        int iIndexOf;
        BitSet bitSet = new BitSet();
        if (sArr != null) {
            while (i2 < sArr.length && (iIndexOf = indexOf(sArr, s2, i2)) != -1) {
                bitSet.set(iIndexOf);
                i2 = iIndexOf + 1;
            }
        }
        return bitSet;
    }

    public static BitSet indexesOf(boolean[] zArr, boolean z2) {
        return indexesOf(zArr, z2, 0);
    }

    public static BitSet indexesOf(boolean[] zArr, boolean z2, int i2) {
        int iIndexOf;
        BitSet bitSet = new BitSet();
        if (zArr != null) {
            while (i2 < zArr.length && (iIndexOf = indexOf(zArr, z2, i2)) != -1) {
                bitSet.set(iIndexOf);
                i2 = iIndexOf + 1;
            }
        }
        return bitSet;
    }

    public static byte[] insert(int i2, byte[] bArr, byte... bArr2) {
        if (bArr == null) {
            return null;
        }
        if (isEmpty(bArr2)) {
            return clone(bArr);
        }
        if (i2 < 0 || i2 > bArr.length) {
            StringBuilder sbM = Recorder$$ExternalSyntheticLambda17.m(i2, "Index: ", ", Length: ");
            sbM.append(bArr.length);
            throw new IndexOutOfBoundsException(sbM.toString());
        }
        byte[] bArr3 = new byte[bArr.length + bArr2.length];
        System.arraycopy(bArr2, 0, bArr3, i2, bArr2.length);
        if (i2 > 0) {
            System.arraycopy(bArr, 0, bArr3, 0, i2);
        }
        if (i2 < bArr.length) {
            System.arraycopy(bArr, i2, bArr3, bArr2.length + i2, bArr.length - i2);
        }
        return bArr3;
    }

    public static char[] insert(int i2, char[] cArr, char... cArr2) {
        if (cArr == null) {
            return null;
        }
        if (isEmpty(cArr2)) {
            return clone(cArr);
        }
        if (i2 < 0 || i2 > cArr.length) {
            StringBuilder sbM = Recorder$$ExternalSyntheticLambda17.m(i2, "Index: ", ", Length: ");
            sbM.append(cArr.length);
            throw new IndexOutOfBoundsException(sbM.toString());
        }
        char[] cArr3 = new char[cArr.length + cArr2.length];
        System.arraycopy(cArr2, 0, cArr3, i2, cArr2.length);
        if (i2 > 0) {
            System.arraycopy(cArr, 0, cArr3, 0, i2);
        }
        if (i2 < cArr.length) {
            System.arraycopy(cArr, i2, cArr3, cArr2.length + i2, cArr.length - i2);
        }
        return cArr3;
    }

    public static double[] insert(int i2, double[] dArr, double... dArr2) {
        if (dArr == null) {
            return null;
        }
        if (isEmpty(dArr2)) {
            return clone(dArr);
        }
        if (i2 < 0 || i2 > dArr.length) {
            StringBuilder sbM = Recorder$$ExternalSyntheticLambda17.m(i2, "Index: ", ", Length: ");
            sbM.append(dArr.length);
            throw new IndexOutOfBoundsException(sbM.toString());
        }
        double[] dArr3 = new double[dArr.length + dArr2.length];
        System.arraycopy(dArr2, 0, dArr3, i2, dArr2.length);
        if (i2 > 0) {
            System.arraycopy(dArr, 0, dArr3, 0, i2);
        }
        if (i2 < dArr.length) {
            System.arraycopy(dArr, i2, dArr3, dArr2.length + i2, dArr.length - i2);
        }
        return dArr3;
    }

    public static float[] insert(int i2, float[] fArr, float... fArr2) {
        if (fArr == null) {
            return null;
        }
        if (isEmpty(fArr2)) {
            return clone(fArr);
        }
        if (i2 < 0 || i2 > fArr.length) {
            StringBuilder sbM = Recorder$$ExternalSyntheticLambda17.m(i2, "Index: ", ", Length: ");
            sbM.append(fArr.length);
            throw new IndexOutOfBoundsException(sbM.toString());
        }
        float[] fArr3 = new float[fArr.length + fArr2.length];
        System.arraycopy(fArr2, 0, fArr3, i2, fArr2.length);
        if (i2 > 0) {
            System.arraycopy(fArr, 0, fArr3, 0, i2);
        }
        if (i2 < fArr.length) {
            System.arraycopy(fArr, i2, fArr3, fArr2.length + i2, fArr.length - i2);
        }
        return fArr3;
    }

    public static int[] insert(int i2, int[] iArr, int... iArr2) {
        if (iArr == null) {
            return null;
        }
        if (isEmpty(iArr2)) {
            return clone(iArr);
        }
        if (i2 < 0 || i2 > iArr.length) {
            StringBuilder sbM = Recorder$$ExternalSyntheticLambda17.m(i2, "Index: ", ", Length: ");
            sbM.append(iArr.length);
            throw new IndexOutOfBoundsException(sbM.toString());
        }
        int[] iArr3 = new int[iArr.length + iArr2.length];
        System.arraycopy(iArr2, 0, iArr3, i2, iArr2.length);
        if (i2 > 0) {
            System.arraycopy(iArr, 0, iArr3, 0, i2);
        }
        if (i2 < iArr.length) {
            System.arraycopy(iArr, i2, iArr3, iArr2.length + i2, iArr.length - i2);
        }
        return iArr3;
    }

    public static long[] insert(int i2, long[] jArr, long... jArr2) {
        if (jArr == null) {
            return null;
        }
        if (isEmpty(jArr2)) {
            return clone(jArr);
        }
        if (i2 < 0 || i2 > jArr.length) {
            StringBuilder sbM = Recorder$$ExternalSyntheticLambda17.m(i2, "Index: ", ", Length: ");
            sbM.append(jArr.length);
            throw new IndexOutOfBoundsException(sbM.toString());
        }
        long[] jArr3 = new long[jArr.length + jArr2.length];
        System.arraycopy(jArr2, 0, jArr3, i2, jArr2.length);
        if (i2 > 0) {
            System.arraycopy(jArr, 0, jArr3, 0, i2);
        }
        if (i2 < jArr.length) {
            System.arraycopy(jArr, i2, jArr3, jArr2.length + i2, jArr.length - i2);
        }
        return jArr3;
    }

    @SafeVarargs
    public static <T> T[] insert(int i2, T[] tArr, T... tArr2) {
        if (tArr == null) {
            return null;
        }
        if (isEmpty(tArr2)) {
            return (T[]) clone(tArr);
        }
        if (i2 < 0 || i2 > tArr.length) {
            StringBuilder sbM = Recorder$$ExternalSyntheticLambda17.m(i2, "Index: ", ", Length: ");
            sbM.append(tArr.length);
            throw new IndexOutOfBoundsException(sbM.toString());
        }
        T[] tArr3 = (T[]) ((Object[]) Array.newInstance(tArr.getClass().getComponentType(), tArr.length + tArr2.length));
        System.arraycopy(tArr2, 0, tArr3, i2, tArr2.length);
        if (i2 > 0) {
            System.arraycopy(tArr, 0, tArr3, 0, i2);
        }
        if (i2 < tArr.length) {
            System.arraycopy(tArr, i2, tArr3, tArr2.length + i2, tArr.length - i2);
        }
        return tArr3;
    }

    public static short[] insert(int i2, short[] sArr, short... sArr2) {
        if (sArr == null) {
            return null;
        }
        if (isEmpty(sArr2)) {
            return clone(sArr);
        }
        if (i2 < 0 || i2 > sArr.length) {
            StringBuilder sbM = Recorder$$ExternalSyntheticLambda17.m(i2, "Index: ", ", Length: ");
            sbM.append(sArr.length);
            throw new IndexOutOfBoundsException(sbM.toString());
        }
        short[] sArr3 = new short[sArr.length + sArr2.length];
        System.arraycopy(sArr2, 0, sArr3, i2, sArr2.length);
        if (i2 > 0) {
            System.arraycopy(sArr, 0, sArr3, 0, i2);
        }
        if (i2 < sArr.length) {
            System.arraycopy(sArr, i2, sArr3, sArr2.length + i2, sArr.length - i2);
        }
        return sArr3;
    }

    public static boolean[] insert(int i2, boolean[] zArr, boolean... zArr2) {
        if (zArr == null) {
            return null;
        }
        if (isEmpty(zArr2)) {
            return clone(zArr);
        }
        if (i2 < 0 || i2 > zArr.length) {
            StringBuilder sbM = Recorder$$ExternalSyntheticLambda17.m(i2, "Index: ", ", Length: ");
            sbM.append(zArr.length);
            throw new IndexOutOfBoundsException(sbM.toString());
        }
        boolean[] zArr3 = new boolean[zArr.length + zArr2.length];
        System.arraycopy(zArr2, 0, zArr3, i2, zArr2.length);
        if (i2 > 0) {
            System.arraycopy(zArr, 0, zArr3, 0, i2);
        }
        if (i2 < zArr.length) {
            System.arraycopy(zArr, i2, zArr3, zArr2.length + i2, zArr.length - i2);
        }
        return zArr3;
    }

    public static <T> boolean isArrayIndexValid(T[] tArr, int i2) {
        return i2 >= 0 && getLength(tArr) > i2;
    }

    public static boolean isEmpty(byte[] bArr) {
        return getLength(bArr) == 0;
    }

    public static boolean isEmpty(char[] cArr) {
        return getLength(cArr) == 0;
    }

    public static boolean isEmpty(double[] dArr) {
        return getLength(dArr) == 0;
    }

    public static boolean isEmpty(float[] fArr) {
        return getLength(fArr) == 0;
    }

    public static boolean isEmpty(int[] iArr) {
        return getLength(iArr) == 0;
    }

    public static boolean isEmpty(long[] jArr) {
        return getLength(jArr) == 0;
    }

    public static boolean isEmpty(Object[] objArr) {
        return getLength(objArr) == 0;
    }

    public static boolean isEmpty(short[] sArr) {
        return getLength(sArr) == 0;
    }

    public static boolean isEmpty(boolean[] zArr) {
        return getLength(zArr) == 0;
    }

    @Deprecated
    public static boolean isEquals(Object obj, Object obj2) {
        EqualsBuilder equalsBuilder = new EqualsBuilder();
        equalsBuilder.append(obj, obj2);
        return equalsBuilder.isEquals;
    }

    public static boolean isNotEmpty(byte[] bArr) {
        return !isEmpty(bArr);
    }

    public static boolean isNotEmpty(char[] cArr) {
        return !isEmpty(cArr);
    }

    public static boolean isNotEmpty(double[] dArr) {
        return !isEmpty(dArr);
    }

    public static boolean isNotEmpty(float[] fArr) {
        return !isEmpty(fArr);
    }

    public static boolean isNotEmpty(int[] iArr) {
        return !isEmpty(iArr);
    }

    public static boolean isNotEmpty(long[] jArr) {
        return !isEmpty(jArr);
    }

    public static <T> boolean isNotEmpty(T[] tArr) {
        return !isEmpty(tArr);
    }

    public static boolean isNotEmpty(short[] sArr) {
        return !isEmpty(sArr);
    }

    public static boolean isNotEmpty(boolean[] zArr) {
        return !isEmpty(zArr);
    }

    public static boolean isSameLength(Object obj, Object obj2) {
        return getLength(obj) == getLength(obj2);
    }

    public static boolean isSameLength(byte[] bArr, byte[] bArr2) {
        return getLength(bArr) == getLength(bArr2);
    }

    public static boolean isSameLength(char[] cArr, char[] cArr2) {
        return getLength(cArr) == getLength(cArr2);
    }

    public static boolean isSameLength(double[] dArr, double[] dArr2) {
        return getLength(dArr) == getLength(dArr2);
    }

    public static boolean isSameLength(float[] fArr, float[] fArr2) {
        return getLength(fArr) == getLength(fArr2);
    }

    public static boolean isSameLength(int[] iArr, int[] iArr2) {
        return getLength(iArr) == getLength(iArr2);
    }

    public static boolean isSameLength(long[] jArr, long[] jArr2) {
        return getLength(jArr) == getLength(jArr2);
    }

    public static boolean isSameLength(Object[] objArr, Object[] objArr2) {
        return getLength(objArr) == getLength(objArr2);
    }

    public static boolean isSameLength(short[] sArr, short[] sArr2) {
        return getLength(sArr) == getLength(sArr2);
    }

    public static boolean isSameLength(boolean[] zArr, boolean[] zArr2) {
        return getLength(zArr) == getLength(zArr2);
    }

    public static boolean isSameType(Object obj, Object obj2) {
        if (obj == null || obj2 == null) {
            throw new IllegalArgumentException("The Array must not be null");
        }
        return obj.getClass().getName().equals(obj2.getClass().getName());
    }

    public static boolean isSorted(byte[] bArr) {
        if (bArr != null && bArr.length >= 2) {
            byte b2 = bArr[0];
            int length = bArr.length;
            int i2 = 1;
            while (i2 < length) {
                byte b3 = bArr[i2];
                if (NumberUtils.compare(b2, b3) > 0) {
                    return false;
                }
                i2++;
                b2 = b3;
            }
        }
        return true;
    }

    public static boolean isSorted(char[] cArr) {
        if (cArr != null && cArr.length >= 2) {
            char c2 = cArr[0];
            int length = cArr.length;
            int i2 = 1;
            while (i2 < length) {
                char c3 = cArr[i2];
                if (CharUtils.compare(c2, c3) > 0) {
                    return false;
                }
                i2++;
                c2 = c3;
            }
        }
        return true;
    }

    public static boolean isSorted(double[] dArr) {
        if (dArr != null && dArr.length >= 2) {
            double d2 = dArr[0];
            int length = dArr.length;
            int i2 = 1;
            while (i2 < length) {
                double d3 = dArr[i2];
                if (Double.compare(d2, d3) > 0) {
                    return false;
                }
                i2++;
                d2 = d3;
            }
        }
        return true;
    }

    public static boolean isSorted(float[] fArr) {
        if (fArr != null && fArr.length >= 2) {
            float f2 = fArr[0];
            int length = fArr.length;
            int i2 = 1;
            while (i2 < length) {
                float f3 = fArr[i2];
                if (Float.compare(f2, f3) > 0) {
                    return false;
                }
                i2++;
                f2 = f3;
            }
        }
        return true;
    }

    public static boolean isSorted(int[] iArr) {
        if (iArr != null && iArr.length >= 2) {
            int i2 = iArr[0];
            int length = iArr.length;
            int i3 = 1;
            while (i3 < length) {
                int i4 = iArr[i3];
                if (NumberUtils.compare(i2, i4) > 0) {
                    return false;
                }
                i3++;
                i2 = i4;
            }
        }
        return true;
    }

    public static boolean isSorted(long[] jArr) {
        if (jArr != null && jArr.length >= 2) {
            long j2 = jArr[0];
            int length = jArr.length;
            int i2 = 1;
            while (i2 < length) {
                long j3 = jArr[i2];
                if (NumberUtils.compare(j2, j3) > 0) {
                    return false;
                }
                i2++;
                j2 = j3;
            }
        }
        return true;
    }

    public static <T extends Comparable<? super T>> boolean isSorted(T[] tArr) {
        return isSorted(tArr, new ArrayUtils$$ExternalSyntheticLambda0());
    }

    public static <T> boolean isSorted(T[] tArr, Comparator<T> comparator) {
        if (comparator == null) {
            throw new IllegalArgumentException("Comparator should not be null.");
        }
        if (tArr != null && tArr.length >= 2) {
            T t2 = tArr[0];
            int length = tArr.length;
            int i2 = 1;
            while (i2 < length) {
                T t3 = tArr[i2];
                if (comparator.compare(t2, t3) > 0) {
                    return false;
                }
                i2++;
                t2 = t3;
            }
        }
        return true;
    }

    public static boolean isSorted(short[] sArr) {
        if (sArr != null && sArr.length >= 2) {
            short s2 = sArr[0];
            int length = sArr.length;
            int i2 = 1;
            while (i2 < length) {
                short s3 = sArr[i2];
                if (NumberUtils.compare(s2, s3) > 0) {
                    return false;
                }
                i2++;
                s2 = s3;
            }
        }
        return true;
    }

    public static boolean isSorted(boolean[] zArr) {
        if (zArr != null && zArr.length >= 2) {
            boolean z2 = zArr[0];
            int length = zArr.length;
            int i2 = 1;
            while (i2 < length) {
                boolean z3 = zArr[i2];
                if (BooleanUtils.compare(z2, z3) > 0) {
                    return false;
                }
                i2++;
                z2 = z3;
            }
        }
        return true;
    }

    public static int lastIndexOf(byte[] bArr, byte b2) {
        return lastIndexOf(bArr, b2, Integer.MAX_VALUE);
    }

    public static int lastIndexOf(byte[] bArr, byte b2, int i2) {
        if (bArr == null || i2 < 0) {
            return -1;
        }
        if (i2 >= bArr.length) {
            i2 = bArr.length - 1;
        }
        while (i2 >= 0) {
            if (b2 == bArr[i2]) {
                return i2;
            }
            i2--;
        }
        return -1;
    }

    public static int lastIndexOf(char[] cArr, char c2) {
        return lastIndexOf(cArr, c2, Integer.MAX_VALUE);
    }

    public static int lastIndexOf(char[] cArr, char c2, int i2) {
        if (cArr == null || i2 < 0) {
            return -1;
        }
        if (i2 >= cArr.length) {
            i2 = cArr.length - 1;
        }
        while (i2 >= 0) {
            if (c2 == cArr[i2]) {
                return i2;
            }
            i2--;
        }
        return -1;
    }

    public static int lastIndexOf(double[] dArr, double d2) {
        return lastIndexOf(dArr, d2, Integer.MAX_VALUE);
    }

    public static int lastIndexOf(double[] dArr, double d2, double d3) {
        return lastIndexOf(dArr, d2, Integer.MAX_VALUE, d3);
    }

    public static int lastIndexOf(double[] dArr, double d2, int i2) {
        if (isEmpty(dArr) || i2 < 0) {
            return -1;
        }
        if (i2 >= dArr.length) {
            i2 = dArr.length - 1;
        }
        while (i2 >= 0) {
            if (d2 == dArr[i2]) {
                return i2;
            }
            i2--;
        }
        return -1;
    }

    public static int lastIndexOf(double[] dArr, double d2, int i2, double d3) {
        if (isEmpty(dArr) || i2 < 0) {
            return -1;
        }
        if (i2 >= dArr.length) {
            i2 = dArr.length - 1;
        }
        double d4 = d2 - d3;
        double d5 = d2 + d3;
        while (i2 >= 0) {
            double d6 = dArr[i2];
            if (d6 >= d4 && d6 <= d5) {
                return i2;
            }
            i2--;
        }
        return -1;
    }

    public static int lastIndexOf(float[] fArr, float f2) {
        return lastIndexOf(fArr, f2, Integer.MAX_VALUE);
    }

    public static int lastIndexOf(float[] fArr, float f2, int i2) {
        if (isEmpty(fArr) || i2 < 0) {
            return -1;
        }
        if (i2 >= fArr.length) {
            i2 = fArr.length - 1;
        }
        while (i2 >= 0) {
            if (f2 == fArr[i2]) {
                return i2;
            }
            i2--;
        }
        return -1;
    }

    public static int lastIndexOf(int[] iArr, int i2) {
        return lastIndexOf(iArr, i2, Integer.MAX_VALUE);
    }

    public static int lastIndexOf(int[] iArr, int i2, int i3) {
        if (iArr == null || i3 < 0) {
            return -1;
        }
        if (i3 >= iArr.length) {
            i3 = iArr.length - 1;
        }
        while (i3 >= 0) {
            if (i2 == iArr[i3]) {
                return i3;
            }
            i3--;
        }
        return -1;
    }

    public static int lastIndexOf(long[] jArr, long j2) {
        return lastIndexOf(jArr, j2, Integer.MAX_VALUE);
    }

    public static int lastIndexOf(long[] jArr, long j2, int i2) {
        if (jArr == null || i2 < 0) {
            return -1;
        }
        if (i2 >= jArr.length) {
            i2 = jArr.length - 1;
        }
        while (i2 >= 0) {
            if (j2 == jArr[i2]) {
                return i2;
            }
            i2--;
        }
        return -1;
    }

    public static int lastIndexOf(Object[] objArr, Object obj) {
        return lastIndexOf(objArr, obj, Integer.MAX_VALUE);
    }

    public static int lastIndexOf(Object[] objArr, Object obj, int i2) {
        if (objArr == null || i2 < 0) {
            return -1;
        }
        if (i2 >= objArr.length) {
            i2 = objArr.length - 1;
        }
        if (obj == null) {
            while (i2 >= 0) {
                if (objArr[i2] == null) {
                    return i2;
                }
                i2--;
            }
        } else if (objArr.getClass().getComponentType().isInstance(obj)) {
            while (i2 >= 0) {
                if (obj.equals(objArr[i2])) {
                    return i2;
                }
                i2--;
            }
        }
        return -1;
    }

    public static int lastIndexOf(short[] sArr, short s2) {
        return lastIndexOf(sArr, s2, Integer.MAX_VALUE);
    }

    public static int lastIndexOf(short[] sArr, short s2, int i2) {
        if (sArr == null || i2 < 0) {
            return -1;
        }
        if (i2 >= sArr.length) {
            i2 = sArr.length - 1;
        }
        while (i2 >= 0) {
            if (s2 == sArr[i2]) {
                return i2;
            }
            i2--;
        }
        return -1;
    }

    public static int lastIndexOf(boolean[] zArr, boolean z2) {
        return lastIndexOf(zArr, z2, Integer.MAX_VALUE);
    }

    public static int lastIndexOf(boolean[] zArr, boolean z2, int i2) {
        if (isEmpty(zArr) || i2 < 0) {
            return -1;
        }
        if (i2 >= zArr.length) {
            i2 = zArr.length - 1;
        }
        while (i2 >= 0) {
            if (z2 == zArr[i2]) {
                return i2;
            }
            i2--;
        }
        return -1;
    }

    public static byte[] nullToEmpty(byte[] bArr) {
        return isEmpty(bArr) ? EMPTY_BYTE_ARRAY : bArr;
    }

    public static char[] nullToEmpty(char[] cArr) {
        return isEmpty(cArr) ? EMPTY_CHAR_ARRAY : cArr;
    }

    public static double[] nullToEmpty(double[] dArr) {
        return isEmpty(dArr) ? EMPTY_DOUBLE_ARRAY : dArr;
    }

    public static float[] nullToEmpty(float[] fArr) {
        return isEmpty(fArr) ? EMPTY_FLOAT_ARRAY : fArr;
    }

    public static int[] nullToEmpty(int[] iArr) {
        return isEmpty(iArr) ? EMPTY_INT_ARRAY : iArr;
    }

    public static long[] nullToEmpty(long[] jArr) {
        return isEmpty(jArr) ? EMPTY_LONG_ARRAY : jArr;
    }

    public static Boolean[] nullToEmpty(Boolean[] boolArr) {
        return isEmpty(boolArr) ? EMPTY_BOOLEAN_OBJECT_ARRAY : boolArr;
    }

    public static Byte[] nullToEmpty(Byte[] bArr) {
        return isEmpty(bArr) ? EMPTY_BYTE_OBJECT_ARRAY : bArr;
    }

    public static Character[] nullToEmpty(Character[] chArr) {
        return isEmpty(chArr) ? EMPTY_CHARACTER_OBJECT_ARRAY : chArr;
    }

    public static Class<?>[] nullToEmpty(Class<?>[] clsArr) {
        return isEmpty(clsArr) ? EMPTY_CLASS_ARRAY : clsArr;
    }

    public static Double[] nullToEmpty(Double[] dArr) {
        return isEmpty(dArr) ? EMPTY_DOUBLE_OBJECT_ARRAY : dArr;
    }

    public static Float[] nullToEmpty(Float[] fArr) {
        return isEmpty(fArr) ? EMPTY_FLOAT_OBJECT_ARRAY : fArr;
    }

    public static Integer[] nullToEmpty(Integer[] numArr) {
        return isEmpty(numArr) ? EMPTY_INTEGER_OBJECT_ARRAY : numArr;
    }

    public static Long[] nullToEmpty(Long[] lArr) {
        return isEmpty(lArr) ? EMPTY_LONG_OBJECT_ARRAY : lArr;
    }

    public static Object[] nullToEmpty(Object[] objArr) {
        return isEmpty(objArr) ? EMPTY_OBJECT_ARRAY : objArr;
    }

    public static <T> T[] nullToEmpty(T[] tArr, Class<T[]> cls) {
        if (cls != null) {
            return tArr == null ? cls.cast(Array.newInstance(cls.getComponentType(), 0)) : tArr;
        }
        throw new IllegalArgumentException("The type must not be null");
    }

    public static Short[] nullToEmpty(Short[] shArr) {
        return isEmpty(shArr) ? EMPTY_SHORT_OBJECT_ARRAY : shArr;
    }

    public static String[] nullToEmpty(String[] strArr) {
        return isEmpty(strArr) ? EMPTY_STRING_ARRAY : strArr;
    }

    public static short[] nullToEmpty(short[] sArr) {
        return isEmpty(sArr) ? EMPTY_SHORT_ARRAY : sArr;
    }

    public static boolean[] nullToEmpty(boolean[] zArr) {
        return isEmpty(zArr) ? EMPTY_BOOLEAN_ARRAY : zArr;
    }

    private static Object remove(Object obj, int i2) {
        int length = getLength(obj);
        if (i2 < 0 || i2 >= length) {
            throw new IndexOutOfBoundsException(EventListener$Factory$$ExternalSyntheticLambda0.m(i2, length, "Index: ", ", Length: "));
        }
        int i3 = length - 1;
        Object objNewInstance = Array.newInstance(obj.getClass().getComponentType(), i3);
        System.arraycopy(obj, 0, objNewInstance, 0, i2);
        if (i2 < i3) {
            System.arraycopy(obj, i2 + 1, objNewInstance, i2, (length - i2) - 1);
        }
        return objNewInstance;
    }

    public static byte[] remove(byte[] bArr, int i2) {
        return (byte[]) remove((Object) bArr, i2);
    }

    public static char[] remove(char[] cArr, int i2) {
        return (char[]) remove((Object) cArr, i2);
    }

    public static double[] remove(double[] dArr, int i2) {
        return (double[]) remove((Object) dArr, i2);
    }

    public static float[] remove(float[] fArr, int i2) {
        return (float[]) remove((Object) fArr, i2);
    }

    public static int[] remove(int[] iArr, int i2) {
        return (int[]) remove((Object) iArr, i2);
    }

    public static long[] remove(long[] jArr, int i2) {
        return (long[]) remove((Object) jArr, i2);
    }

    public static <T> T[] remove(T[] tArr, int i2) {
        return (T[]) ((Object[]) remove((Object) tArr, i2));
    }

    public static short[] remove(short[] sArr, int i2) {
        return (short[]) remove((Object) sArr, i2);
    }

    public static boolean[] remove(boolean[] zArr, int i2) {
        return (boolean[]) remove((Object) zArr, i2);
    }

    public static Object removeAll(Object obj, BitSet bitSet) {
        if (obj == null) {
            return null;
        }
        int length = getLength(obj);
        Object objNewInstance = Array.newInstance(obj.getClass().getComponentType(), length - bitSet.cardinality());
        int iNextClearBit = 0;
        int i2 = 0;
        while (true) {
            int iNextSetBit = bitSet.nextSetBit(iNextClearBit);
            if (iNextSetBit == -1) {
                break;
            }
            int i3 = iNextSetBit - iNextClearBit;
            if (i3 > 0) {
                System.arraycopy(obj, iNextClearBit, objNewInstance, i2, i3);
                i2 += i3;
            }
            iNextClearBit = bitSet.nextClearBit(iNextSetBit);
        }
        int i4 = length - iNextClearBit;
        if (i4 > 0) {
            System.arraycopy(obj, iNextClearBit, objNewInstance, i2, i4);
        }
        return objNewInstance;
    }

    public static Object removeAll(Object obj, int... iArr) {
        int i2;
        int length = getLength(obj);
        int[] iArrSort = ArraySorter.sort(clone(iArr));
        if (isNotEmpty(iArrSort)) {
            int length2 = iArrSort.length;
            int i3 = length;
            i2 = 0;
            while (true) {
                length2--;
                if (length2 < 0) {
                    break;
                }
                int i4 = iArrSort[length2];
                if (i4 < 0 || i4 >= length) {
                    throw new IndexOutOfBoundsException(EventListener$Factory$$ExternalSyntheticLambda0.m(i4, length, "Index: ", ", Length: "));
                }
                if (i4 < i3) {
                    i2++;
                    i3 = i4;
                }
            }
        } else {
            i2 = 0;
        }
        int i5 = length - i2;
        Object objNewInstance = Array.newInstance(obj.getClass().getComponentType(), i5);
        if (i2 < length) {
            int length3 = iArrSort.length - 1;
            while (length3 >= 0) {
                int i6 = iArrSort[length3];
                int i7 = length - i6;
                if (i7 > 1) {
                    int i8 = i7 - 1;
                    i5 -= i8;
                    System.arraycopy(obj, i6 + 1, objNewInstance, i5, i8);
                }
                length3--;
                length = i6;
            }
            if (length > 0) {
                System.arraycopy(obj, 0, objNewInstance, 0, length);
            }
        }
        return objNewInstance;
    }

    public static byte[] removeAll(byte[] bArr, int... iArr) {
        return (byte[]) removeAll((Object) bArr, iArr);
    }

    public static char[] removeAll(char[] cArr, int... iArr) {
        return (char[]) removeAll((Object) cArr, iArr);
    }

    public static double[] removeAll(double[] dArr, int... iArr) {
        return (double[]) removeAll((Object) dArr, iArr);
    }

    public static float[] removeAll(float[] fArr, int... iArr) {
        return (float[]) removeAll((Object) fArr, iArr);
    }

    public static int[] removeAll(int[] iArr, int... iArr2) {
        return (int[]) removeAll((Object) iArr, iArr2);
    }

    public static long[] removeAll(long[] jArr, int... iArr) {
        return (long[]) removeAll((Object) jArr, iArr);
    }

    public static <T> T[] removeAll(T[] tArr, int... iArr) {
        return (T[]) ((Object[]) removeAll((Object) tArr, iArr));
    }

    public static short[] removeAll(short[] sArr, int... iArr) {
        return (short[]) removeAll((Object) sArr, iArr);
    }

    public static boolean[] removeAll(boolean[] zArr, int... iArr) {
        return (boolean[]) removeAll((Object) zArr, iArr);
    }

    @Deprecated
    public static byte[] removeAllOccurences(byte[] bArr, byte b2) {
        return (byte[]) removeAll(bArr, indexesOf(bArr, b2));
    }

    @Deprecated
    public static char[] removeAllOccurences(char[] cArr, char c2) {
        return (char[]) removeAll(cArr, indexesOf(cArr, c2));
    }

    @Deprecated
    public static double[] removeAllOccurences(double[] dArr, double d2) {
        return (double[]) removeAll(dArr, indexesOf(dArr, d2));
    }

    @Deprecated
    public static float[] removeAllOccurences(float[] fArr, float f2) {
        return (float[]) removeAll(fArr, indexesOf(fArr, f2));
    }

    @Deprecated
    public static int[] removeAllOccurences(int[] iArr, int i2) {
        return (int[]) removeAll(iArr, indexesOf(iArr, i2));
    }

    @Deprecated
    public static long[] removeAllOccurences(long[] jArr, long j2) {
        return (long[]) removeAll(jArr, indexesOf(jArr, j2));
    }

    @Deprecated
    public static <T> T[] removeAllOccurences(T[] tArr, T t2) {
        return (T[]) ((Object[]) removeAll(tArr, indexesOf(tArr, t2)));
    }

    @Deprecated
    public static short[] removeAllOccurences(short[] sArr, short s2) {
        return (short[]) removeAll(sArr, indexesOf(sArr, s2));
    }

    @Deprecated
    public static boolean[] removeAllOccurences(boolean[] zArr, boolean z2) {
        return (boolean[]) removeAll(zArr, indexesOf(zArr, z2));
    }

    public static byte[] removeAllOccurrences(byte[] bArr, byte b2) {
        return (byte[]) removeAll(bArr, indexesOf(bArr, b2));
    }

    public static char[] removeAllOccurrences(char[] cArr, char c2) {
        return (char[]) removeAll(cArr, indexesOf(cArr, c2));
    }

    public static double[] removeAllOccurrences(double[] dArr, double d2) {
        return (double[]) removeAll(dArr, indexesOf(dArr, d2));
    }

    public static float[] removeAllOccurrences(float[] fArr, float f2) {
        return (float[]) removeAll(fArr, indexesOf(fArr, f2));
    }

    public static int[] removeAllOccurrences(int[] iArr, int i2) {
        return (int[]) removeAll(iArr, indexesOf(iArr, i2));
    }

    public static long[] removeAllOccurrences(long[] jArr, long j2) {
        return (long[]) removeAll(jArr, indexesOf(jArr, j2));
    }

    public static <T> T[] removeAllOccurrences(T[] tArr, T t2) {
        return (T[]) ((Object[]) removeAll(tArr, indexesOf(tArr, t2)));
    }

    public static short[] removeAllOccurrences(short[] sArr, short s2) {
        return (short[]) removeAll(sArr, indexesOf(sArr, s2));
    }

    public static boolean[] removeAllOccurrences(boolean[] zArr, boolean z2) {
        return (boolean[]) removeAll(zArr, indexesOf(zArr, z2));
    }

    public static byte[] removeElement(byte[] bArr, byte b2) {
        int iIndexOf = indexOf(bArr, b2);
        return iIndexOf == -1 ? clone(bArr) : remove(bArr, iIndexOf);
    }

    public static char[] removeElement(char[] cArr, char c2) {
        int iIndexOf = indexOf(cArr, c2);
        return iIndexOf == -1 ? clone(cArr) : remove(cArr, iIndexOf);
    }

    public static double[] removeElement(double[] dArr, double d2) {
        int iIndexOf = indexOf(dArr, d2);
        return iIndexOf == -1 ? clone(dArr) : remove(dArr, iIndexOf);
    }

    public static float[] removeElement(float[] fArr, float f2) {
        int iIndexOf = indexOf(fArr, f2);
        return iIndexOf == -1 ? clone(fArr) : remove(fArr, iIndexOf);
    }

    public static int[] removeElement(int[] iArr, int i2) {
        int iIndexOf = indexOf(iArr, i2);
        return iIndexOf == -1 ? clone(iArr) : remove(iArr, iIndexOf);
    }

    public static long[] removeElement(long[] jArr, long j2) {
        int iIndexOf = indexOf(jArr, j2);
        return iIndexOf == -1 ? clone(jArr) : remove(jArr, iIndexOf);
    }

    public static <T> T[] removeElement(T[] tArr, Object obj) {
        int iIndexOf = indexOf(tArr, obj);
        return iIndexOf == -1 ? (T[]) clone(tArr) : (T[]) remove((Object[]) tArr, iIndexOf);
    }

    public static short[] removeElement(short[] sArr, short s2) {
        int iIndexOf = indexOf(sArr, s2);
        return iIndexOf == -1 ? clone(sArr) : remove(sArr, iIndexOf);
    }

    public static boolean[] removeElement(boolean[] zArr, boolean z2) {
        int iIndexOf = indexOf(zArr, z2);
        return iIndexOf == -1 ? clone(zArr) : remove(zArr, iIndexOf);
    }

    public static byte[] removeElements(byte[] bArr, byte... bArr2) {
        if (isEmpty(bArr) || isEmpty(bArr2)) {
            return clone(bArr);
        }
        HashMap map = new HashMap(bArr2.length);
        for (byte b2 : bArr2) {
            Byte bValueOf = Byte.valueOf(b2);
            MutableInt mutableInt = (MutableInt) map.get(bValueOf);
            if (mutableInt == null) {
                map.put(bValueOf, new MutableInt(0));
            } else {
                mutableInt.increment();
            }
        }
        BitSet bitSet = new BitSet();
        for (int i2 = 0; i2 < bArr.length; i2++) {
            byte b3 = bArr[i2];
            MutableInt mutableInt2 = (MutableInt) map.get(Byte.valueOf(b3));
            if (mutableInt2 != null) {
                if (mutableInt2.decrementAndGet() == 0) {
                    map.remove(Byte.valueOf(b3));
                }
                bitSet.set(i2);
            }
        }
        return (byte[]) removeAll(bArr, bitSet);
    }

    public static char[] removeElements(char[] cArr, char... cArr2) {
        if (isEmpty(cArr) || isEmpty(cArr2)) {
            return clone(cArr);
        }
        HashMap map = new HashMap(cArr2.length);
        for (char c2 : cArr2) {
            Character chValueOf = Character.valueOf(c2);
            MutableInt mutableInt = (MutableInt) map.get(chValueOf);
            if (mutableInt == null) {
                map.put(chValueOf, new MutableInt(0));
            } else {
                mutableInt.increment();
            }
        }
        BitSet bitSet = new BitSet();
        for (int i2 = 0; i2 < cArr.length; i2++) {
            char c3 = cArr[i2];
            MutableInt mutableInt2 = (MutableInt) map.get(Character.valueOf(c3));
            if (mutableInt2 != null) {
                if (mutableInt2.decrementAndGet() == 0) {
                    map.remove(Character.valueOf(c3));
                }
                bitSet.set(i2);
            }
        }
        return (char[]) removeAll(cArr, bitSet);
    }

    public static double[] removeElements(double[] dArr, double... dArr2) {
        if (isEmpty(dArr) || isEmpty(dArr2)) {
            return clone(dArr);
        }
        HashMap map = new HashMap(dArr2.length);
        for (double d2 : dArr2) {
            Double dValueOf = Double.valueOf(d2);
            MutableInt mutableInt = (MutableInt) map.get(dValueOf);
            if (mutableInt == null) {
                map.put(dValueOf, new MutableInt(0));
            } else {
                mutableInt.increment();
            }
        }
        BitSet bitSet = new BitSet();
        for (int i2 = 0; i2 < dArr.length; i2++) {
            double d3 = dArr[i2];
            MutableInt mutableInt2 = (MutableInt) map.get(Double.valueOf(d3));
            if (mutableInt2 != null) {
                if (mutableInt2.decrementAndGet() == 0) {
                    map.remove(Double.valueOf(d3));
                }
                bitSet.set(i2);
            }
        }
        return (double[]) removeAll(dArr, bitSet);
    }

    public static float[] removeElements(float[] fArr, float... fArr2) {
        if (isEmpty(fArr) || isEmpty(fArr2)) {
            return clone(fArr);
        }
        HashMap map = new HashMap(fArr2.length);
        for (float f2 : fArr2) {
            Float fValueOf = Float.valueOf(f2);
            MutableInt mutableInt = (MutableInt) map.get(fValueOf);
            if (mutableInt == null) {
                map.put(fValueOf, new MutableInt(0));
            } else {
                mutableInt.increment();
            }
        }
        BitSet bitSet = new BitSet();
        for (int i2 = 0; i2 < fArr.length; i2++) {
            float f3 = fArr[i2];
            MutableInt mutableInt2 = (MutableInt) map.get(Float.valueOf(f3));
            if (mutableInt2 != null) {
                if (mutableInt2.decrementAndGet() == 0) {
                    map.remove(Float.valueOf(f3));
                }
                bitSet.set(i2);
            }
        }
        return (float[]) removeAll(fArr, bitSet);
    }

    public static int[] removeElements(int[] iArr, int... iArr2) {
        if (isEmpty(iArr) || isEmpty(iArr2)) {
            return clone(iArr);
        }
        HashMap map = new HashMap(iArr2.length);
        for (int i2 : iArr2) {
            Integer numValueOf = Integer.valueOf(i2);
            MutableInt mutableInt = (MutableInt) map.get(numValueOf);
            if (mutableInt == null) {
                map.put(numValueOf, new MutableInt(0));
            } else {
                mutableInt.increment();
            }
        }
        BitSet bitSet = new BitSet();
        for (int i3 = 0; i3 < iArr.length; i3++) {
            int i4 = iArr[i3];
            MutableInt mutableInt2 = (MutableInt) map.get(Integer.valueOf(i4));
            if (mutableInt2 != null) {
                if (mutableInt2.decrementAndGet() == 0) {
                    map.remove(Integer.valueOf(i4));
                }
                bitSet.set(i3);
            }
        }
        return (int[]) removeAll(iArr, bitSet);
    }

    public static long[] removeElements(long[] jArr, long... jArr2) {
        if (isEmpty(jArr) || isEmpty(jArr2)) {
            return clone(jArr);
        }
        HashMap map = new HashMap(jArr2.length);
        for (long j2 : jArr2) {
            Long lValueOf = Long.valueOf(j2);
            MutableInt mutableInt = (MutableInt) map.get(lValueOf);
            if (mutableInt == null) {
                map.put(lValueOf, new MutableInt(0));
            } else {
                mutableInt.increment();
            }
        }
        BitSet bitSet = new BitSet();
        for (int i2 = 0; i2 < jArr.length; i2++) {
            long j3 = jArr[i2];
            MutableInt mutableInt2 = (MutableInt) map.get(Long.valueOf(j3));
            if (mutableInt2 != null) {
                if (mutableInt2.decrementAndGet() == 0) {
                    map.remove(Long.valueOf(j3));
                }
                bitSet.set(i2);
            }
        }
        return (long[]) removeAll(jArr, bitSet);
    }

    @SafeVarargs
    public static <T> T[] removeElements(T[] tArr, T... tArr2) {
        if (isEmpty(tArr) || isEmpty(tArr2)) {
            return (T[]) clone(tArr);
        }
        HashMap map = new HashMap(tArr2.length);
        for (T t2 : tArr2) {
            MutableInt mutableInt = (MutableInt) map.get(t2);
            if (mutableInt == null) {
                map.put(t2, new MutableInt(0));
            } else {
                mutableInt.increment();
            }
        }
        BitSet bitSet = new BitSet();
        for (int i2 = 0; i2 < tArr.length; i2++) {
            T t3 = tArr[i2];
            MutableInt mutableInt2 = (MutableInt) map.get(t3);
            if (mutableInt2 != null) {
                if (mutableInt2.decrementAndGet() == 0) {
                    map.remove(t3);
                }
                bitSet.set(i2);
            }
        }
        return (T[]) ((Object[]) removeAll(tArr, bitSet));
    }

    public static short[] removeElements(short[] sArr, short... sArr2) {
        if (isEmpty(sArr) || isEmpty(sArr2)) {
            return clone(sArr);
        }
        HashMap map = new HashMap(sArr2.length);
        for (short s2 : sArr2) {
            Short shValueOf = Short.valueOf(s2);
            MutableInt mutableInt = (MutableInt) map.get(shValueOf);
            if (mutableInt == null) {
                map.put(shValueOf, new MutableInt(0));
            } else {
                mutableInt.increment();
            }
        }
        BitSet bitSet = new BitSet();
        for (int i2 = 0; i2 < sArr.length; i2++) {
            short s3 = sArr[i2];
            MutableInt mutableInt2 = (MutableInt) map.get(Short.valueOf(s3));
            if (mutableInt2 != null) {
                if (mutableInt2.decrementAndGet() == 0) {
                    map.remove(Short.valueOf(s3));
                }
                bitSet.set(i2);
            }
        }
        return (short[]) removeAll(sArr, bitSet);
    }

    public static boolean[] removeElements(boolean[] zArr, boolean... zArr2) {
        if (isEmpty(zArr) || isEmpty(zArr2)) {
            return clone(zArr);
        }
        HashMap map = new HashMap(2);
        for (boolean z2 : zArr2) {
            Boolean boolValueOf = Boolean.valueOf(z2);
            MutableInt mutableInt = (MutableInt) map.get(boolValueOf);
            if (mutableInt == null) {
                map.put(boolValueOf, new MutableInt(0));
            } else {
                mutableInt.increment();
            }
        }
        BitSet bitSet = new BitSet();
        for (int i2 = 0; i2 < zArr.length; i2++) {
            boolean z3 = zArr[i2];
            MutableInt mutableInt2 = (MutableInt) map.get(Boolean.valueOf(z3));
            if (mutableInt2 != null) {
                if (mutableInt2.decrementAndGet() == 0) {
                    map.remove(Boolean.valueOf(z3));
                }
                bitSet.set(i2);
            }
        }
        return (boolean[]) removeAll(zArr, bitSet);
    }

    public static void reverse(byte[] bArr) {
        if (bArr == null) {
            return;
        }
        reverse(bArr, 0, bArr.length);
    }

    public static void reverse(byte[] bArr, int i2, int i3) {
        if (bArr == null) {
            return;
        }
        int iMin = Math.min(bArr.length, i3) - 1;
        for (int iMax = Math.max(i2, 0); iMin > iMax; iMax++) {
            byte b2 = bArr[iMin];
            bArr[iMin] = bArr[iMax];
            bArr[iMax] = b2;
            iMin--;
        }
    }

    public static void reverse(char[] cArr) {
        if (cArr == null) {
            return;
        }
        reverse(cArr, 0, cArr.length);
    }

    public static void reverse(char[] cArr, int i2, int i3) {
        if (cArr == null) {
            return;
        }
        int iMin = Math.min(cArr.length, i3) - 1;
        for (int iMax = Math.max(i2, 0); iMin > iMax; iMax++) {
            char c2 = cArr[iMin];
            cArr[iMin] = cArr[iMax];
            cArr[iMax] = c2;
            iMin--;
        }
    }

    public static void reverse(double[] dArr) {
        if (dArr == null) {
            return;
        }
        reverse(dArr, 0, dArr.length);
    }

    public static void reverse(double[] dArr, int i2, int i3) {
        if (dArr == null) {
            return;
        }
        int iMin = Math.min(dArr.length, i3) - 1;
        for (int iMax = Math.max(i2, 0); iMin > iMax; iMax++) {
            double d2 = dArr[iMin];
            dArr[iMin] = dArr[iMax];
            dArr[iMax] = d2;
            iMin--;
        }
    }

    public static void reverse(float[] fArr) {
        if (fArr == null) {
            return;
        }
        reverse(fArr, 0, fArr.length);
    }

    public static void reverse(float[] fArr, int i2, int i3) {
        if (fArr == null) {
            return;
        }
        int iMin = Math.min(fArr.length, i3) - 1;
        for (int iMax = Math.max(i2, 0); iMin > iMax; iMax++) {
            float f2 = fArr[iMin];
            fArr[iMin] = fArr[iMax];
            fArr[iMax] = f2;
            iMin--;
        }
    }

    public static void reverse(int[] iArr) {
        if (iArr == null) {
            return;
        }
        reverse(iArr, 0, iArr.length);
    }

    public static void reverse(int[] iArr, int i2, int i3) {
        if (iArr == null) {
            return;
        }
        int iMin = Math.min(iArr.length, i3) - 1;
        for (int iMax = Math.max(i2, 0); iMin > iMax; iMax++) {
            int i4 = iArr[iMin];
            iArr[iMin] = iArr[iMax];
            iArr[iMax] = i4;
            iMin--;
        }
    }

    public static void reverse(long[] jArr) {
        if (jArr == null) {
            return;
        }
        reverse(jArr, 0, jArr.length);
    }

    public static void reverse(long[] jArr, int i2, int i3) {
        if (jArr == null) {
            return;
        }
        int iMin = Math.min(jArr.length, i3) - 1;
        for (int iMax = Math.max(i2, 0); iMin > iMax; iMax++) {
            long j2 = jArr[iMin];
            jArr[iMin] = jArr[iMax];
            jArr[iMax] = j2;
            iMin--;
        }
    }

    public static void reverse(Object[] objArr) {
        if (objArr == null) {
            return;
        }
        reverse(objArr, 0, objArr.length);
    }

    public static void reverse(Object[] objArr, int i2, int i3) {
        if (objArr == null) {
            return;
        }
        int iMin = Math.min(objArr.length, i3) - 1;
        for (int iMax = Math.max(i2, 0); iMin > iMax; iMax++) {
            Object obj = objArr[iMin];
            objArr[iMin] = objArr[iMax];
            objArr[iMax] = obj;
            iMin--;
        }
    }

    public static void reverse(short[] sArr) {
        if (sArr == null) {
            return;
        }
        reverse(sArr, 0, sArr.length);
    }

    public static void reverse(short[] sArr, int i2, int i3) {
        if (sArr == null) {
            return;
        }
        int iMin = Math.min(sArr.length, i3) - 1;
        for (int iMax = Math.max(i2, 0); iMin > iMax; iMax++) {
            short s2 = sArr[iMin];
            sArr[iMin] = sArr[iMax];
            sArr[iMax] = s2;
            iMin--;
        }
    }

    public static void reverse(boolean[] zArr) {
        if (zArr == null) {
            return;
        }
        reverse(zArr, 0, zArr.length);
    }

    public static void reverse(boolean[] zArr, int i2, int i3) {
        if (zArr == null) {
            return;
        }
        int iMin = Math.min(zArr.length, i3) - 1;
        for (int iMax = Math.max(i2, 0); iMin > iMax; iMax++) {
            boolean z2 = zArr[iMin];
            zArr[iMin] = zArr[iMax];
            zArr[iMax] = z2;
            iMin--;
        }
    }

    public static void shift(byte[] bArr, int i2) {
        if (bArr == null) {
            return;
        }
        shift(bArr, 0, bArr.length, i2);
    }

    public static void shift(byte[] bArr, int i2, int i3, int i4) {
        if (bArr != null && i2 < bArr.length - 1 && i3 > 0) {
            if (i2 < 0) {
                i2 = 0;
            }
            if (i3 >= bArr.length) {
                i3 = bArr.length;
            }
            int i5 = i3 - i2;
            if (i5 <= 1) {
                return;
            }
            int i6 = i4 % i5;
            if (i6 < 0) {
                i6 += i5;
            }
            while (i5 > 1 && i6 > 0) {
                int i7 = i5 - i6;
                if (i6 > i7) {
                    swap(bArr, i2, (i5 + i2) - i7, i7);
                    int i8 = i6;
                    i6 -= i7;
                    i5 = i8;
                } else if (i6 >= i7) {
                    swap(bArr, i2, i7 + i2, i6);
                    return;
                } else {
                    swap(bArr, i2, i2 + i7, i6);
                    i2 += i6;
                    i5 = i7;
                }
            }
        }
    }

    public static void shift(char[] cArr, int i2) {
        if (cArr == null) {
            return;
        }
        shift(cArr, 0, cArr.length, i2);
    }

    public static void shift(char[] cArr, int i2, int i3, int i4) {
        if (cArr != null && i2 < cArr.length - 1 && i3 > 0) {
            if (i2 < 0) {
                i2 = 0;
            }
            if (i3 >= cArr.length) {
                i3 = cArr.length;
            }
            int i5 = i3 - i2;
            if (i5 <= 1) {
                return;
            }
            int i6 = i4 % i5;
            if (i6 < 0) {
                i6 += i5;
            }
            while (i5 > 1 && i6 > 0) {
                int i7 = i5 - i6;
                if (i6 > i7) {
                    swap(cArr, i2, (i5 + i2) - i7, i7);
                    int i8 = i6;
                    i6 -= i7;
                    i5 = i8;
                } else if (i6 >= i7) {
                    swap(cArr, i2, i7 + i2, i6);
                    return;
                } else {
                    swap(cArr, i2, i2 + i7, i6);
                    i2 += i6;
                    i5 = i7;
                }
            }
        }
    }

    public static void shift(double[] dArr, int i2) {
        if (dArr == null) {
            return;
        }
        shift(dArr, 0, dArr.length, i2);
    }

    public static void shift(double[] dArr, int i2, int i3, int i4) {
        if (dArr != null && i2 < dArr.length - 1 && i3 > 0) {
            if (i2 < 0) {
                i2 = 0;
            }
            if (i3 >= dArr.length) {
                i3 = dArr.length;
            }
            int i5 = i3 - i2;
            if (i5 <= 1) {
                return;
            }
            int i6 = i4 % i5;
            if (i6 < 0) {
                i6 += i5;
            }
            while (i5 > 1 && i6 > 0) {
                int i7 = i5 - i6;
                if (i6 > i7) {
                    swap(dArr, i2, (i5 + i2) - i7, i7);
                    int i8 = i6;
                    i6 -= i7;
                    i5 = i8;
                } else if (i6 >= i7) {
                    swap(dArr, i2, i7 + i2, i6);
                    return;
                } else {
                    swap(dArr, i2, i2 + i7, i6);
                    i2 += i6;
                    i5 = i7;
                }
            }
        }
    }

    public static void shift(float[] fArr, int i2) {
        if (fArr == null) {
            return;
        }
        shift(fArr, 0, fArr.length, i2);
    }

    public static void shift(float[] fArr, int i2, int i3, int i4) {
        if (fArr != null && i2 < fArr.length - 1 && i3 > 0) {
            if (i2 < 0) {
                i2 = 0;
            }
            if (i3 >= fArr.length) {
                i3 = fArr.length;
            }
            int i5 = i3 - i2;
            if (i5 <= 1) {
                return;
            }
            int i6 = i4 % i5;
            if (i6 < 0) {
                i6 += i5;
            }
            while (i5 > 1 && i6 > 0) {
                int i7 = i5 - i6;
                if (i6 > i7) {
                    swap(fArr, i2, (i5 + i2) - i7, i7);
                    int i8 = i6;
                    i6 -= i7;
                    i5 = i8;
                } else if (i6 >= i7) {
                    swap(fArr, i2, i7 + i2, i6);
                    return;
                } else {
                    swap(fArr, i2, i2 + i7, i6);
                    i2 += i6;
                    i5 = i7;
                }
            }
        }
    }

    public static void shift(int[] iArr, int i2) {
        if (iArr == null) {
            return;
        }
        shift(iArr, 0, iArr.length, i2);
    }

    public static void shift(int[] iArr, int i2, int i3, int i4) {
        if (iArr != null && i2 < iArr.length - 1 && i3 > 0) {
            if (i2 < 0) {
                i2 = 0;
            }
            if (i3 >= iArr.length) {
                i3 = iArr.length;
            }
            int i5 = i3 - i2;
            if (i5 <= 1) {
                return;
            }
            int i6 = i4 % i5;
            if (i6 < 0) {
                i6 += i5;
            }
            while (i5 > 1 && i6 > 0) {
                int i7 = i5 - i6;
                if (i6 > i7) {
                    swap(iArr, i2, (i5 + i2) - i7, i7);
                    int i8 = i6;
                    i6 -= i7;
                    i5 = i8;
                } else if (i6 >= i7) {
                    swap(iArr, i2, i7 + i2, i6);
                    return;
                } else {
                    swap(iArr, i2, i2 + i7, i6);
                    i2 += i6;
                    i5 = i7;
                }
            }
        }
    }

    public static void shift(long[] jArr, int i2) {
        if (jArr == null) {
            return;
        }
        shift(jArr, 0, jArr.length, i2);
    }

    public static void shift(long[] jArr, int i2, int i3, int i4) {
        if (jArr != null && i2 < jArr.length - 1 && i3 > 0) {
            if (i2 < 0) {
                i2 = 0;
            }
            if (i3 >= jArr.length) {
                i3 = jArr.length;
            }
            int i5 = i3 - i2;
            if (i5 <= 1) {
                return;
            }
            int i6 = i4 % i5;
            if (i6 < 0) {
                i6 += i5;
            }
            while (i5 > 1 && i6 > 0) {
                int i7 = i5 - i6;
                if (i6 > i7) {
                    swap(jArr, i2, (i5 + i2) - i7, i7);
                    int i8 = i6;
                    i6 -= i7;
                    i5 = i8;
                } else if (i6 >= i7) {
                    swap(jArr, i2, i7 + i2, i6);
                    return;
                } else {
                    swap(jArr, i2, i2 + i7, i6);
                    i2 += i6;
                    i5 = i7;
                }
            }
        }
    }

    public static void shift(Object[] objArr, int i2) {
        if (objArr == null) {
            return;
        }
        shift(objArr, 0, objArr.length, i2);
    }

    public static void shift(Object[] objArr, int i2, int i3, int i4) {
        if (objArr != null && i2 < objArr.length - 1 && i3 > 0) {
            if (i2 < 0) {
                i2 = 0;
            }
            if (i3 >= objArr.length) {
                i3 = objArr.length;
            }
            int i5 = i3 - i2;
            if (i5 <= 1) {
                return;
            }
            int i6 = i4 % i5;
            if (i6 < 0) {
                i6 += i5;
            }
            while (i5 > 1 && i6 > 0) {
                int i7 = i5 - i6;
                if (i6 > i7) {
                    swap(objArr, i2, (i5 + i2) - i7, i7);
                    int i8 = i6;
                    i6 -= i7;
                    i5 = i8;
                } else if (i6 >= i7) {
                    swap(objArr, i2, i7 + i2, i6);
                    return;
                } else {
                    swap(objArr, i2, i2 + i7, i6);
                    i2 += i6;
                    i5 = i7;
                }
            }
        }
    }

    public static void shift(short[] sArr, int i2) {
        if (sArr == null) {
            return;
        }
        shift(sArr, 0, sArr.length, i2);
    }

    public static void shift(short[] sArr, int i2, int i3, int i4) {
        if (sArr != null && i2 < sArr.length - 1 && i3 > 0) {
            if (i2 < 0) {
                i2 = 0;
            }
            if (i3 >= sArr.length) {
                i3 = sArr.length;
            }
            int i5 = i3 - i2;
            if (i5 <= 1) {
                return;
            }
            int i6 = i4 % i5;
            if (i6 < 0) {
                i6 += i5;
            }
            while (i5 > 1 && i6 > 0) {
                int i7 = i5 - i6;
                if (i6 > i7) {
                    swap(sArr, i2, (i5 + i2) - i7, i7);
                    int i8 = i6;
                    i6 -= i7;
                    i5 = i8;
                } else if (i6 >= i7) {
                    swap(sArr, i2, i7 + i2, i6);
                    return;
                } else {
                    swap(sArr, i2, i2 + i7, i6);
                    i2 += i6;
                    i5 = i7;
                }
            }
        }
    }

    public static void shift(boolean[] zArr, int i2) {
        if (zArr == null) {
            return;
        }
        shift(zArr, 0, zArr.length, i2);
    }

    public static void shift(boolean[] zArr, int i2, int i3, int i4) {
        if (zArr != null && i2 < zArr.length - 1 && i3 > 0) {
            if (i2 < 0) {
                i2 = 0;
            }
            if (i3 >= zArr.length) {
                i3 = zArr.length;
            }
            int i5 = i3 - i2;
            if (i5 <= 1) {
                return;
            }
            int i6 = i4 % i5;
            if (i6 < 0) {
                i6 += i5;
            }
            while (i5 > 1 && i6 > 0) {
                int i7 = i5 - i6;
                if (i6 > i7) {
                    swap(zArr, i2, (i5 + i2) - i7, i7);
                    int i8 = i6;
                    i6 -= i7;
                    i5 = i8;
                } else if (i6 >= i7) {
                    swap(zArr, i2, i7 + i2, i6);
                    return;
                } else {
                    swap(zArr, i2, i2 + i7, i6);
                    i2 += i6;
                    i5 = i7;
                }
            }
        }
    }

    public static void shuffle(byte[] bArr) {
        shuffle(bArr, new Random());
    }

    public static void shuffle(byte[] bArr, Random random) {
        for (int length = bArr.length; length > 1; length--) {
            swap(bArr, length - 1, random.nextInt(length), 1);
        }
    }

    public static void shuffle(char[] cArr) {
        shuffle(cArr, new Random());
    }

    public static void shuffle(char[] cArr, Random random) {
        for (int length = cArr.length; length > 1; length--) {
            swap(cArr, length - 1, random.nextInt(length), 1);
        }
    }

    public static void shuffle(double[] dArr) {
        shuffle(dArr, new Random());
    }

    public static void shuffle(double[] dArr, Random random) {
        for (int length = dArr.length; length > 1; length--) {
            swap(dArr, length - 1, random.nextInt(length), 1);
        }
    }

    public static void shuffle(float[] fArr) {
        shuffle(fArr, new Random());
    }

    public static void shuffle(float[] fArr, Random random) {
        for (int length = fArr.length; length > 1; length--) {
            swap(fArr, length - 1, random.nextInt(length), 1);
        }
    }

    public static void shuffle(int[] iArr) {
        shuffle(iArr, new Random());
    }

    public static void shuffle(int[] iArr, Random random) {
        for (int length = iArr.length; length > 1; length--) {
            swap(iArr, length - 1, random.nextInt(length), 1);
        }
    }

    public static void shuffle(long[] jArr) {
        shuffle(jArr, new Random());
    }

    public static void shuffle(long[] jArr, Random random) {
        for (int length = jArr.length; length > 1; length--) {
            swap(jArr, length - 1, random.nextInt(length), 1);
        }
    }

    public static void shuffle(Object[] objArr) {
        shuffle(objArr, new Random());
    }

    public static void shuffle(Object[] objArr, Random random) {
        for (int length = objArr.length; length > 1; length--) {
            swap(objArr, length - 1, random.nextInt(length), 1);
        }
    }

    public static void shuffle(short[] sArr) {
        shuffle(sArr, new Random());
    }

    public static void shuffle(short[] sArr, Random random) {
        for (int length = sArr.length; length > 1; length--) {
            swap(sArr, length - 1, random.nextInt(length), 1);
        }
    }

    public static void shuffle(boolean[] zArr) {
        shuffle(zArr, new Random());
    }

    public static void shuffle(boolean[] zArr, Random random) {
        for (int length = zArr.length; length > 1; length--) {
            swap(zArr, length - 1, random.nextInt(length), 1);
        }
    }

    public static byte[] subarray(byte[] bArr, int i2, int i3) {
        if (bArr == null) {
            return null;
        }
        if (i2 < 0) {
            i2 = 0;
        }
        if (i3 > bArr.length) {
            i3 = bArr.length;
        }
        int i4 = i3 - i2;
        if (i4 <= 0) {
            return EMPTY_BYTE_ARRAY;
        }
        byte[] bArr2 = new byte[i4];
        System.arraycopy(bArr, i2, bArr2, 0, i4);
        return bArr2;
    }

    public static char[] subarray(char[] cArr, int i2, int i3) {
        if (cArr == null) {
            return null;
        }
        if (i2 < 0) {
            i2 = 0;
        }
        if (i3 > cArr.length) {
            i3 = cArr.length;
        }
        int i4 = i3 - i2;
        if (i4 <= 0) {
            return EMPTY_CHAR_ARRAY;
        }
        char[] cArr2 = new char[i4];
        System.arraycopy(cArr, i2, cArr2, 0, i4);
        return cArr2;
    }

    public static double[] subarray(double[] dArr, int i2, int i3) {
        if (dArr == null) {
            return null;
        }
        if (i2 < 0) {
            i2 = 0;
        }
        if (i3 > dArr.length) {
            i3 = dArr.length;
        }
        int i4 = i3 - i2;
        if (i4 <= 0) {
            return EMPTY_DOUBLE_ARRAY;
        }
        double[] dArr2 = new double[i4];
        System.arraycopy(dArr, i2, dArr2, 0, i4);
        return dArr2;
    }

    public static float[] subarray(float[] fArr, int i2, int i3) {
        if (fArr == null) {
            return null;
        }
        if (i2 < 0) {
            i2 = 0;
        }
        if (i3 > fArr.length) {
            i3 = fArr.length;
        }
        int i4 = i3 - i2;
        if (i4 <= 0) {
            return EMPTY_FLOAT_ARRAY;
        }
        float[] fArr2 = new float[i4];
        System.arraycopy(fArr, i2, fArr2, 0, i4);
        return fArr2;
    }

    public static int[] subarray(int[] iArr, int i2, int i3) {
        if (iArr == null) {
            return null;
        }
        if (i2 < 0) {
            i2 = 0;
        }
        if (i3 > iArr.length) {
            i3 = iArr.length;
        }
        int i4 = i3 - i2;
        if (i4 <= 0) {
            return EMPTY_INT_ARRAY;
        }
        int[] iArr2 = new int[i4];
        System.arraycopy(iArr, i2, iArr2, 0, i4);
        return iArr2;
    }

    public static long[] subarray(long[] jArr, int i2, int i3) {
        if (jArr == null) {
            return null;
        }
        if (i2 < 0) {
            i2 = 0;
        }
        if (i3 > jArr.length) {
            i3 = jArr.length;
        }
        int i4 = i3 - i2;
        if (i4 <= 0) {
            return EMPTY_LONG_ARRAY;
        }
        long[] jArr2 = new long[i4];
        System.arraycopy(jArr, i2, jArr2, 0, i4);
        return jArr2;
    }

    public static <T> T[] subarray(T[] tArr, int i2, int i3) {
        if (tArr == null) {
            return null;
        }
        if (i2 < 0) {
            i2 = 0;
        }
        if (i3 > tArr.length) {
            i3 = tArr.length;
        }
        int i4 = i3 - i2;
        Class<?> componentType = tArr.getClass().getComponentType();
        if (i4 <= 0) {
            return (T[]) ((Object[]) Array.newInstance(componentType, 0));
        }
        T[] tArr2 = (T[]) ((Object[]) Array.newInstance(componentType, i4));
        System.arraycopy(tArr, i2, tArr2, 0, i4);
        return tArr2;
    }

    public static short[] subarray(short[] sArr, int i2, int i3) {
        if (sArr == null) {
            return null;
        }
        if (i2 < 0) {
            i2 = 0;
        }
        if (i3 > sArr.length) {
            i3 = sArr.length;
        }
        int i4 = i3 - i2;
        if (i4 <= 0) {
            return EMPTY_SHORT_ARRAY;
        }
        short[] sArr2 = new short[i4];
        System.arraycopy(sArr, i2, sArr2, 0, i4);
        return sArr2;
    }

    public static boolean[] subarray(boolean[] zArr, int i2, int i3) {
        if (zArr == null) {
            return null;
        }
        if (i2 < 0) {
            i2 = 0;
        }
        if (i3 > zArr.length) {
            i3 = zArr.length;
        }
        int i4 = i3 - i2;
        if (i4 <= 0) {
            return EMPTY_BOOLEAN_ARRAY;
        }
        boolean[] zArr2 = new boolean[i4];
        System.arraycopy(zArr, i2, zArr2, 0, i4);
        return zArr2;
    }

    public static void swap(byte[] bArr, int i2, int i3) {
        if (isEmpty(bArr)) {
            return;
        }
        swap(bArr, i2, i3, 1);
    }

    public static void swap(byte[] bArr, int i2, int i3, int i4) {
        if (isEmpty(bArr) || i2 >= bArr.length || i3 >= bArr.length) {
            return;
        }
        int i5 = 0;
        if (i2 < 0) {
            i2 = 0;
        }
        if (i3 < 0) {
            i3 = 0;
        }
        int iMin = Math.min(Math.min(i4, bArr.length - i2), bArr.length - i3);
        while (i5 < iMin) {
            byte b2 = bArr[i2];
            bArr[i2] = bArr[i3];
            bArr[i3] = b2;
            i5++;
            i2++;
            i3++;
        }
    }

    public static void swap(char[] cArr, int i2, int i3) {
        if (isEmpty(cArr)) {
            return;
        }
        swap(cArr, i2, i3, 1);
    }

    public static void swap(char[] cArr, int i2, int i3, int i4) {
        if (isEmpty(cArr) || i2 >= cArr.length || i3 >= cArr.length) {
            return;
        }
        int i5 = 0;
        if (i2 < 0) {
            i2 = 0;
        }
        if (i3 < 0) {
            i3 = 0;
        }
        int iMin = Math.min(Math.min(i4, cArr.length - i2), cArr.length - i3);
        while (i5 < iMin) {
            char c2 = cArr[i2];
            cArr[i2] = cArr[i3];
            cArr[i3] = c2;
            i5++;
            i2++;
            i3++;
        }
    }

    public static void swap(double[] dArr, int i2, int i3) {
        if (isEmpty(dArr)) {
            return;
        }
        swap(dArr, i2, i3, 1);
    }

    public static void swap(double[] dArr, int i2, int i3, int i4) {
        if (isEmpty(dArr) || i2 >= dArr.length || i3 >= dArr.length) {
            return;
        }
        int i5 = 0;
        if (i2 < 0) {
            i2 = 0;
        }
        if (i3 < 0) {
            i3 = 0;
        }
        int iMin = Math.min(Math.min(i4, dArr.length - i2), dArr.length - i3);
        while (i5 < iMin) {
            double d2 = dArr[i2];
            dArr[i2] = dArr[i3];
            dArr[i3] = d2;
            i5++;
            i2++;
            i3++;
        }
    }

    public static void swap(float[] fArr, int i2, int i3) {
        if (isEmpty(fArr)) {
            return;
        }
        swap(fArr, i2, i3, 1);
    }

    public static void swap(float[] fArr, int i2, int i3, int i4) {
        if (isEmpty(fArr) || i2 >= fArr.length || i3 >= fArr.length) {
            return;
        }
        int i5 = 0;
        if (i2 < 0) {
            i2 = 0;
        }
        if (i3 < 0) {
            i3 = 0;
        }
        int iMin = Math.min(Math.min(i4, fArr.length - i2), fArr.length - i3);
        while (i5 < iMin) {
            float f2 = fArr[i2];
            fArr[i2] = fArr[i3];
            fArr[i3] = f2;
            i5++;
            i2++;
            i3++;
        }
    }

    public static void swap(int[] iArr, int i2, int i3) {
        if (isEmpty(iArr)) {
            return;
        }
        swap(iArr, i2, i3, 1);
    }

    public static void swap(int[] iArr, int i2, int i3, int i4) {
        if (isEmpty(iArr) || i2 >= iArr.length || i3 >= iArr.length) {
            return;
        }
        int i5 = 0;
        if (i2 < 0) {
            i2 = 0;
        }
        if (i3 < 0) {
            i3 = 0;
        }
        int iMin = Math.min(Math.min(i4, iArr.length - i2), iArr.length - i3);
        while (i5 < iMin) {
            int i6 = iArr[i2];
            iArr[i2] = iArr[i3];
            iArr[i3] = i6;
            i5++;
            i2++;
            i3++;
        }
    }

    public static void swap(long[] jArr, int i2, int i3) {
        if (isEmpty(jArr)) {
            return;
        }
        swap(jArr, i2, i3, 1);
    }

    public static void swap(long[] jArr, int i2, int i3, int i4) {
        if (isEmpty(jArr) || i2 >= jArr.length || i3 >= jArr.length) {
            return;
        }
        int i5 = 0;
        if (i2 < 0) {
            i2 = 0;
        }
        if (i3 < 0) {
            i3 = 0;
        }
        int iMin = Math.min(Math.min(i4, jArr.length - i2), jArr.length - i3);
        while (i5 < iMin) {
            long j2 = jArr[i2];
            jArr[i2] = jArr[i3];
            jArr[i3] = j2;
            i5++;
            i2++;
            i3++;
        }
    }

    public static void swap(Object[] objArr, int i2, int i3) {
        if (isEmpty(objArr)) {
            return;
        }
        swap(objArr, i2, i3, 1);
    }

    public static void swap(Object[] objArr, int i2, int i3, int i4) {
        if (isEmpty(objArr) || i2 >= objArr.length || i3 >= objArr.length) {
            return;
        }
        int i5 = 0;
        if (i2 < 0) {
            i2 = 0;
        }
        if (i3 < 0) {
            i3 = 0;
        }
        int iMin = Math.min(Math.min(i4, objArr.length - i2), objArr.length - i3);
        while (i5 < iMin) {
            Object obj = objArr[i2];
            objArr[i2] = objArr[i3];
            objArr[i3] = obj;
            i5++;
            i2++;
            i3++;
        }
    }

    public static void swap(short[] sArr, int i2, int i3) {
        if (isEmpty(sArr)) {
            return;
        }
        swap(sArr, i2, i3, 1);
    }

    public static void swap(short[] sArr, int i2, int i3, int i4) {
        if (isEmpty(sArr) || i2 >= sArr.length || i3 >= sArr.length) {
            return;
        }
        int i5 = 0;
        if (i2 < 0) {
            i2 = 0;
        }
        if (i3 < 0) {
            i3 = 0;
        }
        if (i2 == i3) {
            return;
        }
        int iMin = Math.min(Math.min(i4, sArr.length - i2), sArr.length - i3);
        while (i5 < iMin) {
            short s2 = sArr[i2];
            sArr[i2] = sArr[i3];
            sArr[i3] = s2;
            i5++;
            i2++;
            i3++;
        }
    }

    public static void swap(boolean[] zArr, int i2, int i3) {
        if (isEmpty(zArr)) {
            return;
        }
        swap(zArr, i2, i3, 1);
    }

    public static void swap(boolean[] zArr, int i2, int i3, int i4) {
        if (isEmpty(zArr) || i2 >= zArr.length || i3 >= zArr.length) {
            return;
        }
        int i5 = 0;
        if (i2 < 0) {
            i2 = 0;
        }
        if (i3 < 0) {
            i3 = 0;
        }
        int iMin = Math.min(Math.min(i4, zArr.length - i2), zArr.length - i3);
        while (i5 < iMin) {
            boolean z2 = zArr[i2];
            zArr[i2] = zArr[i3];
            zArr[i3] = z2;
            i5++;
            i2++;
            i3++;
        }
    }

    public static <T> T[] toArray(T... tArr) {
        return tArr;
    }

    public static Map<Object, Object> toMap(Object[] objArr) {
        if (objArr == null) {
            return null;
        }
        HashMap map = new HashMap((int) (((double) objArr.length) * 1.5d));
        for (int i2 = 0; i2 < objArr.length; i2++) {
            Object obj = objArr[i2];
            if (obj instanceof Map.Entry) {
                Map.Entry entry = (Map.Entry) obj;
                map.put(entry.getKey(), entry.getValue());
            } else {
                if (!(obj instanceof Object[])) {
                    throw new IllegalArgumentException("Array element " + i2 + ", '" + obj + "', is neither of type Map.Entry nor an Array");
                }
                Object[] objArr2 = (Object[]) obj;
                if (objArr2.length < 2) {
                    throw new IllegalArgumentException("Array element " + i2 + ", '" + obj + "', has a length less than 2");
                }
                map.put(objArr2[0], objArr2[1]);
            }
        }
        return map;
    }

    public static Boolean[] toObject(boolean[] zArr) {
        if (zArr == null) {
            return null;
        }
        if (zArr.length == 0) {
            return EMPTY_BOOLEAN_OBJECT_ARRAY;
        }
        Boolean[] boolArr = new Boolean[zArr.length];
        for (int i2 = 0; i2 < zArr.length; i2++) {
            boolArr[i2] = zArr[i2] ? Boolean.TRUE : Boolean.FALSE;
        }
        return boolArr;
    }

    public static Byte[] toObject(byte[] bArr) {
        if (bArr == null) {
            return null;
        }
        if (bArr.length == 0) {
            return EMPTY_BYTE_OBJECT_ARRAY;
        }
        Byte[] bArr2 = new Byte[bArr.length];
        for (int i2 = 0; i2 < bArr.length; i2++) {
            bArr2[i2] = Byte.valueOf(bArr[i2]);
        }
        return bArr2;
    }

    public static Character[] toObject(char[] cArr) {
        if (cArr == null) {
            return null;
        }
        if (cArr.length == 0) {
            return EMPTY_CHARACTER_OBJECT_ARRAY;
        }
        Character[] chArr = new Character[cArr.length];
        for (int i2 = 0; i2 < cArr.length; i2++) {
            chArr[i2] = Character.valueOf(cArr[i2]);
        }
        return chArr;
    }

    public static Double[] toObject(double[] dArr) {
        if (dArr == null) {
            return null;
        }
        if (dArr.length == 0) {
            return EMPTY_DOUBLE_OBJECT_ARRAY;
        }
        Double[] dArr2 = new Double[dArr.length];
        for (int i2 = 0; i2 < dArr.length; i2++) {
            dArr2[i2] = Double.valueOf(dArr[i2]);
        }
        return dArr2;
    }

    public static Float[] toObject(float[] fArr) {
        if (fArr == null) {
            return null;
        }
        if (fArr.length == 0) {
            return EMPTY_FLOAT_OBJECT_ARRAY;
        }
        Float[] fArr2 = new Float[fArr.length];
        for (int i2 = 0; i2 < fArr.length; i2++) {
            fArr2[i2] = Float.valueOf(fArr[i2]);
        }
        return fArr2;
    }

    public static Integer[] toObject(int[] iArr) {
        if (iArr == null) {
            return null;
        }
        if (iArr.length == 0) {
            return EMPTY_INTEGER_OBJECT_ARRAY;
        }
        Integer[] numArr = new Integer[iArr.length];
        for (int i2 = 0; i2 < iArr.length; i2++) {
            numArr[i2] = Integer.valueOf(iArr[i2]);
        }
        return numArr;
    }

    public static Long[] toObject(long[] jArr) {
        if (jArr == null) {
            return null;
        }
        if (jArr.length == 0) {
            return EMPTY_LONG_OBJECT_ARRAY;
        }
        Long[] lArr = new Long[jArr.length];
        for (int i2 = 0; i2 < jArr.length; i2++) {
            lArr[i2] = Long.valueOf(jArr[i2]);
        }
        return lArr;
    }

    public static Short[] toObject(short[] sArr) {
        if (sArr == null) {
            return null;
        }
        if (sArr.length == 0) {
            return EMPTY_SHORT_OBJECT_ARRAY;
        }
        Short[] shArr = new Short[sArr.length];
        for (int i2 = 0; i2 < sArr.length; i2++) {
            shArr[i2] = Short.valueOf(sArr[i2]);
        }
        return shArr;
    }

    public static Object toPrimitive(Object obj) {
        if (obj == null) {
            return null;
        }
        Class<?> clsWrapperToPrimitive = ClassUtils.wrapperToPrimitive(obj.getClass().getComponentType());
        if (Boolean.TYPE.equals(clsWrapperToPrimitive)) {
            return toPrimitive((Boolean[]) obj);
        }
        if (Character.TYPE.equals(clsWrapperToPrimitive)) {
            return toPrimitive((Character[]) obj);
        }
        if (Byte.TYPE.equals(clsWrapperToPrimitive)) {
            return toPrimitive((Byte[]) obj);
        }
        if (Integer.TYPE.equals(clsWrapperToPrimitive)) {
            return toPrimitive((Integer[]) obj);
        }
        if (Long.TYPE.equals(clsWrapperToPrimitive)) {
            return toPrimitive((Long[]) obj);
        }
        if (Short.TYPE.equals(clsWrapperToPrimitive)) {
            return toPrimitive((Short[]) obj);
        }
        if (Double.TYPE.equals(clsWrapperToPrimitive)) {
            return toPrimitive((Double[]) obj);
        }
        return Float.TYPE.equals(clsWrapperToPrimitive) ? toPrimitive((Float[]) obj) : obj;
    }

    public static byte[] toPrimitive(Byte[] bArr) {
        if (bArr == null) {
            return null;
        }
        if (bArr.length == 0) {
            return EMPTY_BYTE_ARRAY;
        }
        byte[] bArr2 = new byte[bArr.length];
        for (int i2 = 0; i2 < bArr.length; i2++) {
            bArr2[i2] = bArr[i2].byteValue();
        }
        return bArr2;
    }

    public static byte[] toPrimitive(Byte[] bArr, byte b2) {
        if (bArr == null) {
            return null;
        }
        if (bArr.length == 0) {
            return EMPTY_BYTE_ARRAY;
        }
        byte[] bArr2 = new byte[bArr.length];
        for (int i2 = 0; i2 < bArr.length; i2++) {
            Byte b3 = bArr[i2];
            bArr2[i2] = b3 == null ? b2 : b3.byteValue();
        }
        return bArr2;
    }

    public static char[] toPrimitive(Character[] chArr) {
        if (chArr == null) {
            return null;
        }
        if (chArr.length == 0) {
            return EMPTY_CHAR_ARRAY;
        }
        char[] cArr = new char[chArr.length];
        for (int i2 = 0; i2 < chArr.length; i2++) {
            cArr[i2] = chArr[i2].charValue();
        }
        return cArr;
    }

    public static char[] toPrimitive(Character[] chArr, char c2) {
        if (chArr == null) {
            return null;
        }
        if (chArr.length == 0) {
            return EMPTY_CHAR_ARRAY;
        }
        char[] cArr = new char[chArr.length];
        for (int i2 = 0; i2 < chArr.length; i2++) {
            Character ch = chArr[i2];
            cArr[i2] = ch == null ? c2 : ch.charValue();
        }
        return cArr;
    }

    public static double[] toPrimitive(Double[] dArr) {
        if (dArr == null) {
            return null;
        }
        if (dArr.length == 0) {
            return EMPTY_DOUBLE_ARRAY;
        }
        double[] dArr2 = new double[dArr.length];
        for (int i2 = 0; i2 < dArr.length; i2++) {
            dArr2[i2] = dArr[i2].doubleValue();
        }
        return dArr2;
    }

    public static double[] toPrimitive(Double[] dArr, double d2) {
        if (dArr == null) {
            return null;
        }
        if (dArr.length == 0) {
            return EMPTY_DOUBLE_ARRAY;
        }
        double[] dArr2 = new double[dArr.length];
        for (int i2 = 0; i2 < dArr.length; i2++) {
            Double d3 = dArr[i2];
            dArr2[i2] = d3 == null ? d2 : d3.doubleValue();
        }
        return dArr2;
    }

    public static float[] toPrimitive(Float[] fArr) {
        if (fArr == null) {
            return null;
        }
        if (fArr.length == 0) {
            return EMPTY_FLOAT_ARRAY;
        }
        float[] fArr2 = new float[fArr.length];
        for (int i2 = 0; i2 < fArr.length; i2++) {
            fArr2[i2] = fArr[i2].floatValue();
        }
        return fArr2;
    }

    public static float[] toPrimitive(Float[] fArr, float f2) {
        if (fArr == null) {
            return null;
        }
        if (fArr.length == 0) {
            return EMPTY_FLOAT_ARRAY;
        }
        float[] fArr2 = new float[fArr.length];
        for (int i2 = 0; i2 < fArr.length; i2++) {
            Float f3 = fArr[i2];
            fArr2[i2] = f3 == null ? f2 : f3.floatValue();
        }
        return fArr2;
    }

    public static int[] toPrimitive(Integer[] numArr) {
        if (numArr == null) {
            return null;
        }
        if (numArr.length == 0) {
            return EMPTY_INT_ARRAY;
        }
        int[] iArr = new int[numArr.length];
        for (int i2 = 0; i2 < numArr.length; i2++) {
            iArr[i2] = numArr[i2].intValue();
        }
        return iArr;
    }

    public static int[] toPrimitive(Integer[] numArr, int i2) {
        if (numArr == null) {
            return null;
        }
        if (numArr.length == 0) {
            return EMPTY_INT_ARRAY;
        }
        int[] iArr = new int[numArr.length];
        for (int i3 = 0; i3 < numArr.length; i3++) {
            Integer num = numArr[i3];
            iArr[i3] = num == null ? i2 : num.intValue();
        }
        return iArr;
    }

    public static long[] toPrimitive(Long[] lArr) {
        if (lArr == null) {
            return null;
        }
        if (lArr.length == 0) {
            return EMPTY_LONG_ARRAY;
        }
        long[] jArr = new long[lArr.length];
        for (int i2 = 0; i2 < lArr.length; i2++) {
            jArr[i2] = lArr[i2].longValue();
        }
        return jArr;
    }

    public static long[] toPrimitive(Long[] lArr, long j2) {
        if (lArr == null) {
            return null;
        }
        if (lArr.length == 0) {
            return EMPTY_LONG_ARRAY;
        }
        long[] jArr = new long[lArr.length];
        for (int i2 = 0; i2 < lArr.length; i2++) {
            Long l2 = lArr[i2];
            jArr[i2] = l2 == null ? j2 : l2.longValue();
        }
        return jArr;
    }

    public static short[] toPrimitive(Short[] shArr) {
        if (shArr == null) {
            return null;
        }
        if (shArr.length == 0) {
            return EMPTY_SHORT_ARRAY;
        }
        short[] sArr = new short[shArr.length];
        for (int i2 = 0; i2 < shArr.length; i2++) {
            sArr[i2] = shArr[i2].shortValue();
        }
        return sArr;
    }

    public static short[] toPrimitive(Short[] shArr, short s2) {
        if (shArr == null) {
            return null;
        }
        if (shArr.length == 0) {
            return EMPTY_SHORT_ARRAY;
        }
        short[] sArr = new short[shArr.length];
        for (int i2 = 0; i2 < shArr.length; i2++) {
            Short sh = shArr[i2];
            sArr[i2] = sh == null ? s2 : sh.shortValue();
        }
        return sArr;
    }

    public static boolean[] toPrimitive(Boolean[] boolArr) {
        if (boolArr == null) {
            return null;
        }
        if (boolArr.length == 0) {
            return EMPTY_BOOLEAN_ARRAY;
        }
        boolean[] zArr = new boolean[boolArr.length];
        for (int i2 = 0; i2 < boolArr.length; i2++) {
            zArr[i2] = boolArr[i2].booleanValue();
        }
        return zArr;
    }

    public static boolean[] toPrimitive(Boolean[] boolArr, boolean z2) {
        if (boolArr == null) {
            return null;
        }
        if (boolArr.length == 0) {
            return EMPTY_BOOLEAN_ARRAY;
        }
        boolean[] zArr = new boolean[boolArr.length];
        for (int i2 = 0; i2 < boolArr.length; i2++) {
            Boolean bool = boolArr[i2];
            zArr[i2] = bool == null ? z2 : bool.booleanValue();
        }
        return zArr;
    }

    public static String toString(Object obj) {
        return toString(obj, "{}");
    }

    public static String toString(Object obj, String str) {
        if (obj == null) {
            return str;
        }
        ToStringBuilder toStringBuilder = new ToStringBuilder(obj, ToStringStyle.SIMPLE_STYLE);
        toStringBuilder.style.append(toStringBuilder.buffer, null, obj, null);
        return toStringBuilder.toString();
    }

    public static String[] toStringArray(Object[] objArr) {
        if (objArr == null) {
            return null;
        }
        if (objArr.length == 0) {
            return EMPTY_STRING_ARRAY;
        }
        String[] strArr = new String[objArr.length];
        for (int i2 = 0; i2 < objArr.length; i2++) {
            strArr[i2] = objArr[i2].toString();
        }
        return strArr;
    }

    public static String[] toStringArray(Object[] objArr, String str) {
        if (objArr == null) {
            return null;
        }
        if (objArr.length == 0) {
            return EMPTY_STRING_ARRAY;
        }
        String[] strArr = new String[objArr.length];
        for (int i2 = 0; i2 < objArr.length; i2++) {
            Object obj = objArr[i2];
            strArr[i2] = obj == null ? str : obj.toString();
        }
        return strArr;
    }
}

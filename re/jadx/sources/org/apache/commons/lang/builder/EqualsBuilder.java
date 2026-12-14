package org.apache.commons.lang.builder;

import java.lang.reflect.AccessibleObject;
import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.util.Collection;
import org.apache.commons.lang.ArrayUtils;

/* JADX INFO: loaded from: classes20.dex */
public class EqualsBuilder {
    public boolean isEquals = true;

    private static void reflectionAppend(Object obj, Object obj2, Class cls, EqualsBuilder equalsBuilder, boolean z2, String[] strArr) {
        Field[] declaredFields = cls.getDeclaredFields();
        AccessibleObject.setAccessible(declaredFields, true);
        for (int i2 = 0; i2 < declaredFields.length && equalsBuilder.isEquals; i2++) {
            Field field = declaredFields[i2];
            if (!ArrayUtils.contains(strArr, field.getName()) && field.getName().indexOf(36) == -1 && ((z2 || !Modifier.isTransient(field.getModifiers())) && !Modifier.isStatic(field.getModifiers()))) {
                try {
                    equalsBuilder.append(field.get(obj), field.get(obj2));
                } catch (IllegalAccessException unused) {
                    throw new InternalError("Unexpected IllegalAccessException");
                }
            }
        }
    }

    public static boolean reflectionEquals(Object obj, Object obj2) {
        return reflectionEquals(obj, obj2, false, null, null);
    }

    public static boolean reflectionEquals(Object obj, Object obj2, Collection collection) {
        return reflectionEquals(obj, obj2, ReflectionToStringBuilder.toNoNullStringArray(collection));
    }

    public static boolean reflectionEquals(Object obj, Object obj2, boolean z2) {
        return reflectionEquals(obj, obj2, z2, null, null);
    }

    public static boolean reflectionEquals(Object obj, Object obj2, boolean z2, Class cls) {
        return reflectionEquals(obj, obj2, z2, cls, null);
    }

    /* JADX WARN: Code duplicated, block: B:19:0x002c  */
    public static boolean reflectionEquals(Object obj, Object obj2, boolean z2, Class cls, String[] strArr) {
        EqualsBuilder equalsBuilder;
        if (obj == obj2) {
            return true;
        }
        if (obj != null && obj2 != null) {
            Class<?> superclass = obj.getClass();
            Class<?> cls2 = obj2.getClass();
            if (superclass.isInstance(obj2)) {
                if (!cls2.isInstance(obj)) {
                    superclass = cls2;
                }
                equalsBuilder = new EqualsBuilder();
                try {
                    reflectionAppend(obj, obj2, superclass, equalsBuilder, z2, strArr);
                    while (superclass.getSuperclass() != null && superclass != cls) {
                        superclass = superclass.getSuperclass();
                        reflectionAppend(obj, obj2, superclass, equalsBuilder, z2, strArr);
                    }
                    return equalsBuilder.isEquals;
                } catch (IllegalArgumentException unused) {
                }
            } else if (cls2.isInstance(obj)) {
                if (superclass.isInstance(obj2)) {
                    superclass = cls2;
                }
                equalsBuilder = new EqualsBuilder();
                reflectionAppend(obj, obj2, superclass, equalsBuilder, z2, strArr);
                while (superclass.getSuperclass() != null) {
                    superclass = superclass.getSuperclass();
                    reflectionAppend(obj, obj2, superclass, equalsBuilder, z2, strArr);
                }
                return equalsBuilder.isEquals;
            }
        }
        return false;
    }

    public static boolean reflectionEquals(Object obj, Object obj2, String[] strArr) {
        return reflectionEquals(obj, obj2, false, null, strArr);
    }

    public final void append(Object obj, Object obj2) {
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        boolean z7;
        boolean z8;
        boolean z9;
        if (this.isEquals && obj != obj2) {
            if (obj == null || obj2 == null) {
                this.isEquals = false;
                return;
            }
            if (!obj.getClass().isArray()) {
                this.isEquals = obj.equals(obj2);
                return;
            }
            if (obj.getClass() != obj2.getClass()) {
                this.isEquals = false;
                return;
            }
            if (obj instanceof long[]) {
                long[] jArr = (long[]) obj;
                long[] jArr2 = (long[]) obj2;
                if (this.isEquals && jArr != jArr2) {
                    if (jArr.length != jArr2.length) {
                        this.isEquals = false;
                        return;
                    }
                    for (int i2 = 0; i2 < jArr.length && (z9 = this.isEquals); i2++) {
                        long j2 = jArr[i2];
                        long j3 = jArr2[i2];
                        if (z9) {
                            this.isEquals = j2 == j3;
                        }
                    }
                    return;
                }
                return;
            }
            if (obj instanceof int[]) {
                int[] iArr = (int[]) obj;
                int[] iArr2 = (int[]) obj2;
                if (this.isEquals && iArr != iArr2) {
                    if (iArr.length != iArr2.length) {
                        this.isEquals = false;
                        return;
                    }
                    for (int i3 = 0; i3 < iArr.length && (z8 = this.isEquals); i3++) {
                        int i4 = iArr[i3];
                        int i5 = iArr2[i3];
                        if (z8) {
                            this.isEquals = i4 == i5;
                        }
                    }
                    return;
                }
                return;
            }
            if (obj instanceof short[]) {
                short[] sArr = (short[]) obj;
                short[] sArr2 = (short[]) obj2;
                if (this.isEquals && sArr != sArr2) {
                    if (sArr.length != sArr2.length) {
                        this.isEquals = false;
                        return;
                    }
                    for (int i6 = 0; i6 < sArr.length && (z7 = this.isEquals); i6++) {
                        short s2 = sArr[i6];
                        short s3 = sArr2[i6];
                        if (z7) {
                            this.isEquals = s2 == s3;
                        }
                    }
                    return;
                }
                return;
            }
            if (obj instanceof char[]) {
                char[] cArr = (char[]) obj;
                char[] cArr2 = (char[]) obj2;
                if (this.isEquals && cArr != cArr2) {
                    if (cArr.length != cArr2.length) {
                        this.isEquals = false;
                        return;
                    }
                    for (int i7 = 0; i7 < cArr.length && (z6 = this.isEquals); i7++) {
                        char c2 = cArr[i7];
                        char c3 = cArr2[i7];
                        if (z6) {
                            this.isEquals = c2 == c3;
                        }
                    }
                    return;
                }
                return;
            }
            if (obj instanceof byte[]) {
                byte[] bArr = (byte[]) obj;
                byte[] bArr2 = (byte[]) obj2;
                if (this.isEquals && bArr != bArr2) {
                    if (bArr.length != bArr2.length) {
                        this.isEquals = false;
                        return;
                    }
                    for (int i8 = 0; i8 < bArr.length && (z5 = this.isEquals); i8++) {
                        byte b2 = bArr[i8];
                        byte b3 = bArr2[i8];
                        if (z5) {
                            this.isEquals = b2 == b3;
                        }
                    }
                    return;
                }
                return;
            }
            if (obj instanceof double[]) {
                double[] dArr = (double[]) obj;
                double[] dArr2 = (double[]) obj2;
                if (this.isEquals && dArr != dArr2) {
                    if (dArr.length != dArr2.length) {
                        this.isEquals = false;
                        return;
                    }
                    for (int i9 = 0; i9 < dArr.length && (z4 = this.isEquals); i9++) {
                        double d2 = dArr[i9];
                        double d3 = dArr2[i9];
                        if (z4) {
                            long jDoubleToLongBits = Double.doubleToLongBits(d2);
                            long jDoubleToLongBits2 = Double.doubleToLongBits(d3);
                            if (this.isEquals) {
                                this.isEquals = jDoubleToLongBits == jDoubleToLongBits2;
                            }
                        }
                    }
                    return;
                }
                return;
            }
            if (obj instanceof float[]) {
                float[] fArr = (float[]) obj;
                float[] fArr2 = (float[]) obj2;
                if (this.isEquals && fArr != fArr2) {
                    if (fArr.length != fArr2.length) {
                        this.isEquals = false;
                        return;
                    }
                    for (int i10 = 0; i10 < fArr.length && (z3 = this.isEquals); i10++) {
                        float f2 = fArr[i10];
                        float f3 = fArr2[i10];
                        if (z3) {
                            int iFloatToIntBits = Float.floatToIntBits(f2);
                            int iFloatToIntBits2 = Float.floatToIntBits(f3);
                            if (this.isEquals) {
                                this.isEquals = iFloatToIntBits == iFloatToIntBits2;
                            }
                        }
                    }
                    return;
                }
                return;
            }
            if (!(obj instanceof boolean[])) {
                Object[] objArr = (Object[]) obj;
                Object[] objArr2 = (Object[]) obj2;
                if (this.isEquals && objArr != objArr2) {
                    if (objArr.length != objArr2.length) {
                        this.isEquals = false;
                        return;
                    }
                    for (int i11 = 0; i11 < objArr.length && this.isEquals; i11++) {
                        append(objArr[i11], objArr2[i11]);
                    }
                    return;
                }
                return;
            }
            boolean[] zArr = (boolean[]) obj;
            boolean[] zArr2 = (boolean[]) obj2;
            if (this.isEquals && zArr != zArr2) {
                if (zArr.length != zArr2.length) {
                    this.isEquals = false;
                    return;
                }
                for (int i12 = 0; i12 < zArr.length && (z2 = this.isEquals); i12++) {
                    boolean z10 = zArr[i12];
                    boolean z11 = zArr2[i12];
                    if (z2) {
                        this.isEquals = z10 == z11;
                    }
                }
            }
        }
    }
}

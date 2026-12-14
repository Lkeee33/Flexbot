package org.apache.commons.lang3.builder;

import java.lang.reflect.AccessibleObject;
import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.util.Collection;
import java.util.Objects;
import org.apache.commons.lang3.ArrayUtils;

/* JADX INFO: loaded from: classes20.dex */
public class CompareToBuilder {
    public int comparison = 0;

    private static void reflectionAppend(Object obj, Object obj2, Class<?> cls, CompareToBuilder compareToBuilder, boolean z2, String[] strArr) {
        Field[] declaredFields = cls.getDeclaredFields();
        AccessibleObject.setAccessible(declaredFields, true);
        for (int i2 = 0; i2 < declaredFields.length && compareToBuilder.comparison == 0; i2++) {
            Field field = declaredFields[i2];
            if (!ArrayUtils.contains(strArr, field.getName()) && !field.getName().contains("$") && ((z2 || !Modifier.isTransient(field.getModifiers())) && !Modifier.isStatic(field.getModifiers()))) {
                try {
                    compareToBuilder.append(field.get(obj), field.get(obj2));
                } catch (IllegalAccessException unused) {
                    throw new InternalError("Unexpected IllegalAccessException");
                }
            }
        }
    }

    public static int reflectionCompare(Object obj, Object obj2) {
        return reflectionCompare(obj, obj2, false, null, new String[0]);
    }

    public static int reflectionCompare(Object obj, Object obj2, Collection<String> collection) {
        return reflectionCompare(obj, obj2, ReflectionToStringBuilder.toNoNullStringArray(collection));
    }

    public static int reflectionCompare(Object obj, Object obj2, boolean z2) {
        return reflectionCompare(obj, obj2, z2, null, new String[0]);
    }

    public static int reflectionCompare(Object obj, Object obj2, boolean z2, Class<?> cls, String... strArr) {
        if (obj == obj2) {
            return 0;
        }
        Objects.requireNonNull(obj, "lhs");
        Objects.requireNonNull(obj2, "rhs");
        Class<?> cls2 = obj.getClass();
        if (!cls2.isInstance(obj2)) {
            throw new ClassCastException();
        }
        CompareToBuilder compareToBuilder = new CompareToBuilder();
        boolean z3 = z2;
        String[] strArr2 = strArr;
        reflectionAppend(obj, obj2, cls2, compareToBuilder, z3, strArr2);
        while (cls2.getSuperclass() != null && cls2 != cls) {
            Class<? super Object> superclass = cls2.getSuperclass();
            CompareToBuilder compareToBuilder2 = compareToBuilder;
            boolean z4 = z3;
            String[] strArr3 = strArr2;
            reflectionAppend(obj, obj2, superclass, compareToBuilder2, z4, strArr3);
            cls2 = superclass;
            compareToBuilder = compareToBuilder2;
            z3 = z4;
            strArr2 = strArr3;
        }
        return compareToBuilder.comparison;
    }

    public static int reflectionCompare(Object obj, Object obj2, String... strArr) {
        return reflectionCompare(obj, obj2, false, null, strArr);
    }

    public final void append(Object obj, Object obj2) {
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        if (this.comparison == 0 && obj != obj2) {
            if (obj == null) {
                this.comparison = -1;
                return;
            }
            if (obj2 == null) {
                this.comparison = 1;
                return;
            }
            if (!obj.getClass().isArray()) {
                this.comparison = ((Comparable) obj).compareTo(obj2);
                return;
            }
            int i10 = 0;
            if (obj instanceof long[]) {
                long[] jArr = (long[]) obj;
                long[] jArr2 = (long[]) obj2;
                if (this.comparison == 0 && jArr != jArr2) {
                    if (jArr.length != jArr2.length) {
                        this.comparison = jArr.length >= jArr2.length ? 1 : -1;
                        return;
                    }
                    while (i10 < jArr.length && (i9 = this.comparison) == 0) {
                        long j2 = jArr[i10];
                        long j3 = jArr2[i10];
                        if (i9 == 0) {
                            this.comparison = Long.compare(j2, j3);
                        }
                        i10++;
                    }
                    return;
                }
                return;
            }
            if (obj instanceof int[]) {
                int[] iArr = (int[]) obj;
                int[] iArr2 = (int[]) obj2;
                if (this.comparison == 0 && iArr != iArr2) {
                    if (iArr.length != iArr2.length) {
                        this.comparison = iArr.length >= iArr2.length ? 1 : -1;
                        return;
                    }
                    while (i10 < iArr.length && (i8 = this.comparison) == 0) {
                        int i11 = iArr[i10];
                        int i12 = iArr2[i10];
                        if (i8 == 0) {
                            this.comparison = Integer.compare(i11, i12);
                        }
                        i10++;
                    }
                    return;
                }
                return;
            }
            if (obj instanceof short[]) {
                short[] sArr = (short[]) obj;
                short[] sArr2 = (short[]) obj2;
                if (this.comparison == 0 && sArr != sArr2) {
                    if (sArr.length != sArr2.length) {
                        this.comparison = sArr.length >= sArr2.length ? 1 : -1;
                        return;
                    }
                    while (i10 < sArr.length && (i7 = this.comparison) == 0) {
                        short s2 = sArr[i10];
                        short s3 = sArr2[i10];
                        if (i7 == 0) {
                            this.comparison = Short.compare(s2, s3);
                        }
                        i10++;
                    }
                    return;
                }
                return;
            }
            if (obj instanceof char[]) {
                char[] cArr = (char[]) obj;
                char[] cArr2 = (char[]) obj2;
                if (this.comparison == 0 && cArr != cArr2) {
                    if (cArr.length != cArr2.length) {
                        this.comparison = cArr.length >= cArr2.length ? 1 : -1;
                        return;
                    }
                    while (i10 < cArr.length && (i6 = this.comparison) == 0) {
                        char c2 = cArr[i10];
                        char c3 = cArr2[i10];
                        if (i6 == 0) {
                            this.comparison = Character.compare(c2, c3);
                        }
                        i10++;
                    }
                    return;
                }
                return;
            }
            if (obj instanceof byte[]) {
                byte[] bArr = (byte[]) obj;
                byte[] bArr2 = (byte[]) obj2;
                if (this.comparison == 0 && bArr != bArr2) {
                    if (bArr.length != bArr2.length) {
                        this.comparison = bArr.length >= bArr2.length ? 1 : -1;
                        return;
                    }
                    while (i10 < bArr.length && (i5 = this.comparison) == 0) {
                        byte b2 = bArr[i10];
                        byte b3 = bArr2[i10];
                        if (i5 == 0) {
                            this.comparison = Byte.compare(b2, b3);
                        }
                        i10++;
                    }
                    return;
                }
                return;
            }
            if (obj instanceof double[]) {
                double[] dArr = (double[]) obj;
                double[] dArr2 = (double[]) obj2;
                if (this.comparison == 0 && dArr != dArr2) {
                    if (dArr.length != dArr2.length) {
                        this.comparison = dArr.length >= dArr2.length ? 1 : -1;
                        return;
                    }
                    while (i10 < dArr.length && (i4 = this.comparison) == 0) {
                        double d2 = dArr[i10];
                        double d3 = dArr2[i10];
                        if (i4 == 0) {
                            this.comparison = Double.compare(d2, d3);
                        }
                        i10++;
                    }
                    return;
                }
                return;
            }
            if (obj instanceof float[]) {
                float[] fArr = (float[]) obj;
                float[] fArr2 = (float[]) obj2;
                if (this.comparison == 0 && fArr != fArr2) {
                    if (fArr.length != fArr2.length) {
                        this.comparison = fArr.length >= fArr2.length ? 1 : -1;
                        return;
                    }
                    while (i10 < fArr.length && (i3 = this.comparison) == 0) {
                        float f2 = fArr[i10];
                        float f3 = fArr2[i10];
                        if (i3 == 0) {
                            this.comparison = Float.compare(f2, f3);
                        }
                        i10++;
                    }
                    return;
                }
                return;
            }
            if (!(obj instanceof boolean[])) {
                Object[] objArr = (Object[]) obj;
                Object[] objArr2 = (Object[]) obj2;
                if (this.comparison == 0 && objArr != objArr2) {
                    if (objArr.length != objArr2.length) {
                        this.comparison = objArr.length >= objArr2.length ? 1 : -1;
                        return;
                    }
                    while (i10 < objArr.length && this.comparison == 0) {
                        append(objArr[i10], objArr2[i10]);
                        i10++;
                    }
                    return;
                }
                return;
            }
            boolean[] zArr = (boolean[]) obj;
            boolean[] zArr2 = (boolean[]) obj2;
            if (this.comparison == 0 && zArr != zArr2) {
                if (zArr.length != zArr2.length) {
                    this.comparison = zArr.length >= zArr2.length ? 1 : -1;
                    return;
                }
                while (i10 < zArr.length && (i2 = this.comparison) == 0) {
                    boolean z2 = zArr[i10];
                    boolean z3 = zArr2[i10];
                    if (i2 == 0 && z2 != z3) {
                        if (z2) {
                            this.comparison = 1;
                        } else {
                            this.comparison = -1;
                        }
                    }
                    i10++;
                }
            }
        }
    }
}

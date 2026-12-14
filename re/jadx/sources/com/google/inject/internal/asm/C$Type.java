package com.google.inject.internal.asm;

import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.bouncycastle.pqc.legacy.math.linearalgebra.Matrix;

/* JADX INFO: renamed from: com.google.inject.internal.asm.$Type, reason: invalid class name */
/* JADX INFO: compiled from: Type.java */
/* JADX INFO: loaded from: classes15.dex */
public final class C$Type {
    public static final int ARRAY = 9;
    public static final int BOOLEAN = 1;
    public static final int BYTE = 3;
    public static final int CHAR = 2;
    public static final int DOUBLE = 8;
    public static final int FLOAT = 6;
    public static final int INT = 5;
    private static final int INTERNAL = 12;
    public static final int LONG = 7;
    public static final int METHOD = 11;
    public static final int OBJECT = 10;
    public static final int SHORT = 4;
    public static final int VOID = 0;
    public final int sort;
    public final int valueBegin;
    public final String valueBuffer;
    public final int valueEnd;
    private static final String PRIMITIVE_DESCRIPTORS = "VZCBSIFJD";
    public static final C$Type VOID_TYPE = new C$Type(0, PRIMITIVE_DESCRIPTORS, 0, 1);
    public static final C$Type BOOLEAN_TYPE = new C$Type(1, PRIMITIVE_DESCRIPTORS, 1, 2);
    public static final C$Type CHAR_TYPE = new C$Type(2, PRIMITIVE_DESCRIPTORS, 2, 3);
    public static final C$Type BYTE_TYPE = new C$Type(3, PRIMITIVE_DESCRIPTORS, 3, 4);
    public static final C$Type SHORT_TYPE = new C$Type(4, PRIMITIVE_DESCRIPTORS, 4, 5);
    public static final C$Type INT_TYPE = new C$Type(5, PRIMITIVE_DESCRIPTORS, 5, 6);
    public static final C$Type FLOAT_TYPE = new C$Type(6, PRIMITIVE_DESCRIPTORS, 6, 7);
    public static final C$Type LONG_TYPE = new C$Type(7, PRIMITIVE_DESCRIPTORS, 7, 8);
    public static final C$Type DOUBLE_TYPE = new C$Type(8, PRIMITIVE_DESCRIPTORS, 8, 9);

    public C$Type(int i2, String str, int i3, int i4) {
        this.sort = i2;
        this.valueBuffer = str;
        this.valueBegin = i3;
        this.valueEnd = i4;
    }

    private static void appendDescriptor(Class<?> cls, StringBuilder sb) {
        char c2;
        while (cls.isArray()) {
            sb.append(AbstractJsonLexerKt.BEGIN_LIST);
            cls = cls.getComponentType();
        }
        if (!cls.isPrimitive()) {
            sb.append(Matrix.MATRIX_TYPE_RANDOM_LT);
            sb.append(getInternalName(cls));
            sb.append(';');
            return;
        }
        if (cls == Integer.TYPE) {
            c2 = 'I';
        } else if (cls == Void.TYPE) {
            c2 = 'V';
        } else if (cls == Boolean.TYPE) {
            c2 = Matrix.MATRIX_TYPE_ZERO;
        } else if (cls == Byte.TYPE) {
            c2 = 'B';
        } else if (cls == Character.TYPE) {
            c2 = 'C';
        } else if (cls == Short.TYPE) {
            c2 = 'S';
        } else if (cls == Double.TYPE) {
            c2 = 'D';
        } else if (cls == Float.TYPE) {
            c2 = 'F';
        } else {
            if (cls != Long.TYPE) {
                throw new AssertionError();
            }
            c2 = 'J';
        }
        sb.append(c2);
    }

    public static C$Type[] getArgumentTypes(String str) {
        int i2 = 0;
        int i3 = 0;
        int iMax = 1;
        while (str.charAt(iMax) != ')') {
            while (str.charAt(iMax) == '[') {
                iMax++;
            }
            int i4 = iMax + 1;
            iMax = str.charAt(iMax) == 'L' ? Math.max(i4, str.indexOf(59, i4) + 1) : i4;
            i3++;
        }
        C$Type[] c$TypeArr = new C$Type[i3];
        int i5 = 1;
        while (str.charAt(i5) != ')') {
            int i6 = i5;
            while (str.charAt(i6) == '[') {
                i6++;
            }
            int iMax2 = i6 + 1;
            if (str.charAt(i6) == 'L') {
                iMax2 = Math.max(iMax2, str.indexOf(59, iMax2) + 1);
            }
            c$TypeArr[i2] = getTypeInternal(str, i5, iMax2);
            i2++;
            i5 = iMax2;
        }
        return c$TypeArr;
    }

    public static C$Type[] getArgumentTypes(Method method) {
        Class<?>[] parameterTypes = method.getParameterTypes();
        C$Type[] c$TypeArr = new C$Type[parameterTypes.length];
        for (int length = parameterTypes.length - 1; length >= 0; length--) {
            c$TypeArr[length] = getType(parameterTypes[length]);
        }
        return c$TypeArr;
    }

    public static int getArgumentsAndReturnSizes(String str) {
        char cCharAt = str.charAt(1);
        int i2 = 1;
        int i3 = 1;
        while (cCharAt != ')') {
            if (cCharAt == 'J' || cCharAt == 'D') {
                i2++;
                i3 += 2;
            } else {
                while (str.charAt(i2) == '[') {
                    i2++;
                }
                int iMax = i2 + 1;
                if (str.charAt(i2) == 'L') {
                    iMax = Math.max(iMax, str.indexOf(59, iMax) + 1);
                }
                i3++;
                i2 = iMax;
            }
            cCharAt = str.charAt(i2);
        }
        char cCharAt2 = str.charAt(i2 + 1);
        if (cCharAt2 == 'V') {
            return i3 << 2;
        }
        return (i3 << 2) | ((cCharAt2 == 'J' || cCharAt2 == 'D') ? 2 : 1);
    }

    public static String getConstructorDescriptor(Constructor<?> constructor) {
        StringBuilder sb = new StringBuilder();
        sb.append('(');
        for (Class<?> cls : constructor.getParameterTypes()) {
            appendDescriptor(cls, sb);
        }
        sb.append(")V");
        return sb.toString();
    }

    public static String getDescriptor(Class<?> cls) {
        StringBuilder sb = new StringBuilder();
        appendDescriptor(cls, sb);
        return sb.toString();
    }

    public static String getInternalName(Class<?> cls) {
        return cls.getName().replace('.', '/');
    }

    public static String getMethodDescriptor(C$Type c$Type, C$Type... c$TypeArr) {
        StringBuilder sb = new StringBuilder();
        sb.append('(');
        for (C$Type c$Type2 : c$TypeArr) {
            c$Type2.appendDescriptor(sb);
        }
        sb.append(')');
        c$Type.appendDescriptor(sb);
        return sb.toString();
    }

    public static String getMethodDescriptor(Method method) {
        StringBuilder sb = new StringBuilder();
        sb.append('(');
        for (Class<?> cls : method.getParameterTypes()) {
            appendDescriptor(cls, sb);
        }
        sb.append(')');
        appendDescriptor(method.getReturnType(), sb);
        return sb.toString();
    }

    public static C$Type getMethodType(C$Type c$Type, C$Type... c$TypeArr) {
        return getType(getMethodDescriptor(c$Type, c$TypeArr));
    }

    public static C$Type getMethodType(String str) {
        return new C$Type(11, str, 0, str.length());
    }

    public static C$Type getObjectType(String str) {
        return new C$Type(str.charAt(0) == '[' ? 9 : 12, str, 0, str.length());
    }

    public static C$Type getReturnType(String str) {
        return getTypeInternal(str, getReturnTypeOffset(str), str.length());
    }

    public static C$Type getReturnType(Method method) {
        return getType(method.getReturnType());
    }

    public static int getReturnTypeOffset(String str) {
        int iMax = 1;
        while (str.charAt(iMax) != ')') {
            while (str.charAt(iMax) == '[') {
                iMax++;
            }
            int i2 = iMax + 1;
            iMax = str.charAt(iMax) == 'L' ? Math.max(i2, str.indexOf(59, i2) + 1) : i2;
        }
        return iMax + 1;
    }

    public static C$Type getType(Class<?> cls) {
        if (!cls.isPrimitive()) {
            return getType(getDescriptor(cls));
        }
        if (cls == Integer.TYPE) {
            return INT_TYPE;
        }
        if (cls == Void.TYPE) {
            return VOID_TYPE;
        }
        if (cls == Boolean.TYPE) {
            return BOOLEAN_TYPE;
        }
        if (cls == Byte.TYPE) {
            return BYTE_TYPE;
        }
        if (cls == Character.TYPE) {
            return CHAR_TYPE;
        }
        if (cls == Short.TYPE) {
            return SHORT_TYPE;
        }
        if (cls == Double.TYPE) {
            return DOUBLE_TYPE;
        }
        if (cls == Float.TYPE) {
            return FLOAT_TYPE;
        }
        if (cls == Long.TYPE) {
            return LONG_TYPE;
        }
        throw new AssertionError();
    }

    public static C$Type getType(String str) {
        return getTypeInternal(str, 0, str.length());
    }

    public static C$Type getType(Constructor<?> constructor) {
        return getType(getConstructorDescriptor(constructor));
    }

    public static C$Type getType(Method method) {
        return getType(getMethodDescriptor(method));
    }

    private static C$Type getTypeInternal(String str, int i2, int i3) {
        char cCharAt = str.charAt(i2);
        if (cCharAt == '(') {
            return new C$Type(11, str, i2, i3);
        }
        if (cCharAt == 'F') {
            return FLOAT_TYPE;
        }
        if (cCharAt == 'L') {
            return new C$Type(10, str, i2 + 1, i3 - 1);
        }
        if (cCharAt == 'S') {
            return SHORT_TYPE;
        }
        if (cCharAt == 'V') {
            return VOID_TYPE;
        }
        if (cCharAt == 'I') {
            return INT_TYPE;
        }
        if (cCharAt == 'J') {
            return LONG_TYPE;
        }
        if (cCharAt == 'Z') {
            return BOOLEAN_TYPE;
        }
        if (cCharAt == '[') {
            return new C$Type(9, str, i2, i3);
        }
        switch (cCharAt) {
            case 'B':
                return BYTE_TYPE;
            case 'C':
                return CHAR_TYPE;
            case 'D':
                return DOUBLE_TYPE;
            default:
                throw new IllegalArgumentException();
        }
    }

    public final void appendDescriptor(StringBuilder sb) {
        int i2 = this.valueEnd;
        int i3 = this.valueBegin;
        String str = this.valueBuffer;
        int i4 = this.sort;
        if (i4 == 10) {
            sb.append((CharSequence) str, i3 - 1, i2 + 1);
        } else {
            if (i4 != 12) {
                sb.append((CharSequence) str, i3, i2);
                return;
            }
            sb.append(Matrix.MATRIX_TYPE_RANDOM_LT);
            sb.append((CharSequence) str, i3, i2);
            sb.append(';');
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C$Type)) {
            return false;
        }
        C$Type c$Type = (C$Type) obj;
        int i2 = this.sort;
        if (i2 == 12) {
            i2 = 10;
        }
        int i3 = c$Type.sort;
        if (i2 != (i3 != 12 ? i3 : 10)) {
            return false;
        }
        int i4 = c$Type.valueBegin;
        int i5 = c$Type.valueEnd;
        int i6 = this.valueEnd;
        int i7 = this.valueBegin;
        if (i6 - i7 != i5 - i4) {
            return false;
        }
        while (i7 < i6) {
            if (this.valueBuffer.charAt(i7) != c$Type.valueBuffer.charAt(i4)) {
                return false;
            }
            i7++;
            i4++;
        }
        return true;
    }

    public final int hashCode() {
        int i2 = this.sort;
        int iCharAt = (i2 == 12 ? 10 : i2) * 13;
        if (i2 >= 9) {
            for (int i3 = this.valueBegin; i3 < this.valueEnd; i3++) {
                iCharAt = (this.valueBuffer.charAt(i3) + iCharAt) * 17;
            }
        }
        return iCharAt;
    }

    public final String toString() {
        int i2 = this.valueEnd;
        int i3 = this.valueBegin;
        String str = this.valueBuffer;
        int i4 = this.sort;
        if (i4 == 10) {
            return str.substring(i3 - 1, i2 + 1);
        }
        if (i4 != 12) {
            return str.substring(i3, i2);
        }
        return "L" + str.substring(i3, i2) + ';';
    }
}

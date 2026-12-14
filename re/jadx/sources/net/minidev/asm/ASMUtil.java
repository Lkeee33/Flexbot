package net.minidev.asm;

import io.ktor.util.date.GMTDateParser;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.HashMap;
import org.objectweb.asm.Label;
import org.objectweb.asm.MethodVisitor;
import org.objectweb.asm.Type;

/* JADX INFO: loaded from: classes20.dex */
public class ASMUtil {
    public static void autoBoxing(MethodVisitor methodVisitor, Class<?> cls) {
        autoBoxing(methodVisitor, Type.getType(cls));
    }

    public static void autoBoxing(MethodVisitor methodVisitor, Type type) {
        int i2 = type.sort;
        if (i2 == 12) {
            i2 = 10;
        }
        switch (i2) {
            case 1:
                methodVisitor.visitMethodInsn("java/lang/Boolean", 184, "valueOf", "(Z)Ljava/lang/Boolean;", false);
                break;
            case 2:
                methodVisitor.visitMethodInsn("java/lang/Character", 184, "valueOf", "(C)Ljava/lang/Character;", false);
                break;
            case 3:
                methodVisitor.visitMethodInsn("java/lang/Byte", 184, "valueOf", "(B)Ljava/lang/Byte;", false);
                break;
            case 4:
                methodVisitor.visitMethodInsn("java/lang/Short", 184, "valueOf", "(S)Ljava/lang/Short;", false);
                break;
            case 5:
                methodVisitor.visitMethodInsn("java/lang/Integer", 184, "valueOf", "(I)Ljava/lang/Integer;", false);
                break;
            case 6:
                methodVisitor.visitMethodInsn("java/lang/Float", 184, "valueOf", "(F)Ljava/lang/Float;", false);
                break;
            case 7:
                methodVisitor.visitMethodInsn("java/lang/Long", 184, "valueOf", "(J)Ljava/lang/Long;", false);
                break;
            case 8:
                methodVisitor.visitMethodInsn("java/lang/Double", 184, "valueOf", "(D)Ljava/lang/Double;", false);
                break;
        }
    }

    public static void autoUnBoxing1(MethodVisitor methodVisitor, Type type) {
        int i2 = type.sort;
        int i3 = type.valueEnd;
        int i4 = type.valueBegin;
        String str = type.valueBuffer;
        if (i2 == 12) {
            i2 = 10;
        }
        switch (i2) {
            case 1:
                methodVisitor.visitTypeInsn(192, "java/lang/Boolean");
                methodVisitor.visitMethodInsn("java/lang/Boolean", 182, "booleanValue", "()Z", false);
                break;
            case 2:
                methodVisitor.visitTypeInsn(192, "java/lang/Character");
                methodVisitor.visitMethodInsn("java/lang/Character", 182, "charValue", "()C", false);
                break;
            case 3:
                methodVisitor.visitTypeInsn(192, "java/lang/Byte");
                methodVisitor.visitMethodInsn("java/lang/Byte", 182, "byteValue", "()B", false);
                break;
            case 4:
                methodVisitor.visitTypeInsn(192, "java/lang/Short");
                methodVisitor.visitMethodInsn("java/lang/Short", 182, "shortValue", "()S", false);
                break;
            case 5:
                methodVisitor.visitTypeInsn(192, "java/lang/Integer");
                methodVisitor.visitMethodInsn("java/lang/Integer", 182, "intValue", "()I", false);
                break;
            case 6:
                methodVisitor.visitTypeInsn(192, "java/lang/Float");
                methodVisitor.visitMethodInsn("java/lang/Float", 182, "floatValue", "()F", false);
                break;
            case 7:
                methodVisitor.visitTypeInsn(192, "java/lang/Long");
                methodVisitor.visitMethodInsn("java/lang/Long", 182, "longValue", "()J", false);
                break;
            case 8:
                methodVisitor.visitTypeInsn(192, "java/lang/Double");
                methodVisitor.visitMethodInsn("java/lang/Double", 182, "doubleValue", "()D", false);
                break;
            case 9:
                methodVisitor.visitTypeInsn(192, str.substring(i4, i3));
                break;
            default:
                methodVisitor.visitTypeInsn(192, str.substring(i4, i3));
                break;
        }
    }

    public static void autoUnBoxing2(MethodVisitor methodVisitor, Type type) {
        int i2 = type.sort;
        int i3 = type.valueEnd;
        int i4 = type.valueBegin;
        String str = type.valueBuffer;
        if (i2 == 12) {
            i2 = 10;
        }
        switch (i2) {
            case 1:
                methodVisitor.visitTypeInsn(192, "java/lang/Boolean");
                methodVisitor.visitMethodInsn("java/lang/Boolean", 182, "booleanValue", "()Z", false);
                break;
            case 2:
                methodVisitor.visitTypeInsn(192, "java/lang/Character");
                methodVisitor.visitMethodInsn("java/lang/Character", 182, "charValue", "()C", false);
                break;
            case 3:
                methodVisitor.visitTypeInsn(192, "java/lang/Number");
                methodVisitor.visitMethodInsn("java/lang/Number", 182, "byteValue", "()B", false);
                break;
            case 4:
                methodVisitor.visitTypeInsn(192, "java/lang/Number");
                methodVisitor.visitMethodInsn("java/lang/Number", 182, "shortValue", "()S", false);
                break;
            case 5:
                methodVisitor.visitTypeInsn(192, "java/lang/Number");
                methodVisitor.visitMethodInsn("java/lang/Number", 182, "intValue", "()I", false);
                break;
            case 6:
                methodVisitor.visitTypeInsn(192, "java/lang/Number");
                methodVisitor.visitMethodInsn("java/lang/Number", 182, "floatValue", "()F", false);
                break;
            case 7:
                methodVisitor.visitTypeInsn(192, "java/lang/Number");
                methodVisitor.visitMethodInsn("java/lang/Number", 182, "longValue", "()J", false);
                break;
            case 8:
                methodVisitor.visitTypeInsn(192, "java/lang/Number");
                methodVisitor.visitMethodInsn("java/lang/Number", 182, "doubleValue", "()D", false);
                break;
            case 9:
                methodVisitor.visitTypeInsn(192, str.substring(i4, i3));
                break;
            default:
                methodVisitor.visitTypeInsn(192, str.substring(i4, i3));
                break;
        }
    }

    public static Accessor[] getAccessors(Class<?> cls, FieldFilter fieldFilter) {
        HashMap map = new HashMap();
        if (fieldFilter == null) {
            fieldFilter = BasicFiledFilter.SINGLETON;
        }
        while (cls != Object.class) {
            for (Field field : cls.getDeclaredFields()) {
                String name = field.getName();
                if (!map.containsKey(name)) {
                    Accessor accessor = new Accessor();
                    accessor.fieldName = field.getName();
                    int modifiers = field.getModifiers();
                    if ((modifiers & 136) <= 0) {
                        if ((modifiers & 1) > 0) {
                            accessor.field = field;
                        }
                        try {
                            accessor.setter = cls.getDeclaredMethod(getSetterName(field.getName()), field.getType());
                        } catch (Exception unused) {
                        }
                        boolean zEquals = field.getType().equals(Boolean.TYPE);
                        try {
                            accessor.getter = cls.getDeclaredMethod(zEquals ? getIsName(field.getName()) : getGetterName(field.getName()), null);
                        } catch (Exception unused2) {
                        }
                        if (accessor.getter == null && zEquals) {
                            try {
                                accessor.getter = cls.getDeclaredMethod(getGetterName(field.getName()), null);
                            } catch (Exception unused3) {
                            }
                        }
                        if (accessor.field != null || accessor.getter != null || accessor.setter != null) {
                            Method method = accessor.getter;
                            if (method != null && !fieldFilter.canUse(method)) {
                                accessor.getter = null;
                            }
                            Method method2 = accessor.setter;
                            if (method2 != null && !fieldFilter.canUse(method2)) {
                                accessor.setter = null;
                            }
                            if (accessor.getter != null || accessor.setter != null || accessor.field != null) {
                                accessor.type = field.getType();
                                accessor.genericType = field.getGenericType();
                            }
                        }
                    }
                    if (accessor.field != null || accessor.getter != null || accessor.setter != null) {
                        map.put(name, accessor);
                    }
                }
            }
            cls = cls.getSuperclass();
        }
        return (Accessor[]) map.values().toArray(new Accessor[map.size()]);
    }

    public static String getGetterName(String str) {
        int length = str.length();
        char[] cArr = new char[length + 3];
        cArr[0] = 'g';
        cArr[1] = 'e';
        cArr[2] = 't';
        char cCharAt = str.charAt(0);
        if (cCharAt >= 'a' && cCharAt <= 'z') {
            cCharAt = (char) (cCharAt - ' ');
        }
        cArr[3] = cCharAt;
        for (int i2 = 1; i2 < length; i2++) {
            cArr[i2 + 3] = str.charAt(i2);
        }
        return new String(cArr);
    }

    public static String getIsName(String str) {
        int length = str.length();
        char[] cArr = new char[length + 2];
        cArr[0] = 'i';
        cArr[1] = GMTDateParser.SECONDS;
        char cCharAt = str.charAt(0);
        if (cCharAt >= 'a' && cCharAt <= 'z') {
            cCharAt = (char) (cCharAt - ' ');
        }
        cArr[2] = cCharAt;
        for (int i2 = 1; i2 < length; i2++) {
            cArr[i2 + 2] = str.charAt(i2);
        }
        return new String(cArr);
    }

    public static String getSetterName(String str) {
        int length = str.length();
        char[] cArr = new char[length + 3];
        cArr[0] = GMTDateParser.SECONDS;
        cArr[1] = 'e';
        cArr[2] = 't';
        char cCharAt = str.charAt(0);
        if (cCharAt >= 'a' && cCharAt <= 'z') {
            cCharAt = (char) (cCharAt - ' ');
        }
        cArr[3] = cCharAt;
        for (int i2 = 1; i2 < length; i2++) {
            cArr[i2 + 3] = str.charAt(i2);
        }
        return new String(cArr);
    }

    public static Label[] newLabels(int i2) {
        Label[] labelArr = new Label[i2];
        for (int i3 = 0; i3 < i2; i3++) {
            labelArr[i3] = new Label();
        }
        return labelArr;
    }
}

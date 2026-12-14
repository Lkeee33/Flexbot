package org.apache.commons.lang.builder;

import java.lang.reflect.AccessibleObject;
import java.lang.reflect.Array;
import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import org.apache.commons.lang.ArrayUtils;
import org.apache.commons.math3.geometry.VectorFormat;

/* JADX INFO: loaded from: classes20.dex */
public final class ReflectionToStringBuilder extends ToStringBuilder {
    public boolean appendStatics;
    public boolean appendTransients;
    public String[] excludeFieldNames;
    public Class upToClass;

    public static String[] toNoNullStringArray(Collection collection) {
        return collection == null ? ArrayUtils.EMPTY_STRING_ARRAY : toNoNullStringArray(collection.toArray());
    }

    public static String[] toNoNullStringArray(Object[] objArr) {
        ArrayList arrayList = new ArrayList(objArr.length);
        for (Object obj : objArr) {
            if (obj != null) {
                arrayList.add(obj.toString());
            }
        }
        return (String[]) arrayList.toArray(ArrayUtils.EMPTY_STRING_ARRAY);
    }

    public static String toString(Object obj) {
        return toString(obj, null, false, false, null);
    }

    public static String toString(Object obj, ToStringStyle toStringStyle) {
        return toString(obj, toStringStyle, false, false, null);
    }

    public static String toString(Object obj, ToStringStyle toStringStyle, boolean z2) {
        return toString(obj, toStringStyle, z2, false, null);
    }

    public static String toString(Object obj, ToStringStyle toStringStyle, boolean z2, Class cls) {
        Object obj2;
        ReflectionToStringBuilder reflectionToStringBuilder = new ReflectionToStringBuilder(obj, toStringStyle);
        reflectionToStringBuilder.appendStatics = false;
        reflectionToStringBuilder.appendTransients = false;
        reflectionToStringBuilder.upToClass = null;
        if (cls != null && (obj2 = reflectionToStringBuilder.object) != null && !cls.isInstance(obj2)) {
            throw new IllegalArgumentException("Specified class is not a superclass of the object");
        }
        reflectionToStringBuilder.upToClass = cls;
        reflectionToStringBuilder.appendTransients = z2;
        return reflectionToStringBuilder.toString();
    }

    public static String toString(Object obj, ToStringStyle toStringStyle, boolean z2, boolean z3) {
        return toString(obj, toStringStyle, z2, z3, null);
    }

    public static String toString(Object obj, ToStringStyle toStringStyle, boolean z2, boolean z3, Class cls) {
        Object obj2;
        ReflectionToStringBuilder reflectionToStringBuilder = new ReflectionToStringBuilder(obj, toStringStyle);
        reflectionToStringBuilder.appendStatics = false;
        reflectionToStringBuilder.appendTransients = false;
        reflectionToStringBuilder.upToClass = null;
        if (cls != null && (obj2 = reflectionToStringBuilder.object) != null && !cls.isInstance(obj2)) {
            throw new IllegalArgumentException("Specified class is not a superclass of the object");
        }
        reflectionToStringBuilder.upToClass = cls;
        reflectionToStringBuilder.appendTransients = z2;
        reflectionToStringBuilder.appendStatics = z3;
        return reflectionToStringBuilder.toString();
    }

    public static String toStringExclude(Object obj, String str) {
        return toStringExclude(obj, new String[]{str});
    }

    public static String toStringExclude(Object obj, Collection collection) {
        return toStringExclude(obj, toNoNullStringArray(collection));
    }

    public static String toStringExclude(Object obj, String[] strArr) {
        ReflectionToStringBuilder reflectionToStringBuilder = new ReflectionToStringBuilder(obj, null);
        reflectionToStringBuilder.appendStatics = false;
        reflectionToStringBuilder.appendTransients = false;
        reflectionToStringBuilder.upToClass = null;
        if (strArr == null) {
            reflectionToStringBuilder.excludeFieldNames = null;
        } else {
            String[] noNullStringArray = toNoNullStringArray(strArr);
            reflectionToStringBuilder.excludeFieldNames = noNullStringArray;
            Arrays.sort(noNullStringArray);
        }
        return reflectionToStringBuilder.toString();
    }

    public final void appendFieldsIn(Class cls) {
        String[] strArr;
        boolean zIsArray = cls.isArray();
        int i2 = 0;
        StringBuffer stringBuffer = this.buffer;
        ToStringStyle toStringStyle = this.style;
        Object obj = this.object;
        if (zIsArray) {
            toStringStyle.getClass();
            stringBuffer.append(VectorFormat.DEFAULT_PREFIX);
            int length = Array.getLength(obj);
            while (i2 < length) {
                Object obj2 = Array.get(obj, i2);
                if (i2 > 0) {
                    stringBuffer.append(",");
                }
                if (obj2 == null) {
                    stringBuffer.append("<null>");
                } else {
                    toStringStyle.appendInternal(stringBuffer, obj2, true);
                }
                i2++;
            }
            stringBuffer.append(VectorFormat.DEFAULT_SUFFIX);
            return;
        }
        Field[] declaredFields = cls.getDeclaredFields();
        AccessibleObject.setAccessible(declaredFields, true);
        while (i2 < declaredFields.length) {
            Field field = declaredFields[i2];
            String name = field.getName();
            if (field.getName().indexOf(36) == -1 && ((!Modifier.isTransient(field.getModifiers()) || this.appendTransients) && ((!Modifier.isStatic(field.getModifiers()) || this.appendStatics) && ((strArr = this.excludeFieldNames) == null || Arrays.binarySearch(strArr, field.getName()) < 0)))) {
                try {
                    toStringStyle.append(stringBuffer, name, field.get(obj));
                } catch (IllegalAccessException e2) {
                    StringBuffer stringBuffer2 = new StringBuffer("Unexpected IllegalAccessException: ");
                    stringBuffer2.append(e2.getMessage());
                    throw new InternalError(stringBuffer2.toString());
                }
            }
            i2++;
        }
    }

    @Override // org.apache.commons.lang.builder.ToStringBuilder
    public final String toString() {
        Object obj = this.object;
        if (obj == null) {
            this.style.getClass();
            return "<null>";
        }
        Class<?> superclass = obj.getClass();
        appendFieldsIn(superclass);
        while (superclass.getSuperclass() != null && superclass != this.upToClass) {
            superclass = superclass.getSuperclass();
            appendFieldsIn(superclass);
        }
        return super.toString();
    }
}

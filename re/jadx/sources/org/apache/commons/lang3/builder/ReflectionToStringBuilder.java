package org.apache.commons.lang3.builder;

import com.amplifyframework.util.FieldFinder$$ExternalSyntheticLambda1;
import java.lang.reflect.AccessibleObject;
import java.lang.reflect.Array;
import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;
import org.apache.commons.lang3.ArraySorter;
import org.apache.commons.lang3.ArrayUtils;
import org.apache.commons.lang3.Validate;

/* JADX INFO: loaded from: classes20.dex */
public final class ReflectionToStringBuilder extends ToStringBuilder {
    public boolean appendStatics;
    public boolean appendTransients;
    public String[] excludeFieldNames;
    public boolean excludeNullValues;
    public Class<?> upToClass;

    private static Object checkNotNull(Object obj) {
        return Validate.notNull(obj, "obj", new Object[0]);
    }

    public static String[] toNoNullStringArray(Collection<String> collection) {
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

    public static String toString(Object obj, ToStringStyle toStringStyle, boolean z2, boolean z3) {
        return toString(obj, toStringStyle, z2, z3, null);
    }

    public static <T> String toString(T t2, ToStringStyle toStringStyle, boolean z2, boolean z3, Class<? super T> cls) {
        Object obj;
        ReflectionToStringBuilder reflectionToStringBuilder = new ReflectionToStringBuilder(checkNotNull(t2), toStringStyle);
        if (cls != null && (obj = reflectionToStringBuilder.object) != null && !cls.isInstance(obj)) {
            throw new IllegalArgumentException("Specified class is not a superclass of the object");
        }
        reflectionToStringBuilder.upToClass = cls;
        reflectionToStringBuilder.appendTransients = z2;
        reflectionToStringBuilder.appendStatics = z3;
        return reflectionToStringBuilder.toString();
    }

    public static <T> String toString(T t2, ToStringStyle toStringStyle, boolean z2, boolean z3, boolean z4, Class<? super T> cls) {
        Object obj;
        ReflectionToStringBuilder reflectionToStringBuilder = new ReflectionToStringBuilder(checkNotNull(t2), toStringStyle);
        if (cls != null && (obj = reflectionToStringBuilder.object) != null && !cls.isInstance(obj)) {
            throw new IllegalArgumentException("Specified class is not a superclass of the object");
        }
        reflectionToStringBuilder.upToClass = cls;
        reflectionToStringBuilder.appendTransients = z2;
        reflectionToStringBuilder.appendStatics = z3;
        reflectionToStringBuilder.excludeNullValues = z4;
        return reflectionToStringBuilder.toString();
    }

    public static String toStringExclude(Object obj, Collection<String> collection) {
        return toStringExclude(obj, toNoNullStringArray(collection));
    }

    public static String toStringExclude(Object obj, String... strArr) {
        ReflectionToStringBuilder reflectionToStringBuilder = new ReflectionToStringBuilder(checkNotNull(obj), null);
        if (strArr == null) {
            reflectionToStringBuilder.excludeFieldNames = null;
        } else {
            reflectionToStringBuilder.excludeFieldNames = (String[]) ArraySorter.sort(toNoNullStringArray(strArr));
        }
        return reflectionToStringBuilder.toString();
    }

    public final void appendFieldsIn(Class<?> cls) {
        String[] strArr;
        boolean zIsArray = cls.isArray();
        StringBuffer stringBuffer = this.buffer;
        ToStringStyle toStringStyle = this.style;
        Object obj = this.object;
        if (zIsArray) {
            stringBuffer.append(toStringStyle.arrayStart);
            int length = Array.getLength(obj);
            for (int i2 = 0; i2 < length; i2++) {
                toStringStyle.appendDetail(stringBuffer, null, i2, Array.get(obj, i2));
            }
            stringBuffer.append(toStringStyle.arrayEnd);
            return;
        }
        Field[] fieldArr = (Field[]) ArraySorter.sort(cls.getDeclaredFields(), Comparator.comparing(new FieldFinder$$ExternalSyntheticLambda1()));
        AccessibleObject.setAccessible(fieldArr, true);
        for (Field field : fieldArr) {
            String name = field.getName();
            if ((field.getName().indexOf(36) == -1 && (!Modifier.isTransient(field.getModifiers()) || this.appendTransients) && ((!Modifier.isStatic(field.getModifiers()) || this.appendStatics) && ((strArr = this.excludeFieldNames) == null || Arrays.binarySearch(strArr, field.getName()) < 0))) ? !field.isAnnotationPresent(ToStringExclude.class) : false) {
                try {
                    Object obj2 = field.get(obj);
                    if (!this.excludeNullValues || obj2 != null) {
                        toStringStyle.append(stringBuffer, name, obj2, Boolean.valueOf(!field.isAnnotationPresent(ToStringSummary.class)));
                    }
                } catch (IllegalAccessException e2) {
                    throw new InternalError("Unexpected IllegalAccessException: " + e2.getMessage());
                }
            }
        }
    }

    @Override // org.apache.commons.lang3.builder.ToStringBuilder
    public final String toString() {
        Object obj = this.object;
        if (obj == null) {
            return this.style.nullText;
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

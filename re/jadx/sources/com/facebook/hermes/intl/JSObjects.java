package com.facebook.hermes.intl;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes28.dex */
public class JSObjects {
    private static Object s_null;
    private static Object s_undefined;

    public static class NullObject {
        private NullObject() {
        }

        public /* synthetic */ NullObject(int i2) {
            this();
        }
    }

    public static class UndefinedObject {
        private UndefinedObject() {
        }

        public /* synthetic */ UndefinedObject(int i2) {
            this();
        }
    }

    static {
        int i2 = 0;
        s_undefined = new UndefinedObject(i2);
        s_null = new NullObject(i2);
    }

    public static Object Get(Object obj, String str) {
        HashMap map = (HashMap) obj;
        if (!map.containsKey(str)) {
            return Undefined();
        }
        Object obj2 = map.get(str);
        return obj2 == null ? Null() : obj2;
    }

    public static Object Null() {
        return s_null;
    }

    public static void Put(Object obj, String str, Object obj2) {
        ((HashMap) obj).put(str, obj2);
    }

    public static Object Undefined() {
        return s_undefined;
    }

    public static boolean getJavaBoolean(Object obj) {
        return ((Boolean) obj).booleanValue();
    }

    public static double getJavaDouble(Object obj) {
        return ((Double) obj).doubleValue();
    }

    public static Map<String, Object> getJavaMap(Object obj) {
        return (HashMap) obj;
    }

    public static String getJavaString(Object obj) {
        return (String) obj;
    }

    public static boolean isArray(Object obj) {
        return obj instanceof Object[];
    }

    public static boolean isBoolean(Object obj) {
        return obj instanceof Boolean;
    }

    public static boolean isNull(Object obj) {
        return obj instanceof NullObject;
    }

    public static boolean isNumber(Object obj) {
        return obj instanceof Double;
    }

    public static boolean isObject(Object obj) {
        return obj instanceof HashMap;
    }

    public static boolean isString(Object obj) {
        return obj instanceof String;
    }

    public static boolean isUndefined(Object obj) {
        return obj instanceof UndefinedObject;
    }

    public static Object newBoolean() {
        return Boolean.FALSE;
    }

    public static Object newBoolean(String str) {
        return Boolean.valueOf(str);
    }

    public static Object newBoolean(boolean z2) {
        return Boolean.valueOf(z2);
    }

    public static Object newNumber(double d2) {
        return Double.valueOf(d2);
    }

    public static Object newObject() {
        return new HashMap();
    }

    public static Object newString() {
        return new String();
    }

    public static Object newString(String str) {
        return str;
    }
}

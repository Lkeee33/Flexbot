package com.bugsnag.android;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: NdkPluginCaller.kt */
/* JADX INFO: loaded from: classes27.dex */
@kotlin.Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u0018\u0010\b\u001a\u0004\u0018\u00010\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0018\u0010\n\u001a\u0004\u0018\u00010\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\n\u0010\tR\u0018\u0010\u000b\u001a\u0004\u0018\u00010\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010\tR\u0018\u0010\f\u001a\u0004\u0018\u00010\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\f\u0010\tR\u0018\u0010\r\u001a\u0004\u0018\u00010\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\r\u0010\tR\u0018\u0010\u000e\u001a\u0004\u0018\u00010\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010\tR\u0018\u0010\u000f\u001a\u0004\u0018\u00010\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010\tR\u0018\u0010\u0010\u001a\u0004\u0018\u00010\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010\t¨\u0006\u0011"}, d2 = {"Lcom/bugsnag/android/NdkPluginCaller;", "", "<init>", "()V", "Lcom/bugsnag/android/Plugin;", "ndkPlugin", "Lcom/bugsnag/android/Plugin;", "Ljava/lang/reflect/Method;", "setInternalMetricsEnabled", "Ljava/lang/reflect/Method;", "setStaticData", "getSignalUnwindStackFunction", "getCurrentCallbackSetCounts", "getCurrentNativeApiCallUsage", "initCallbackCounts", "notifyAddCallback", "notifyRemoveCallback", "bugsnag-android-core_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class NdkPluginCaller {
    public static final NdkPluginCaller INSTANCE = new NdkPluginCaller();
    private static Method getCurrentCallbackSetCounts;
    private static Method getCurrentNativeApiCallUsage;
    private static Method getSignalUnwindStackFunction;
    private static Method initCallbackCounts;
    private static Plugin ndkPlugin;
    private static Method notifyAddCallback;
    private static Method notifyRemoveCallback;
    private static Method setInternalMetricsEnabled;
    private static Method setStaticData;

    private NdkPluginCaller() {
    }

    public static Map getCurrentCallbackSetCounts() throws IllegalAccessException, InvocationTargetException {
        Method method = getCurrentCallbackSetCounts;
        if (method == null) {
            return null;
        }
        Object objInvoke = method.invoke(ndkPlugin, null);
        kotlin.jvm.internal.Intrinsics.checkNotNull(objInvoke, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.Int>");
        return (Map) objInvoke;
    }

    public static Map getCurrentNativeApiCallUsage() throws IllegalAccessException, InvocationTargetException {
        Method method = getCurrentNativeApiCallUsage;
        if (method == null) {
            return null;
        }
        Object objInvoke = method.invoke(ndkPlugin, null);
        kotlin.jvm.internal.Intrinsics.checkNotNull(objInvoke, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.Boolean>");
        return (Map) objInvoke;
    }

    public static Method getMethod(String str, Class... clsArr) {
        Plugin plugin = ndkPlugin;
        if (plugin == null) {
            return null;
        }
        return plugin.getClass().getMethod(str, (Class[]) Arrays.copyOf(clsArr, clsArr.length));
    }

    public static void initCallbackCounts(HashMap map) throws IllegalAccessException, InvocationTargetException {
        Method method = initCallbackCounts;
        if (method != null) {
            method.invoke(ndkPlugin, map);
        }
    }

    public static void notifyAddCallback(String str) throws IllegalAccessException, InvocationTargetException {
        Method method = notifyAddCallback;
        if (method != null) {
            method.invoke(ndkPlugin, str);
        }
    }

    public static void notifyRemoveCallback(String str) throws IllegalAccessException, InvocationTargetException {
        Method method = notifyRemoveCallback;
        if (method != null) {
            method.invoke(ndkPlugin, str);
        }
    }

    public static void setInternalMetricsEnabled() {
        Method method = setInternalMetricsEnabled;
        if (method != null) {
            method.invoke(ndkPlugin, Boolean.TRUE);
        }
    }

    public static void setNdkPlugin(Plugin plugin) {
        if (plugin != null) {
            ndkPlugin = plugin;
            setInternalMetricsEnabled = getMethod("setInternalMetricsEnabled", Boolean.TYPE);
            setStaticData = getMethod("setStaticData", Map.class);
            getSignalUnwindStackFunction = getMethod("getSignalUnwindStackFunction", new Class[0]);
            getCurrentCallbackSetCounts = getMethod("getCurrentCallbackSetCounts", new Class[0]);
            getCurrentNativeApiCallUsage = getMethod("getCurrentNativeApiCallUsage", new Class[0]);
            initCallbackCounts = getMethod("initCallbackCounts", Map.class);
            notifyAddCallback = getMethod("notifyAddCallback", String.class);
            notifyRemoveCallback = getMethod("notifyRemoveCallback", String.class);
        }
    }

    public static void setStaticData(Map map) throws IllegalAccessException, InvocationTargetException {
        Method method = setStaticData;
        if (method != null) {
            method.invoke(ndkPlugin, map);
        }
    }
}

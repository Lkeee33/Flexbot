package com.amazon.rabbit.android.securedelivery.utils;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.room.util.CursorUtil$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.auth.MAPAuthenticator$3$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.data.preferences.RabbitPreferences;
import com.amazon.rabbit.android.data.preferences.Scope;
import com.amazon.rabbit.android.metrics.CorrelationIdMetricsHelper;
import com.amazon.rabbit.android.presentation.LaunchSecureDeliveryWorkflowStateMachineActivity;
import com.google.android.gms.internal.clearcut.zzaz$$ExternalSyntheticOutline0;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SecureDeliverySharedPreferences.kt */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u0006\n\u0002\b\u000e\b\u0016\u0018\u0000 (2\u00020\u0001:\u0001(B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\t\u001a\u00020\nH\u0016J\b\u0010\u000b\u001a\u00020\fH\u0016J\u0010\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J\u0010\u0010\u0011\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J\u0012\u0010\u0012\u001a\u00020\f2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0010H\u0016J\n\u0010\u0014\u001a\u0004\u0018\u00010\u0010H\u0016J\u0012\u0010\u0015\u001a\u00020\f2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0010H\u0016J\n\u0010\u0017\u001a\u0004\u0018\u00010\u0010H\u0016J\u0018\u0010\u0018\u001a\u00020\f2\u0006\u0010\u0019\u001a\u00020\u00102\u0006\u0010\u001a\u001a\u00020\u001bH\u0016J\u0010\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u0019\u001a\u00020\u0010H\u0016J\u001a\u0010\u001d\u001a\u00020\f2\u0006\u0010\u001e\u001a\u00020\u00102\b\u0010\u001f\u001a\u0004\u0018\u00010\u0010H\u0016J\u0012\u0010 \u001a\u0004\u0018\u00010\u00102\u0006\u0010\u001e\u001a\u00020\u0010H\u0016J\u001c\u0010!\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u000f\u001a\u00020\u00102\b\u0010\"\u001a\u0004\u0018\u00010\u0010H\u0002J\u001a\u0010#\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u00102\b\u0010$\u001a\u0004\u0018\u00010\u0010H\u0002J\u0018\u0010%\u001a\u00020\u001b2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010&\u001a\u00020\u001bH\u0002J\u0018\u0010'\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010$\u001a\u00020\u001bH\u0002R\u0016\u0010\u0006\u001a\n \b*\u0004\u0018\u00010\u00070\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006)"}, d2 = {"Lcom/amazon/rabbit/android/securedelivery/utils/SecureDeliverySharedPreferences;", "Lcom/amazon/rabbit/android/data/preferences/RabbitPreferences;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "sharedPrefs", "Landroid/content/SharedPreferences;", "kotlin.jvm.PlatformType", "getScope", "Lcom/amazon/rabbit/android/data/preferences/Scope;", "clear", "", "contains", "", "key", "", "removeKey", "storeDeliveryMethod", "deliveryMethod", "getStoredDeliveryMethod", "storeStopId", "stopId", "getStoredStopId", "storeRetryCount", LaunchSecureDeliveryWorkflowStateMachineActivity.TR_IDS_EXTRA, "retryCount", "", "getStoredRetryCount", "storeAccessType", "stopKey", "accessTypeName", "getStoredAccessType", "get", "default", CorrelationIdMetricsHelper.ATTRIBUTE_SAVE, "value", "getDouble", "defaultValue", "putDouble", "Companion", "RabbitAndroidSecureDelivery_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public class SecureDeliverySharedPreferences implements RabbitPreferences {
    public static final String PREF_ACCESS_TYPE_PRE_FIX = "DeliveryMethodManager.PREF_ACCESS_TYPE.";
    public static final String PREF_CHECK_POINT_PRE_FIX = "PREF_CHECK_POINT.";
    public static final String PREF_DELIVERY_METHOD = "DeliveryMethodManager.PREF_DELIVERY_METHOD";
    public static final String PREF_DELIVERY_METHOD_STOP_ID = "DeliveryMethodManager.PREF_DELIVERY_METHOD_STOP_ID";
    public static final String PREF_LOCK_ACTION_RETRY_COUNT_PRE_FIX = "LOCK_ACTION_RETRY_COUNT.";
    public static final String SHARED_PREF_FILE = "rabbit_secure_delivery";
    private final SharedPreferences sharedPrefs;

    @Inject
    public SecureDeliverySharedPreferences(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.sharedPrefs = context.getSharedPreferences(SHARED_PREF_FILE, 0);
    }

    private final String get(String key, String str) {
        String string = this.sharedPrefs.getString(key, str);
        return string == null ? str : string;
    }

    private final double getDouble(String key, double defaultValue) {
        return Double.longBitsToDouble(this.sharedPrefs.getLong(key, Double.doubleToLongBits(defaultValue)));
    }

    private final void putDouble(String key, double value) {
        this.sharedPrefs.edit().putLong(key, Double.doubleToRawLongBits(value)).apply();
    }

    private final void save(String key, String value) {
        MAPAuthenticator$3$$ExternalSyntheticOutline0.m(this.sharedPrefs, key, value);
    }

    @Override // com.amazon.rabbit.android.data.preferences.RabbitPreferences
    public void clear() {
        zzaz$$ExternalSyntheticOutline0.m(this.sharedPrefs);
    }

    public boolean contains(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return this.sharedPrefs.contains(key);
    }

    @Override // com.amazon.rabbit.android.data.preferences.RabbitPreferences
    public Scope getScope() {
        return Scope.ON_DUTY_SESSION;
    }

    public String getStoredAccessType(String stopKey) {
        return get(CursorUtil$$ExternalSyntheticOutline0.m(stopKey, "stopKey", PREF_ACCESS_TYPE_PRE_FIX, stopKey), null);
    }

    public String getStoredDeliveryMethod() {
        return get(PREF_DELIVERY_METHOD, "");
    }

    public double getStoredRetryCount(String trIds) {
        return getDouble(CursorUtil$$ExternalSyntheticOutline0.m(trIds, LaunchSecureDeliveryWorkflowStateMachineActivity.TR_IDS_EXTRA, PREF_LOCK_ACTION_RETRY_COUNT_PRE_FIX, trIds), 0.0d);
    }

    public String getStoredStopId() {
        return get(PREF_DELIVERY_METHOD_STOP_ID, "");
    }

    public void removeKey(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        this.sharedPrefs.edit().remove(key).apply();
    }

    public void storeAccessType(String stopKey, String accessTypeName) {
        save(CursorUtil$$ExternalSyntheticOutline0.m(stopKey, "stopKey", PREF_ACCESS_TYPE_PRE_FIX, stopKey), accessTypeName);
    }

    public void storeDeliveryMethod(String deliveryMethod) {
        save(PREF_DELIVERY_METHOD, deliveryMethod);
    }

    public void storeRetryCount(String trIds, double retryCount) {
        putDouble(CursorUtil$$ExternalSyntheticOutline0.m(trIds, LaunchSecureDeliveryWorkflowStateMachineActivity.TR_IDS_EXTRA, PREF_LOCK_ACTION_RETRY_COUNT_PRE_FIX, trIds), retryCount);
    }

    public void storeStopId(String stopId) {
        save(PREF_DELIVERY_METHOD_STOP_ID, stopId);
    }
}

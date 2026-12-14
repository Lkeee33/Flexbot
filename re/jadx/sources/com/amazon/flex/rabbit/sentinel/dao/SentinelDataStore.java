package com.amazon.flex.rabbit.sentinel.dao;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.exifinterface.media.ExifInterface;
import com.amazon.flex.rabbit.sentinel.dao.data.SentinelDataStoreSharedPrefKey;
import com.amazon.rabbit.android.data.preferences.RabbitPreferences;
import com.amazon.rabbit.android.data.preferences.Scope;
import com.amazon.rabbit.android.log.RLog;
import com.google.android.gms.internal.clearcut.zzaz$$ExternalSyntheticOutline0;
import java.util.Iterator;
import java.util.Set;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SentinelDataStore.kt */
/* JADX INFO: loaded from: classes23.dex */
@StabilityInferred(parameters = 0)
@Singleton
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\"\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\u000b\u001a\u00020\fH\u0016J\b\u0010\r\u001a\u00020\u000eH\u0016J\u001e\u0010\u000f\u001a\u0004\u0018\u0001H\u0010\"\u0004\b\u0000\u0010\u00102\u0006\u0010\u0011\u001a\u00020\u0012H\u0086\u0002¢\u0006\u0002\u0010\u0013J$\u0010\u0014\u001a\u00020\u000e\"\u0004\b\u0000\u0010\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u0002H\u0010H\u0086\u0002¢\u0006\u0002\u0010\u0016J\u0014\u0010\r\u001a\u00020\u000e2\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00120\u0018J7\u0010\u0019\u001a\u0004\u0018\u0001H\u0010\"\u0004\b\u0000\u0010\u00102\b\u0010\u0015\u001a\u0004\u0018\u00010\u001a2\n\u0010\u001b\u001a\u0006\u0012\u0002\b\u00030\u001c2\n\u0010\u001d\u001a\u0006\u0012\u0002\b\u00030\u001cH\u0002¢\u0006\u0002\u0010\u001eR\u0016\u0010\u0006\u001a\n \b*\u0004\u0018\u00010\u00070\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\t\u001a\n \b*\u0004\u0018\u00010\n0\nX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001f"}, d2 = {"Lcom/amazon/flex/rabbit/sentinel/dao/SentinelDataStore;", "Lcom/amazon/rabbit/android/data/preferences/RabbitPreferences;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "TAG", "", "kotlin.jvm.PlatformType", "mSharedPreferences", "Landroid/content/SharedPreferences;", "getScope", "Lcom/amazon/rabbit/android/data/preferences/Scope;", "clear", "", "get", ExifInterface.GPS_DIRECTION_TRUE, "key", "Lcom/amazon/flex/rabbit/sentinel/dao/data/SentinelDataStoreSharedPrefKey;", "(Lcom/amazon/flex/rabbit/sentinel/dao/data/SentinelDataStoreSharedPrefKey;)Ljava/lang/Object;", "set", "value", "(Lcom/amazon/flex/rabbit/sentinel/dao/data/SentinelDataStoreSharedPrefKey;Ljava/lang/Object;)V", "keys", "", "convert", "", "fromType", "Ljava/lang/Class;", "toType", "(Ljava/lang/Object;Ljava/lang/Class;Ljava/lang/Class;)Ljava/lang/Object;", "RabbitSentinelAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class SentinelDataStore implements RabbitPreferences {
    public static final int $stable = 8;
    private final String TAG;
    private final SharedPreferences mSharedPreferences;

    @Inject
    public SentinelDataStore(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.TAG = "SentinelDataStore";
        this.mSharedPreferences = context.getSharedPreferences("SentinelDataStore", 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final <T> T convert(Object value, Class<?> fromType, Class<?> toType) {
        if (Intrinsics.areEqual(fromType, toType) || value == 0) {
            return value;
        }
        if (Intrinsics.areEqual(String.class, fromType) && Intrinsics.areEqual(Boolean.TYPE, toType)) {
            return (T) Boolean.valueOf(Boolean.parseBoolean((String) value));
        }
        if (Intrinsics.areEqual(String.class, toType)) {
            return (T) value.toString();
        }
        return null;
    }

    @Override // com.amazon.rabbit.android.data.preferences.RabbitPreferences
    public void clear() {
        zzaz$$ExternalSyntheticOutline0.m(this.mSharedPreferences);
    }

    public final void clear(Set<? extends SentinelDataStoreSharedPrefKey> keys) {
        Intrinsics.checkNotNullParameter(keys, "keys");
        SharedPreferences.Editor editorEdit = this.mSharedPreferences.edit();
        Iterator<? extends SentinelDataStoreSharedPrefKey> it = keys.iterator();
        while (it.hasNext()) {
            editorEdit.remove(it.next().getKeyName());
        }
        editorEdit.apply();
    }

    public final <T> T get(SentinelDataStoreSharedPrefKey key) {
        Intrinsics.checkNotNullParameter(key, "key");
        T t2 = (T) convert(Intrinsics.areEqual(String.class, key.getStorageType()) ? this.mSharedPreferences.getString(key.getKeyName(), null) : null, key.getStorageType(), key.getReturnType());
        RLog.i(this.TAG, "Returned value for key [%s] (present: %s)", key.getKeyName(), String.valueOf(t2 != null));
        return t2;
    }

    @Override // com.amazon.rabbit.android.data.preferences.RabbitPreferences
    public Scope getScope() {
        return Scope.DEVICE;
    }

    public final <T> void set(SentinelDataStoreSharedPrefKey key, T value) {
        Intrinsics.checkNotNullParameter(key, "key");
        SharedPreferences.Editor editorEdit = this.mSharedPreferences.edit();
        Intrinsics.checkNotNull(value, "null cannot be cast to non-null type kotlin.Any");
        Object objConvert = convert(value, value.getClass(), key.getStorageType());
        if (Intrinsics.areEqual(String.class, key.getStorageType())) {
            editorEdit.putString(key.getKeyName(), (String) objConvert);
        }
        editorEdit.apply();
        RLog.i(this.TAG, "Have set value against key [%s]", key.getKeyName());
    }
}

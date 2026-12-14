package com.amazon.identity.auth.device;

import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.content.Context;
import android.content.SharedPreferences;
import com.amazon.rabbit.android.react.NativeModuleInitializer$$ExternalSyntheticLambda42;
import java.util.Map;

/* JADX INFO: compiled from: DCP */
/* JADX INFO: loaded from: classes24.dex */
public final class y6 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final SharedPreferences f3023a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f3024b;

    @Deprecated
    public y6(Context context, String str) {
        this.f3023a = context.getSharedPreferences(str, 0);
        this.f3024b = str;
    }

    @TargetApi(26)
    public static y6 a(Context context, String str) {
        if (!new da(context).u()) {
            return new y6(context, str);
        }
        o7.b("LocalKeyValueStore", "Create DE shared preference, OS supports direct boot.");
        Context contextCreateDeviceProtectedStorageContext = context.createDeviceProtectedStorageContext();
        if (!contextCreateDeviceProtectedStorageContext.moveDatabaseFrom(context, "map_data_storage_v2")) {
            o7.d("LocalKeyValueStore", "Failed to migrate shared DataBase File");
        }
        if (!contextCreateDeviceProtectedStorageContext.moveSharedPreferencesFrom(context, "com.amazon.identity.auth.device.storage.LocalOnlySQLDB.encryption.namespace") || !contextCreateDeviceProtectedStorageContext.moveSharedPreferencesFrom(context, "account_change_observer") || !contextCreateDeviceProtectedStorageContext.moveSharedPreferencesFrom(context, "map_version_cache") || !contextCreateDeviceProtectedStorageContext.moveSharedPreferencesFrom(context, "token_storage") || !contextCreateDeviceProtectedStorageContext.moveSharedPreferencesFrom(context, "default_cor_pfm_store")) {
            o7.d("LocalKeyValueStore", "Failed to migrate shared preferences");
        }
        return new y6(contextCreateDeviceProtectedStorageContext, str);
    }

    public static y6 b(Context context, String str) {
        return new y6(context, str);
    }

    public final Boolean a(boolean z2, String str) {
        return Boolean.valueOf(this.f3023a.getBoolean(str, z2));
    }

    public final void a(int i2, String str) {
        if (this.f3023a.edit().putInt(str, i2).commit()) {
            return;
        }
        o7.a("LocalKeyValueStore", "Failed to set key " + str + " in the local key value store " + this.f3024b);
    }

    @SuppressLint({"CommitPrefEdits"})
    public final boolean a() {
        boolean zCommit = this.f3023a.edit().clear().commit();
        if (!zCommit) {
            NativeModuleInitializer$$ExternalSyntheticLambda42.m("Failed to clear the local key value store ", this.f3024b, "LocalKeyValueStore");
        }
        return zCommit;
    }

    public final boolean a(String str) {
        return this.f3023a.contains(str);
    }

    @SuppressLint({"CommitPrefEdits"})
    public final boolean a(String str, long j2) {
        boolean zCommit = this.f3023a.edit().putLong(str, j2).commit();
        if (!zCommit) {
            o7.a("LocalKeyValueStore", "Failed to set key " + str + " in the local key value store " + this.f3024b);
        }
        return zCommit;
    }

    @SuppressLint({"CommitPrefEdits"})
    public final boolean a(String str, Boolean bool) {
        boolean zCommit = this.f3023a.edit().putBoolean(str, bool.booleanValue()).commit();
        if (!zCommit) {
            o7.a("LocalKeyValueStore", "Failed to set key " + str + " in the local key value store " + this.f3024b);
        }
        return zCommit;
    }

    @SuppressLint({"CommitPrefEdits"})
    public final boolean a(String str, String str2) {
        boolean zCommit = this.f3023a.edit().putString(str, str2).commit();
        if (!zCommit) {
            o7.a("LocalKeyValueStore", "Failed to set key " + str + " in the local key value store " + this.f3024b);
        }
        return zCommit;
    }

    public final int b(String str) {
        return this.f3023a.getInt(str, 0);
    }

    public final Map<String, ?> b() {
        return this.f3023a.getAll();
    }

    public final boolean b(String str, Boolean bool) {
        SharedPreferences.Editor editorPutBoolean = this.f3023a.edit().putBoolean(str, bool.booleanValue());
        for (int i2 = 0; i2 <= 2; i2++) {
            if (editorPutBoolean.commit()) {
                return true;
            }
            o7.a("LocalKeyValueStore", "Commit failed retrying");
            try {
                Thread.sleep(15);
            } catch (InterruptedException e2) {
                o7.a("LocalKeyValueStore", "Retry sleep interrupted", e2);
            }
        }
        return false;
    }

    public final long c(String str) {
        return this.f3023a.getLong(str, 0L);
    }

    public final String d(String str) {
        return this.f3023a.getString(str, null);
    }

    public final void e(String str) {
        if (this.f3023a.edit().remove(str).commit()) {
            return;
        }
        o7.a("LocalKeyValueStore", "Failed to remove key: " + str + " from value store " + this.f3024b);
    }
}

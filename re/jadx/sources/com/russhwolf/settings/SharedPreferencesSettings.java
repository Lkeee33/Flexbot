package com.russhwolf.settings;

import android.annotation.SuppressLint;
import android.content.SharedPreferences;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$ObjectRef;

/* JADX INFO: compiled from: SharedPreferencesSettings.kt */
/* JADX INFO: loaded from: classes17.dex */
public final class SharedPreferencesSettings implements Settings {
    public final SharedPreferences delegate;

    public SharedPreferencesSettings(SharedPreferences delegate) {
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        this.delegate = delegate;
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [T, java.lang.Object] */
    private static final void addListener$lambda$1(String key, SharedPreferencesSettings this$0, Ref$ObjectRef prev, Function0 callback, SharedPreferences sharedPreferences, String str) {
        Intrinsics.checkNotNullParameter(key, "$key");
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(prev, "$prev");
        Intrinsics.checkNotNullParameter(callback, "$callback");
        Intrinsics.checkNotNullParameter(sharedPreferences, "<anonymous parameter 0>");
        if (Intrinsics.areEqual(str, key)) {
            ?? r1 = this$0.delegate.getAll().get(key);
            if (Intrinsics.areEqual(prev.element, (Object) r1)) {
                return;
            }
            callback.invoke();
            prev.element = r1;
        }
    }

    @Override // com.russhwolf.settings.Settings
    public final String getString(String key, String defaultValue) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(defaultValue, "defaultValue");
        String string = this.delegate.getString(key, defaultValue);
        return string == null ? defaultValue : string;
    }

    @Override // com.russhwolf.settings.Settings
    public final String getStringOrNull() {
        Intrinsics.checkNotNullParameter("RoutePauseItineraryActionKey", "key");
        SharedPreferences sharedPreferences = this.delegate;
        if (sharedPreferences.contains("RoutePauseItineraryActionKey")) {
            return sharedPreferences.getString("RoutePauseItineraryActionKey", "");
        }
        return null;
    }

    @Override // com.russhwolf.settings.Settings
    @SuppressLint({"CommitPrefEdits"})
    public final void putString(String key, String value) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        SharedPreferences.Editor editorPutString = this.delegate.edit().putString(key, value);
        Intrinsics.checkNotNullExpressionValue(editorPutString, "putString(...)");
        editorPutString.apply();
    }

    @Override // com.russhwolf.settings.Settings
    @SuppressLint({"CommitPrefEdits"})
    public final void remove() {
        Intrinsics.checkNotNullParameter("CriticalNotificationsKey", "key");
        SharedPreferences.Editor editorRemove = this.delegate.edit().remove("CriticalNotificationsKey");
        Intrinsics.checkNotNullExpressionValue(editorRemove, "remove(...)");
        editorRemove.apply();
    }
}

package com.google.androidbrowserhelper.trusted;

import android.content.Context;
import android.content.ContextWrapper;
import android.content.SharedPreferences;
import android.util.Base64;
import androidx.annotation.Nullable;
import androidx.browser.trusted.Token;
import androidx.browser.trusted.TokenStore;
import com.amazon.rabbit.android.auth.MAPAuthenticator$3$$ExternalSyntheticOutline0;

/* JADX INFO: loaded from: classes12.dex */
public final class SharedPreferencesTokenStore implements TokenStore {
    private static final String KEY_TOKEN = "SharedPreferencesTokenStore.TOKEN";
    public final Context mContext;

    public SharedPreferencesTokenStore(ContextWrapper contextWrapper) {
        this.mContext = contextWrapper.getApplicationContext();
    }

    @Override // androidx.browser.trusted.TokenStore
    @Nullable
    public final Token load() {
        String string = PrefUtils.getAppSharedPreferences(this.mContext).getString(KEY_TOKEN, null);
        if (string == null) {
            return null;
        }
        return Token.deserialize(Base64.decode(string, 3));
    }

    @Override // androidx.browser.trusted.TokenStore
    public final void store(@Nullable Token token) {
        SharedPreferences appSharedPreferences = PrefUtils.getAppSharedPreferences(this.mContext);
        if (token == null) {
            appSharedPreferences.edit().remove(KEY_TOKEN).apply();
        } else {
            MAPAuthenticator$3$$ExternalSyntheticOutline0.m(appSharedPreferences, KEY_TOKEN, Base64.encodeToString(token.serialize(), 3));
        }
    }
}

package com.amazon.rabbit.android.presentation.login;

import android.content.Context;
import android.content.SharedPreferences;
import com.amazon.rabbit.android.auth.MAPAuthenticator$3$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.data.preferences.RabbitPreferences;
import com.amazon.rabbit.android.data.preferences.Scope;
import com.google.android.gms.internal.clearcut.zzaz$$ExternalSyntheticOutline0;
import javax.inject.Inject;

/* JADX INFO: loaded from: classes9.dex */
public class LoginSharedPreferencesHelper implements RabbitPreferences {
    private static final String EMAIL_ADDRESS_TAG = "emailAddressSharedPreferenceTag";
    private static final String LOGIN_SHARED_PREF_FILE = "LoginSharedPreferenceFile";
    private final Context mContext;

    @Inject
    public LoginSharedPreferencesHelper(Context context) {
        this.mContext = context;
    }

    private SharedPreferences getSharedPreferences() {
        return this.mContext.getSharedPreferences("LoginSharedPreferenceFile", 0);
    }

    @Override // com.amazon.rabbit.android.data.preferences.RabbitPreferences
    public void clear() {
        zzaz$$ExternalSyntheticOutline0.m(getSharedPreferences());
    }

    public String getEmailAddress() {
        return getSharedPreferences().getString("emailAddressSharedPreferenceTag", null);
    }

    @Override // com.amazon.rabbit.android.data.preferences.RabbitPreferences
    public Scope getScope() {
        return Scope.TRANSPORTER;
    }

    public void storeEmailAddress(String str) {
        MAPAuthenticator$3$$ExternalSyntheticOutline0.m(getSharedPreferences(), "emailAddressSharedPreferenceTag", str);
    }
}

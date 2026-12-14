package com.amazon.rabbit.android.data.settings;

import a.Z$$ExternalSyntheticOutline0;
import android.content.Context;
import android.content.SharedPreferences;
import androidx.datastore.DataStoreDelegateKt$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.data.preferences.RabbitPreferences;
import com.amazon.rabbit.android.data.preferences.Scope;
import com.google.android.gms.internal.clearcut.zzaz$$ExternalSyntheticOutline0;
import javax.inject.Inject;
import javax.inject.Singleton;

/* JADX INFO: loaded from: classes3.dex */
@Singleton
public class PhoneNumberVerificationStore implements RabbitPreferences {
    private static final String LAST_PNV_EVALUATED_TRANSPORTER_ID_SHARED_PREF_TAG = "LastPNVEvaluatedTransporterId";
    private static final String TAG = "PhoneNumberVerificationStore";
    private final SharedPreferences mSharedPreferences;

    @Inject
    public PhoneNumberVerificationStore(Context context) {
        this.mSharedPreferences = context.getSharedPreferences(TAG, 0);
    }

    @Override // com.amazon.rabbit.android.data.preferences.RabbitPreferences
    public void clear() {
        zzaz$$ExternalSyntheticOutline0.m(this.mSharedPreferences);
    }

    public String getLastPNVEvaluatedTransporterId() {
        String string = this.mSharedPreferences.getString(LAST_PNV_EVALUATED_TRANSPORTER_ID_SHARED_PREF_TAG, "");
        DataStoreDelegateKt$$ExternalSyntheticOutline0.m("last pnv evaluated transporter id : ", string, TAG);
        return string;
    }

    @Override // com.amazon.rabbit.android.data.preferences.RabbitPreferences
    public Scope getScope() {
        return Scope.DEVICE;
    }

    public void setLastPNVEvaluatedTransporterId(String str) {
        DataStoreDelegateKt$$ExternalSyntheticOutline0.m("setting last pnv evaluated transporter id : ", str, TAG);
        Z$$ExternalSyntheticOutline0.m(this.mSharedPreferences, LAST_PNV_EVALUATED_TRANSPORTER_ID_SHARED_PREF_TAG, str);
    }
}

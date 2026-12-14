package com.amazon.rabbit.android.data.sim;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.SharedPreferences;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.core.content.ContextCompat;
import com.amazon.rabbit.android.auth.MAPAuthenticator$3$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.data.preferences.RabbitPreferences;
import com.amazon.rabbit.android.data.preferences.Scope;
import com.amazon.rabbit.android.log.RLog;
import com.google.android.gms.internal.clearcut.zzaz$$ExternalSyntheticOutline0;
import javax.inject.Inject;
import javax.inject.Singleton;

/* JADX INFO: loaded from: classes3.dex */
@Singleton
public class VerifiedSimAttributesStore implements RabbitPreferences {
    static final String SIM_SERIAL_NUMBER_SHARED_PREF_TAG = "simSerialNumber";
    static final String SIM_SUBSCRIBER_ID_SHARED_PREF_TAG = "simSubscriberId";
    private static final String TAG = "VerifiedSimAttributesStore";
    private final Context mContext;
    private final SharedPreferences mSharedPreferences;
    private final TelephonyManager mTelephonyManager;

    @Inject
    public VerifiedSimAttributesStore(Context context, TelephonyManager telephonyManager) {
        this.mSharedPreferences = context.getSharedPreferences(TAG, 0);
        this.mTelephonyManager = telephonyManager;
        this.mContext = context;
    }

    private boolean hasSimChangedBasedOnSubscriberId() {
        String subscriberId = "";
        String string = this.mSharedPreferences.getString(SIM_SUBSCRIBER_ID_SHARED_PREF_TAG, "");
        if (ContextCompat.checkSelfPermission(this.mContext, "android.permission.READ_PHONE_STATE") == 0) {
            subscriberId = this.mTelephonyManager.getSubscriberId();
        } else {
            RLog.w(TAG, "Missing permissions when sim changed on subscriber");
        }
        if (TextUtils.isEmpty(string) || TextUtils.isEmpty(subscriberId)) {
            return false;
        }
        return !TextUtils.equals(string, subscriberId);
    }

    private boolean hasSimChangedChangedBasedOnSerialNumber() {
        String simSerialNumber = "";
        String string = this.mSharedPreferences.getString(SIM_SERIAL_NUMBER_SHARED_PREF_TAG, "");
        if (ContextCompat.checkSelfPermission(this.mContext, "android.permission.READ_PHONE_STATE") == 0) {
            simSerialNumber = this.mTelephonyManager.getSimSerialNumber();
        } else {
            RLog.w(TAG, "Missing permissions when sim changed on serial number");
        }
        if (TextUtils.isEmpty(string) && TextUtils.isEmpty(simSerialNumber)) {
            return false;
        }
        return !TextUtils.equals(string, simSerialNumber);
    }

    @Override // com.amazon.rabbit.android.data.preferences.RabbitPreferences
    public void clear() {
        zzaz$$ExternalSyntheticOutline0.m(this.mSharedPreferences);
    }

    @Override // com.amazon.rabbit.android.data.preferences.RabbitPreferences
    @NonNull
    public Scope getScope() {
        return Scope.SIM;
    }

    public boolean hasSimChangedAfterVerification() {
        return false;
    }

    @SuppressLint({"MissingPermission", "HardwareIds"})
    public void storeVerifiedSimAttributes() {
        String simSerialNumber;
        String str;
        String subscriberId = "";
        if (ContextCompat.checkSelfPermission(this.mContext, "android.permission.READ_PHONE_STATE") == 0) {
            try {
                simSerialNumber = this.mTelephonyManager.getSimSerialNumber();
                try {
                    subscriberId = this.mTelephonyManager.getSubscriberId();
                } catch (SecurityException e2) {
                    e = e2;
                    RLog.w(TAG, "Received Exception while calling getSimSerialNumber() or getSubscriberId() : ", e);
                }
            } catch (SecurityException e3) {
                e = e3;
                simSerialNumber = "";
            }
            String str2 = subscriberId;
            subscriberId = simSerialNumber;
            str = str2;
        } else {
            RLog.w(TAG, "Missing permissions when verifying sim");
            str = "";
        }
        if (!TextUtils.isEmpty(subscriberId)) {
            MAPAuthenticator$3$$ExternalSyntheticOutline0.m(this.mSharedPreferences, SIM_SERIAL_NUMBER_SHARED_PREF_TAG, subscriberId);
        }
        if (TextUtils.isEmpty(str)) {
            return;
        }
        MAPAuthenticator$3$$ExternalSyntheticOutline0.m(this.mSharedPreferences, SIM_SUBSCRIBER_ID_SHARED_PREF_TAG, str);
    }
}

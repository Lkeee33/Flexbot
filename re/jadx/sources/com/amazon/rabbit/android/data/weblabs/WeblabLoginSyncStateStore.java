package com.amazon.rabbit.android.data.weblabs;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.annotation.VisibleForTesting;
import com.amazon.rabbit.android.business.authentication.Authenticator;
import com.amazon.rabbit.android.data.preferences.RabbitPreferences;
import com.amazon.rabbit.android.data.preferences.Scope;
import com.amazon.rabbit.android.util.SystemClockProvider;
import com.google.android.gms.internal.clearcut.zzaz$$ExternalSyntheticOutline0;
import java.util.concurrent.TimeUnit;
import javax.inject.Inject;
import javax.inject.Singleton;

/* JADX INFO: loaded from: classes28.dex */
@Singleton
public class WeblabLoginSyncStateStore implements RabbitPreferences {
    private static final String LATEST_SYNC_TIMESTAMP_TAG = "latest_sync_timestamp_tag";
    private static final String LATEST_SYNC_TRANSPORTER_ID_TAG = "latest_sync_transporter_id_tag";
    private static final String SHARED_PREF_FILE = "weblab_sync_states";

    @VisibleForTesting
    static final long SYNC_STATE_TTL = TimeUnit.HOURS.toMillis(2);
    private final Authenticator mAuthenticator;
    private final Context mContext;
    private SystemClockProvider mSystemClockProvider = SystemClockProvider.getInstance();

    @Inject
    public WeblabLoginSyncStateStore(Context context, Authenticator authenticator) {
        this.mContext = context;
        this.mAuthenticator = authenticator;
    }

    private SharedPreferences getSharedPreferences() {
        return this.mContext.getSharedPreferences(SHARED_PREF_FILE, 0);
    }

    @Override // com.amazon.rabbit.android.data.preferences.RabbitPreferences
    public void clear() {
        zzaz$$ExternalSyntheticOutline0.m(getSharedPreferences());
    }

    @Override // com.amazon.rabbit.android.data.preferences.RabbitPreferences
    public Scope getScope() {
        return Scope.ON_DUTY_SESSION;
    }

    public boolean isSyncNeeded() {
        long currentTime = this.mSystemClockProvider.getCurrentTime();
        long j2 = getSharedPreferences().getLong(LATEST_SYNC_TIMESTAMP_TAG, 0L);
        String string = getSharedPreferences().getString(LATEST_SYNC_TRANSPORTER_ID_TAG, "");
        String directedId = this.mAuthenticator.getDirectedId();
        if (directedId != null) {
            return !directedId.equals(string) || j2 <= 0 || currentTime > j2 + SYNC_STATE_TTL;
        }
        return false;
    }

    @VisibleForTesting
    public void setSystemClockProvider(SystemClockProvider systemClockProvider) {
        this.mSystemClockProvider = systemClockProvider;
    }

    public void updateSyncTimestamp() {
        getSharedPreferences().edit().putLong(LATEST_SYNC_TIMESTAMP_TAG, this.mSystemClockProvider.getCurrentTime()).putString(LATEST_SYNC_TRANSPORTER_ID_TAG, this.mAuthenticator.getDirectedId()).apply();
    }
}

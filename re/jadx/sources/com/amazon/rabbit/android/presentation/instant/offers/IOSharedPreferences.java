package com.amazon.rabbit.android.presentation.instant.offers;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.core.app.AppLaunchChecker$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.auth.MAPAuthenticator$3$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.data.preferences.RabbitPreferences;
import com.amazon.rabbit.android.data.preferences.Scope;
import com.amazon.rabbit.android.util.InstantOfferUtils;
import com.amazon.rabbit.android.util.SystemClockProvider;
import com.google.android.gms.internal.clearcut.zzaz$$ExternalSyntheticOutline0;
import java.util.concurrent.TimeUnit;
import javax.inject.Inject;

/* JADX INFO: loaded from: classes9.dex */
public class IOSharedPreferences implements RabbitPreferences {
    private static final String INSTANT_OFFER_AVAILABLE_TAG = "InstantOfferAvailableTag";
    private static final String INSTANT_OFFER_DETAILS_TAG = "InstantOfferDetailsTag";
    private static final String INSTANT_OFFER_EXPIRED_NOTIFICATION_DETAILS_TAG = "InstantofferExpiredNotificationDetailsTag";
    private static final String INSTANT_OFFER_EXPIRE_TIME = "InstantOfferExpireTime";
    private static final String INSTANT_OFFER_MODAL_SEEN_TAG = "InstantOfferModalSeenTag";
    private static final String INSTANT_OFFER_PENDING_OFFER_FLAG = "InstantOfferPendingFlag";
    private static final String INSTANT_OFFER_PENDING_OFFER_TIMESTAMP_TAG = "InstantOfferPendingTimestampTag";
    private static final String INSTANT_OFFER_PREF_SET = "InstantOffer";
    private final Context mContext;
    private final InstantOfferUtils mInstantOfferUtils;
    private static final long INSTANT_OFFER_EXPIRES_TIME_INTERVAL = TimeUnit.SECONDS.toMillis(30);
    private static final SystemClockProvider SYSTEM_CLOCK_PROVIDER = SystemClockProvider.getInstance();

    @Inject
    public IOSharedPreferences(Context context, InstantOfferUtils instantOfferUtils) {
        this.mContext = context;
        this.mInstantOfferUtils = instantOfferUtils;
    }

    private SharedPreferences getSharedPreferences() {
        return this.mContext.getSharedPreferences(INSTANT_OFFER_PREF_SET, 0);
    }

    @Override // com.amazon.rabbit.android.data.preferences.RabbitPreferences
    public void clear() {
        zzaz$$ExternalSyntheticOutline0.m(getSharedPreferences());
    }

    public int getCurrentOfferExpirationTimeLeft() {
        return (int) ((TimeUnit.SECONDS.toMillis(getSharedPreferences().getInt(INSTANT_OFFER_EXPIRE_TIME, 0)) - (SYSTEM_CLOCK_PROVIDER.getCurrentTime() - getSharedPreferences().getLong(INSTANT_OFFER_PENDING_OFFER_TIMESTAMP_TAG, 0L))) / 1000);
    }

    public String getExpiredNotificationDetails() {
        return getSharedPreferences().getString(INSTANT_OFFER_EXPIRED_NOTIFICATION_DETAILS_TAG, null);
    }

    public String getInstantOfferDetails() {
        return getSharedPreferences().getString(INSTANT_OFFER_DETAILS_TAG, null);
    }

    public boolean getInstantOfferEnabled() {
        return getSharedPreferences().getBoolean(INSTANT_OFFER_AVAILABLE_TAG, false);
    }

    @Override // com.amazon.rabbit.android.data.preferences.RabbitPreferences
    public Scope getScope() {
        return Scope.DEVICE;
    }

    public boolean hasAcceptedInstantOffer() {
        return getSharedPreferences().getBoolean(INSTANT_OFFER_PENDING_OFFER_FLAG, false);
    }

    public boolean hasPendingInstantOffer() {
        return SYSTEM_CLOCK_PROVIDER.getCurrentTime() - getSharedPreferences().getLong(INSTANT_OFFER_PENDING_OFFER_TIMESTAMP_TAG, 0L) < INSTANT_OFFER_EXPIRES_TIME_INTERVAL;
    }

    public boolean hasSeenInstantOfferAvailableModal() {
        return getSharedPreferences().getBoolean(INSTANT_OFFER_MODAL_SEEN_TAG, false);
    }

    public boolean isInstantOfferEnabled() {
        return this.mInstantOfferUtils.isInstantOffersFeatureEnabled() && getInstantOfferEnabled();
    }

    public void setAcceptedInstantOffer(boolean z2) {
        AppLaunchChecker$$ExternalSyntheticOutline0.m(getSharedPreferences(), INSTANT_OFFER_PENDING_OFFER_FLAG, z2);
    }

    public void setExpiredNotificationDetails(String str) {
        MAPAuthenticator$3$$ExternalSyntheticOutline0.m(getSharedPreferences(), INSTANT_OFFER_EXPIRED_NOTIFICATION_DETAILS_TAG, str);
    }

    public void setInstantOfferDetails(String str) {
        MAPAuthenticator$3$$ExternalSyntheticOutline0.m(getSharedPreferences(), INSTANT_OFFER_DETAILS_TAG, str);
    }

    public void setInstantOfferEnabled(boolean z2) {
        AppLaunchChecker$$ExternalSyntheticOutline0.m(getSharedPreferences(), INSTANT_OFFER_AVAILABLE_TAG, z2);
    }

    public void setOfferExpirationTime(int i2) {
        getSharedPreferences().edit().putInt(INSTANT_OFFER_EXPIRE_TIME, i2).apply();
    }

    public void setPendingInstantOffer() {
        getSharedPreferences().edit().putLong(INSTANT_OFFER_PENDING_OFFER_TIMESTAMP_TAG, SYSTEM_CLOCK_PROVIDER.getCurrentTime()).apply();
    }

    public void setSeenInstantOfferAvailableModal() {
        AppLaunchChecker$$ExternalSyntheticOutline0.m(getSharedPreferences(), INSTANT_OFFER_MODAL_SEEN_TAG, true);
    }
}

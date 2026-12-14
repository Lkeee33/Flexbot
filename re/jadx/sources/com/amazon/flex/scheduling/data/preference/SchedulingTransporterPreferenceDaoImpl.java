package com.amazon.flex.scheduling.data.preference;

import a.Z$$ExternalSyntheticOutline0;
import android.content.SharedPreferences;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.flex.scheduling.data.preference.interfaces.SchedulingTransporterPreferenceDao;
import com.amazon.rabbit.android.data.preferences.Scope;
import com.google.android.gms.internal.clearcut.zzaz$$ExternalSyntheticOutline0;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.conscrypt.OpenSSLProvider$$ExternalSyntheticOutline0;

/* JADX INFO: compiled from: SchedulingTransporterPreferenceDaoImpl.kt */
/* JADX INFO: loaded from: classes23.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 \u00142\u00020\u0001:\u0001\u0014B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016J\u0010\u0010\f\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\u000bH\u0016J\n\u0010\u000e\u001a\u0004\u0018\u00010\u000bH\u0016J\u0012\u0010\u000f\u001a\u00020\r2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000bH\u0016J\b\u0010\u0011\u001a\u00020\rH\u0016J\b\u0010\u0012\u001a\u00020\u0013H\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0015"}, d2 = {"Lcom/amazon/flex/scheduling/data/preference/SchedulingTransporterPreferenceDaoImpl;", "Lcom/amazon/flex/scheduling/data/preference/interfaces/SchedulingTransporterPreferenceDao;", "preferences", "Landroid/content/SharedPreferences;", "<init>", "(Landroid/content/SharedPreferences;)V", "getPreferences", "()Landroid/content/SharedPreferences;", "getFirstTimeExperience", "", "key", "", "saveFirstTimeExperience", "", "getOfferGroupIdForChanceIndicator", "saveOfferGroupIdForChanceIndicator", "value", "clear", "getScope", "Lcom/amazon/rabbit/android/data/preferences/Scope;", "Companion", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class SchedulingTransporterPreferenceDaoImpl implements SchedulingTransporterPreferenceDao {
    private static final String CHANCE_INDICATOR_BANNER_EXPERIENCE_KEY = "chance_indicator_banner_experience";
    public static final String IO_AVAILABLE_NOW_BANNER_FIRST_TIME_EXPERIENCE_KEY = "io_available_now_alert_view_banner_first_time_experience";
    public static final String OFFER_EXPERIENCE_FIRST_TIME_EXPERIENCE_KEY = "offer_preferences_qualified_rewards_tier_first_time_experience";
    public static final String SCHEDULE_PREFERENCE_FILE = "SchedulingTransporterPreference";
    private final SharedPreferences preferences;
    public static final int $stable = 8;

    @Inject
    public SchedulingTransporterPreferenceDaoImpl(SharedPreferences preferences) {
        Intrinsics.checkNotNullParameter(preferences, "preferences");
        this.preferences = preferences;
    }

    @Override // com.amazon.flex.scheduling.data.preference.interfaces.SchedulingTransporterPreferenceDao, com.amazon.rabbit.android.data.preferences.RabbitPreferences
    public void clear() {
        zzaz$$ExternalSyntheticOutline0.m(this.preferences);
    }

    @Override // com.amazon.flex.scheduling.data.preference.interfaces.SchedulingTransporterPreferenceDao
    public boolean getFirstTimeExperience(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return this.preferences.getBoolean(key, false);
    }

    @Override // com.amazon.flex.scheduling.data.preference.interfaces.SchedulingTransporterPreferenceDao
    public String getOfferGroupIdForChanceIndicator() {
        return this.preferences.getString(CHANCE_INDICATOR_BANNER_EXPERIENCE_KEY, null);
    }

    public final SharedPreferences getPreferences() {
        return this.preferences;
    }

    @Override // com.amazon.flex.scheduling.data.preference.interfaces.SchedulingTransporterPreferenceDao, com.amazon.rabbit.android.data.preferences.RabbitPreferences
    public Scope getScope() {
        return Scope.TRANSPORTER;
    }

    @Override // com.amazon.flex.scheduling.data.preference.interfaces.SchedulingTransporterPreferenceDao
    public void saveFirstTimeExperience(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        OpenSSLProvider$$ExternalSyntheticOutline0.m(this.preferences, key, true);
    }

    @Override // com.amazon.flex.scheduling.data.preference.interfaces.SchedulingTransporterPreferenceDao
    public void saveOfferGroupIdForChanceIndicator(String value) {
        Z$$ExternalSyntheticOutline0.m(this.preferences, CHANCE_INDICATOR_BANNER_EXPERIENCE_KEY, value);
    }
}

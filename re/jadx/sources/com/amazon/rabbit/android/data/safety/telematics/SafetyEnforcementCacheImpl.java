package com.amazon.rabbit.android.data.safety.telematics;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.data.preferences.RabbitPreferences;
import com.amazon.rabbit.android.data.preferences.Scope;
import com.amazon.rabbitkirchhoff.database.KirchhoffDaoConstants;
import com.google.android.gms.internal.clearcut.zzaz$$ExternalSyntheticOutline0;
import java.util.Date;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SafetyEnforcementCacheImpl.kt */
/* JADX INFO: loaded from: classes3.dex */
@StabilityInferred(parameters = 0)
@Singleton
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\t\b\u0017\u0018\u00002\u00020\u00012\u00020\u0002B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\b\u0010\u0010\u001a\u00020\u0011H\u0016J\b\u0010\u0012\u001a\u00020\u0013H\u0016J\b\u0010\u0014\u001a\u00020\u0015H\u0016J\u0010\u0010\u0016\u001a\u00020\u00132\u0006\u0010\u0017\u001a\u00020\u0015H\u0016J\b\u0010\u0018\u001a\u00020\u0019H\u0016J\b\u0010\u001a\u001a\u00020\u0013H\u0016J\b\u0010\u001b\u001a\u00020\u0019H\u0016J\u0010\u0010\u001c\u001a\u00020\u00132\u0006\u0010\u001d\u001a\u00020\u0019H\u0016J\b\u0010\u001e\u001a\u00020\u0013H\u0016J\b\u0010\u001f\u001a\u00020\u0019H\u0016J\u0010\u0010 \u001a\u00020\u00132\u0006\u0010\u001d\u001a\u00020\u0019H\u0016J\b\u0010!\u001a\u00020\u0013H\u0016R\u000e\u0010\u0007\u001a\u00020\bX\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\bX\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\bX\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\bX\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\bX\u0082D¢\u0006\u0002\n\u0000R\u0016\u0010\r\u001a\n \u000f*\u0004\u0018\u00010\u000e0\u000eX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\""}, d2 = {"Lcom/amazon/rabbit/android/data/safety/telematics/SafetyEnforcementCacheImpl;", "Lcom/amazon/rabbit/android/data/preferences/RabbitPreferences;", "Lcom/amazon/rabbit/android/data/safety/telematics/SafetyEnforcementCache;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "PREFERENCES_NAME", "", "DSP_ENABLED", "DSP_ENABLED_TIME_CACHED", "SPEED_FTUX_LAST_SEEN_TIMESTAMP", "SUMMARY_FTUX_LAST_SEEN_TIMESTAMP", "sharedPreferences", "Landroid/content/SharedPreferences;", "kotlin.jvm.PlatformType", "getScope", "Lcom/amazon/rabbit/android/data/preferences/Scope;", "clear", "", "getDSPEnabled", "", "setDSPEnabled", "dspEnabled", "getDSPEnabledTimeCached", "", "removeDSPEnabled", "getSpeedFTUXLastSeenTimestamp", "setSpeedFTUXLastSeenTimestamp", KirchhoffDaoConstants.COLUMN_TIMESTAMP, "removeSpeedFTUXLastSeenTimestamp", "getSummaryFTUXLastSeenTimestamp", "setSummaryFTUXLastSeenTimestamp", "removeSummaryFTUXLastSeenTimestamp", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public class SafetyEnforcementCacheImpl implements RabbitPreferences, SafetyEnforcementCache {
    public static final int $stable = 8;
    private final String DSP_ENABLED;
    private final String DSP_ENABLED_TIME_CACHED;
    private final String PREFERENCES_NAME;
    private final String SPEED_FTUX_LAST_SEEN_TIMESTAMP;
    private final String SUMMARY_FTUX_LAST_SEEN_TIMESTAMP;
    private final SharedPreferences sharedPreferences;

    @Inject
    public SafetyEnforcementCacheImpl(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.PREFERENCES_NAME = "SafetyEnforcement";
        this.DSP_ENABLED = "DSPEnabled";
        this.DSP_ENABLED_TIME_CACHED = "DSPEnabledTimeCached";
        this.SPEED_FTUX_LAST_SEEN_TIMESTAMP = "SpeedFTUXLastSeenTimestamp";
        this.SUMMARY_FTUX_LAST_SEEN_TIMESTAMP = "SummaryFTUXLastSeenTimestamp";
        this.sharedPreferences = context.getSharedPreferences("SafetyEnforcement", 0);
    }

    @Override // com.amazon.rabbit.android.data.preferences.RabbitPreferences
    public void clear() {
        zzaz$$ExternalSyntheticOutline0.m(this.sharedPreferences);
    }

    @Override // com.amazon.rabbit.android.data.safety.telematics.SafetyEnforcementCache
    public boolean getDSPEnabled() {
        return this.sharedPreferences.getBoolean(this.DSP_ENABLED, false);
    }

    @Override // com.amazon.rabbit.android.data.safety.telematics.SafetyEnforcementCache
    public long getDSPEnabledTimeCached() {
        return this.sharedPreferences.getLong(this.DSP_ENABLED_TIME_CACHED, 0L);
    }

    @Override // com.amazon.rabbit.android.data.preferences.RabbitPreferences
    public Scope getScope() {
        return Scope.TRANSPORTER;
    }

    @Override // com.amazon.rabbit.android.data.safety.telematics.SafetyEnforcementCache
    public long getSpeedFTUXLastSeenTimestamp() {
        return this.sharedPreferences.getLong(this.SPEED_FTUX_LAST_SEEN_TIMESTAMP, 0L);
    }

    @Override // com.amazon.rabbit.android.data.safety.telematics.SafetyEnforcementCache
    public long getSummaryFTUXLastSeenTimestamp() {
        return this.sharedPreferences.getLong(this.SUMMARY_FTUX_LAST_SEEN_TIMESTAMP, 0L);
    }

    @Override // com.amazon.rabbit.android.data.safety.telematics.SafetyEnforcementCache
    public void removeDSPEnabled() {
        SharedPreferences.Editor editorEdit = this.sharedPreferences.edit();
        editorEdit.remove(this.DSP_ENABLED);
        editorEdit.remove(this.DSP_ENABLED_TIME_CACHED);
        editorEdit.apply();
    }

    @Override // com.amazon.rabbit.android.data.safety.telematics.SafetyEnforcementCache
    public void removeSpeedFTUXLastSeenTimestamp() {
        SharedPreferences.Editor editorEdit = this.sharedPreferences.edit();
        editorEdit.remove(this.SPEED_FTUX_LAST_SEEN_TIMESTAMP);
        editorEdit.apply();
    }

    @Override // com.amazon.rabbit.android.data.safety.telematics.SafetyEnforcementCache
    public void removeSummaryFTUXLastSeenTimestamp() {
        SharedPreferences.Editor editorEdit = this.sharedPreferences.edit();
        editorEdit.remove(this.SUMMARY_FTUX_LAST_SEEN_TIMESTAMP);
        editorEdit.apply();
    }

    @Override // com.amazon.rabbit.android.data.safety.telematics.SafetyEnforcementCache
    public void setDSPEnabled(boolean dspEnabled) {
        SharedPreferences.Editor editorEdit = this.sharedPreferences.edit();
        editorEdit.putBoolean(this.DSP_ENABLED, dspEnabled);
        editorEdit.putLong(this.DSP_ENABLED_TIME_CACHED, new Date().getTime());
        editorEdit.apply();
    }

    @Override // com.amazon.rabbit.android.data.safety.telematics.SafetyEnforcementCache
    public void setSpeedFTUXLastSeenTimestamp(long timestamp) {
        SharedPreferences.Editor editorEdit = this.sharedPreferences.edit();
        editorEdit.putLong(this.SPEED_FTUX_LAST_SEEN_TIMESTAMP, timestamp);
        editorEdit.apply();
    }

    @Override // com.amazon.rabbit.android.data.safety.telematics.SafetyEnforcementCache
    public void setSummaryFTUXLastSeenTimestamp(long timestamp) {
        SharedPreferences.Editor editorEdit = this.sharedPreferences.edit();
        editorEdit.putLong(this.SUMMARY_FTUX_LAST_SEEN_TIMESTAMP, timestamp);
        editorEdit.apply();
    }
}

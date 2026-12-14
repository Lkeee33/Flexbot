package com.amazon.driversafety.rabbit.enforcement.cache;

import android.content.Context;
import android.content.SharedPreferences;
import com.amazon.rabbit.android.data.preferences.RabbitPreferences;
import com.amazon.rabbit.android.data.preferences.Scope;
import com.amazon.rabbitkirchhoff.database.KirchhoffDaoConstants;
import com.google.android.gms.internal.clearcut.zzaz$$ExternalSyntheticOutline0;
import java.util.Date;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SharedPrefsSafetyEnforcementCache.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\r\u0018\u0000 $2\u00020\u00012\u00020\u0002:\u0001$B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\b\u0010\u000f\u001a\u00020\u0010H\u0016J\b\u0010\u0011\u001a\u00020\u0012H\u0016J\u0010\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u0015H\u0016J\b\u0010\u0016\u001a\u00020\u0015H\u0016J\b\u0010\u0017\u001a\u00020\u0018H\u0016J\b\u0010\u0019\u001a\u00020\u0012H\u0016J\u0010\u0010\u001a\u001a\u00020\u00122\u0006\u0010\u001b\u001a\u00020\u0018H\u0016J\b\u0010\u001c\u001a\u00020\u0018H\u0016J\b\u0010\u001d\u001a\u00020\u0012H\u0016J\u0010\u0010\u001e\u001a\u00020\u00122\u0006\u0010\u001b\u001a\u00020\u0018H\u0016J\b\u0010\u001f\u001a\u00020\u0018H\u0016J\b\u0010 \u001a\u00020\u0012H\u0016J\b\u0010!\u001a\u00020\u0018H\u0016J\u0010\u0010\"\u001a\u00020\u00122\u0006\u0010\u001b\u001a\u00020\u0018H\u0016J\b\u0010#\u001a\u00020\u0012H\u0016R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\nX\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\nX\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\nX\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\nX\u0082D¢\u0006\u0002\n\u0000¨\u0006%"}, d2 = {"Lcom/amazon/driversafety/rabbit/enforcement/cache/SharedPrefsSafetyEnforcementCache;", "Lcom/amazon/rabbit/android/data/preferences/RabbitPreferences;", "Lcom/amazon/driversafety/rabbit/enforcement/cache/SafetyEnforcementCache;", "context", "Landroid/content/Context;", "sharedPreferences", "Landroid/content/SharedPreferences;", "<init>", "(Landroid/content/Context;Landroid/content/SharedPreferences;)V", "dspEnabledKey", "", "dspEnabledTimeCachedKey", "speedFTUXLastSeenTimestampKey", "summaryFTUXLastSeenTimestampKey", "disclaimerShownTimestampKey", "getScope", "Lcom/amazon/rabbit/android/data/preferences/Scope;", "clear", "", "setDSPEnabled", "dspEnabled", "", "getDSPEnabled", "getDSPEnabledTimeCached", "", "removeDSPEnabled", "setSpeedFTUXLastSeenTimestamp", KirchhoffDaoConstants.COLUMN_TIMESTAMP, "getSpeedFTUXLastSeenTimestamp", "removeSpeedFTUXLastSeenTimestamp", "setSummaryFTUXLastSeenTimestamp", "getSummaryFTUXLastSeenTimestamp", "removeSummaryFTUXLastSeenTimestamp", "getDisclaimerShownTimestamp", "setDisclaimerShownTimestamp", "removeDisclaimerShownTimestamp", "Companion", "RabbitSafetyEnforcementIntegration-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class SharedPrefsSafetyEnforcementCache implements RabbitPreferences, SafetyEnforcementCache {
    private static final String PREFERENCES_NAME = "SafetyEnforcement";
    private final String disclaimerShownTimestampKey;
    private final String dspEnabledKey;
    private final String dspEnabledTimeCachedKey;
    private final SharedPreferences sharedPreferences;
    private final String speedFTUXLastSeenTimestampKey;
    private final String summaryFTUXLastSeenTimestampKey;

    public SharedPrefsSafetyEnforcementCache(Context context, SharedPreferences sharedPreferences) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(sharedPreferences, "sharedPreferences");
        this.sharedPreferences = sharedPreferences;
        this.dspEnabledKey = "DSPEnabled";
        this.dspEnabledTimeCachedKey = "DSPEnabledTimeCached";
        this.speedFTUXLastSeenTimestampKey = "SpeedFTUXLastSeenTimestamp";
        this.summaryFTUXLastSeenTimestampKey = "SummaryFTUXLastSeenTimestamp";
        this.disclaimerShownTimestampKey = "DisclaimerShownTimestamp";
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ SharedPrefsSafetyEnforcementCache(Context context, SharedPreferences sharedPreferences, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i2 & 2) != 0) {
            sharedPreferences = context.getSharedPreferences(PREFERENCES_NAME, 0);
            Intrinsics.checkNotNullExpressionValue(sharedPreferences, "getSharedPreferences(...)");
        }
        this(context, sharedPreferences);
    }

    @Override // com.amazon.rabbit.android.data.preferences.RabbitPreferences
    public void clear() {
        zzaz$$ExternalSyntheticOutline0.m(this.sharedPreferences);
    }

    @Override // com.amazon.driversafety.rabbit.enforcement.cache.SafetyEnforcementCache
    public boolean getDSPEnabled() {
        return this.sharedPreferences.getBoolean(this.dspEnabledKey, false);
    }

    @Override // com.amazon.driversafety.rabbit.enforcement.cache.SafetyEnforcementCache
    public long getDSPEnabledTimeCached() {
        return this.sharedPreferences.getLong(this.dspEnabledTimeCachedKey, 0L);
    }

    @Override // com.amazon.driversafety.rabbit.enforcement.cache.SafetyEnforcementCache
    public long getDisclaimerShownTimestamp() {
        return this.sharedPreferences.getLong(this.disclaimerShownTimestampKey, 0L);
    }

    @Override // com.amazon.rabbit.android.data.preferences.RabbitPreferences
    public Scope getScope() {
        return Scope.TRANSPORTER;
    }

    @Override // com.amazon.driversafety.rabbit.enforcement.cache.SafetyEnforcementCache
    public long getSpeedFTUXLastSeenTimestamp() {
        return this.sharedPreferences.getLong(this.speedFTUXLastSeenTimestampKey, 0L);
    }

    @Override // com.amazon.driversafety.rabbit.enforcement.cache.SafetyEnforcementCache
    public long getSummaryFTUXLastSeenTimestamp() {
        return this.sharedPreferences.getLong(this.summaryFTUXLastSeenTimestampKey, 0L);
    }

    @Override // com.amazon.driversafety.rabbit.enforcement.cache.SafetyEnforcementCache
    public void removeDSPEnabled() {
        SharedPreferences.Editor editorEdit = this.sharedPreferences.edit();
        editorEdit.remove(this.dspEnabledKey);
        editorEdit.remove(this.dspEnabledTimeCachedKey);
        editorEdit.apply();
    }

    @Override // com.amazon.driversafety.rabbit.enforcement.cache.SafetyEnforcementCache
    public void removeDisclaimerShownTimestamp() {
        setDisclaimerShownTimestamp(0L);
    }

    @Override // com.amazon.driversafety.rabbit.enforcement.cache.SafetyEnforcementCache
    public void removeSpeedFTUXLastSeenTimestamp() {
        SharedPreferences.Editor editorEdit = this.sharedPreferences.edit();
        editorEdit.remove(this.speedFTUXLastSeenTimestampKey);
        editorEdit.apply();
    }

    @Override // com.amazon.driversafety.rabbit.enforcement.cache.SafetyEnforcementCache
    public void removeSummaryFTUXLastSeenTimestamp() {
        SharedPreferences.Editor editorEdit = this.sharedPreferences.edit();
        editorEdit.remove(this.summaryFTUXLastSeenTimestampKey);
        editorEdit.apply();
    }

    @Override // com.amazon.driversafety.rabbit.enforcement.cache.SafetyEnforcementCache
    public void setDSPEnabled(boolean dspEnabled) {
        SharedPreferences.Editor editorEdit = this.sharedPreferences.edit();
        editorEdit.putBoolean(this.dspEnabledKey, dspEnabled);
        editorEdit.putLong(this.dspEnabledTimeCachedKey, new Date().getTime());
        editorEdit.apply();
    }

    @Override // com.amazon.driversafety.rabbit.enforcement.cache.SafetyEnforcementCache
    public void setDisclaimerShownTimestamp(long timestamp) {
        SharedPreferences.Editor editorEdit = this.sharedPreferences.edit();
        editorEdit.putLong(this.disclaimerShownTimestampKey, timestamp);
        editorEdit.apply();
    }

    @Override // com.amazon.driversafety.rabbit.enforcement.cache.SafetyEnforcementCache
    public void setSpeedFTUXLastSeenTimestamp(long timestamp) {
        SharedPreferences.Editor editorEdit = this.sharedPreferences.edit();
        editorEdit.putLong(this.speedFTUXLastSeenTimestampKey, timestamp);
        editorEdit.apply();
    }

    @Override // com.amazon.driversafety.rabbit.enforcement.cache.SafetyEnforcementCache
    public void setSummaryFTUXLastSeenTimestamp(long timestamp) {
        SharedPreferences.Editor editorEdit = this.sharedPreferences.edit();
        editorEdit.putLong(this.summaryFTUXLastSeenTimestampKey, timestamp);
        editorEdit.apply();
    }
}

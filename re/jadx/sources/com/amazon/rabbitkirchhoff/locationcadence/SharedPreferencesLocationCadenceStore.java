package com.amazon.rabbitkirchhoff.locationcadence;

import android.content.Context;
import android.content.SharedPreferences;
import com.amazon.rabbit.android.metrics.CorrelationIdMetricsHelper;
import com.google.android.gms.internal.clearcut.zzaz$$ExternalSyntheticOutline0;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SharedPreferencesLocationCadenceStore.kt */
/* JADX INFO: loaded from: classes17.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u0000 \u000f2\u00020\u0001:\u0001\u000fB\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0016J\n\u0010\r\u001a\u0004\u0018\u00010\fH\u0016J\b\u0010\u000e\u001a\u00020\nH\u0016R\u0016\u0010\u0006\u001a\n \b*\u0004\u0018\u00010\u00070\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/amazon/rabbitkirchhoff/locationcadence/SharedPreferencesLocationCadenceStore;", "Lcom/amazon/rabbitkirchhoff/locationcadence/LocationCadenceStore;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "prefs", "Landroid/content/SharedPreferences;", "kotlin.jvm.PlatformType", CorrelationIdMetricsHelper.ATTRIBUTE_SAVE, "", "state", "Lcom/amazon/rabbitkirchhoff/locationcadence/BoostState;", "load", "clear", "Companion", "LastMileOnboardSensorML-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class SharedPreferencesLocationCadenceStore implements LocationCadenceStore {
    private static final Companion Companion = new Companion(null);

    @Deprecated
    public static final String KEY_COMMAND_ID = "command_id";

    @Deprecated
    public static final String KEY_EXPIRES_AT = "expires_at_epoch_ms";

    @Deprecated
    public static final String KEY_LAST_SEEN_ISSUED_AT = "last_seen_issued_at";

    @Deprecated
    public static final String PREFS_NAME = "location_cadence_boost";
    private final SharedPreferences prefs;

    /* JADX INFO: compiled from: SharedPreferencesLocationCadenceStore.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lcom/amazon/rabbitkirchhoff/locationcadence/SharedPreferencesLocationCadenceStore$Companion;", "", "<init>", "()V", "PREFS_NAME", "", "KEY_EXPIRES_AT", "KEY_COMMAND_ID", "KEY_LAST_SEEN_ISSUED_AT", "LastMileOnboardSensorML-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public SharedPreferencesLocationCadenceStore(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.prefs = context.getApplicationContext().getSharedPreferences(PREFS_NAME, 0);
    }

    @Override // com.amazon.rabbitkirchhoff.locationcadence.LocationCadenceStore
    public void clear() {
        zzaz$$ExternalSyntheticOutline0.m(this.prefs);
    }

    @Override // com.amazon.rabbitkirchhoff.locationcadence.LocationCadenceStore
    public BoostState load() {
        if (!this.prefs.contains(KEY_EXPIRES_AT)) {
            return null;
        }
        long j2 = this.prefs.getLong(KEY_EXPIRES_AT, 0L);
        String string = this.prefs.getString(KEY_COMMAND_ID, "");
        return new BoostState(j2, string != null ? string : "", this.prefs.getLong(KEY_LAST_SEEN_ISSUED_AT, 0L));
    }

    @Override // com.amazon.rabbitkirchhoff.locationcadence.LocationCadenceStore
    public void save(BoostState state) {
        Intrinsics.checkNotNullParameter(state, "state");
        this.prefs.edit().putLong(KEY_EXPIRES_AT, state.getExpiresAtEpochMs()).putString(KEY_COMMAND_ID, state.getCommandId()).putLong(KEY_LAST_SEEN_ISSUED_AT, state.getLastSeenIssuedAt()).apply();
    }
}

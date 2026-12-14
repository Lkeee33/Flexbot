package com.amazon.driversafety.rabbit.enforcement.sensordatastorage;

import android.content.Context;
import android.content.SharedPreferences;
import com.amazon.rabbit.android.data.preferences.RabbitPreferences;
import com.amazon.rabbit.android.data.preferences.Scope;
import com.google.android.gms.internal.clearcut.zzaz$$ExternalSyntheticOutline0;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SensorDataUsageTracker.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0007\u0018\u0000 \u001a2\u00020\u0001:\u0001\u001aB\u001b\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\b\u0010\u000b\u001a\u00020\fH\u0016J\b\u0010\r\u001a\u00020\u000eH\u0016J\u0006\u0010\u000f\u001a\u00020\tJ\u000e\u0010\u0010\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\tJ\u0006\u0010\u0012\u001a\u00020\u000eJ\u0010\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\tH\u0002J\u0010\u0010\u0016\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\tH\u0002J\u0018\u0010\u0017\u001a\u00020\u000e2\u0006\u0010\u0018\u001a\u00020\t2\u0006\u0010\u0019\u001a\u00020\tH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001b"}, d2 = {"Lcom/amazon/driversafety/rabbit/enforcement/sensordatastorage/SensorDataUsageTracker;", "Lcom/amazon/rabbit/android/data/preferences/RabbitPreferences;", "context", "Landroid/content/Context;", "sharedPreferences", "Landroid/content/SharedPreferences;", "<init>", "(Landroid/content/Context;Landroid/content/SharedPreferences;)V", "usageInBytes", "", "lastWriteTimestampInMilliseconds", "getScope", "Lcom/amazon/rabbit/android/data/preferences/Scope;", "clear", "", "checkSensorDataUsageInBytes", "addDataUsageInBytes", "additionalDataInBytes", "flagCurrentDataUsageAmountAsHighPriority", "isDataUsageExpired", "", "evaluationTimestamp", "isSharedPreferencesWriteAllowed", "writeToSharedPreferences", "dataInBytes", "timestampInMilliseconds", "Companion", "RabbitSafetyEnforcementIntegration-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class SensorDataUsageTracker implements RabbitPreferences {
    public static final long DATA_USAGE_EXPIRATION_FREQUENCY_IN_MILLISECONDS = 36000000;
    public static final String DATA_USAGE_IN_BYTES_KEY = "UsageInBytes";
    public static final String LAST_WRITE_TIMESTAMP_IN_MS_KEY = "LastWriteTimestamp";
    public static final String PREFERENCES_NAME = "SensorDataUsage";
    public static final long WRITE_FREQUENCY_IN_MILLISECONDS = 30000;
    private long lastWriteTimestampInMilliseconds;
    private final SharedPreferences sharedPreferences;
    private long usageInBytes;

    @Inject
    public SensorDataUsageTracker(Context context, SharedPreferences sharedPreferences) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(sharedPreferences, "sharedPreferences");
        this.sharedPreferences = sharedPreferences;
        this.usageInBytes = sharedPreferences.getLong(DATA_USAGE_IN_BYTES_KEY, 0L);
        this.lastWriteTimestampInMilliseconds = sharedPreferences.getLong(LAST_WRITE_TIMESTAMP_IN_MS_KEY, 0L);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ SensorDataUsageTracker(Context context, SharedPreferences sharedPreferences, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i2 & 2) != 0) {
            sharedPreferences = context.getSharedPreferences(PREFERENCES_NAME, 0);
            Intrinsics.checkNotNullExpressionValue(sharedPreferences, "getSharedPreferences(...)");
        }
        this(context, sharedPreferences);
    }

    private final boolean isDataUsageExpired(long evaluationTimestamp) {
        return evaluationTimestamp > this.lastWriteTimestampInMilliseconds + DATA_USAGE_EXPIRATION_FREQUENCY_IN_MILLISECONDS;
    }

    private final boolean isSharedPreferencesWriteAllowed(long evaluationTimestamp) {
        return evaluationTimestamp > this.lastWriteTimestampInMilliseconds + 30000;
    }

    private final void writeToSharedPreferences(long dataInBytes, long timestampInMilliseconds) {
        this.lastWriteTimestampInMilliseconds = timestampInMilliseconds;
        SharedPreferences.Editor editorEdit = this.sharedPreferences.edit();
        editorEdit.putLong(DATA_USAGE_IN_BYTES_KEY, dataInBytes);
        editorEdit.putLong(LAST_WRITE_TIMESTAMP_IN_MS_KEY, timestampInMilliseconds);
        editorEdit.apply();
    }

    public final void addDataUsageInBytes(long additionalDataInBytes) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (isDataUsageExpired(jCurrentTimeMillis)) {
            this.usageInBytes = additionalDataInBytes;
        } else {
            this.usageInBytes += additionalDataInBytes;
        }
        if (isSharedPreferencesWriteAllowed(jCurrentTimeMillis)) {
            writeToSharedPreferences(this.usageInBytes, jCurrentTimeMillis);
        }
    }

    public final long checkSensorDataUsageInBytes() {
        if (isDataUsageExpired(System.currentTimeMillis())) {
            this.usageInBytes = 0L;
        }
        return this.usageInBytes;
    }

    @Override // com.amazon.rabbit.android.data.preferences.RabbitPreferences
    public void clear() {
        zzaz$$ExternalSyntheticOutline0.m(this.sharedPreferences);
    }

    public final void flagCurrentDataUsageAmountAsHighPriority() {
        writeToSharedPreferences(this.usageInBytes, System.currentTimeMillis());
    }

    @Override // com.amazon.rabbit.android.data.preferences.RabbitPreferences
    public Scope getScope() {
        return Scope.TRANSPORTER;
    }
}

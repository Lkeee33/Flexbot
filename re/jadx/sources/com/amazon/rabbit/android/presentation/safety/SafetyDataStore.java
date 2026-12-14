package com.amazon.rabbit.android.presentation.safety;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.data.preferences.RabbitPreferences;
import com.amazon.rabbit.android.data.preferences.Scope;
import com.amazon.rabbitkirchhoff.database.KirchhoffDaoConstants;
import com.google.android.gms.internal.clearcut.zzaz$$ExternalSyntheticOutline0;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.joda.time.DateTime;

/* JADX INFO: compiled from: SafetyDataStore.kt */
/* JADX INFO: loaded from: classes9.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0017\u0018\u0000 \u001a2\u00020\u0001:\u0001\u001aB\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eJ\u000e\u0010\u000b\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u0010J\b\u0010\u0011\u001a\u00020\u000eH\u0016J\u000e\u0010\u0012\u001a\u00020\f2\u0006\u0010\u0013\u001a\u00020\u0014J\u0006\u0010\u0015\u001a\u00020\fJ\u0006\u0010\u0016\u001a\u00020\u0014J\b\u0010\u0017\u001a\u00020\u0018H\u0016J\b\u0010\u0019\u001a\u00020\fH\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0016\u0010\b\u001a\n \n*\u0004\u0018\u00010\t0\tX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001b"}, d2 = {"Lcom/amazon/rabbit/android/presentation/safety/SafetyDataStore;", "Lcom/amazon/rabbit/android/data/preferences/RabbitPreferences;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "getContext", "()Landroid/content/Context;", "sharedPreferences", "Landroid/content/SharedPreferences;", "kotlin.jvm.PlatformType", "storeTimeLastSeen", "", "timeStamp", "", KirchhoffDaoConstants.COLUMN_TIMESTAMP, "Lorg/joda/time/DateTime;", "getTimeLastSeen", "storeMessageIndex", "index", "", "incrementMessageIndex", "getMessageIndex", "getScope", "Lcom/amazon/rabbit/android/data/preferences/Scope;", "clear", "Companion", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public class SafetyDataStore implements RabbitPreferences {
    private static final String MESSAGE_LAST_DISPLAYED_INDEX = "MESSAGE_LAST_DISPLAYED_INDEX";
    private static final String TAG = "SafetyDataStore";
    private static final String TIMESTAMP_LAST_SEEN = "TIMESTAMP_LAST_SEEN";
    private final Context context;
    private SharedPreferences sharedPreferences;
    public static final int $stable = 8;

    @Inject
    public SafetyDataStore(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
        this.sharedPreferences = context.getSharedPreferences(TAG, 0);
    }

    @Override // com.amazon.rabbit.android.data.preferences.RabbitPreferences
    public void clear() {
        zzaz$$ExternalSyntheticOutline0.m(this.sharedPreferences);
    }

    public final Context getContext() {
        return this.context;
    }

    public final int getMessageIndex() {
        return this.sharedPreferences.getInt(MESSAGE_LAST_DISPLAYED_INDEX, 0);
    }

    @Override // com.amazon.rabbit.android.data.preferences.RabbitPreferences
    public Scope getScope() {
        return Scope.TRANSPORTER;
    }

    public long getTimeLastSeen() {
        long j2 = this.sharedPreferences.getLong(TIMESTAMP_LAST_SEEN, 0L);
        if (j2 > DateTime.now().getMillis()) {
            return 0L;
        }
        return j2;
    }

    public final void incrementMessageIndex() {
        storeMessageIndex(getMessageIndex() + 1);
    }

    public final void storeMessageIndex(int index) {
        this.sharedPreferences.edit().putInt(MESSAGE_LAST_DISPLAYED_INDEX, index).apply();
    }

    public final void storeTimeLastSeen(long timeStamp) {
        this.sharedPreferences.edit().putLong(TIMESTAMP_LAST_SEEN, timeStamp).apply();
    }

    public final void storeTimeLastSeen(DateTime timestamp) {
        Intrinsics.checkNotNullParameter(timestamp, "timestamp");
        storeTimeLastSeen(timestamp.getMillis());
    }
}

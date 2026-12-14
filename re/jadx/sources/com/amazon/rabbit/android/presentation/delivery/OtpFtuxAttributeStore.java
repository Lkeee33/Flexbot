package com.amazon.rabbit.android.presentation.delivery;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.data.preferences.RabbitPreferences;
import com.amazon.rabbit.android.data.preferences.Scope;
import com.amazon.rabbit.android.log.RLog;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: OtpFtuxAttributeStore.kt */
/* JADX INFO: loaded from: classes9.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 \n2\u00020\u0001:\u0001\nB\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\u0006\u001a\u00020\u0007H\u0016J\b\u0010\b\u001a\u00020\tH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/amazon/rabbit/android/presentation/delivery/OtpFtuxAttributeStore;", "Lcom/amazon/rabbit/android/data/preferences/RabbitPreferences;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "getScope", "Lcom/amazon/rabbit/android/data/preferences/Scope;", "clear", "", "Companion", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
@Singleton
public final class OtpFtuxAttributeStore implements RabbitPreferences {
    private final Context context;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;
    private static final String OTP_SHARED_PREF_FILE = "otpSharedPrefFile";
    private static final String SHOULD_DISPLAY_OTP_FTUX = "shouldDisplayOtpFtux";

    /* JADX INFO: compiled from: OtpFtuxAttributeStore.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0002J\u000e\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\fJ\u000e\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u000b\u001a\u00020\fR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082D¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\u00020\u0005X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0011"}, d2 = {"Lcom/amazon/rabbit/android/presentation/delivery/OtpFtuxAttributeStore$Companion;", "", "<init>", "()V", "OTP_SHARED_PREF_FILE", "", "SHOULD_DISPLAY_OTP_FTUX", "getSHOULD_DISPLAY_OTP_FTUX", "()Ljava/lang/String;", "getSharedPreference", "Landroid/content/SharedPreferences;", "context", "Landroid/content/Context;", "shouldDisplayOtpFtux", "", "stopOtpFtuxDisplay", "", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private final SharedPreferences getSharedPreference(Context context) {
            SharedPreferences sharedPreferences = context.getSharedPreferences(OtpFtuxAttributeStore.OTP_SHARED_PREF_FILE, 0);
            Intrinsics.checkNotNullExpressionValue(sharedPreferences, "getSharedPreferences(...)");
            return sharedPreferences;
        }

        public final String getSHOULD_DISPLAY_OTP_FTUX() {
            return OtpFtuxAttributeStore.SHOULD_DISPLAY_OTP_FTUX;
        }

        public final boolean shouldDisplayOtpFtux(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            return getSharedPreference(context).getBoolean(getSHOULD_DISPLAY_OTP_FTUX(), true);
        }

        public final void stopOtpFtuxDisplay(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            getSharedPreference(context).edit().putBoolean(getSHOULD_DISPLAY_OTP_FTUX(), false).apply();
        }
    }

    @Inject
    public OtpFtuxAttributeStore(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
    }

    @Override // com.amazon.rabbit.android.data.preferences.RabbitPreferences
    public void clear() {
        RLog.i("OtpFtuxAttributeStore", "Clearing save data to display OtpFtux", (Throwable) null);
        this.context.getSharedPreferences(OTP_SHARED_PREF_FILE, 0).edit().clear().apply();
    }

    @Override // com.amazon.rabbit.android.data.preferences.RabbitPreferences
    public Scope getScope() {
        return Scope.TRANSPORTER;
    }
}

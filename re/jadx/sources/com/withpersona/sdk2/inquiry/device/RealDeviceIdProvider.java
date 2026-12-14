package com.withpersona.sdk2.inquiry.device;

import android.content.Context;
import android.content.SharedPreferences;
import com.amazon.rabbit.android.bunny.D2vVinProvider$$ExternalSyntheticLambda0;
import com.amazon.rabbit.android.minerva.JourneyIdentitySnapshotProvider;
import javax.inject.Inject;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DeviceId.kt */
/* JADX INFO: loaded from: classes19.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/withpersona/sdk2/inquiry/device/RealDeviceIdProvider;", "Lcom/withpersona/sdk2/inquiry/device/DeviceIdProvider;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "device_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class RealDeviceIdProvider implements DeviceIdProvider {
    public final Context context;
    public String deviceId;
    public final Lazy prefs$delegate;

    @Inject
    public RealDeviceIdProvider(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
        this.prefs$delegate = LazyKt.lazy(new D2vVinProvider$$ExternalSyntheticLambda0(this, 9));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final SharedPreferences prefs_delegate$lambda$0(RealDeviceIdProvider realDeviceIdProvider) {
        return realDeviceIdProvider.context.getSharedPreferences("com.withpersona.sdk2.prefs", 0);
    }

    @Override // com.withpersona.sdk2.inquiry.device.DeviceIdProvider
    public final String getDeviceId() {
        String str = this.deviceId;
        return str == null ? ((SharedPreferences) this.prefs$delegate.getValue()).getString(JourneyIdentitySnapshotProvider.KEY_DEVICE_ID, null) : str;
    }

    @Override // com.withpersona.sdk2.inquiry.device.DeviceIdProvider
    public final void setDeviceId(String str) {
        if ((!Intrinsics.areEqual(str, this.deviceId) ? str : null) != null) {
            this.deviceId = str;
            ((SharedPreferences) this.prefs$delegate.getValue()).edit().putString(JourneyIdentitySnapshotProvider.KEY_DEVICE_ID, this.deviceId).apply();
        }
    }
}

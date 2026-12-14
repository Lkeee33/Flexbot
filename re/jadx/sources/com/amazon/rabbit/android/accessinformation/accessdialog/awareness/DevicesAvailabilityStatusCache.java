package com.amazon.rabbit.android.accessinformation.accessdialog.awareness;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.accessinformation.api.deviceprecheck.DevicePreCheckStatus;
import com.amazon.rabbit.android.accessinformation.api.deviceprecheck.DevicesAvailabilityStatus;
import com.amazon.rabbit.android.accessinformation.api.repository.SecureAccessPreferences;
import com.amazon.rabbit.android.data.preferences.Scope;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DevicesAvailabilityStatusCache.kt */
/* JADX INFO: loaded from: classes27.dex */
@StabilityInferred(parameters = 0)
@Singleton
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0001\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001c\u0010\b\u001a\u00020\t2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00060\u000b2\u0006\u0010\f\u001a\u00020\rJ\u0014\u0010\u000e\u001a\u00020\u00072\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00060\u000bJ\b\u0010\u000f\u001a\u00020\u0010H\u0016J\b\u0010\u0011\u001a\u00020\tH\u0016J\u0016\u0010\u0012\u001a\u00020\u00062\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00060\u000bH\u0002R\u001a\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lcom/amazon/rabbit/android/accessinformation/accessdialog/awareness/DevicesAvailabilityStatusCache;", "Lcom/amazon/rabbit/android/accessinformation/api/repository/SecureAccessPreferences;", "<init>", "()V", "availabilityMap", "Ljava/util/concurrent/ConcurrentHashMap;", "", "Lcom/amazon/rabbit/android/accessinformation/api/deviceprecheck/DevicesAvailabilityStatus;", "updateDevicesAvailabilityStatus", "", "substopKeys", "", "status", "Lcom/amazon/rabbit/android/accessinformation/api/deviceprecheck/DevicePreCheckStatus;", "getDevicesAvailabilityStatus", "getScope", "Lcom/amazon/rabbit/android/data/preferences/Scope;", "clear", "getCacheKey", "RabbitAndroidAccessInformation_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class DevicesAvailabilityStatusCache implements SecureAccessPreferences {
    public static final int $stable = 8;
    private final ConcurrentHashMap<String, DevicesAvailabilityStatus> availabilityMap = new ConcurrentHashMap<>();

    @Inject
    public DevicesAvailabilityStatusCache() {
    }

    private final String getCacheKey(List<String> substopKeys) {
        return CollectionsKt___CollectionsKt.joinToString$default(CollectionsKt___CollectionsKt.sorted(substopKeys), ",", null, null, 0, null, null, 62, null);
    }

    @Override // com.amazon.rabbit.android.data.preferences.RabbitPreferences
    public void clear() {
        this.availabilityMap.clear();
    }

    public final DevicesAvailabilityStatus getDevicesAvailabilityStatus(List<String> substopKeys) {
        Intrinsics.checkNotNullParameter(substopKeys, "substopKeys");
        DevicesAvailabilityStatus devicesAvailabilityStatus = this.availabilityMap.get(getCacheKey(substopKeys));
        return devicesAvailabilityStatus == null ? DevicesAvailabilityStatus.NO_ACCESS_POINTS : devicesAvailabilityStatus;
    }

    @Override // com.amazon.rabbit.android.data.preferences.RabbitPreferences
    public Scope getScope() {
        return Scope.CURRENT_STOP;
    }

    public final void updateDevicesAvailabilityStatus(List<String> substopKeys, DevicePreCheckStatus status) {
        Intrinsics.checkNotNullParameter(substopKeys, "substopKeys");
        Intrinsics.checkNotNullParameter(status, "status");
        this.availabilityMap.put(getCacheKey(substopKeys), status.toDevicesAvailabilityStatus());
    }
}

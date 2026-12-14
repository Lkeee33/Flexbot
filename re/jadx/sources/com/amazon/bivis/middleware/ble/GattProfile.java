package com.amazon.bivis.middleware.ble;

import com.amazon.lastmile.mobile.network.ble.Constants;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: GattProfiles.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/amazon/bivis/middleware/ble/GattProfile;", "", "<init>", "()V", "CLIENT_CONFIG", "Ljava/util/UUID;", "getCLIENT_CONFIG", "()Ljava/util/UUID;", "BivisAndroidMiddleware_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class GattProfile {
    private static final UUID CLIENT_CONFIG;
    public static final GattProfile INSTANCE = new GattProfile();

    static {
        UUID uuidFromString = UUID.fromString(Constants.CLIENT_CHARACTERISTIC_CONFIG_UUID);
        Intrinsics.checkNotNullExpressionValue(uuidFromString, "fromString(...)");
        CLIENT_CONFIG = uuidFromString;
    }

    private GattProfile() {
    }

    public final UUID getCLIENT_CONFIG() {
        return CLIENT_CONFIG;
    }
}

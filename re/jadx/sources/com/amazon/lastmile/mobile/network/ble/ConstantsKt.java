package com.amazon.lastmile.mobile.network.ble;

import com.amazon.lastmile.mobile.logging.Severity;
import com.benasher44.uuid.UuidKt;
import java.util.UUID;
import kotlin.Metadata;

/* JADX INFO: compiled from: Constants.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0080T¢\u0006\u0002\n\u0000\"\u0018\u0010\u0002\u001a\u00060\u0003j\u0002`\u0004X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0018\u0010\u0007\u001a\u00060\u0003j\u0002`\u0004X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0006\"\u0018\u0010\t\u001a\u00060\u0003j\u0002`\u0004X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u0006\"\u0018\u0010\u000b\u001a\u00060\u0003j\u0002`\u0004X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u0006\"\u000e\u0010\r\u001a\u00020\u0001X\u0080T¢\u0006\u0002\n\u0000\"\u000e\u0010\u000e\u001a\u00020\u0001X\u0080T¢\u0006\u0002\n\u0000\"\u0014\u0010\u000f\u001a\u00020\u0010X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"TEDP_MANUFACTURER_ID", "", "TEDP_TRANSPORT_SERVICE_UUID", "Ljava/util/UUID;", "Lcom/benasher44/uuid/Uuid;", "getTEDP_TRANSPORT_SERVICE_UUID", "()Ljava/util/UUID;", "TEDP_READ_CHARACTERISTIC_UUID", "getTEDP_READ_CHARACTERISTIC_UUID", "TEDP_WRITE_CHARACTERISTIC_UUID", "getTEDP_WRITE_CHARACTERISTIC_UUID", "TEDP_ADVERTISING_CHARACTERISTIC_UUID", "getTEDP_ADVERTISING_CHARACTERISTIC_UUID", "TEDP_MAX_GATT_MTU", "TEDP_GATT_MTU_BUFFER", "LOG_LEVEL", "Lcom/amazon/lastmile/mobile/logging/Severity;", "getLOG_LEVEL", "()Lcom/amazon/lastmile/mobile/logging/Severity;", "public_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class ConstantsKt {
    public static final int TEDP_GATT_MTU_BUFFER = 36;
    public static final int TEDP_MANUFACTURER_ID = 64791;
    public static final int TEDP_MAX_GATT_MTU = 517;
    private static final UUID TEDP_TRANSPORT_SERVICE_UUID = UuidKt.uuidFrom("7ed624d5-fcc3-462c-8eaf-d1370a0732f9");
    private static final UUID TEDP_READ_CHARACTERISTIC_UUID = UuidKt.uuidFrom("7ed624d5-fcc3-462c-8eaf-d1370a0732fa");
    private static final UUID TEDP_WRITE_CHARACTERISTIC_UUID = UuidKt.uuidFrom("7ed624d5-fcc3-462c-8eaf-d1370a0732fb");
    private static final UUID TEDP_ADVERTISING_CHARACTERISTIC_UUID = UuidKt.uuidFrom("7ed624d5-fcc3-462c-8eaf-d1370a0732fc");
    private static final Severity LOG_LEVEL = Severity.Info;

    public static final Severity getLOG_LEVEL() {
        return LOG_LEVEL;
    }

    public static final UUID getTEDP_ADVERTISING_CHARACTERISTIC_UUID() {
        return TEDP_ADVERTISING_CHARACTERISTIC_UUID;
    }

    public static final UUID getTEDP_READ_CHARACTERISTIC_UUID() {
        return TEDP_READ_CHARACTERISTIC_UUID;
    }

    public static final UUID getTEDP_TRANSPORT_SERVICE_UUID() {
        return TEDP_TRANSPORT_SERVICE_UUID;
    }

    public static final UUID getTEDP_WRITE_CHARACTERISTIC_UUID() {
        return TEDP_WRITE_CHARACTERISTIC_UUID;
    }
}

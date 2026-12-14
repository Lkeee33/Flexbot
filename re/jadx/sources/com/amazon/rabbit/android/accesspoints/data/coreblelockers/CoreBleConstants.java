package com.amazon.rabbit.android.accesspoints.data.coreblelockers;

import java.util.UUID;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CoreBleConstants.kt */
/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u0005\n\u0002\b\u000b\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0007R\u000e\u0010\n\u001a\u00020\u000bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\rX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\rX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\rX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0011X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0011X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0011X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0011X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0011X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0019X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u0011X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u000bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u000bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u000bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u000bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020\u000bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020\u000bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020\u000bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020\u000bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010#\u001a\u00020\u000bX\u0086T¢\u0006\u0002\n\u0000¨\u0006$"}, d2 = {"Lcom/amazon/rabbit/android/accesspoints/data/coreblelockers/CoreBleConstants;", "", "<init>", "()V", "SERVICE_UUID", "Ljava/util/UUID;", "getSERVICE_UUID", "()Ljava/util/UUID;", "PACKAGE_SCAN_UUID", "getPACKAGE_SCAN_UUID", "LOCKER_ADVERTISEMENT_PREFIX", "", "SCAN_TIMEOUT_MS", "", "CONNECT_TIMEOUT_MS", "WRITE_TIMEOUT_MS", "CONNECT_MAX_RETRIES", "", "CONNECT_RETRY_DELAY_MS", "REQUESTED_MTU", "DEFAULT_MTU", "ATT_OVERHEAD", "MAX_BLE_WRITE_SIZE", "CHUNK_HEADER_SIZE", "CHUNK_MAGIC_BYTE", "", "MAX_CHUNKS", "METRICS_WORKFLOW_TYPE", "METRICS_UI_USE_BLUETOOTH", "METRICS_UI_TROUBLESHOOT", "METRICS_UI_RETRY", "METRICS_UI_USE_SCANNER", "METRICS_UI_READY_TO_CHECKOUT", "METRICS_ERROR_SCAN", "METRICS_ERROR_CONNECT", "METRICS_ERROR_CHECK_IN", "RabbitAndroidAccessPoints_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class CoreBleConstants {
    public static final int ATT_OVERHEAD = 3;
    public static final int CHUNK_HEADER_SIZE = 3;
    public static final byte CHUNK_MAGIC_BYTE = -85;
    public static final int CONNECT_MAX_RETRIES = 3;
    public static final long CONNECT_RETRY_DELAY_MS = 2000;
    public static final long CONNECT_TIMEOUT_MS = 10000;
    public static final int DEFAULT_MTU = 23;
    public static final CoreBleConstants INSTANCE = new CoreBleConstants();
    public static final String LOCKER_ADVERTISEMENT_PREFIX = "AMZN-LOCKER-";
    public static final int MAX_BLE_WRITE_SIZE = 509;
    public static final int MAX_CHUNKS = 255;
    public static final String METRICS_ERROR_CHECK_IN = "CHECK_IN";
    public static final String METRICS_ERROR_CONNECT = "CONNECT";
    public static final String METRICS_ERROR_SCAN = "SCAN";
    public static final String METRICS_UI_READY_TO_CHECKOUT = "CORE_BLE_READY_TO_CHECKOUT";
    public static final String METRICS_UI_RETRY = "CORE_BLE_RETRY";
    public static final String METRICS_UI_TROUBLESHOOT = "CORE_BLE_TROUBLESHOOT";
    public static final String METRICS_UI_USE_BLUETOOTH = "CORE_BLE_USE_BLUETOOTH";
    public static final String METRICS_UI_USE_SCANNER = "CORE_BLE_USE_SCANNER";
    public static final String METRICS_WORKFLOW_TYPE = "CORE_BLE_CHECKIN";
    private static final UUID PACKAGE_SCAN_UUID;
    public static final int REQUESTED_MTU = 512;
    public static final long SCAN_TIMEOUT_MS = 15000;
    private static final UUID SERVICE_UUID;
    public static final long WRITE_TIMEOUT_MS = 5000;

    static {
        UUID uuidFromString = UUID.fromString("00001234-0000-1000-8000-00805f9b34fb");
        Intrinsics.checkNotNullExpressionValue(uuidFromString, "fromString(...)");
        SERVICE_UUID = uuidFromString;
        UUID uuidFromString2 = UUID.fromString("00001234-0004-1000-8000-00805f9b34fb");
        Intrinsics.checkNotNullExpressionValue(uuidFromString2, "fromString(...)");
        PACKAGE_SCAN_UUID = uuidFromString2;
    }

    private CoreBleConstants() {
    }

    public final UUID getPACKAGE_SCAN_UUID() {
        return PACKAGE_SCAN_UUID;
    }

    public final UUID getSERVICE_UUID() {
        return SERVICE_UUID;
    }
}

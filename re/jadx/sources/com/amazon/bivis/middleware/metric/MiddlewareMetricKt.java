package com.amazon.bivis.middleware.metric;

import kotlin.Metadata;

/* JADX INFO: compiled from: MiddlewareMetric.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u001f\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0003\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0004\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0005\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0006\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0007\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\b\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\t\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\n\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u000b\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\f\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\r\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u000e\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u000f\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0010\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0011\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0012\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0013\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0014\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0015\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0016\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0017\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0018\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0019\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u001a\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u001b\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u001c\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u001d\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u001e\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u001f\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000¨\u0006 "}, d2 = {"BUNNY_CENTRAL_HANDSHAKE_FAILURE", "", "CENTRAL_CONNECTIVITY_GATT_EXCEPTION", "CENTRAL_CONNECTIVITY_CONSECUTIVE_FAILURES", "CENTRAL_CONNECTIVITY_CONNECTION_ATTEMPT", "CENTRAL_CONNECTIVITY_CONNECTION_ATTEMPT_FOREGROUND", "CENTRAL_CONNECTIVITY_CONNECTION_ATTEMPT_BACKGROUND", "BUNNY_BLUETOOTH_HANDSHAKE", "BUNNY_KEY_ATTESTATION_CERT_REVOKED", "INITIAL_CONNECTION_ATTEMPTS_BEFORE_SUCCESS", "INITIAL_CONNECTION_ATTEMPT_STARTED", "VALID_SCAN_RECORD_TO_CONNECTION_SUCCESS", "VIN_TO_FIRST_SCAN_RECORD", "AIRPLANE_MODE_TOGGLE", "BATTERY_OPTIMIZATION_MODE", "REFRESH_CACHE_ON_CONNECTION_FAILURE", "CONNECTION_STATE_CALLBACK", "MTU_CHANGE_CALLBACK", "DISCOVER_SERVICES_CALLBACK", "RABBIT_BLE_CONNECTION_ATTEMPT_CONTEMPORARY", "RABBIT_BLE_CONNECTION_ATTEMPT_NON_CONTEMPORARY", "BLUETOOTH_ADAPTER_STATE", "BLUETOOTH_RESET_REQUESTED", "CLASSIC_BONDS_DETECTED", "CLASSIC_EDV_BOND_DETECTED", "CLASSIC_EDV_BOND_REMOVED", "BLE_CONNECT_ATTEMPT", "KEY_ATTESTATION_HANDSHAKE_SUCCESS", "KEY_ATTESTATION_HANDSHAKE_FAILURE", "ON_SCAN_ERROR", "DITTO_CONNECTED", "BIVIS_CONNECTED", "BivisAndroidMiddleware_release"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class MiddlewareMetricKt {
    public static final String AIRPLANE_MODE_TOGGLE = "airplane_mode_toggle";
    public static final String BATTERY_OPTIMIZATION_MODE = "battery_optimization_mode";
    public static final String BIVIS_CONNECTED = "bivis_connected_while_driving";
    public static final String BLE_CONNECT_ATTEMPT = "ble_connect_attempt";
    public static final String BLUETOOTH_ADAPTER_STATE = "bluetooth_adapter_state";
    public static final String BLUETOOTH_RESET_REQUESTED = "bluetooth_reset_requested";
    public static final String BUNNY_BLUETOOTH_HANDSHAKE = "bunny_bluetooth_handshake";
    public static final String BUNNY_CENTRAL_HANDSHAKE_FAILURE = "bunny_central_handshake_failure";
    public static final String BUNNY_KEY_ATTESTATION_CERT_REVOKED = "bunny_key_attestation_cert_revoked";
    public static final String CENTRAL_CONNECTIVITY_CONNECTION_ATTEMPT = "bunny_connection_attempt";
    public static final String CENTRAL_CONNECTIVITY_CONNECTION_ATTEMPT_BACKGROUND = "background";
    public static final String CENTRAL_CONNECTIVITY_CONNECTION_ATTEMPT_FOREGROUND = "foreground";
    public static final String CENTRAL_CONNECTIVITY_CONSECUTIVE_FAILURES = "bunny_central_handshake_consecutive_failure";
    public static final String CENTRAL_CONNECTIVITY_GATT_EXCEPTION = "bunny_central_gatt_error";
    public static final String CLASSIC_BONDS_DETECTED = "classic_bonds_detected";
    public static final String CLASSIC_EDV_BOND_DETECTED = "classic_edv_bond_detected";
    public static final String CLASSIC_EDV_BOND_REMOVED = "classic_edv_bond_removed";
    public static final String CONNECTION_STATE_CALLBACK = "connection_state_callback";
    public static final String DISCOVER_SERVICES_CALLBACK = "discover_services_callback";
    public static final String DITTO_CONNECTED = "ditto_connected_while_driving";
    public static final String INITIAL_CONNECTION_ATTEMPTS_BEFORE_SUCCESS = "initial_connection_attempts_before_success";
    public static final String INITIAL_CONNECTION_ATTEMPT_STARTED = "initial_connection_attempt_started";
    public static final String KEY_ATTESTATION_HANDSHAKE_FAILURE = "key_attestation_handshake_failure";
    public static final String KEY_ATTESTATION_HANDSHAKE_SUCCESS = "key_attestation_handshake_success";
    public static final String MTU_CHANGE_CALLBACK = "mtu_change_callback";
    public static final String ON_SCAN_ERROR = "on_scan_error";
    public static final String RABBIT_BLE_CONNECTION_ATTEMPT_CONTEMPORARY = "rabbit_ble_connection_attempt_contemporary";
    public static final String RABBIT_BLE_CONNECTION_ATTEMPT_NON_CONTEMPORARY = "rabbit_ble_connection_attempt_non_contemporary";
    public static final String REFRESH_CACHE_ON_CONNECTION_FAILURE = "refresh_cache_on_connection_failure";
    public static final String VALID_SCAN_RECORD_TO_CONNECTION_SUCCESS = "valid_scan_record_to_connection_success";
    public static final String VIN_TO_FIRST_SCAN_RECORD = "vin_to_first_scan_record";
}

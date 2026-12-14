package com.amazon.rabbit.android.presentation.surveys;

import kotlin.Metadata;

/* JADX INFO: compiled from: IAQConnectionStateMachineActivity.kt */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0003\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0004\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0005\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0006\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0007\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\b\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\t\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\n\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u000b\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\f\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"STATE_MACHINE_NAME", "", "STATE_MACHINE_DATA_SOURCE", "STATE_MACHINE_EXECUTION_HANDLER", "CONNECTION_USER_AGENT_KEY", "CONNECTION_USER_AGENT_VALUE", "CONNECTION_LOCALE_KEY", "CONNECTION_TIME_ZONE_OFFSET_KEY", "CONNECTION_APP_VERSION_KEY", "CONNECTION_MARKETPLACE_ID_KEY", "CONNECTION_CAPTURE_TIME_KEY", "CONNECTION_DEVICE_TYPE_KEY", "CONNECTION_EMPLOYEE_ID", "app_StandaloneDefaultPermProdRelease"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class IAQConnectionStateMachineActivityKt {
    private static final String CONNECTION_APP_VERSION_KEY = "appVersion";
    private static final String CONNECTION_CAPTURE_TIME_KEY = "captureTime";
    private static final String CONNECTION_DEVICE_TYPE_KEY = "deviceType";
    private static final String CONNECTION_EMPLOYEE_ID = "employeeId";
    private static final String CONNECTION_LOCALE_KEY = "locale";
    private static final String CONNECTION_MARKETPLACE_ID_KEY = "marketplaceId";
    private static final String CONNECTION_TIME_ZONE_OFFSET_KEY = "timezoneOffset";
    private static final String CONNECTION_USER_AGENT_KEY = "userAgent";
    private static final String CONNECTION_USER_AGENT_VALUE = "RABBIT";
    private static final String STATE_MACHINE_DATA_SOURCE = "rabbit:survey:IAQConnectionDataSynchronizer";
    private static final String STATE_MACHINE_EXECUTION_HANDLER = "StateMachineExecutionHandler";
    private static final String STATE_MACHINE_NAME = "RabbitConnectionsStateMachine";
}

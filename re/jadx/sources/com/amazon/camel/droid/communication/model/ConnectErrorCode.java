package com.amazon.camel.droid.communication.model;

import com.amazon.rabbit.breaks.business.rise.RiseTakeBreaksManagerAdapter;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes23.dex */
public enum ConnectErrorCode {
    BLUETOOTH_NOT_ENABLED("BLUETOOTH_NOT_ENABLED"),
    UNKNOWN_ERROR(RiseTakeBreaksManagerAdapter.UNKNOWN_ERROR);

    private static Map map = new HashMap();
    private String value;

    static {
        for (ConnectErrorCode connectErrorCode : values()) {
            map.put(connectErrorCode.value, connectErrorCode);
        }
    }

    ConnectErrorCode(String str) {
        this.value = str;
    }

    public static ConnectErrorCode getConnectErrorCode(String str) {
        return map.get(str) != null ? (ConnectErrorCode) map.get(str) : UNKNOWN_ERROR;
    }

    public String getValue() {
        return this.value;
    }
}

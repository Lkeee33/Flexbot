package com.amazon.accesspointdx.common.odin.enums;

import com.eze.api.EzeAPIConstants;

/* JADX INFO: loaded from: classes22.dex */
public enum OdinMetricsCustomAttributeName {
    SLOT_ID("sid"),
    MODULE_IDS("mids"),
    MODULE_ID(EzeAPIConstants.KEY_MID),
    REATTEMPT_OPEN_SLOT_REASON("rosr"),
    IS_OPEN("io"),
    IS_FULL("if"),
    SESSION_ID("snid");

    private final String name;

    OdinMetricsCustomAttributeName(String str) {
        this.name = str;
    }

    public String getName() {
        return this.name;
    }
}

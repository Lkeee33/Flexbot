package com.amazonaws.services.iot.model;

import com.amazon.rabbit.lmp.earnings.data.constants.EarningsConstants;
import com.amazon.transportstops.model.StopRiskStatus;
import defpackage.GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes18.dex */
public enum AuditFindingSeverity {
    CRITICAL(StopRiskStatus.CRITICAL),
    HIGH(EarningsConstants.PRIORITY_HIGH),
    MEDIUM("MEDIUM"),
    LOW("LOW");

    private static final Map<String, AuditFindingSeverity> enumMap;
    private String value;

    static {
        AuditFindingSeverity auditFindingSeverity = CRITICAL;
        AuditFindingSeverity auditFindingSeverity2 = HIGH;
        AuditFindingSeverity auditFindingSeverity3 = MEDIUM;
        AuditFindingSeverity auditFindingSeverity4 = LOW;
        HashMap map = new HashMap();
        enumMap = map;
        map.put(StopRiskStatus.CRITICAL, auditFindingSeverity);
        map.put(EarningsConstants.PRIORITY_HIGH, auditFindingSeverity2);
        map.put("MEDIUM", auditFindingSeverity3);
        map.put("LOW", auditFindingSeverity4);
    }

    AuditFindingSeverity(String str) {
        this.value = str;
    }

    public static AuditFindingSeverity fromValue(String str) {
        if (str == null || str.isEmpty()) {
            throw new IllegalArgumentException("Value cannot be null or empty!");
        }
        Map<String, AuditFindingSeverity> map = enumMap;
        if (map.containsKey(str)) {
            return map.get(str);
        }
        throw new IllegalArgumentException(GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0.m("Cannot create enum from ", str, " value!"));
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.value;
    }
}

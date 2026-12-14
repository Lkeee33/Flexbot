package com.amazonaws.services.cloudwatch.model;

import com.amazonaws.auth.policy.internal.JsonDocumentFields;
import defpackage.GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes18.dex */
public enum HistoryItemType {
    ConfigurationUpdate("ConfigurationUpdate"),
    StateUpdate("StateUpdate"),
    Action(JsonDocumentFields.ACTION);

    private static final Map<String, HistoryItemType> enumMap;
    private String value;

    static {
        HistoryItemType historyItemType = ConfigurationUpdate;
        HistoryItemType historyItemType2 = StateUpdate;
        HistoryItemType historyItemType3 = Action;
        HashMap map = new HashMap();
        enumMap = map;
        map.put("ConfigurationUpdate", historyItemType);
        map.put("StateUpdate", historyItemType2);
        map.put(JsonDocumentFields.ACTION, historyItemType3);
    }

    HistoryItemType(String str) {
        this.value = str;
    }

    public static HistoryItemType fromValue(String str) {
        if (str == null || str.isEmpty()) {
            throw new IllegalArgumentException("Value cannot be null or empty!");
        }
        Map<String, HistoryItemType> map = enumMap;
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

package com.amazonaws.services.iot.model;

import com.withpersona.sdk2.inquiry.network.dto.InquiryField;
import defpackage.GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes18.dex */
public enum CustomMetricType {
    StringList("string-list"),
    IpAddressList("ip-address-list"),
    NumberList("number-list"),
    Number(InquiryField.FloatField.TYPE2);

    private static final Map<String, CustomMetricType> enumMap;
    private String value;

    static {
        CustomMetricType customMetricType = StringList;
        CustomMetricType customMetricType2 = IpAddressList;
        CustomMetricType customMetricType3 = NumberList;
        CustomMetricType customMetricType4 = Number;
        HashMap map = new HashMap();
        enumMap = map;
        map.put("string-list", customMetricType);
        map.put("ip-address-list", customMetricType2);
        map.put("number-list", customMetricType3);
        map.put(InquiryField.FloatField.TYPE2, customMetricType4);
    }

    CustomMetricType(String str) {
        this.value = str;
    }

    public static CustomMetricType fromValue(String str) {
        if (str == null || str.isEmpty()) {
            throw new IllegalArgumentException("Value cannot be null or empty!");
        }
        Map<String, CustomMetricType> map = enumMap;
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

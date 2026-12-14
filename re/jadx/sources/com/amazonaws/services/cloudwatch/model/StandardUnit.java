package com.amazonaws.services.cloudwatch.model;

import com.amazon.rabbit.android.delivery.util.StandardDeliveryMetrics;
import defpackage.GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes18.dex */
public enum StandardUnit {
    Seconds("Seconds"),
    Microseconds("Microseconds"),
    Milliseconds("Milliseconds"),
    Bytes("Bytes"),
    Kilobytes("Kilobytes"),
    Megabytes("Megabytes"),
    Gigabytes("Gigabytes"),
    Terabytes("Terabytes"),
    Bits("Bits"),
    Kilobits("Kilobits"),
    Megabits("Megabits"),
    Gigabits("Gigabits"),
    Terabits("Terabits"),
    Percent("Percent"),
    Count("Count"),
    BytesSecond("Bytes/Second"),
    KilobytesSecond("Kilobytes/Second"),
    MegabytesSecond("Megabytes/Second"),
    GigabytesSecond("Gigabytes/Second"),
    TerabytesSecond("Terabytes/Second"),
    BitsSecond("Bits/Second"),
    KilobitsSecond("Kilobits/Second"),
    MegabitsSecond("Megabits/Second"),
    GigabitsSecond("Gigabits/Second"),
    TerabitsSecond("Terabits/Second"),
    CountSecond("Count/Second"),
    None(StandardDeliveryMetrics.NONE);

    private static final Map<String, StandardUnit> enumMap;
    private String value;

    static {
        StandardUnit standardUnit = Seconds;
        StandardUnit standardUnit2 = Microseconds;
        StandardUnit standardUnit3 = Milliseconds;
        StandardUnit standardUnit4 = Bytes;
        StandardUnit standardUnit5 = Kilobytes;
        StandardUnit standardUnit6 = Megabytes;
        StandardUnit standardUnit7 = Gigabytes;
        StandardUnit standardUnit8 = Terabytes;
        StandardUnit standardUnit9 = Bits;
        StandardUnit standardUnit10 = Kilobits;
        StandardUnit standardUnit11 = Megabits;
        StandardUnit standardUnit12 = Gigabits;
        StandardUnit standardUnit13 = Terabits;
        StandardUnit standardUnit14 = Percent;
        StandardUnit standardUnit15 = Count;
        StandardUnit standardUnit16 = BytesSecond;
        StandardUnit standardUnit17 = KilobytesSecond;
        StandardUnit standardUnit18 = MegabytesSecond;
        StandardUnit standardUnit19 = GigabytesSecond;
        StandardUnit standardUnit20 = TerabytesSecond;
        StandardUnit standardUnit21 = BitsSecond;
        StandardUnit standardUnit22 = KilobitsSecond;
        StandardUnit standardUnit23 = MegabitsSecond;
        StandardUnit standardUnit24 = GigabitsSecond;
        StandardUnit standardUnit25 = TerabitsSecond;
        StandardUnit standardUnit26 = CountSecond;
        StandardUnit standardUnit27 = None;
        HashMap map = new HashMap();
        enumMap = map;
        map.put("Seconds", standardUnit);
        map.put("Microseconds", standardUnit2);
        map.put("Milliseconds", standardUnit3);
        map.put("Bytes", standardUnit4);
        map.put("Kilobytes", standardUnit5);
        map.put("Megabytes", standardUnit6);
        map.put("Gigabytes", standardUnit7);
        map.put("Terabytes", standardUnit8);
        map.put("Bits", standardUnit9);
        map.put("Kilobits", standardUnit10);
        map.put("Megabits", standardUnit11);
        map.put("Gigabits", standardUnit12);
        map.put("Terabits", standardUnit13);
        map.put("Percent", standardUnit14);
        map.put("Count", standardUnit15);
        map.put("Bytes/Second", standardUnit16);
        map.put("Kilobytes/Second", standardUnit17);
        map.put("Megabytes/Second", standardUnit18);
        map.put("Gigabytes/Second", standardUnit19);
        map.put("Terabytes/Second", standardUnit20);
        map.put("Bits/Second", standardUnit21);
        map.put("Kilobits/Second", standardUnit22);
        map.put("Megabits/Second", standardUnit23);
        map.put("Gigabits/Second", standardUnit24);
        map.put("Terabits/Second", standardUnit25);
        map.put("Count/Second", standardUnit26);
        map.put(StandardDeliveryMetrics.NONE, standardUnit27);
    }

    StandardUnit(String str) {
        this.value = str;
    }

    public static StandardUnit fromValue(String str) {
        if (str == null || str.isEmpty()) {
            throw new IllegalArgumentException("Value cannot be null or empty!");
        }
        Map<String, StandardUnit> map = enumMap;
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

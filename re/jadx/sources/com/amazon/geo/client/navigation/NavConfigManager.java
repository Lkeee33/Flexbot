package com.amazon.geo.client.navigation;

/* JADX INFO: loaded from: classes24.dex */
public abstract class NavConfigManager {
    public abstract boolean addObserver(NavConfigManagerObserver navConfigManagerObserver);

    public abstract String getDataValue(String str, String str2);

    public abstract boolean getDataValueAsBool(String str, boolean z2);

    public abstract double getDataValueAsDouble(String str, double d2);

    public abstract float getDataValueAsFloat(String str, float f2);

    public abstract int getDataValueAsInt(String str, int i2);

    public abstract long getDataValueAsLong(String str, long j2);

    public abstract Treatment getTreatment(String str);

    public abstract boolean removeObserver(NavConfigManagerObserver navConfigManagerObserver);
}

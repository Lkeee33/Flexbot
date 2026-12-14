package com.amazon.geo.client.navigation;

/* JADX INFO: loaded from: classes24.dex */
public abstract class MapsRemoteConfigProvider {
    public abstract boolean getDataValueAsBoolean(String str, boolean z2);

    public abstract double getDataValueAsDouble(String str, double d2);

    public abstract float getDataValueAsFloat(String str, float f2);

    public abstract int getDataValueAsInt(String str, int i2);

    public abstract long getDataValueAsLong(String str, long j2);

    public abstract String getDataValueString(String str, String str2);

    public abstract boolean isFeatureEnabled(String str);
}

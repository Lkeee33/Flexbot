package com.amazon.geo.client.navigation;

import java.util.HashMap;

/* JADX INFO: loaded from: classes24.dex */
public abstract class Treatment {
    public abstract boolean getValueAsBool(String str, boolean z2);

    public abstract double getValueAsDouble(String str, double d2);

    public abstract float getValueAsFloat(String str, float f2);

    public abstract int getValueAsInt(String str, int i2);

    public abstract long getValueAsLong(String str, long j2);

    public abstract String getValueAsString(String str, String str2);

    public abstract String name();

    public abstract HashMap<String, String> variables();
}

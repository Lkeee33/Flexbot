package com.amazon.meridian.compose.tokens.fundamental;

import androidx.compose.runtime.internal.StabilityInferred;
import kotlin.Metadata;

/* JADX INFO: compiled from: MeridianMotion.kt */
/* JADX INFO: loaded from: classes26.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u000f\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0014\u0010\u0003\u001a\u00020\u0004X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0007\u001a\u00020\u0004X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0006R\u0014\u0010\t\u001a\u00020\u0004X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u0006R\u0014\u0010\u000b\u001a\u00020\u0004X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u0006R\u0014\u0010\r\u001a\u00020\u0004X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u0006R\u0014\u0010\u000f\u001a\u00020\u0004X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0006R\u0014\u0010\u0011\u001a\u00020\u0004X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0006¨\u0006\u0013"}, d2 = {"Lcom/amazon/meridian/compose/tokens/fundamental/MeridianMotion;", "", "()V", "durationLong", "", "getDurationLong", "()Ljava/lang/String;", "durationLongest", "getDurationLongest", "durationMedium", "getDurationMedium", "durationShort", "getDurationShort", "durationShortest", "getDurationShortest", "functionEase", "getFunctionEase", "functionLinear", "getFunctionLinear", "MeridianTokensAndroid_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class MeridianMotion {
    public static final int $stable = 0;
    public static final MeridianMotion INSTANCE = new MeridianMotion();
    private static final String durationShortest = "100ms";
    private static final String durationShort = "150ms";
    private static final String durationMedium = "200ms";
    private static final String durationLong = "300ms";
    private static final String durationLongest = "700ms";
    private static final String functionEase = "ease";
    private static final String functionLinear = "linear";

    private MeridianMotion() {
    }

    public final String getDurationLong() {
        return durationLong;
    }

    public final String getDurationLongest() {
        return durationLongest;
    }

    public final String getDurationMedium() {
        return durationMedium;
    }

    public final String getDurationShort() {
        return durationShort;
    }

    public final String getDurationShortest() {
        return durationShortest;
    }

    public final String getFunctionEase() {
        return functionEase;
    }

    public final String getFunctionLinear() {
        return functionLinear;
    }
}

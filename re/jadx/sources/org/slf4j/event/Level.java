package org.slf4j.event;

import androidx.constraintlayout.core.state.Transition$$ExternalSyntheticLambda2;

/* JADX INFO: loaded from: classes21.dex */
public enum Level {
    ERROR(40, "ERROR"),
    WARN(30, "WARN"),
    INFO(20, "INFO"),
    DEBUG(10, "DEBUG"),
    TRACE(0, "TRACE");

    private final int levelInt;
    private final String levelStr;

    Level(int i2, String str) {
        this.levelInt = i2;
        this.levelStr = str;
    }

    public static Level intToLevel(int i2) {
        if (i2 == 0) {
            return TRACE;
        }
        if (i2 == 10) {
            return DEBUG;
        }
        if (i2 == 20) {
            return INFO;
        }
        if (i2 == 30) {
            return WARN;
        }
        if (i2 == 40) {
            return ERROR;
        }
        throw new IllegalArgumentException(Transition$$ExternalSyntheticLambda2.m(i2, "Level integer [", "] not recognized."));
    }

    public int toInt() {
        return this.levelInt;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.levelStr;
    }
}

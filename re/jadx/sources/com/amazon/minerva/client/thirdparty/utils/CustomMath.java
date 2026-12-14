package com.amazon.minerva.client.thirdparty.utils;

/* JADX INFO: loaded from: classes26.dex */
public class CustomMath {
    public static long addExact(long j2, long j3) {
        long j4 = j2 + j3;
        if (((j2 ^ j4) & (j3 ^ j4)) >= 0) {
            return j4;
        }
        throw new ArithmeticException("Long overflow if value added, value dropped");
    }
}

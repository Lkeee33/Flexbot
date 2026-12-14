package com.amazon.identity.auth.attributes;

import android.text.TextUtils;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: DCP */
/* JADX INFO: loaded from: classes24.dex */
public final class CORPFMResponse {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f904a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f905b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Long f906c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final ComputationConfidenceValue f907d;

    /* JADX INFO: compiled from: DCP */
    public enum ComputationConfidenceValue {
        CUSTOMER_PROVIDED("CUSTOMER_PROVIDED", false),
        CUSTOMER_BASED_GUESS("CUSTOMER_BASED_GUESS", true),
        DEVICE_BASED_GUESS("DEVICE_BASED_GUESS", true);

        private static final Map<String, ComputationConfidenceValue> LOOKUP_BY_VALUE = new HashMap();
        private final boolean mIsGuess;
        private final String mValue;

        static {
            for (ComputationConfidenceValue computationConfidenceValue : values()) {
                LOOKUP_BY_VALUE.put(computationConfidenceValue.getValue(), computationConfidenceValue);
            }
        }

        ComputationConfidenceValue(String str, boolean z2) {
            this.mValue = str;
            this.mIsGuess = z2;
        }

        public static ComputationConfidenceValue parseFromValue(String str, ComputationConfidenceValue computationConfidenceValue) {
            ComputationConfidenceValue computationConfidenceValue2 = LOOKUP_BY_VALUE.get(str);
            return computationConfidenceValue2 != null ? computationConfidenceValue2 : computationConfidenceValue;
        }

        public String getValue() {
            return this.mValue;
        }

        public boolean isGuess() {
            return this.mIsGuess;
        }
    }

    public CORPFMResponse(String str, String str2, ComputationConfidenceValue computationConfidenceValue, Long l2) {
        this.f904a = str;
        this.f905b = str2;
        this.f907d = computationConfidenceValue;
        this.f906c = l2;
    }

    public CORPFMResponse(String str, String str2, String str3, Long l2) {
        this.f904a = str;
        this.f905b = str2;
        this.f907d = ComputationConfidenceValue.parseFromValue(str3, ComputationConfidenceValue.CUSTOMER_PROVIDED);
        this.f906c = l2;
    }

    public final String a() {
        return this.f904a;
    }

    public final ComputationConfidenceValue b() {
        return this.f907d;
    }

    public final String c() {
        if (this.f907d == ComputationConfidenceValue.CUSTOMER_PROVIDED) {
            return this.f904a;
        }
        return null;
    }

    public final String d() {
        if (this.f907d == ComputationConfidenceValue.CUSTOMER_PROVIDED) {
            return this.f905b;
        }
        return null;
    }

    public final Long e() {
        return this.f906c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && CORPFMResponse.class == obj.getClass()) {
            CORPFMResponse cORPFMResponse = (CORPFMResponse) obj;
            if (TextUtils.equals(this.f904a, cORPFMResponse.f904a) && TextUtils.equals(this.f905b, cORPFMResponse.f905b) && this.f907d == cORPFMResponse.f907d) {
                return true;
            }
        }
        return false;
    }

    public final String f() {
        return this.f905b;
    }

    public final int hashCode() {
        String str = this.f904a;
        int iHashCode = ((str == null ? 0 : str.hashCode()) + 31) * 31;
        String str2 = this.f905b;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        ComputationConfidenceValue computationConfidenceValue = this.f907d;
        return iHashCode2 + (computationConfidenceValue != null ? computationConfidenceValue.hashCode() : 0);
    }
}

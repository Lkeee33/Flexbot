package com.amazon.mobile.attestation;

import java.util.Locale;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AttestationMetricKeys.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0012\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0013\u001a\u00020\u00148F¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0016j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012¨\u0006\u0017"}, d2 = {"Lcom/amazon/mobile/attestation/AttestationMetricKeys;", "", "<init>", "(Ljava/lang/String;I)V", "ATTESTATION_API_CALL", "GOOGLE_API_CALL", "ATTESTATION_SIGNATURE_GENERATION", "GOOGLE_PLAY_AVAILABLE", "ATTESTATION_REGISTRATION_REQUIRED", "ATTESTATION_TRANSPORTER_CHANGE", "ATTESTATION_CHALLENGE", "ATTESTATION_KEY_GENERATION", "PI_PROVIDER_PREPARE", "ATTESTATION_REGISTER_API", "ATTESTATION_FINALIZE", "ATTESTATION_LOAD_REGISTRATION", "ATTESTATION_REQUEST_UNSIGNED", "ATTESTATION_RESET_AFTER_ERROR", "ATTESTATION_RESPONSE_UNAUTHORIZED", "activityType", "", "getActivityType", "()Ljava/lang/String;", "AppAttestation-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public enum AttestationMetricKeys {
    ATTESTATION_API_CALL,
    GOOGLE_API_CALL,
    ATTESTATION_SIGNATURE_GENERATION,
    GOOGLE_PLAY_AVAILABLE,
    ATTESTATION_REGISTRATION_REQUIRED,
    ATTESTATION_TRANSPORTER_CHANGE,
    ATTESTATION_CHALLENGE,
    ATTESTATION_KEY_GENERATION,
    PI_PROVIDER_PREPARE,
    ATTESTATION_REGISTER_API,
    ATTESTATION_FINALIZE,
    ATTESTATION_LOAD_REGISTRATION,
    ATTESTATION_REQUEST_UNSIGNED,
    ATTESTATION_RESET_AFTER_ERROR,
    ATTESTATION_RESPONSE_UNAUTHORIZED;

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    public static EnumEntries<AttestationMetricKeys> getEntries() {
        return $ENTRIES;
    }

    public final String getActivityType() {
        String lowerCase = name().toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        return lowerCase;
    }
}

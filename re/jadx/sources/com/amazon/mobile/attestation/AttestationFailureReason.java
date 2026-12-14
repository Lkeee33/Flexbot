package com.amazon.mobile.attestation;

import com.amazon.identity.auth.device.token.j$a$$ExternalSyntheticOutline1;
import com.amazon.rabbit.android.payment.ezetap.EzetapConstants;
import com.amazon.rabbit.android.thirdpartylockers.business.hes.HesGatewayImpl;
import com.facebook.common.util.UriUtil;
import kotlin.Metadata;

/* JADX INFO: compiled from: AttestationMetricKeys.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0012\n\u0002\u0010\b\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0016\u001a\u00020\u00052\u0006\u0010\u0017\u001a\u00020\u0018J\u000e\u0010\u0019\u001a\u00020\u00052\u0006\u0010\u001a\u001a\u00020\u0018R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u001b"}, d2 = {"Lcom/amazon/mobile/attestation/AttestationFailureReason;", "", "<init>", "()V", HesGatewayImpl.ERROR_CODE_NETWORK, "", "TIMEOUT", "DECODE_ERROR", "INVALID_PARAMETER", "NO_REGISTRATION", "EXPIRED", "UNREASONABLE_EXPIRY", "KEY_MISSING", "KEY_LOAD_ERROR", "TREATMENT_CHANGE", "TRANSPORTER_CHANGE", "PERSIST_ERROR", "LOAD_AFTER_REGISTER_FAILED", "MISSING_KEY", "MISSING_PARAMS", "SIGNING_ERROR", "UNKNOWN", UriUtil.HTTP_SCHEME, "status", "", "playIntegrity", EzetapConstants.CODE, "AppAttestation-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class AttestationFailureReason {
    public static final String DECODE_ERROR = "decode_error";
    public static final String EXPIRED = "expired";
    public static final AttestationFailureReason INSTANCE = new AttestationFailureReason();
    public static final String INVALID_PARAMETER = "invalid_parameter";
    public static final String KEY_LOAD_ERROR = "key_load_error";
    public static final String KEY_MISSING = "key_missing";
    public static final String LOAD_AFTER_REGISTER_FAILED = "load_after_register_failed";
    public static final String MISSING_KEY = "missing_key";
    public static final String MISSING_PARAMS = "missing_params";
    public static final String NETWORK_ERROR = "network_error";
    public static final String NO_REGISTRATION = "no_registration";
    public static final String PERSIST_ERROR = "persist_error";
    public static final String SIGNING_ERROR = "signing_error";
    public static final String TIMEOUT = "timeout";
    public static final String TRANSPORTER_CHANGE = "transporter_change";
    public static final String TREATMENT_CHANGE = "treatment_change";
    public static final String UNKNOWN = "unknown";
    public static final String UNREASONABLE_EXPIRY = "unreasonable_expiry";

    private AttestationFailureReason() {
    }

    public final String http(int status) {
        return j$a$$ExternalSyntheticOutline1.m(status, "http_");
    }

    public final String playIntegrity(int code) {
        return j$a$$ExternalSyntheticOutline1.m(code, "pi_");
    }
}

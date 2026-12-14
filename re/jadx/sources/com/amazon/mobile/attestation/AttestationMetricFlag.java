package com.amazon.mobile.attestation;

import kotlin.Metadata;

/* JADX INFO: compiled from: AttestationMetricKeys.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/amazon/mobile/attestation/AttestationMetricFlag;", "", "<init>", "()V", "HAS_DEVICE_TOKEN", "", "FLOW", "PROVIDER_RESET", "HAS_KEY_ID", "CALLER", "RETRIED", "AppAttestation-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class AttestationMetricFlag {
    public static final String CALLER = "caller";
    public static final String FLOW = "flow";
    public static final String HAS_DEVICE_TOKEN = "has_device_token";
    public static final String HAS_KEY_ID = "has_key_id";
    public static final AttestationMetricFlag INSTANCE = new AttestationMetricFlag();
    public static final String PROVIDER_RESET = "provider_reset";
    public static final String RETRIED = "retried";

    private AttestationMetricFlag() {
    }
}

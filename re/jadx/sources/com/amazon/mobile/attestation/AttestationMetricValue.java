package com.amazon.mobile.attestation;

import kotlin.Metadata;

/* JADX INFO: compiled from: AttestationMetricKeys.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u000e\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lcom/amazon/mobile/attestation/AttestationMetricValue;", "", "<init>", "()V", "VERSION_V1", "", "VERSION_V2", "VERSION_V2_SHADOW", "STAGE_CHALLENGE", "STAGE_KEY_GENERATION", "STAGE_REGISTER_API", "STAGE_FINALIZE", "KEYSTORE_STRONGBOX", "KEYSTORE_TEE", "KEYSTORE_SOFTWARE", "REASON_DIFFERENT_ID", "REASON_PROACTIVE", "FLOW_LEGACY", "FLOW_RESET", "AppAttestation-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class AttestationMetricValue {
    public static final String FLOW_LEGACY = "legacy";
    public static final String FLOW_RESET = "reset";
    public static final AttestationMetricValue INSTANCE = new AttestationMetricValue();
    public static final String KEYSTORE_SOFTWARE = "software";
    public static final String KEYSTORE_STRONGBOX = "strongbox";
    public static final String KEYSTORE_TEE = "tee";
    public static final String REASON_DIFFERENT_ID = "different_id";
    public static final String REASON_PROACTIVE = "proactive";
    public static final String STAGE_CHALLENGE = "challenge";
    public static final String STAGE_FINALIZE = "finalize";
    public static final String STAGE_KEY_GENERATION = "key_generation";
    public static final String STAGE_REGISTER_API = "register_api";
    public static final String VERSION_V1 = "v1";
    public static final String VERSION_V2 = "v2";
    public static final String VERSION_V2_SHADOW = "v2_shadow";

    private AttestationMetricValue() {
    }
}

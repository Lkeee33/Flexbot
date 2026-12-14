package com.amazon.mobile.attestation;

import com.amazon.rabbit.android.minerva.JourneyIdentitySnapshotProvider;
import kotlin.Metadata;

/* JADX INFO: compiled from: AttestationHttpInterceptor.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\f\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/amazon/mobile/attestation/HeaderName;", "", "<init>", "()V", "AMZ_ACCESS_TOKEN", "", "AMZN_ACCESS_TOKEN", JourneyIdentitySnapshotProvider.KEY_MARKETPLACE_ID, "AUTHORIZATION", "USER_AGENT", "CONTENT_DIGEST", "SIGNATURE", "SIGNATURE_V2", "SIGNATURE_INPUT", "SIGNATURE_INPUT_V2", "NONCE_PARAM", "CHALLENGE_PARAM", "AppAttestation-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class HeaderName {
    public static final String AMZN_ACCESS_TOKEN = "x-amzn-access-token";
    public static final String AMZ_ACCESS_TOKEN = "x-amz-access-token";
    public static final String AUTHORIZATION = "Authorization";
    public static final String CHALLENGE_PARAM = "challenge";
    public static final String CONTENT_DIGEST = "x-amzn-attest-content-digest";
    public static final HeaderName INSTANCE = new HeaderName();
    public static final String MARKETPLACE_ID = "x-amzn-marketplace-id";
    public static final String NONCE_PARAM = "nonce";
    public static final String SIGNATURE = "Signature";
    public static final String SIGNATURE_INPUT = "Signature-Input";
    public static final String SIGNATURE_INPUT_V2 = "Signature-Input-V2";
    public static final String SIGNATURE_V2 = "Signature-V2";
    public static final String USER_AGENT = "user-agent";

    private HeaderName() {
    }
}

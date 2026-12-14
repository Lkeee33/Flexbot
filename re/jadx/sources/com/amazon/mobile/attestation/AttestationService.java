package com.amazon.mobile.attestation;

import java.security.PublicKey;
import java.security.cert.Certificate;
import kotlin.Metadata;
import kotlin.Pair;

/* JADX INFO: compiled from: AttestationService.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&JG\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\u0004\u001a\u00020\u00052\u0010\u0010\t\u001a\f\u0012\u0006\b\u0001\u0012\u00020\u000b\u0018\u00010\n2\b\u0010\f\u001a\u0004\u0018\u00010\u00052\b\u0010\r\u001a\u0004\u0018\u00010\u000eH&¢\u0006\u0002\u0010\u000fJ\b\u0010\u0010\u001a\u00020\u0003H&JQ\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\u00052\u0006\u0010\u0015\u001a\u00020\u00052\u0006\u0010\u0016\u001a\u00020\u00032\u0006\u0010\u0017\u001a\u00020\u00052\u0010\u0010\t\u001a\f\u0012\u0006\b\u0001\u0012\u00020\u000b\u0018\u00010\n2\b\u0010\f\u001a\u0004\u0018\u00010\u0005H&¢\u0006\u0002\u0010\u0018J\u001f\u0010\u0019\u001a\u00020\u00032\u0010\u0010\t\u001a\f\u0012\u0006\b\u0001\u0012\u00020\u000b\u0018\u00010\nH&¢\u0006\u0002\u0010\u001a¨\u0006\u001bÀ\u0006\u0003"}, d2 = {"Lcom/amazon/mobile/attestation/AttestationService;", "", "getChallenge", "", "id", "", "register", "Lkotlin/Pair;", "", "keyAttestation", "", "Ljava/security/cert/Certificate;", "playIntegrityToken", "publicKey", "Ljava/security/PublicKey;", "(Ljava/lang/String;[Ljava/security/cert/Certificate;Ljava/lang/String;Ljava/security/PublicKey;)Lkotlin/Pair;", "getChallengeV2", "registerV2", "Lcom/amazon/mobile/attestation/KeyInfo;", "deviceId", "appInstanceId", "appVersion", "challenge", "appId", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;[BLjava/lang/String;[Ljava/security/cert/Certificate;Ljava/lang/String;)Lcom/amazon/mobile/attestation/KeyInfo;", "generatePartialRequestHash", "([Ljava/security/cert/Certificate;)[B", "AppAttestation-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface AttestationService {
    byte[] generatePartialRequestHash(Certificate[] keyAttestation);

    byte[] getChallenge(String id);

    byte[] getChallengeV2();

    Pair<String, Long> register(String id, Certificate[] keyAttestation, String playIntegrityToken, PublicKey publicKey);

    KeyInfo registerV2(String deviceId, String appInstanceId, String appVersion, byte[] challenge, String appId, Certificate[] keyAttestation, String playIntegrityToken);
}

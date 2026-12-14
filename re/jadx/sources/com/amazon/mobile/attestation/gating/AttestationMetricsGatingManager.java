package com.amazon.mobile.attestation.gating;

import kotlin.Metadata;

/* JADX INFO: compiled from: AttestationWeblabs.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\bf\u0018\u0000 \u00062\u00020\u0001:\u0001\u0006R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0002\u0010\u0004R\u0012\u0010\u0005\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0004¨\u0006\u0007À\u0006\u0003"}, d2 = {"Lcom/amazon/mobile/attestation/gating/AttestationMetricsGatingManager;", "", "isRegistrationMetricsEnabled", "", "()Z", "isSigningMetricsEnabled", "Companion", "AppAttestation-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface AttestationMetricsGatingManager {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = Companion.$$INSTANCE;
    public static final AttestationMetricsGatingManager ENABLED = new AttestationMetricsGatingManager() { // from class: com.amazon.mobile.attestation.gating.AttestationMetricsGatingManager$Companion$ENABLED$1
        private final boolean isRegistrationMetricsEnabled = true;
        private final boolean isSigningMetricsEnabled = true;

        @Override // com.amazon.mobile.attestation.gating.AttestationMetricsGatingManager
        /* JADX INFO: renamed from: isRegistrationMetricsEnabled, reason: from getter */
        public boolean getIsRegistrationMetricsEnabled() {
            return this.isRegistrationMetricsEnabled;
        }

        @Override // com.amazon.mobile.attestation.gating.AttestationMetricsGatingManager
        /* JADX INFO: renamed from: isSigningMetricsEnabled, reason: from getter */
        public boolean getIsSigningMetricsEnabled() {
            return this.isSigningMetricsEnabled;
        }
    };

    /* JADX INFO: compiled from: AttestationWeblabs.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0013\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\u0002\n\u0000¨\u0006\u0001¨\u0006\u0006"}, d2 = {"Lcom/amazon/mobile/attestation/gating/AttestationMetricsGatingManager$Companion;", "", "<init>", "()V", "ENABLED", "Lcom/amazon/mobile/attestation/gating/AttestationMetricsGatingManager;", "AppAttestation-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();

        private Companion() {
        }
    }

    /* JADX INFO: renamed from: isRegistrationMetricsEnabled */
    boolean getIsRegistrationMetricsEnabled();

    /* JADX INFO: renamed from: isSigningMetricsEnabled */
    boolean getIsSigningMetricsEnabled();
}

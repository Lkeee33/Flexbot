package com.amazon.mobile.attestation.gating;

import kotlin.Metadata;

/* JADX INFO: compiled from: AttestationWeblabs.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bf\u0018\u0000 \u00052\u00020\u0001:\u0001\u0005R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0002\u0010\u0004¨\u0006\u0006À\u0006\u0003"}, d2 = {"Lcom/amazon/mobile/attestation/gating/AttestationLoggingGatingManager;", "", "isVerboseLoggingEnabled", "", "()Z", "Companion", "AppAttestation-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface AttestationLoggingGatingManager {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = Companion.$$INSTANCE;
    public static final AttestationLoggingGatingManager ENABLED = new AttestationLoggingGatingManager() { // from class: com.amazon.mobile.attestation.gating.AttestationLoggingGatingManager$Companion$ENABLED$1
        private final boolean isVerboseLoggingEnabled = true;

        @Override // com.amazon.mobile.attestation.gating.AttestationLoggingGatingManager
        /* JADX INFO: renamed from: isVerboseLoggingEnabled, reason: from getter */
        public boolean getIsVerboseLoggingEnabled() {
            return this.isVerboseLoggingEnabled;
        }
    };

    /* JADX INFO: compiled from: AttestationWeblabs.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0013\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\u0002\n\u0000¨\u0006\u0001¨\u0006\u0006"}, d2 = {"Lcom/amazon/mobile/attestation/gating/AttestationLoggingGatingManager$Companion;", "", "<init>", "()V", "ENABLED", "Lcom/amazon/mobile/attestation/gating/AttestationLoggingGatingManager;", "AppAttestation-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();

        private Companion() {
        }
    }

    /* JADX INFO: renamed from: isVerboseLoggingEnabled */
    boolean getIsVerboseLoggingEnabled();
}

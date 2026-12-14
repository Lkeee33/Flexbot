package com.amazon.maps.engagement.security;

import com.amazon.maps.engagement.data.preferences.Scope;
import com.amazon.mobile.attestation.AttestationMetricValue;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: EncryptionKeyAPI.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b`\u0018\u00002\u00020\u0001:\u0001\u0013J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0005H&J\n\u0010\u0006\u001a\u0004\u0018\u00010\u0007H&J\b\u0010\b\u001a\u00020\u0005H&J\u0010\u0010\t\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u0007H&J\u0010\u0010\u000b\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u0007H&J\b\u0010\r\u001a\u00020\u0003H&J\b\u0010\u000e\u001a\u00020\u000fH&J\b\u0010\u0010\u001a\u00020\u0011H\u0016J\b\u0010\u0012\u001a\u00020\u0003H\u0016¨\u0006\u0014À\u0006\u0003"}, d2 = {"Lcom/amazon/maps/engagement/security/EncryptionKeyAPI;", "", "initialize", "", "isKeyAvailable", "", "getKey", "", "refreshKey", "isBackupStorageKeyValid", "backupStorageKeyCandidate", "updateBackupStorageKey", "backupStorageKey", AttestationMetricValue.FLOW_RESET, "getStrategy", "Lcom/amazon/maps/engagement/security/EncryptionKeyAPI$RetrievalStrategy;", "getScope", "Lcom/amazon/maps/engagement/data/preferences/Scope;", "clear", "RetrievalStrategy", "MapsEngagementAndroidSDK_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface EncryptionKeyAPI {

    /* JADX INFO: compiled from: EncryptionKeyAPI.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class DefaultImpls {
        @Deprecated
        public static void clear(EncryptionKeyAPI encryptionKeyAPI) {
            EncryptionKeyAPI.super.clear();
        }

        @Deprecated
        public static Scope getScope(EncryptionKeyAPI encryptionKeyAPI) {
            return EncryptionKeyAPI.super.getScope();
        }
    }

    /* JADX INFO: compiled from: EncryptionKeyAPI.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004¨\u0006\u0005"}, d2 = {"Lcom/amazon/maps/engagement/security/EncryptionKeyAPI$RetrievalStrategy;", "", "<init>", "(Ljava/lang/String;I)V", "ANDROID_KEYSTORE", "MapsEngagementAndroidSDK_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public enum RetrievalStrategy {
        ANDROID_KEYSTORE;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        public static EnumEntries<RetrievalStrategy> getEntries() {
            return $ENTRIES;
        }
    }

    default void clear() {
        reset();
    }

    String getKey();

    default Scope getScope() {
        return Scope.TRANSPORTER;
    }

    RetrievalStrategy getStrategy();

    void initialize();

    boolean isBackupStorageKeyValid(String backupStorageKeyCandidate);

    boolean isKeyAvailable();

    boolean refreshKey();

    void reset();

    boolean updateBackupStorageKey(String backupStorageKey);
}

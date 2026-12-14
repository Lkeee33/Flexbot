package com.amazon.bivis.middleware.ble;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: ReservedMessageType.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0013\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015¨\u0006\u0016"}, d2 = {"Lcom/amazon/bivis/middleware/ble/ReservedMessageType;", "", "value", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getValue", "()Ljava/lang/String;", "DEVICE_CERTIFICATE_CHAIN", "DEVICE_CERTIFICATE", "DEVICE_NO_CERTIFICATE", "SESSION_KEY", "DEVICE_USE_SCANNED_PUBLIC_KEY", "PROVISIONING_CERTIFICATE", "PROVISIONING_KEY", "ALEXA_DEVICE_METADATA_REQUEST", "ALEXA_DEVICE_METADATA", "ALEXA_IDENTITY", "CSR_METADATA_REQUEST", "CSR_METADATA", "DSN_METADATA_REQUEST", "DSN_METADATA", "BivisAndroidMiddleware_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public enum ReservedMessageType {
    DEVICE_CERTIFICATE_CHAIN("_DEV_CERT_CHAIN"),
    DEVICE_CERTIFICATE("_DEV_CERT"),
    DEVICE_NO_CERTIFICATE("_DEV_NO_CERT"),
    SESSION_KEY("_SESS_KEY"),
    DEVICE_USE_SCANNED_PUBLIC_KEY("_DEV_SCANNED_KEY"),
    PROVISIONING_CERTIFICATE("_PROVISION_C"),
    PROVISIONING_KEY("_PROVISION_K"),
    ALEXA_DEVICE_METADATA_REQUEST("_ALEXA_MDR"),
    ALEXA_DEVICE_METADATA("_ALEXA_MD"),
    ALEXA_IDENTITY("_ALEXA_ID"),
    CSR_METADATA_REQUEST("_CSR_MDR"),
    CSR_METADATA("_CSR_MD"),
    DSN_METADATA_REQUEST("_DSN_MDR"),
    DSN_METADATA("_DSN_MD");

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
    private final String value;

    ReservedMessageType(String str) {
        this.value = str;
    }

    public static EnumEntries<ReservedMessageType> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }
}

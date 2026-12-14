package com.scandit.datacapture.id.data;

import com.scandit.datacapture.internal.sdk.annotations.DjinniGenerated;

/* JADX INFO: loaded from: classes19.dex */
@DjinniGenerated
public enum RejectionReason {
    NOT_ACCEPTED_DOCUMENT_TYPE,
    INVALID_FORMAT,
    DOCUMENT_VOIDED,
    TIMEOUT,
    SINGLE_IMAGE_NOT_RECOGNIZED,
    DOCUMENT_EXPIRED,
    DOCUMENT_EXPIRES_SOON,
    NOT_REAL_ID_COMPLIANT,
    HOLDER_UNDERAGE,
    FORGED_AAMVA_BARCODE,
    INCONSISTENT_DATA,
    BLUETOOTH_COMMUNICATION_ERROR,
    BLUETOOTH_UNAVAILABLE
}

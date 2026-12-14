package com.withpersona.sdk2.inquiry.nfc.impl;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: NfcReaderViewModel.kt */
/* JADX INFO: loaded from: classes19.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\r\u001a\u00020\u0003H\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\u000e"}, d2 = {"Lcom/withpersona/sdk2/inquiry/nfc/impl/NfcScanProgress;", "", "key", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getKey", "()Ljava/lang/String;", "NFC_STEP_READING_STARTED", "NFC_STEP_CHIP_AUTHENTICATION_PASSED", "NFC_STEP_DG1_PASSED", "NFC_STEP_DG2_PASSED", "NFC_STEP_SOD_PASSED", "toString", "nfc-impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public enum NfcScanProgress {
    NFC_STEP_READING_STARTED("nfc_step_reading_started"),
    NFC_STEP_CHIP_AUTHENTICATION_PASSED("nfc_step_chip_authentication_passed"),
    NFC_STEP_DG1_PASSED("nfc_step_dg1_passed"),
    NFC_STEP_DG2_PASSED("nfc_step_dg2_passed"),
    NFC_STEP_SOD_PASSED("nfc_step_sod_passed");

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
    private final String key;

    NfcScanProgress(String str) {
        this.key = str;
    }

    public static EnumEntries<NfcScanProgress> getEntries() {
        return $ENTRIES;
    }

    public final String getKey() {
        return this.key;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.key;
    }
}

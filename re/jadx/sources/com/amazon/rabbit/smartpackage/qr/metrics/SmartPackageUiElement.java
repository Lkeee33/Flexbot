package com.amazon.rabbit.smartpackage.qr.metrics;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: SmartPackageUiElement.kt */
/* JADX INFO: loaded from: classes17.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\b\u0080\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, d2 = {"Lcom/amazon/rabbit/smartpackage/qr/metrics/SmartPackageUiElement;", "", "value", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getValue", "()Ljava/lang/String;", "GET_QR_CODE", "IVE_SCANNED", "VIEW_INSTRUCTIONS", "NEXT_QR_BUTTON", "PREVIOUS_QR_BUTTON", "RabbitAndroidSmartPackage_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public enum SmartPackageUiElement {
    GET_QR_CODE("psp_get_qr_code"),
    IVE_SCANNED("psp_ive_scanned"),
    VIEW_INSTRUCTIONS("psp_view_instructions"),
    NEXT_QR_BUTTON("psp_next_qr_button"),
    PREVIOUS_QR_BUTTON("psp_previous_qr_button");

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
    private final String value;

    SmartPackageUiElement(String str) {
        this.value = str;
    }

    public static EnumEntries<SmartPackageUiElement> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }
}

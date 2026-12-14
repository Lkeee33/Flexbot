package com.amazon.rabbit.android.compliance.invaliddocument;

import com.amazon.rabbit.android.compliance.R;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: InvalidDocumentBRIC.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\n\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u001d\b\u0002\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\bj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, d2 = {"Lcom/amazon/rabbit/android/compliance/invaliddocument/InvalidDocumentCode;", "", "title", "", "details", "<init>", "(Ljava/lang/String;III)V", "getTitle", "()I", "getDetails", "DRIVERS_LICENSE_EXPIRED", "DRIVERS_LICENSE_NUMBER_MISMATCH", "MED_CARD_EXPIRED", "RabbitDriverDocumentVerification-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public enum InvalidDocumentCode {
    DRIVERS_LICENSE_EXPIRED(R.string.doc_compliance_invalid_document_dl, R.string.doc_compliance_invalid_document_dl_expired),
    DRIVERS_LICENSE_NUMBER_MISMATCH(R.string.doc_compliance_invalid_document_dl, R.string.doc_compliance_invalid_document_dl_number_mismatch),
    MED_CARD_EXPIRED(R.string.doc_compliance_invalid_document_med_card, R.string.doc_compliance_invalid_document_med_card_expired);

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
    private final int details;
    private final int title;

    InvalidDocumentCode(int i2, int i3) {
        this.title = i2;
        this.details = i3;
    }

    public static EnumEntries<InvalidDocumentCode> getEntries() {
        return $ENTRIES;
    }

    public final int getDetails() {
        return this.details;
    }

    public final int getTitle() {
        return this.title;
    }
}

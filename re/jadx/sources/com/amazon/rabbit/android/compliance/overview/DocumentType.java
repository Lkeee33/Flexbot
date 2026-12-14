package com.amazon.rabbit.android.compliance.overview;

import androidx.annotation.StringRes;
import com.amazon.rabbit.android.compliance.R;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: OverviewBRIC.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\u0015\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001BY\b\u0002\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0007\u001a\u00020\u0003\u0012\b\b\u0001\u0010\b\u001a\u00020\u0003\u0012\b\b\u0001\u0010\t\u001a\u00020\u0003\u0012\b\b\u0001\u0010\n\u001a\u00020\u0003¢\u0006\u0004\b\u000b\u0010\fR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000eR\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000eR\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u000eR\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u000ej\u0002\b\u0016j\u0002\b\u0017¨\u0006\u0018"}, d2 = {"Lcom/amazon/rabbit/android/compliance/overview/DocumentType;", "", "title", "", "firstInstruction", "secondInstruction", "thirdInstruction", "fourthInstruction", "fifthInstruction", "continueButton", "platformHelpTitle", "<init>", "(Ljava/lang/String;IIIIIIIII)V", "getTitle", "()I", "getFirstInstruction", "getSecondInstruction", "getThirdInstruction", "getFourthInstruction", "getFifthInstruction", "getContinueButton", "getPlatformHelpTitle", "US_DRIVERS_LICENSE", "US_DOT_MEDICAL_CARD", "RabbitDriverDocumentVerification-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public enum DocumentType {
    US_DRIVERS_LICENSE(R.string.doc_compliance_dl_overview_title, R.string.doc_compliance_dl_overview_first_instruction, R.string.doc_compliance_dl_overview_second_instruction, R.string.doc_compliance_dl_overview_third_instruction, R.string.doc_compliance_dl_overview_fourth_instruction, R.string.doc_compliance_dl_overview_fifth_instruction, R.string.doc_compliance_dl_overview_continue, R.string.doc_compliance_license_help_title),
    US_DOT_MEDICAL_CARD(R.string.doc_compliance_medcard_overview_title, R.string.doc_compliance_medcard_overview_first_instruction, R.string.doc_compliance_medcard_overview_second_instruction, R.string.doc_compliance_medcard_overview_third_instruction, R.string.doc_compliance_medcard_overview_fourth_instruction, R.string.doc_compliance_medcard_overview_fifth_instruction, R.string.doc_compliance_medcard_overview_continue, R.string.doc_compliance_medcard_help_title);

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
    private final int continueButton;
    private final int fifthInstruction;
    private final int firstInstruction;
    private final int fourthInstruction;
    private final int platformHelpTitle;
    private final int secondInstruction;
    private final int thirdInstruction;
    private final int title;

    DocumentType(@StringRes int i2, @StringRes int i3, @StringRes int i4, @StringRes int i5, @StringRes int i6, @StringRes int i7, int i8, int i9) {
        this.title = i2;
        this.firstInstruction = i3;
        this.secondInstruction = i4;
        this.thirdInstruction = i5;
        this.fourthInstruction = i6;
        this.fifthInstruction = i7;
        this.continueButton = i8;
        this.platformHelpTitle = i9;
    }

    public static EnumEntries<DocumentType> getEntries() {
        return $ENTRIES;
    }

    public final int getContinueButton() {
        return this.continueButton;
    }

    public final int getFifthInstruction() {
        return this.fifthInstruction;
    }

    public final int getFirstInstruction() {
        return this.firstInstruction;
    }

    public final int getFourthInstruction() {
        return this.fourthInstruction;
    }

    public final int getPlatformHelpTitle() {
        return this.platformHelpTitle;
    }

    public final int getSecondInstruction() {
        return this.secondInstruction;
    }

    public final int getThirdInstruction() {
        return this.thirdInstruction;
    }

    public final int getTitle() {
        return this.title;
    }
}

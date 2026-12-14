package com.amazon.rabbit.android.amxl.onroad.unifieddeliveryservices.wasteservices.util.wasteform.constants;

import com.amazon.accesspointdx.common.constants.MetricsConstants;
import com.amazon.rabbit.android.amxl.onroad.R;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: WasteFormSectionIdentifier.kt */
/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\u0010\b\u0080\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B!\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\tj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012¨\u0006\u0013"}, d2 = {"Lcom/amazon/rabbit/android/amxl/onroad/unifieddeliveryservices/wasteservices/util/wasteform/constants/WasteFormSectionIdentifier;", "", "questionPrefix", "", "sectionName", MetricsConstants.DESCRIPTION, "<init>", "(Ljava/lang/String;IIII)V", "getQuestionPrefix", "()I", "getSectionName", "getDescription", "WASTE_FORM_SECTION_A", "WASTE_FORM_SECTION_B", "WASTE_FORM_SECTION_C", "WASTE_FORM_SECTION_D", "CANCELLATION_FORM_SECTION_WASTE", "CANCELLATION_FORM_SECTION_TRANSFEREE", "CANCELLATION_FORM_SECTION_TRANSFEROR", "RabbitAMXLOnroad-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public enum WasteFormSectionIdentifier {
    WASTE_FORM_SECTION_A(R.string.e_waste_section_cancellation_question_prefix, R.string.e_waste_section_a, R.string.e_waste_section_a_description),
    WASTE_FORM_SECTION_B(R.string.e_waste_section_b_question_prefix, R.string.e_waste_section_b, R.string.e_waste_section_b_description),
    WASTE_FORM_SECTION_C(R.string.e_waste_section_c_question_prefix, R.string.e_waste_section_c, R.string.e_waste_section_c_description),
    WASTE_FORM_SECTION_D(R.string.e_waste_section_d_question_prefix, R.string.e_waste_section_d, R.string.e_waste_section_d_description),
    CANCELLATION_FORM_SECTION_WASTE(R.string.e_waste_section_cancellation_question_prefix, R.string.e_waste_section_cancellation_waste, R.string.e_waste_section_cancellation_waste_description),
    CANCELLATION_FORM_SECTION_TRANSFEREE(R.string.e_waste_section_cancellation_question_prefix, R.string.e_waste_section_cancellation_transferee, R.string.e_waste_section_cancellation_transferee_description),
    CANCELLATION_FORM_SECTION_TRANSFEROR(R.string.e_waste_section_cancellation_question_prefix, R.string.e_waste_section_cancellation_transferor, R.string.e_waste_section_cancellation_transferor_description);

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
    private final int description;
    private final int questionPrefix;
    private final int sectionName;

    WasteFormSectionIdentifier(int i2, int i3, int i4) {
        this.questionPrefix = i2;
        this.sectionName = i3;
        this.description = i4;
    }

    public static EnumEntries<WasteFormSectionIdentifier> getEntries() {
        return $ENTRIES;
    }

    public final int getDescription() {
        return this.description;
    }

    public final int getQuestionPrefix() {
        return this.questionPrefix;
    }

    public final int getSectionName() {
        return this.sectionName;
    }
}

package com.amazon.rabbit.android.amxl.onroad.unifieddeliveryservices.wasteservices.util.wasteform.constants;

import com.amazon.accesspointdx.common.constants.MetricsConstants;
import com.amazon.rabbit.android.amxl.onroad.R;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: WasteFormHeaderIdentifier.kt */
/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\u000f\b\u0080\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B!\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\tj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011¨\u0006\u0012"}, d2 = {"Lcom/amazon/rabbit/android/amxl/onroad/unifieddeliveryservices/wasteservices/util/wasteform/constants/WasteFormHeaderIdentifier;", "", "header", "", MetricsConstants.DESCRIPTION, "progressText", "<init>", "(Ljava/lang/String;IIII)V", "getHeader", "()I", "getDescription", "getProgressText", "CANCELLATION_DA", "CANCELLATION_CUSTOMER", "CANCELLATION_SUMMARY", "GENERAL_DA", "GENERAL_CUSTOMER", "GENERAL_SUMMARY", "RabbitAMXLOnroad-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public enum WasteFormHeaderIdentifier {
    CANCELLATION_DA(R.string.e_waste_form_header_cancellation, R.string.e_waste_form_header_description, R.string.e_waste_form_header_progress_driver),
    CANCELLATION_CUSTOMER(R.string.e_waste_form_header_cancellation, R.string.e_waste_form_header_description, R.string.e_waste_form_header_progress_customer),
    CANCELLATION_SUMMARY(R.string.e_waste_form_header_cancellation, R.string.e_waste_form_header_description, R.string.e_waste_form_header_progress_summary),
    GENERAL_DA(R.string.e_waste_form_header_driver_review, R.string.e_waste_form_header_description, R.string.e_waste_form_header_progress_driver),
    GENERAL_CUSTOMER(R.string.e_waste_form_header_customer_review, R.string.e_waste_form_header_description, R.string.e_waste_form_header_progress_customer),
    GENERAL_SUMMARY(R.string.e_waste_form_header_summary_review, R.string.e_waste_form_header_description, R.string.e_waste_form_header_progress_summary);

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
    private final int description;
    private final int header;
    private final int progressText;

    WasteFormHeaderIdentifier(int i2, int i3, int i4) {
        this.header = i2;
        this.description = i3;
        this.progressText = i4;
    }

    public static EnumEntries<WasteFormHeaderIdentifier> getEntries() {
        return $ENTRIES;
    }

    public final int getDescription() {
        return this.description;
    }

    public final int getHeader() {
        return this.header;
    }

    public final int getProgressText() {
        return this.progressText;
    }
}

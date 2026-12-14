package com.amazon.rabbit.android.amxl.onroad.unifieddeliveryservices.wasteservices.util.wasteform.constants;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: WasteFormSectionIdentifier.kt */
/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0080\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0006\u0010\n\u001a\u00020\tJ\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0010\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\u0011\u001a\u00020\u0012HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u000e\u0010\b\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lcom/amazon/rabbit/android/amxl/onroad/unifieddeliveryservices/wasteservices/util/wasteform/constants/WasteFormSectionQuestionIdentifier;", "", "sectionIdentifier", "Lcom/amazon/rabbit/android/amxl/onroad/unifieddeliveryservices/wasteservices/util/wasteform/constants/WasteFormSectionIdentifier;", "<init>", "(Lcom/amazon/rabbit/android/amxl/onroad/unifieddeliveryservices/wasteservices/util/wasteform/constants/WasteFormSectionIdentifier;)V", "getSectionIdentifier", "()Lcom/amazon/rabbit/android/amxl/onroad/unifieddeliveryservices/wasteservices/util/wasteform/constants/WasteFormSectionIdentifier;", "questionNumber", "", "getQuestionNumber", "component1", "copy", "equals", "", "other", "hashCode", "toString", "", "RabbitAMXLOnroad-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class WasteFormSectionQuestionIdentifier {
    private int questionNumber;
    private final WasteFormSectionIdentifier sectionIdentifier;

    public WasteFormSectionQuestionIdentifier(WasteFormSectionIdentifier sectionIdentifier) {
        Intrinsics.checkNotNullParameter(sectionIdentifier, "sectionIdentifier");
        this.sectionIdentifier = sectionIdentifier;
        this.questionNumber = 1;
    }

    public static /* synthetic */ WasteFormSectionQuestionIdentifier copy$default(WasteFormSectionQuestionIdentifier wasteFormSectionQuestionIdentifier, WasteFormSectionIdentifier wasteFormSectionIdentifier, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            wasteFormSectionIdentifier = wasteFormSectionQuestionIdentifier.sectionIdentifier;
        }
        return wasteFormSectionQuestionIdentifier.copy(wasteFormSectionIdentifier);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final WasteFormSectionIdentifier getSectionIdentifier() {
        return this.sectionIdentifier;
    }

    public final WasteFormSectionQuestionIdentifier copy(WasteFormSectionIdentifier sectionIdentifier) {
        Intrinsics.checkNotNullParameter(sectionIdentifier, "sectionIdentifier");
        return new WasteFormSectionQuestionIdentifier(sectionIdentifier);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof WasteFormSectionQuestionIdentifier) && this.sectionIdentifier == ((WasteFormSectionQuestionIdentifier) other).sectionIdentifier;
    }

    public final int getQuestionNumber() {
        int i2 = this.questionNumber;
        this.questionNumber = i2 + 1;
        return i2;
    }

    public final WasteFormSectionIdentifier getSectionIdentifier() {
        return this.sectionIdentifier;
    }

    public int hashCode() {
        return this.sectionIdentifier.hashCode();
    }

    public String toString() {
        return "WasteFormSectionQuestionIdentifier(sectionIdentifier=" + this.sectionIdentifier + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}

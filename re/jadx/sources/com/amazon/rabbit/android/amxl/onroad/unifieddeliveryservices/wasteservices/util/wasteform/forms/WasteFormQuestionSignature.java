package com.amazon.rabbit.android.amxl.onroad.unifieddeliveryservices.wasteservices.util.wasteform.forms;

import androidx.appcompat.app.AppCompatDelegateImpl$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.amxl.onroad.unifieddeliveryservices.wasteservices.util.wasteform.constants.WasteFormQuestion;
import com.amazon.rabbit.android.amxl.onroad.unifieddeliveryservices.wasteservices.util.wasteform.constants.WasteFormSectionQuestionIdentifier;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: WasteFormQuestionData.kt */
/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0080\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0007HÆ\u0003J)\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0014\u0010\u0014\u001a\u00020\u00072\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016HÖ\u0083\u0004J\n\u0010\u0017\u001a\u00020\u0018HÖ\u0081\u0004J\n\u0010\u0019\u001a\u00020\u001aHÖ\u0081\u0004R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0016\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0014\u0010\u0006\u001a\u00020\u0007X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001b"}, d2 = {"Lcom/amazon/rabbit/android/amxl/onroad/unifieddeliveryservices/wasteservices/util/wasteform/forms/WasteFormQuestionSignature;", "Lcom/amazon/rabbit/android/amxl/onroad/unifieddeliveryservices/wasteservices/util/wasteform/forms/WasteFormQuestionData;", "question", "Lcom/amazon/rabbit/android/amxl/onroad/unifieddeliveryservices/wasteservices/util/wasteform/constants/WasteFormQuestion;", "sectionQuestionIdentifier", "Lcom/amazon/rabbit/android/amxl/onroad/unifieddeliveryservices/wasteservices/util/wasteform/constants/WasteFormSectionQuestionIdentifier;", "required", "", "<init>", "(Lcom/amazon/rabbit/android/amxl/onroad/unifieddeliveryservices/wasteservices/util/wasteform/constants/WasteFormQuestion;Lcom/amazon/rabbit/android/amxl/onroad/unifieddeliveryservices/wasteservices/util/wasteform/constants/WasteFormSectionQuestionIdentifier;Z)V", "getQuestion", "()Lcom/amazon/rabbit/android/amxl/onroad/unifieddeliveryservices/wasteservices/util/wasteform/constants/WasteFormQuestion;", "getSectionQuestionIdentifier", "()Lcom/amazon/rabbit/android/amxl/onroad/unifieddeliveryservices/wasteservices/util/wasteform/constants/WasteFormSectionQuestionIdentifier;", "getRequired", "()Z", "component1", "component2", "component3", "copy", "equals", "other", "", "hashCode", "", "toString", "", "RabbitAMXLOnroad-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class WasteFormQuestionSignature extends WasteFormQuestionData {
    private final WasteFormQuestion question;
    private final boolean required;
    private final WasteFormSectionQuestionIdentifier sectionQuestionIdentifier;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WasteFormQuestionSignature(WasteFormQuestion question, WasteFormSectionQuestionIdentifier wasteFormSectionQuestionIdentifier, boolean z2) {
        super(null);
        Intrinsics.checkNotNullParameter(question, "question");
        this.question = question;
        this.sectionQuestionIdentifier = wasteFormSectionQuestionIdentifier;
        this.required = z2;
    }

    public /* synthetic */ WasteFormQuestionSignature(WasteFormQuestion wasteFormQuestion, WasteFormSectionQuestionIdentifier wasteFormSectionQuestionIdentifier, boolean z2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(wasteFormQuestion, (i2 & 2) != 0 ? null : wasteFormSectionQuestionIdentifier, (i2 & 4) != 0 ? true : z2);
    }

    public static /* synthetic */ WasteFormQuestionSignature copy$default(WasteFormQuestionSignature wasteFormQuestionSignature, WasteFormQuestion wasteFormQuestion, WasteFormSectionQuestionIdentifier wasteFormSectionQuestionIdentifier, boolean z2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            wasteFormQuestion = wasteFormQuestionSignature.question;
        }
        if ((i2 & 2) != 0) {
            wasteFormSectionQuestionIdentifier = wasteFormQuestionSignature.sectionQuestionIdentifier;
        }
        if ((i2 & 4) != 0) {
            z2 = wasteFormQuestionSignature.required;
        }
        return wasteFormQuestionSignature.copy(wasteFormQuestion, wasteFormSectionQuestionIdentifier, z2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final WasteFormQuestion getQuestion() {
        return this.question;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final WasteFormSectionQuestionIdentifier getSectionQuestionIdentifier() {
        return this.sectionQuestionIdentifier;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getRequired() {
        return this.required;
    }

    public final WasteFormQuestionSignature copy(WasteFormQuestion question, WasteFormSectionQuestionIdentifier sectionQuestionIdentifier, boolean required) {
        Intrinsics.checkNotNullParameter(question, "question");
        return new WasteFormQuestionSignature(question, sectionQuestionIdentifier, required);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof WasteFormQuestionSignature)) {
            return false;
        }
        WasteFormQuestionSignature wasteFormQuestionSignature = (WasteFormQuestionSignature) other;
        return this.question == wasteFormQuestionSignature.question && Intrinsics.areEqual(this.sectionQuestionIdentifier, wasteFormQuestionSignature.sectionQuestionIdentifier) && this.required == wasteFormQuestionSignature.required;
    }

    @Override // com.amazon.rabbit.android.amxl.onroad.unifieddeliveryservices.wasteservices.util.wasteform.forms.WasteFormQuestionData
    public WasteFormQuestion getQuestion() {
        return this.question;
    }

    @Override // com.amazon.rabbit.android.amxl.onroad.unifieddeliveryservices.wasteservices.util.wasteform.forms.WasteFormQuestionData
    public boolean getRequired() {
        return this.required;
    }

    @Override // com.amazon.rabbit.android.amxl.onroad.unifieddeliveryservices.wasteservices.util.wasteform.forms.WasteFormQuestionData
    public WasteFormSectionQuestionIdentifier getSectionQuestionIdentifier() {
        return this.sectionQuestionIdentifier;
    }

    public int hashCode() {
        int iHashCode = this.question.hashCode() * 31;
        WasteFormSectionQuestionIdentifier wasteFormSectionQuestionIdentifier = this.sectionQuestionIdentifier;
        return Boolean.hashCode(this.required) + ((iHashCode + (wasteFormSectionQuestionIdentifier == null ? 0 : wasteFormSectionQuestionIdentifier.hashCode())) * 31);
    }

    public String toString() {
        WasteFormQuestion wasteFormQuestion = this.question;
        WasteFormSectionQuestionIdentifier wasteFormSectionQuestionIdentifier = this.sectionQuestionIdentifier;
        boolean z2 = this.required;
        StringBuilder sb = new StringBuilder("WasteFormQuestionSignature(question=");
        sb.append(wasteFormQuestion);
        sb.append(", sectionQuestionIdentifier=");
        sb.append(wasteFormSectionQuestionIdentifier);
        sb.append(", required=");
        return AppCompatDelegateImpl$$ExternalSyntheticOutline0.m(sb, z2, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}

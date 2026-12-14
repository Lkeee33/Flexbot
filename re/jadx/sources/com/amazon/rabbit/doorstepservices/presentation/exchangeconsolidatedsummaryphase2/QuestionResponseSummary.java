package com.amazon.rabbit.doorstepservices.presentation.exchangeconsolidatedsummaryphase2;

import androidx.appcompat.view.menu.CascadingMenuPopup$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.doorstepservices.presentation.exchangeconsolidatedsummary.Assessment;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ExchangeConsolidatedSummaryPhase2Contract.kt */
/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J)\u0010\r\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0014\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0011\u001a\u00020\u0012HÖ\u0081\u0004J\n\u0010\u0013\u001a\u00020\u0014HÖ\u0081\u0004R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\t¨\u0006\u0015"}, d2 = {"Lcom/amazon/rabbit/doorstepservices/presentation/exchangeconsolidatedsummaryphase2/QuestionResponseSummary;", "", "optionBased", "", "Lcom/amazon/rabbit/doorstepservices/presentation/exchangeconsolidatedsummary/Assessment;", "nonOptionBased", "<init>", "(Ljava/util/List;Ljava/util/List;)V", "getOptionBased", "()Ljava/util/List;", "getNonOptionBased", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "RabbitAndroidDoorStepServices_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class QuestionResponseSummary {
    private final List<Assessment> nonOptionBased;
    private final List<Assessment> optionBased;

    public QuestionResponseSummary(List<Assessment> optionBased, List<Assessment> nonOptionBased) {
        Intrinsics.checkNotNullParameter(optionBased, "optionBased");
        Intrinsics.checkNotNullParameter(nonOptionBased, "nonOptionBased");
        this.optionBased = optionBased;
        this.nonOptionBased = nonOptionBased;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ QuestionResponseSummary copy$default(QuestionResponseSummary questionResponseSummary, List list, List list2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            list = questionResponseSummary.optionBased;
        }
        if ((i2 & 2) != 0) {
            list2 = questionResponseSummary.nonOptionBased;
        }
        return questionResponseSummary.copy(list, list2);
    }

    public final List<Assessment> component1() {
        return this.optionBased;
    }

    public final List<Assessment> component2() {
        return this.nonOptionBased;
    }

    public final QuestionResponseSummary copy(List<Assessment> optionBased, List<Assessment> nonOptionBased) {
        Intrinsics.checkNotNullParameter(optionBased, "optionBased");
        Intrinsics.checkNotNullParameter(nonOptionBased, "nonOptionBased");
        return new QuestionResponseSummary(optionBased, nonOptionBased);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof QuestionResponseSummary)) {
            return false;
        }
        QuestionResponseSummary questionResponseSummary = (QuestionResponseSummary) other;
        return Intrinsics.areEqual(this.optionBased, questionResponseSummary.optionBased) && Intrinsics.areEqual(this.nonOptionBased, questionResponseSummary.nonOptionBased);
    }

    public final List<Assessment> getNonOptionBased() {
        return this.nonOptionBased;
    }

    public final List<Assessment> getOptionBased() {
        return this.optionBased;
    }

    public int hashCode() {
        return this.nonOptionBased.hashCode() + (this.optionBased.hashCode() * 31);
    }

    public String toString() {
        return CascadingMenuPopup$$ExternalSyntheticOutline0.m("QuestionResponseSummary(optionBased=", ", nonOptionBased=", CrashDetailKeys.CLOSED_PARENTHESIS, this.optionBased, this.nonOptionBased);
    }
}

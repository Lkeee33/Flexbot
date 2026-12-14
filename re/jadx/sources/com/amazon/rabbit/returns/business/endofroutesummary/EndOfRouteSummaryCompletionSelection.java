package com.amazon.rabbit.returns.business.endofroutesummary;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: EndOfRouteSummaryInteractor.kt */
/* JADX INFO: loaded from: classes17.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0002\b\tB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003R\u0012\u0010\u0004\u001a\u00020\u0005X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007\u0082\u0001\u0002\n\u000b¨\u0006\f"}, d2 = {"Lcom/amazon/rabbit/returns/business/endofroutesummary/EndOfRouteSummaryCompletionSelection;", "", "<init>", "()V", "stringValue", "", "getStringValue", "()Ljava/lang/String;", "ReturnNow", "ReturnLater", "Lcom/amazon/rabbit/returns/business/endofroutesummary/EndOfRouteSummaryCompletionSelection$ReturnLater;", "Lcom/amazon/rabbit/returns/business/endofroutesummary/EndOfRouteSummaryCompletionSelection$ReturnNow;", "RabbitReturns-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class EndOfRouteSummaryCompletionSelection {

    /* JADX INFO: compiled from: EndOfRouteSummaryInteractor.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0004\u001a\u00020\u00058VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/amazon/rabbit/returns/business/endofroutesummary/EndOfRouteSummaryCompletionSelection$ReturnLater;", "Lcom/amazon/rabbit/returns/business/endofroutesummary/EndOfRouteSummaryCompletionSelection;", "<init>", "()V", "stringValue", "", "getStringValue", "()Ljava/lang/String;", "RabbitReturns-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class ReturnLater extends EndOfRouteSummaryCompletionSelection {
        public static final ReturnLater INSTANCE = new ReturnLater();

        private ReturnLater() {
            super(null);
        }

        @Override // com.amazon.rabbit.returns.business.endofroutesummary.EndOfRouteSummaryCompletionSelection
        public String getStringValue() {
            return "LATER";
        }
    }

    /* JADX INFO: compiled from: EndOfRouteSummaryInteractor.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0004\u001a\u00020\u00058VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/amazon/rabbit/returns/business/endofroutesummary/EndOfRouteSummaryCompletionSelection$ReturnNow;", "Lcom/amazon/rabbit/returns/business/endofroutesummary/EndOfRouteSummaryCompletionSelection;", "<init>", "()V", "stringValue", "", "getStringValue", "()Ljava/lang/String;", "RabbitReturns-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class ReturnNow extends EndOfRouteSummaryCompletionSelection {
        public static final ReturnNow INSTANCE = new ReturnNow();

        private ReturnNow() {
            super(null);
        }

        @Override // com.amazon.rabbit.returns.business.endofroutesummary.EndOfRouteSummaryCompletionSelection
        public String getStringValue() {
            return "NOW";
        }
    }

    private EndOfRouteSummaryCompletionSelection() {
    }

    public /* synthetic */ EndOfRouteSummaryCompletionSelection(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public abstract String getStringValue();
}

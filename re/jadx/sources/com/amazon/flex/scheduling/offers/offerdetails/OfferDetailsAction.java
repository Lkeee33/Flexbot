package com.amazon.flex.scheduling.offers.offerdetails;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: OfferDetailsMetricsFactory.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000e\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010¨\u0006\u0011"}, d2 = {"Lcom/amazon/flex/scheduling/offers/offerdetails/OfferDetailsAction;", "", "value", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getValue", "()Ljava/lang/String;", "ACCEPT", "ACCEPT_REPLACEMENT", "ACCEPT_WORK_OFFER", "ACCEPT_WORK_ACKNOWLEDGEMENT_OFFER", "ACCEPT_AVAILABLE_NOW_OFFER", "CANCEL", "REJECT", "RECORD_OFFER_INTEREST", "WITHDRAW_OFFER_INTEREST", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public enum OfferDetailsAction {
    ACCEPT("accept"),
    ACCEPT_REPLACEMENT("acceptOfferReplacement"),
    ACCEPT_WORK_OFFER("acceptWorkOffer"),
    ACCEPT_WORK_ACKNOWLEDGEMENT_OFFER("acceptWorkAcknowledgementOffer"),
    ACCEPT_AVAILABLE_NOW_OFFER("acceptAvailableNowOffer"),
    CANCEL("cancel"),
    REJECT("reject"),
    RECORD_OFFER_INTEREST("recordOfferInterest"),
    WITHDRAW_OFFER_INTEREST("withdrawOfferInterest");

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
    private final String value;

    OfferDetailsAction(String str) {
        this.value = str;
    }

    public static EnumEntries<OfferDetailsAction> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }
}

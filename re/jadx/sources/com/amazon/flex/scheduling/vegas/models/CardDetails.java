package com.amazon.flex.scheduling.vegas.models;

import a.B$$ExternalSyntheticOutline0;
import a.c$$ExternalSyntheticOutline0;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.withpersona.sdk2.inquiry.network.dto.ui.components.Footer;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CardDetails.kt */
/* JADX INFO: loaded from: classes24.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\tHÆ\u0003J\t\u0010\u001b\u001a\u00020\u000bHÆ\u0003JC\u0010\u001c\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\b\b\u0002\u0010\n\u001a\u00020\u000bHÆ\u0001J\u0014\u0010\u001d\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010 \u001a\u00020!HÖ\u0081\u0004J\n\u0010\"\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016¨\u0006#"}, d2 = {"Lcom/amazon/flex/scheduling/vegas/models/CardDetails;", "", "cardId", "", "navigationTitle", "headerRows", "", "Lcom/amazon/flex/scheduling/vegas/models/CardDetailsRow;", "content", "Lcom/amazon/flex/scheduling/vegas/models/CardDetailsContent;", Footer.type, "Lcom/amazon/flex/scheduling/vegas/models/CardDetailsFooter;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lcom/amazon/flex/scheduling/vegas/models/CardDetailsContent;Lcom/amazon/flex/scheduling/vegas/models/CardDetailsFooter;)V", "getCardId", "()Ljava/lang/String;", "getNavigationTitle", "getHeaderRows", "()Ljava/util/List;", "getContent", "()Lcom/amazon/flex/scheduling/vegas/models/CardDetailsContent;", "getFooter", "()Lcom/amazon/flex/scheduling/vegas/models/CardDetailsFooter;", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class CardDetails {
    public static final int $stable = 8;
    private final String cardId;
    private final CardDetailsContent content;
    private final CardDetailsFooter footer;
    private final List<CardDetailsRow> headerRows;
    private final String navigationTitle;

    /* JADX WARN: Multi-variable type inference failed */
    public CardDetails(String cardId, String navigationTitle, List<? extends CardDetailsRow> headerRows, CardDetailsContent cardDetailsContent, CardDetailsFooter footer) {
        Intrinsics.checkNotNullParameter(cardId, "cardId");
        Intrinsics.checkNotNullParameter(navigationTitle, "navigationTitle");
        Intrinsics.checkNotNullParameter(headerRows, "headerRows");
        Intrinsics.checkNotNullParameter(footer, "footer");
        this.cardId = cardId;
        this.navigationTitle = navigationTitle;
        this.headerRows = headerRows;
        this.content = cardDetailsContent;
        this.footer = footer;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ CardDetails copy$default(CardDetails cardDetails, String str, String str2, List list, CardDetailsContent cardDetailsContent, CardDetailsFooter cardDetailsFooter, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = cardDetails.cardId;
        }
        if ((i2 & 2) != 0) {
            str2 = cardDetails.navigationTitle;
        }
        if ((i2 & 4) != 0) {
            list = cardDetails.headerRows;
        }
        if ((i2 & 8) != 0) {
            cardDetailsContent = cardDetails.content;
        }
        if ((i2 & 16) != 0) {
            cardDetailsFooter = cardDetails.footer;
        }
        CardDetailsFooter cardDetailsFooter2 = cardDetailsFooter;
        List list2 = list;
        return cardDetails.copy(str, str2, list2, cardDetailsContent, cardDetailsFooter2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getCardId() {
        return this.cardId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getNavigationTitle() {
        return this.navigationTitle;
    }

    public final List<CardDetailsRow> component3() {
        return this.headerRows;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final CardDetailsContent getContent() {
        return this.content;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final CardDetailsFooter getFooter() {
        return this.footer;
    }

    public final CardDetails copy(String cardId, String navigationTitle, List<? extends CardDetailsRow> headerRows, CardDetailsContent content, CardDetailsFooter footer) {
        Intrinsics.checkNotNullParameter(cardId, "cardId");
        Intrinsics.checkNotNullParameter(navigationTitle, "navigationTitle");
        Intrinsics.checkNotNullParameter(headerRows, "headerRows");
        Intrinsics.checkNotNullParameter(footer, "footer");
        return new CardDetails(cardId, navigationTitle, headerRows, content, footer);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CardDetails)) {
            return false;
        }
        CardDetails cardDetails = (CardDetails) other;
        return Intrinsics.areEqual(this.cardId, cardDetails.cardId) && Intrinsics.areEqual(this.navigationTitle, cardDetails.navigationTitle) && Intrinsics.areEqual(this.headerRows, cardDetails.headerRows) && Intrinsics.areEqual(this.content, cardDetails.content) && Intrinsics.areEqual(this.footer, cardDetails.footer);
    }

    public final String getCardId() {
        return this.cardId;
    }

    public final CardDetailsContent getContent() {
        return this.content;
    }

    public final CardDetailsFooter getFooter() {
        return this.footer;
    }

    public final List<CardDetailsRow> getHeaderRows() {
        return this.headerRows;
    }

    public final String getNavigationTitle() {
        return this.navigationTitle;
    }

    public int hashCode() {
        int iM = B$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(this.cardId.hashCode() * 31, 31, this.navigationTitle), 31, this.headerRows);
        CardDetailsContent cardDetailsContent = this.content;
        return this.footer.hashCode() + ((iM + (cardDetailsContent == null ? 0 : cardDetailsContent.hashCode())) * 31);
    }

    public String toString() {
        String str = this.cardId;
        String str2 = this.navigationTitle;
        List<CardDetailsRow> list = this.headerRows;
        CardDetailsContent cardDetailsContent = this.content;
        CardDetailsFooter cardDetailsFooter = this.footer;
        StringBuilder sbM = MetricSchema$$ExternalSyntheticOutline2.m("CardDetails(cardId=", str, ", navigationTitle=", str2, ", headerRows=");
        sbM.append(list);
        sbM.append(", content=");
        sbM.append(cardDetailsContent);
        sbM.append(", footer=");
        sbM.append(cardDetailsFooter);
        sbM.append(CrashDetailKeys.CLOSED_PARENTHESIS);
        return sbM.toString();
    }
}

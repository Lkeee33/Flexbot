package com.amazon.flex.scheduling.vegas.models;

import com.amazon.flex.scheduling.vegas.presentation.models.VegasRow;
import kotlin.Metadata;

/* JADX INFO: compiled from: CardDetails.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001\u0082\u0001\r\u0002\u0003\u0004\u0005\u0006\u0007\b\t\n\u000b\f\r\u000e¨\u0006\u000fÀ\u0006\u0003"}, d2 = {"Lcom/amazon/flex/scheduling/vegas/models/CardDetailsRow;", "Lcom/amazon/flex/scheduling/vegas/presentation/models/VegasRow;", "Lcom/amazon/flex/scheduling/vegas/models/DayDetailRow;", "Lcom/amazon/flex/scheduling/vegas/models/DetailLabelAndBadgeRow;", "Lcom/amazon/flex/scheduling/vegas/models/LabelAndBadgeWithDescriptionRow;", "Lcom/amazon/flex/scheduling/vegas/models/LabelAndDescriptionRow;", "Lcom/amazon/flex/scheduling/vegas/models/LabelAndIconRow;", "Lcom/amazon/flex/scheduling/vegas/models/LabelAndLinkRow;", "Lcom/amazon/flex/scheduling/vegas/models/LabelWithDisclosuresRow;", "Lcom/amazon/flex/scheduling/vegas/models/PayDetailRow;", "Lcom/amazon/flex/scheduling/vegas/models/RevisedLabelRow;", "Lcom/amazon/flex/scheduling/vegas/models/RevisedPayDetailRow;", "Lcom/amazon/flex/scheduling/vegas/models/SimpleExpanderRow;", "Lcom/amazon/flex/scheduling/vegas/models/SimpleTextRow;", "Lcom/amazon/flex/scheduling/vegas/models/StationHeaderRow;", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface CardDetailsRow extends VegasRow {

    /* JADX INFO: compiled from: CardDetails.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class DefaultImpls {
        @Deprecated
        public static boolean isSticky(CardDetailsRow cardDetailsRow) {
            return CardDetailsRow.super.isSticky();
        }
    }
}

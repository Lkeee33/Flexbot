package com.amazon.flex.scheduling.dashboard.ui;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.room.util.CursorUtil$$ExternalSyntheticOutline0;
import com.eze.api.EzeAPIConstants;
import kotlin.Metadata;

/* JADX INFO: compiled from: ExclusiveOfferCardsSection.kt */
/* JADX INFO: loaded from: classes23.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0007\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0005R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lcom/amazon/flex/scheduling/dashboard/ui/ExclusiveOfferCardsTags;", "", "<init>", "()V", "SEE_ALL", "", "FOOTNOTE", EzeAPIConstants.KEY_CARD, "id", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class ExclusiveOfferCardsTags {
    public static final int $stable = 0;
    public static final String FOOTNOTE = "dashboard.exclusiveOffers.footnote";
    public static final ExclusiveOfferCardsTags INSTANCE = new ExclusiveOfferCardsTags();
    public static final String SEE_ALL = "dashboard.exclusiveOffers.seeAll";

    private ExclusiveOfferCardsTags() {
    }

    public final String card(String id) {
        return CursorUtil$$ExternalSyntheticOutline0.m(id, "id", "dashboard.exclusiveOffers.card.", id);
    }
}

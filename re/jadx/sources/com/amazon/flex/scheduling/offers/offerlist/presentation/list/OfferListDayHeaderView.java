package com.amazon.flex.scheduling.offers.offerlist.presentation.list;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.LinearLayout;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.flex.scheduling.R;
import com.amazon.meridian.text.MeridianText;
import com.amazon.rabbit.android.data.feedback.dao.FeedbackDaoConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: OfferListDayHeaderView.kt */
/* JADX INFO: loaded from: classes23.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0001\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000e\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fR\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0010"}, d2 = {"Lcom/amazon/flex/scheduling/offers/offerlist/presentation/list/OfferListDayHeaderView;", "Landroid/widget/LinearLayout;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", FeedbackDaoConstants.COL_OPERATING_HOURS_DAY, "Lcom/amazon/meridian/text/MeridianText;", "getDay", "()Lcom/amazon/meridian/text/MeridianText;", "bindData", "", "offerDay", "", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class OfferListDayHeaderView extends LinearLayout {
    public static final int $stable = 8;
    private final MeridianText day;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OfferListDayHeaderView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        LayoutInflater.from(context).inflate(R.layout.offer_list_header_item_view, this);
        View viewFindViewById = findViewById(R.id.offer_list_day_header_item);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.day = (MeridianText) viewFindViewById;
    }

    public /* synthetic */ OfferListDayHeaderView(Context context, AttributeSet attributeSet, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet);
    }

    public final void bindData(String offerDay) {
        Intrinsics.checkNotNullParameter(offerDay, "offerDay");
        this.day.setText(offerDay);
    }

    public final MeridianText getDay() {
        return this.day;
    }
}

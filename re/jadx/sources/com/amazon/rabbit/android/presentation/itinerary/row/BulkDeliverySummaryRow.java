package com.amazon.rabbit.android.presentation.itinerary.row;

import android.content.res.Resources;
import android.view.View;
import android.widget.TextView;
import com.amazon.rabbit.android.itinerary.R;
import com.amazon.rabbit.android.presentation.itinerary.bulkdelivery.BulkDeliverySummaryData;
import com.amazon.rabbit.android.presentation.itinerary.summary.RowType;
import com.eze.api.EzeAPIConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: BulkDeliverySummaryRow.kt */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001:\u0001\u0014B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\u0006\u001a\u00020\u0007H\u0016J\b\u0010\b\u001a\u00020\u0007H\u0014J\u0010\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0014J\u0010\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\nH\u0014J\u0010\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0015"}, d2 = {"Lcom/amazon/rabbit/android/presentation/itinerary/row/BulkDeliverySummaryRow;", "Lcom/amazon/rabbit/android/presentation/itinerary/row/AbstractSummaryRow;", "data", "Lcom/amazon/rabbit/android/presentation/itinerary/bulkdelivery/BulkDeliverySummaryData;", "<init>", "(Lcom/amazon/rabbit/android/presentation/itinerary/bulkdelivery/BulkDeliverySummaryData;)V", "getViewType", "", "getLayoutId", "createViewHolder", "Lcom/amazon/rabbit/android/presentation/itinerary/row/AbstractSummaryRow$ViewHolder;", "view", "Landroid/view/View;", "bindData", "", "viewHolder", "prepareSubtitle", "", "resources", "Landroid/content/res/Resources;", "ViewHolder", "RabbitAndroidItinerary_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class BulkDeliverySummaryRow extends AbstractSummaryRow {
    private final BulkDeliverySummaryData data;

    /* JADX INFO: compiled from: BulkDeliverySummaryRow.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\r\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\f¨\u0006\u000f"}, d2 = {"Lcom/amazon/rabbit/android/presentation/itinerary/row/BulkDeliverySummaryRow$ViewHolder;", "Lcom/amazon/rabbit/android/presentation/itinerary/row/AbstractSummaryRow$ViewHolder;", "view", "Landroid/view/View;", "<init>", "(Landroid/view/View;)V", EzeAPIConstants.KEY_CARD, "getCard", "()Landroid/view/View;", "title", "Landroid/widget/TextView;", "getTitle", "()Landroid/widget/TextView;", "subtitle", "getSubtitle", "RabbitAndroidItinerary_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class ViewHolder extends AbstractSummaryRow.ViewHolder {
        private final View card;
        private final TextView subtitle;
        private final TextView title;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ViewHolder(View view) {
            super(view);
            Intrinsics.checkNotNullParameter(view, "view");
            View viewFindViewById = view.findViewById(R.id.itinerary_bulk_delivery_card);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            this.card = viewFindViewById;
            View viewFindViewById2 = view.findViewById(R.id.bulk_delivery_card_title);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
            this.title = (TextView) viewFindViewById2;
            View viewFindViewById3 = view.findViewById(R.id.bulk_delivery_card_subtitle);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
            this.subtitle = (TextView) viewFindViewById3;
            view.findViewById(R.id.bulk_delivery_card_counts).setVisibility(8);
        }

        public final View getCard() {
            return this.card;
        }

        public final TextView getSubtitle() {
            return this.subtitle;
        }

        public final TextView getTitle() {
            return this.title;
        }
    }

    public BulkDeliverySummaryRow(BulkDeliverySummaryData data) {
        Intrinsics.checkNotNullParameter(data, "data");
        this.data = data;
    }

    private final String prepareSubtitle(Resources resources) {
        String quantityString = resources.getQuantityString(R.plurals.package_count, this.data.getPackageCount(), Integer.valueOf(this.data.getPackageCount()));
        Intrinsics.checkNotNullExpressionValue(quantityString, "getQuantityString(...)");
        String quantityString2 = resources.getQuantityString(R.plurals.itinerary_bulk_delivery_tote_count, this.data.getToteCount(), Integer.valueOf(this.data.getToteCount()));
        Intrinsics.checkNotNullExpressionValue(quantityString2, "getQuantityString(...)");
        if (this.data.getToteCount() == 0) {
            String string = resources.getString(R.string.itinerary_summary_bulk_delivery_subtitle_loose_only, quantityString, Integer.valueOf(this.data.getPercentage()));
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            return string;
        }
        if (this.data.getOverflowCount() == 0) {
            String string2 = resources.getString(R.string.itinerary_summary_bulk_delivery_subtitle_totes_only, quantityString2, quantityString, Integer.valueOf(this.data.getPercentage()));
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            return string2;
        }
        String string3 = resources.getString(R.string.itinerary_summary_bulk_delivery_subtitle, quantityString2, resources.getQuantityString(R.plurals.itinerary_bulk_delivery_overflow_count, this.data.getOverflowCount(), Integer.valueOf(this.data.getOverflowCount())), quantityString, Integer.valueOf(this.data.getPercentage()));
        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
        return string3;
    }

    @Override // com.amazon.rabbit.android.presentation.itinerary.row.AbstractSummaryRow
    public void bindData(AbstractSummaryRow.ViewHolder viewHolder) {
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        ViewHolder viewHolder2 = (ViewHolder) viewHolder;
        Resources resources = viewHolder2.getCard().getResources();
        String quantityString = resources.getQuantityString(R.plurals.itinerary_summary_bulk_delivery_title, this.data.getStopCount(), Integer.valueOf(this.data.getStopCount()));
        Intrinsics.checkNotNullExpressionValue(quantityString, "getQuantityString(...)");
        Intrinsics.checkNotNull(resources);
        String strPrepareSubtitle = prepareSubtitle(resources);
        viewHolder2.getTitle().setText(quantityString);
        viewHolder2.getSubtitle().setText(strPrepareSubtitle);
        viewHolder2.getCard().setContentDescription(quantityString + ". " + strPrepareSubtitle);
        viewHolder2.getCard().setVisibility(0);
    }

    @Override // com.amazon.rabbit.android.presentation.itinerary.row.AbstractSummaryRow
    public AbstractSummaryRow.ViewHolder createViewHolder(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        return new ViewHolder(view);
    }

    @Override // com.amazon.rabbit.android.presentation.itinerary.row.AbstractSummaryRow
    public int getLayoutId() {
        return R.layout.row_itinerary_summary_bulk_delivery_card;
    }

    @Override // com.amazon.rabbit.android.presentation.itinerary.row.AbstractSummaryRow, com.amazon.rabbit.android.presentation.itinerary.row.ItineraryRow
    public int getViewType() {
        return RowType.BULK_DELIVERY_CARD.ordinal();
    }
}

package com.amazon.rabbit.activityhub.rewards.marketplace.serviceProviders;

import android.view.View;
import android.widget.LinearLayout;
import android.widget.TableLayout;
import android.widget.TextView;
import com.amazon.accesspointdx.common.constants.MetricsConstants;
import com.amazon.rabbit.activityhub.R;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MarketplaceServiceProviderBenefitsAdapter.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0013\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u000e\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0012\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\rR\u0011\u0010\u0014\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\rR\u0011\u0010\u0016\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\rR\u0011\u0010\u0018\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\rR\u0011\u0010\u001a\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\rR\u0011\u0010\u001c\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\rR\u0011\u0010\u001e\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\rR\u0011\u0010 \u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\r¨\u0006\""}, d2 = {"Lcom/amazon/rabbit/activityhub/rewards/marketplace/serviceProviders/MarketplaceServiceProviderBenefitsViewHolder;", "", "view", "Landroid/view/View;", "<init>", "(Landroid/view/View;)V", "tableContainer", "Landroid/widget/LinearLayout;", "getTableContainer", "()Landroid/widget/LinearLayout;", MetricsConstants.DESCRIPTION, "Landroid/widget/TextView;", "getDescription", "()Landroid/widget/TextView;", "benefitsTable", "Landroid/widget/TableLayout;", "getBenefitsTable", "()Landroid/widget/TableLayout;", "level1Header", "getLevel1Header", "level2Header", "getLevel2Header", "level3Header", "getLevel3Header", "level4Header", "getLevel4Header", "level1Value", "getLevel1Value", "level2Value", "getLevel2Value", "level3Value", "getLevel3Value", "level4Value", "getLevel4Value", "FlexDriverPerformanceActivityHub-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
final class MarketplaceServiceProviderBenefitsViewHolder {
    private final TableLayout benefitsTable;
    private final TextView description;
    private final TextView level1Header;
    private final TextView level1Value;
    private final TextView level2Header;
    private final TextView level2Value;
    private final TextView level3Header;
    private final TextView level3Value;
    private final TextView level4Header;
    private final TextView level4Value;
    private final LinearLayout tableContainer;

    public MarketplaceServiceProviderBenefitsViewHolder(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        View viewFindViewById = view.findViewById(R.id.activityHubMarketplaceServiceProviderBenefitsTableContainer);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.tableContainer = (LinearLayout) viewFindViewById;
        View viewFindViewById2 = view.findViewById(R.id.activityHubMarketplaceServiceProviderBenefitsDescription);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.description = (TextView) viewFindViewById2;
        View viewFindViewById3 = view.findViewById(R.id.benefitsTable);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        this.benefitsTable = (TableLayout) viewFindViewById3;
        View viewFindViewById4 = view.findViewById(R.id.activityHubMarketplaceServiceProviderBenefitsTableHeaderLevel1);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
        this.level1Header = (TextView) viewFindViewById4;
        View viewFindViewById5 = view.findViewById(R.id.activityHubMarketplaceServiceProviderBenefitsTableHeaderLevel2);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "findViewById(...)");
        this.level2Header = (TextView) viewFindViewById5;
        View viewFindViewById6 = view.findViewById(R.id.activityHubMarketplaceServiceProviderBenefitsTableHeaderLevel3);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById6, "findViewById(...)");
        this.level3Header = (TextView) viewFindViewById6;
        View viewFindViewById7 = view.findViewById(R.id.activityHubMarketplaceServiceProviderBenefitsTableHeaderLevel4);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById7, "findViewById(...)");
        this.level4Header = (TextView) viewFindViewById7;
        View viewFindViewById8 = view.findViewById(R.id.activityHubMarketplaceServiceProviderBenefitsTableBodyLevel1);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById8, "findViewById(...)");
        this.level1Value = (TextView) viewFindViewById8;
        View viewFindViewById9 = view.findViewById(R.id.activityHubMarketplaceServiceProviderBenefitsTableBodyLevel2);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById9, "findViewById(...)");
        this.level2Value = (TextView) viewFindViewById9;
        View viewFindViewById10 = view.findViewById(R.id.activityHubMarketplaceServiceProviderBenefitsTableBodyLevel3);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById10, "findViewById(...)");
        this.level3Value = (TextView) viewFindViewById10;
        View viewFindViewById11 = view.findViewById(R.id.activityHubMarketplaceServiceProviderBenefitsTableBodyLevel4);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById11, "findViewById(...)");
        this.level4Value = (TextView) viewFindViewById11;
    }

    public final TableLayout getBenefitsTable() {
        return this.benefitsTable;
    }

    public final TextView getDescription() {
        return this.description;
    }

    public final TextView getLevel1Header() {
        return this.level1Header;
    }

    public final TextView getLevel1Value() {
        return this.level1Value;
    }

    public final TextView getLevel2Header() {
        return this.level2Header;
    }

    public final TextView getLevel2Value() {
        return this.level2Value;
    }

    public final TextView getLevel3Header() {
        return this.level3Header;
    }

    public final TextView getLevel3Value() {
        return this.level3Value;
    }

    public final TextView getLevel4Header() {
        return this.level4Header;
    }

    public final TextView getLevel4Value() {
        return this.level4Value;
    }

    public final LinearLayout getTableContainer() {
        return this.tableContainer;
    }
}

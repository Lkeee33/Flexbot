package com.amazon.rabbit.activityhub.rewards.details.history.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.LinearLayout;
import android.widget.TableRow;
import android.widget.TextView;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.activityhub.R;
import com.amazon.rabbit.activityhub.databinding.ItemActivityhubRewardsDetailsHistoryHeaderBinding;
import com.amazon.rabbit.activityhub.resources.StringKey;
import com.amazon.rabbit.activityhub.rewards.model.RewardsHistoryReport;
import com.amazon.rabbit.lapin.stringservice.StringService;
import com.amazon.rabbit.lapin.stringservice.StringServiceExtKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RewardsDetailsHistoryHeaderView.kt */
/* JADX INFO: loaded from: classes26.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005B\u0019\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\u0004\u0010\bJ&\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u0013J\u0010\u0010\u0014\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\u0013H\u0002J\u0010\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0018H\u0002J\u0017\u0010\u0019\u001a\u00020\u00182\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018H\u0002¢\u0006\u0002\u0010\u001aR\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001b"}, d2 = {"Lcom/amazon/rabbit/activityhub/rewards/details/history/view/RewardsDetailsHistoryHeaderView;", "Landroid/widget/LinearLayout;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "attrs", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "binding", "Lcom/amazon/rabbit/activityhub/databinding/ItemActivityhubRewardsDetailsHistoryHeaderBinding;", "setHeader", "", "rewardsHistoryReport", "Lcom/amazon/rabbit/activityhub/rewards/model/RewardsHistoryReport;", "earningPeriodStartPretty", "", "earningPeriodEndPretty", "stringService", "Lcom/amazon/rabbit/lapin/stringservice/StringService;", "renderNoPointsHeader", "isTotalPromotionalBonusPointsVisible", "", "promotionalBonusPoints", "", "getTotalPromotionalBonusPoints", "(Ljava/lang/Long;)J", "FlexDriverPerformanceActivityHub-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class RewardsDetailsHistoryHeaderView extends LinearLayout {
    public static final int $stable = 8;
    private final ItemActivityhubRewardsDetailsHistoryHeaderBinding binding;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RewardsDetailsHistoryHeaderView(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        ItemActivityhubRewardsDetailsHistoryHeaderBinding itemActivityhubRewardsDetailsHistoryHeaderBindingInflate = ItemActivityhubRewardsDetailsHistoryHeaderBinding.inflate(LayoutInflater.from(getContext()), this, true);
        Intrinsics.checkNotNullExpressionValue(itemActivityhubRewardsDetailsHistoryHeaderBindingInflate, "inflate(...)");
        this.binding = itemActivityhubRewardsDetailsHistoryHeaderBindingInflate;
        setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RewardsDetailsHistoryHeaderView(Context context, AttributeSet attrs) {
        super(context, attrs);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attrs, "attrs");
        ItemActivityhubRewardsDetailsHistoryHeaderBinding itemActivityhubRewardsDetailsHistoryHeaderBindingInflate = ItemActivityhubRewardsDetailsHistoryHeaderBinding.inflate(LayoutInflater.from(getContext()), this, true);
        Intrinsics.checkNotNullExpressionValue(itemActivityhubRewardsDetailsHistoryHeaderBindingInflate, "inflate(...)");
        this.binding = itemActivityhubRewardsDetailsHistoryHeaderBindingInflate;
        setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
    }

    private final long getTotalPromotionalBonusPoints(Long promotionalBonusPoints) {
        if (promotionalBonusPoints != null) {
            return promotionalBonusPoints.longValue();
        }
        return 0L;
    }

    private final boolean isTotalPromotionalBonusPointsVisible(long promotionalBonusPoints) {
        return promotionalBonusPoints != 0;
    }

    private final void renderNoPointsHeader(StringService stringService) {
        this.binding.activityHubDetailsHistoryHeaderNoPoints.setVisibility(0);
        ((TextView) findViewById(R.id.activityHubDetailsHistory_NoPointsTitle)).setText(stringService.getString(StringKey.activityHubRewardsHistory_pointsSummaryNoPointsTitle, new String[0]));
        ((TextView) findViewById(R.id.activityHubDetailsHistory_NoPointsBody)).setText(stringService.getString(StringKey.activityHubRewardsHistory_pointsSummaryNoPointsDescription, new String[0]));
    }

    public final void setHeader(RewardsHistoryReport rewardsHistoryReport, String earningPeriodStartPretty, String earningPeriodEndPretty, StringService stringService) {
        Intrinsics.checkNotNullParameter(rewardsHistoryReport, "rewardsHistoryReport");
        Intrinsics.checkNotNullParameter(earningPeriodStartPretty, "earningPeriodStartPretty");
        Intrinsics.checkNotNullParameter(earningPeriodEndPretty, "earningPeriodEndPretty");
        Intrinsics.checkNotNullParameter(stringService, "stringService");
        ((TextView) findViewById(R.id.activityHubDetailsHistoryEarningPeriodText)).setText(stringService.getString(StringKey.activityHubRewardsHistory_pointsSummaryTitle, earningPeriodStartPretty, earningPeriodEndPretty));
        if (rewardsHistoryReport.getPointSubtotalInWindow() == 0) {
            this.binding.activityHubDetailsHistoryHeaderPoints.setVisibility(8);
            renderNoPointsHeader(stringService);
            return;
        }
        this.binding.activityHubDetailsHistoryHeaderPoints.setVisibility(0);
        this.binding.activityHubDetailsHistoryHeaderNoPoints.setVisibility(8);
        ((TextView) this.binding.activityHubDetailsHistoryHeaderPoints.findViewById(R.id.activityHubDetailsHistoryHeaderBlockCountText)).setText(StringServiceExtKt.formatDecimal(stringService, rewardsHistoryReport.getBlocksCompletedForWindow()));
        ((TextView) this.binding.activityHubDetailsHistoryHeaderPoints.findViewById(R.id.activityHubDetailsHistoryHeaderBlockLabelText)).setText(stringService.getString(StringKey.activityHubRewardsHistory_row_totalBlockPoints, new String[0]));
        ((TextView) this.binding.activityHubDetailsHistoryHeaderPoints.findViewById(R.id.activityHubDetailsHistoryHeaderBlockPointsText)).setText(StringServiceExtKt.formatDecimal(stringService, rewardsHistoryReport.getTotalBlockPointsEarnedInWindowWithMultiplier()));
        ((TextView) this.binding.activityHubDetailsHistoryHeaderPoints.findViewById(R.id.activityHubDetailsHistoryHeaderDeliveriesCountText)).setText(StringServiceExtKt.formatDecimal(stringService, rewardsHistoryReport.getDeliveriesCompletedForWindow()));
        ((TextView) this.binding.activityHubDetailsHistoryHeaderPoints.findViewById(R.id.activityHubDetailsHistoryHeaderDeliveriesLabelText)).setText(stringService.getString(StringKey.activityHubRewardsHistory_row_totalDeliveriesPoints, new String[0]));
        ((TextView) this.binding.activityHubDetailsHistoryHeaderPoints.findViewById(R.id.activityHubDetailsHistoryHeaderDeliveriesPointsText)).setText(StringServiceExtKt.formatDecimal(stringService, rewardsHistoryReport.getTotalDeliveryPointsEarnedInWindowWithMultiplier()));
        long totalPromotionalBonusPoints = getTotalPromotionalBonusPoints(rewardsHistoryReport.getTotalPromotionalBonusPoints());
        if (isTotalPromotionalBonusPointsVisible(totalPromotionalBonusPoints)) {
            ((TextView) this.binding.activityHubDetailsHistoryHeaderPoints.findViewById(R.id.activityHubDetailsHistoryHeaderTotalPromotionalBonusPointsLabelText)).setText(stringService.getString(StringKey.activityHubRewardsHistory_row_totalPromotionalBonusPoints, new String[0]));
            ((TextView) this.binding.activityHubDetailsHistoryHeaderPoints.findViewById(R.id.activityHubDetailsHistoryHeaderTotalPromotionalBonusPointsPointsText)).setText(StringServiceExtKt.formatDecimal(stringService, totalPromotionalBonusPoints));
        } else {
            ((TableRow) this.binding.activityHubDetailsHistoryHeaderPoints.findViewById(R.id.activityHubDetailsHistoryHeaderTotalPromotionalBonusPointsRow)).setVisibility(8);
        }
        ((TextView) this.binding.activityHubDetailsHistoryHeaderPoints.findViewById(R.id.activityHubDetailsHistoryHeaderTotalLabel)).setText(stringService.getString(StringKey.activityHubRewardsHistory_row_total, new String[0]));
        ((TextView) this.binding.activityHubDetailsHistoryHeaderPoints.findViewById(R.id.activityHubDetailsHistoryHeaderTotalCountText)).setText(StringServiceExtKt.formatDecimal(stringService, rewardsHistoryReport.getMultiplierPointsEarnedInWindow() + rewardsHistoryReport.getPointSubtotalInWindow()));
    }
}

package com.amazon.rabbit.activityhub.faq.adapter;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseExpandableListAdapter;
import android.widget.ExpandableListView;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TableLayout;
import android.widget.TextView;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.core.content.ContextCompat;
import com.amazon.rabbit.activityhub.R;
import com.amazon.rabbit.activityhub.faq.bric.FAQViewState;
import com.amazon.rabbit.activityhub.faq.gateway.FAQItemDefinition;
import com.amazon.rabbit.activityhub.faq.gateway.FAQMetadataType;
import com.amazon.rabbit.activityhub.faq.gateway.FAQType;
import com.amazon.rabbit.activityhub.faq.gateway.HyperlinkDefinition;
import com.amazon.rabbit.activityhub.keyfactors.gateway.KeyFactorDetailDefinition;
import com.amazon.rabbit.activityhub.keyfactors.model.KeyFactorType;
import com.amazon.rabbit.activityhub.keyfactors.view.KeyFactorDescriptionModal;
import com.amazon.rabbit.activityhub.metric.FaqMetrics;
import com.amazon.rabbit.activityhub.metric.YdbMetricsService;
import com.amazon.rabbit.activityhub.resources.StringKey;
import com.amazon.rabbit.activityhub.rewards.model.RewardsPointMetadata;
import com.amazon.rabbit.activityhub.standings.model.ProviderStanding;
import com.amazon.rabbit.avd.presentation.scanid.ScanIdView$$ExternalSyntheticLambda2;
import com.amazon.rabbit.lapin.metric.LapinMetric;
import com.amazon.rabbit.lapin.presentation.view.MarkdownTextView;
import com.amazon.rabbit.lapin.stringservice.StringService;
import com.amazon.rabbit.lapin.stringservice.StringServiceExtKt;
import com.amazonaws.services.s3.internal.Constants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FAQListAdapter.kt */
/* JADX INFO: loaded from: classes26.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000\u009a\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r¢\u0006\u0004\b\u000e\u0010\u000fJ\u0016\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00112\u0006\u0010\u0006\u001a\u00020\u0007H\u0002J\u0010\u0010\u0017\u001a\u00020\u00122\u0006\u0010\u0018\u001a\u00020\u0014H\u0016J\u0018\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u0018\u001a\u00020\u00142\u0006\u0010\u001b\u001a\u00020\u0014H\u0016J\b\u0010\u001c\u001a\u00020\u001aH\u0016J,\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u0018\u001a\u00020\u00142\u0006\u0010\u001f\u001a\u00020\u001a2\b\u0010 \u001a\u0004\u0018\u00010\u001e2\b\u0010!\u001a\u0004\u0018\u00010\"H\u0016J\u0010\u0010#\u001a\u00020\u001e2\u0006\u0010\u0018\u001a\u00020\u0014H\u0002J\u0010\u0010$\u001a\u00020\u00142\u0006\u0010\u0018\u001a\u00020\u0014H\u0016J\u0010\u0010%\u001a\u00020&2\u0006\u0010\u0018\u001a\u00020\u0014H\u0016J\u0010\u0010'\u001a\u00020&2\u0006\u0010\u0018\u001a\u00020\u0014H\u0016J\u0018\u0010(\u001a\u00020)2\u0006\u0010\u0018\u001a\u00020\u00142\u0006\u0010\u001b\u001a\u00020\u0014H\u0016J\u0010\u0010*\u001a\u00020+2\u0006\u0010\u0018\u001a\u00020\u0014H\u0016J4\u0010,\u001a\u00020\u001e2\u0006\u0010\u0018\u001a\u00020\u00142\u0006\u0010\u001b\u001a\u00020\u00142\u0006\u0010-\u001a\u00020\u001a2\b\u0010 \u001a\u0004\u0018\u00010\u001e2\b\u0010!\u001a\u0004\u0018\u00010\"H\u0016J\u0018\u0010.\u001a\u00020&2\u0006\u0010/\u001a\u0002002\u0006\u00101\u001a\u00020\u001eH\u0002J2\u00102\u001a\u0002032\u0006\u0010\b\u001a\u00020\t2\u0006\u00104\u001a\u0002052\u0006\u00106\u001a\u0002072\u0006\u00108\u001a\u0002092\b\b\u0002\u0010:\u001a\u00020+H\u0002J0\u0010;\u001a\u00020&2\u0006\u0010/\u001a\u0002002\u0006\u0010<\u001a\u00020=2\u0006\u00106\u001a\u0002032\u0006\u0010>\u001a\u0002032\u0006\u0010?\u001a\u000203H\u0002J \u0010@\u001a\u00020&2\u0006\u0010A\u001a\u00020\u00122\u0006\u0010/\u001a\u0002002\u0006\u00101\u001a\u00020\u001eH\u0002J\u0018\u0010B\u001a\u00020+2\u0006\u0010\u0018\u001a\u00020\u00142\u0006\u0010\u001b\u001a\u00020\u0014H\u0016J\b\u0010C\u001a\u00020\u0014H\u0016J\u0018\u0010D\u001a\u00020\u001e2\u0006\u0010\u0018\u001a\u00020\u00142\u0006\u0010\u001f\u001a\u00020\u001aH\u0002J\u0012\u0010E\u001a\u00020&2\b\u0010F\u001a\u0004\u0018\u000103H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006G"}, d2 = {"Lcom/amazon/rabbit/activityhub/faq/adapter/FAQListAdapter;", "Landroid/widget/BaseExpandableListAdapter;", "context", "Landroid/content/Context;", "listView", "Landroid/widget/ExpandableListView;", "viewState", "Lcom/amazon/rabbit/activityhub/faq/bric/FAQViewState;", "stringService", "Lcom/amazon/rabbit/lapin/stringservice/StringService;", "metricsService", "Lcom/amazon/rabbit/activityhub/metric/YdbMetricsService;", "pageMetric", "Lcom/amazon/rabbit/lapin/metric/LapinMetric;", "<init>", "(Landroid/content/Context;Landroid/widget/ExpandableListView;Lcom/amazon/rabbit/activityhub/faq/bric/FAQViewState;Lcom/amazon/rabbit/lapin/stringservice/StringService;Lcom/amazon/rabbit/activityhub/metric/YdbMetricsService;Lcom/amazon/rabbit/lapin/metric/LapinMetric;)V", "faqGroups", "", "Lcom/amazon/rabbit/activityhub/faq/adapter/FAQGroup;", "currentExpandedGroupPosition", "", "autoCollapsedGroupPosition", "extractGroups", "getGroup", "groupPosition", "isChildSelectable", "", "childPosition", "hasStableIds", "getGroupView", "Landroid/view/View;", "isExpanded", "convertView", "parent", "Landroid/view/ViewGroup;", "createTitleHeader", "getChildrenCount", "onGroupExpanded", "", "onGroupCollapsed", "getChild", "", "getGroupId", "", "getChildView", "isSelected", "buildRewardsPointsTable", "inflater", "Landroid/view/LayoutInflater;", "view", "getMultiplierString", "", "rewardsPointMetadata", "Lcom/amazon/rabbit/activityhub/rewards/model/RewardsPointMetadata;", "standing", "Lcom/amazon/rabbit/activityhub/standings/model/ProviderStanding$StandingBucket;", "defaultValue", "", "basePoints", "buildRewardsTableRow", "tableLayout", "Landroid/widget/TableLayout;", "packageValue", "blockValue", "buildStandingsKeyFactorDetailsForType", "faqGroup", "getChildId", "getGroupCount", "createGroupHeader", "startWebIntent", Constants.URL_ENCODING, "FlexDriverPerformanceActivityHub-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class FAQListAdapter extends BaseExpandableListAdapter {
    public static final int $stable = 8;
    private int autoCollapsedGroupPosition;
    private final Context context;
    private int currentExpandedGroupPosition;
    private final List<FAQGroup> faqGroups;
    private final ExpandableListView listView;
    private final YdbMetricsService metricsService;
    private final LapinMetric pageMetric;
    private final StringService stringService;
    private final FAQViewState viewState;

    public FAQListAdapter(Context context, ExpandableListView listView, FAQViewState viewState, StringService stringService, YdbMetricsService metricsService, LapinMetric pageMetric) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(listView, "listView");
        Intrinsics.checkNotNullParameter(viewState, "viewState");
        Intrinsics.checkNotNullParameter(stringService, "stringService");
        Intrinsics.checkNotNullParameter(metricsService, "metricsService");
        Intrinsics.checkNotNullParameter(pageMetric, "pageMetric");
        this.context = context;
        this.listView = listView;
        this.viewState = viewState;
        this.stringService = stringService;
        this.metricsService = metricsService;
        this.pageMetric = pageMetric;
        this.faqGroups = extractGroups(viewState);
        this.currentExpandedGroupPosition = -1;
        this.autoCollapsedGroupPosition = -1;
    }

    private final void buildRewardsPointsTable(LayoutInflater inflater, View view) {
        View viewInflate = inflater.inflate(R.layout.view_activityhub_rewards_points_faq_table, (ViewGroup) null);
        Map<String, RewardsPointMetadata> rewardsMultiplierMap = this.viewState.getRewardsMultiplierMap();
        RewardsPointMetadata rewardsPointMetadata = rewardsMultiplierMap != null ? rewardsMultiplierMap.get("DELIVERY") : null;
        Map<String, RewardsPointMetadata> rewardsMultiplierMap2 = this.viewState.getRewardsMultiplierMap();
        RewardsPointMetadata rewardsPointMetadata2 = rewardsMultiplierMap2 != null ? rewardsMultiplierMap2.get("RESERVATION") : null;
        if (rewardsPointMetadata == null || rewardsPointMetadata2 == null) {
            return;
        }
        TableLayout tableLayout = (TableLayout) viewInflate.findViewById(R.id.faq_rewards_points_table);
        TextView textView = (TextView) viewInflate.findViewById(R.id.faq_rewards_points_table_title);
        textView.setVisibility(0);
        tableLayout.setVisibility(0);
        textView.setText(this.stringService.getString(StringKey.activityHub_faqPointTableHeader, new String[0]));
        ((TextView) viewInflate.findViewById(R.id.faq_rewards_points_table_standing_column_header)).setText(this.stringService.getString(StringKey.activityHub_faqPointTable_standingColumnHeader, new String[0]));
        ((TextView) viewInflate.findViewById(R.id.faq_rewards_points_table_delivery_column_header)).setText(this.stringService.getString(StringKey.activityHub_faqPointTable_deliveryColumnHeader, new String[0]));
        ((TextView) viewInflate.findViewById(R.id.faq_rewards_points_table_per_block_column_header)).setText(this.stringService.getString(StringKey.activityHub_faqPointTable_blockColumnHeader, new String[0]));
        Intrinsics.checkNotNull(tableLayout);
        String string = this.stringService.getString(StringKey.driverStandingDisplayName_Good, new String[0]);
        RewardsPointMetadata rewardsPointMetadata3 = rewardsPointMetadata;
        StringService stringService = this.stringService;
        ProviderStanding.StandingBucket standingBucket = ProviderStanding.StandingBucket.GOOD;
        buildRewardsTableRow(inflater, tableLayout, string, getMultiplierString$default(this, stringService, rewardsPointMetadata3, standingBucket, 1.0d, 0L, 16, null), getMultiplierString(this.stringService, rewardsPointMetadata2, standingBucket, 1.0d, rewardsPointMetadata2.getBasePoints()));
        String string2 = this.stringService.getString(StringKey.driverStandingDisplayName_Great, new String[0]);
        StringService stringService2 = this.stringService;
        ProviderStanding.StandingBucket standingBucket2 = ProviderStanding.StandingBucket.GREAT;
        buildRewardsTableRow(inflater, tableLayout, string2, getMultiplierString$default(this, stringService2, rewardsPointMetadata3, standingBucket2, 2.0d, 0L, 16, null), getMultiplierString(this.stringService, rewardsPointMetadata2, standingBucket2, 2.0d, rewardsPointMetadata2.getBasePoints()));
        String string3 = this.stringService.getString(StringKey.driverStandingDisplayName_Fantastic, new String[0]);
        StringService stringService3 = this.stringService;
        ProviderStanding.StandingBucket standingBucket3 = ProviderStanding.StandingBucket.FANTASTIC;
        buildRewardsTableRow(inflater, tableLayout, string3, getMultiplierString$default(this, stringService3, rewardsPointMetadata3, standingBucket3, 3.0d, 0L, 16, null), getMultiplierString(this.stringService, rewardsPointMetadata2, standingBucket3, 3.0d, rewardsPointMetadata2.getBasePoints()));
        ((LinearLayout) view.findViewById(R.id.faqListItemContainer)).addView(viewInflate);
    }

    private final void buildRewardsTableRow(LayoutInflater inflater, TableLayout tableLayout, String standing, String packageValue, String blockValue) {
        View viewInflate = inflater.inflate(R.layout.view_activityhub_rewards_points_faq_tablerow, (ViewGroup) null);
        ((TextView) viewInflate.findViewById(R.id.faq_rewards_table_row_standing)).setText(standing);
        ((TextView) viewInflate.findViewById(R.id.faq_rewards_table_row_package_value)).setText(packageValue);
        ((TextView) viewInflate.findViewById(R.id.faq_rewards_table_row_block_value)).setText(blockValue);
        tableLayout.addView(viewInflate);
    }

    private final void buildStandingsKeyFactorDetailsForType(FAQGroup faqGroup, LayoutInflater inflater, View view) {
        KeyFactorType keyFactorType = faqGroup.getTypeMetadata() == FAQMetadataType.STANDINGS_DELIVERY ? KeyFactorType.OVERALL_DELIVERY_QUALITY : KeyFactorType.RELIABILITY;
        Map<KeyFactorType, List<KeyFactorDetailDefinition>> keyFactorDetails = this.viewState.getKeyFactorDetails();
        List<KeyFactorDetailDefinition> list = keyFactorDetails != null ? keyFactorDetails.get(keyFactorType) : null;
        Intrinsics.checkNotNull(list);
        int i2 = 0;
        for (KeyFactorDetailDefinition keyFactorDetailDefinition : list) {
            int i3 = i2 + 1;
            KeyFactorDetailsRow keyFactorDetailsRow = new KeyFactorDetailsRow(this.context, this.stringService);
            keyFactorDetailsRow.render(keyFactorDetailDefinition.getTitleId(), StringKey.standingWidgetNewDriverLearnButtonText, null, null, false, false);
            int dimensionPixelSize = this.context.getResources().getDimensionPixelSize(R.dimen.activityHubStandingsV2FAQPadding);
            keyFactorDetailsRow.setPadding(dimensionPixelSize, 0, dimensionPixelSize, 0);
            ((TextView) keyFactorDetailsRow.findViewById(R.id.standingsDetailsKeyFactorDetailsText)).setTextAppearance(R.style.ActivityHubTextBodyBold);
            TextView textView = (TextView) keyFactorDetailsRow.findViewById(R.id.standingsDetailsKeyFactorDetailsMessage);
            textView.setTextAppearance(R.style.ActivityHubStandardTextButton);
            textView.setOnClickListener(new ScanIdView$$ExternalSyntheticLambda2(1, this, keyFactorDetailDefinition));
            ((LinearLayout) view.findViewById(R.id.faqListItemContainer)).addView(keyFactorDetailsRow);
            List<KeyFactorDetailDefinition> list2 = this.viewState.getKeyFactorDetails().get(keyFactorType);
            Intrinsics.checkNotNull(list2);
            if (i2 == list2.size() - 1) {
                return;
            }
            ((LinearLayout) view.findViewById(R.id.faqListItemContainer)).addView(inflater.inflate(R.layout.view_activityhub_faq_list_divider, (ViewGroup) null));
            i2 = i3;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void buildStandingsKeyFactorDetailsForType$lambda$0(FAQListAdapter fAQListAdapter, KeyFactorDetailDefinition keyFactorDetailDefinition, View view) {
        new KeyFactorDescriptionModal(fAQListAdapter.context, fAQListAdapter.stringService, keyFactorDetailDefinition.getHeaderImage(), fAQListAdapter.stringService.getString(keyFactorDetailDefinition.getTitleId(), new String[0]), fAQListAdapter.stringService.getString(keyFactorDetailDefinition.getBodyTextId(), new String[0])).render();
    }

    private final View createGroupHeader(int groupPosition, boolean isExpanded) {
        FAQGroup fAQGroup = this.faqGroups.get(groupPosition);
        View viewInflate = LayoutInflater.from(this.context).inflate(R.layout.view_activityhub_faq_list_header, (ViewGroup) null);
        viewInflate.setEnabled(false);
        ((TextView) viewInflate.findViewById(R.id.faqList_faqGroupTitle)).setText(this.stringService.getString(fAQGroup.getQuestion(), new String[0]));
        if (isExpanded) {
            ((ImageView) viewInflate.findViewById(R.id.faqList_chevron)).setImageResource(R.drawable.chevron_up);
        } else {
            ((ImageView) viewInflate.findViewById(R.id.faqList_chevron)).setImageResource(R.drawable.chevron_down);
        }
        Intrinsics.checkNotNull(viewInflate);
        return viewInflate;
    }

    private final View createTitleHeader(int groupPosition) {
        FAQGroup fAQGroup = this.faqGroups.get(groupPosition);
        View viewInflate = LayoutInflater.from(this.context).inflate(R.layout.view_activityhub_faq_list_title_header, (ViewGroup) null);
        ((TextView) viewInflate.findViewById(R.id.faqListTitleHeader)).setText(this.stringService.getString(fAQGroup.getQuestion(), new String[0]));
        viewInflate.setEnabled(false);
        viewInflate.setFocusable(false);
        viewInflate.setOnClickListener(new FAQListAdapter$$ExternalSyntheticLambda0());
        Intrinsics.checkNotNull(viewInflate);
        return viewInflate;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void createTitleHeader$lambda$0(View view) {
    }

    private final List<FAQGroup> extractGroups(FAQViewState viewState) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new FAQGroup(new FAQItemDefinition(viewState.getFaqListTitleResource().getValue(), FAQType.GENERIC_WIDGET, StringKey.activityHubRewardsFAQDefinition_howDoIAccessStridePortalAnswer.getValue(), null, null, 16, null)));
        Iterator<FAQItemDefinition> it = viewState.getFaqItemDefinitions().iterator();
        while (it.hasNext()) {
            arrayList.add(new FAQGroup(it.next()));
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void getChildView$lambda$0$0(FAQListAdapter fAQListAdapter, HyperlinkDefinition hyperlinkDefinition, View view) {
        fAQListAdapter.startWebIntent(hyperlinkDefinition.getHyperlinkUrl());
    }

    private final String getMultiplierString(StringService stringService, RewardsPointMetadata rewardsPointMetadata, ProviderStanding.StandingBucket standing, double defaultValue, long basePoints) {
        Double d2 = rewardsPointMetadata.getPointMultiplierInformation().get(standing.name());
        if (d2 != null) {
            defaultValue = d2.doubleValue();
        }
        return StringServiceExtKt.formatDecimal$default(stringService, Double.valueOf(defaultValue * basePoints), null, null, 6, null);
    }

    public static /* synthetic */ String getMultiplierString$default(FAQListAdapter fAQListAdapter, StringService stringService, RewardsPointMetadata rewardsPointMetadata, ProviderStanding.StandingBucket standingBucket, double d2, long j2, int i2, Object obj) {
        return fAQListAdapter.getMultiplierString(stringService, rewardsPointMetadata, standingBucket, d2, (i2 & 16) != 0 ? 1L : j2);
    }

    private final void startWebIntent(String url) {
        if (url == null) {
            return;
        }
        Uri uri = Uri.parse(url);
        Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
        Intent intent = new Intent("android.intent.action.VIEW", uri);
        if (intent.resolveActivity(this.context.getPackageManager()) != null) {
            ContextCompat.startActivity(this.context, intent, null);
        }
    }

    @Override // android.widget.ExpandableListAdapter
    public Object getChild(int groupPosition, int childPosition) {
        return this.faqGroups.get(groupPosition);
    }

    @Override // android.widget.ExpandableListAdapter
    public long getChildId(int groupPosition, int childPosition) {
        return (groupPosition * 1000) + childPosition;
    }

    @Override // android.widget.ExpandableListAdapter
    public View getChildView(int groupPosition, int childPosition, boolean isSelected, View convertView, ViewGroup parent) {
        FAQGroup fAQGroup = this.faqGroups.get(groupPosition);
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(this.context);
        View viewInflate = layoutInflaterFrom.inflate(R.layout.view_activityhub_faq_list_item, (ViewGroup) null);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        if (groupPosition != 0) {
            MarkdownTextView markdownTextView = (MarkdownTextView) viewInflate.findViewById(R.id.faqListItemAnswer);
            markdownTextView.setText(this.stringService.getString(fAQGroup.getAnswer(), new String[0]));
            HyperlinkDefinition hyperLinkDefinition = fAQGroup.getHyperLinkDefinition();
            if (hyperLinkDefinition != null) {
                Intrinsics.checkNotNull(markdownTextView);
                MarkdownTextView.setHyperlink$default(markdownTextView, this.stringService.getString(hyperLinkDefinition.getHyperlinkText(), new String[0]), false, false, new FAQListAdapter$$ExternalSyntheticLambda1(0, this, hyperLinkDefinition), 6, null);
            }
            if (fAQGroup.getType() == FAQType.STANDING_DEFINITION) {
                Intrinsics.checkNotNull(layoutInflaterFrom);
                buildStandingsKeyFactorDetailsForType(fAQGroup, layoutInflaterFrom, viewInflate);
            } else if (fAQGroup.getType() == FAQType.REWARDS_POINT_TABLE) {
                Intrinsics.checkNotNull(layoutInflaterFrom);
                buildRewardsPointsTable(layoutInflaterFrom, viewInflate);
            }
        }
        viewInflate.setFocusable(false);
        return viewInflate;
    }

    @Override // android.widget.ExpandableListAdapter
    public int getChildrenCount(int groupPosition) {
        return 1;
    }

    @Override // android.widget.ExpandableListAdapter
    public FAQGroup getGroup(int groupPosition) {
        return this.faqGroups.get(groupPosition);
    }

    @Override // android.widget.ExpandableListAdapter
    public int getGroupCount() {
        return this.faqGroups.size();
    }

    @Override // android.widget.ExpandableListAdapter
    public long getGroupId(int groupPosition) {
        return groupPosition;
    }

    @Override // android.widget.ExpandableListAdapter
    public View getGroupView(int groupPosition, boolean isExpanded, View convertView, ViewGroup parent) {
        if (groupPosition == 0) {
            return createTitleHeader(groupPosition);
        }
        View viewCreateGroupHeader = createGroupHeader(groupPosition, isExpanded);
        if (this.faqGroups.get(groupPosition).getTypeMetadata() == FAQMetadataType.OPEN_AT_LAUNCH && this.currentExpandedGroupPosition == -1) {
            this.listView.expandGroup(groupPosition);
            this.currentExpandedGroupPosition = groupPosition;
        }
        return viewCreateGroupHeader;
    }

    @Override // android.widget.ExpandableListAdapter
    public boolean hasStableIds() {
        return true;
    }

    @Override // android.widget.ExpandableListAdapter
    public boolean isChildSelectable(int groupPosition, int childPosition) {
        return true;
    }

    @Override // android.widget.BaseExpandableListAdapter, android.widget.ExpandableListAdapter
    public void onGroupCollapsed(int groupPosition) {
        super.onGroupCollapsed(groupPosition);
        if (this.autoCollapsedGroupPosition != groupPosition) {
            this.metricsService.record(FaqMetrics.INSTANCE.tappedExpandShrink(this.pageMetric, getGroup(groupPosition).getFaqItem(), false));
            this.autoCollapsedGroupPosition = -1;
        }
    }

    @Override // android.widget.BaseExpandableListAdapter, android.widget.ExpandableListAdapter
    public void onGroupExpanded(int groupPosition) {
        super.onGroupExpanded(groupPosition);
        int i2 = this.currentExpandedGroupPosition;
        if (i2 != groupPosition && i2 != -1) {
            this.autoCollapsedGroupPosition = i2;
            this.listView.collapseGroup(i2);
        }
        this.currentExpandedGroupPosition = groupPosition;
        this.metricsService.record(FaqMetrics.INSTANCE.tappedExpandShrink(this.pageMetric, getGroup(groupPosition).getFaqItem(), true));
    }
}

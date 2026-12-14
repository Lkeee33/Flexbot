package com.amazon.rabbit.android.dvic.presentation.vehicleinspection.newsummary;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.SharedPreferences;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.CompoundButton;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.ListAdapter;
import android.widget.ListView;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.app.AppLaunchChecker$$ExternalSyntheticOutline0;
import com.amazon.meridian.button.MeridianButton;
import com.amazon.meridian.checkbox.MeridianCheckbox;
import com.amazon.meridian.text.MeridianText;
import com.amazon.meridian.toggle.MeridianToggle;
import com.amazon.rabbit.android.dvic.R;
import com.amazon.rabbit.android.dvic.business.FeatureGate;
import com.amazon.rabbit.android.dvic.business.ServerFeatureGate;
import com.amazon.rabbit.android.dvic.databinding.FragmentVehicleInspectionSummaryNewBinding;
import com.amazon.rabbit.android.dvic.presentation.vehicleinspection.models.Category;
import com.amazon.rabbit.android.dvic.presentation.vehicleinspection.models.ChecklistItem;
import com.amazon.rabbit.android.dvic.presentation.vehicleinspection.models.Location;
import com.amazon.rabbit.android.dvic.presentation.vehicleinspection.overview.ReinspectErrorType;
import com.amazon.rabbit.android.presentation.core.AlertBox;
import com.amazon.rds.alert.RDSAlert$$ExternalSyntheticLambda0;
import com.amazon.simplex.EventDispatcher;
import com.facebook.react.uimanager.ViewProps;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: NewSummaryView.kt */
/* JADX INFO: loaded from: classes4.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000\u0090\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u0000 >2\u00020\u0001:\u0002=>B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010,\u001a\u00020-2\u0006\u0010.\u001a\u00020-H\u0002J\b\u0010/\u001a\u00020\u0018H\u0002J\u0015\u00100\u001a\u0002012\u0006\u00102\u001a\u000203H\u0001¢\u0006\u0002\b4J\u0016\u00105\u001a\u0002012\f\u00106\u001a\b\u0012\u0004\u0012\u00020807H\u0002J\u0012\u00109\u001a\b\u0012\u0004\u0012\u00020807*\u00020\u0016H\u0002J\u0016\u0010:\u001a\b\u0012\u0004\u0012\u000208072\u0006\u0010;\u001a\u00020\u0018H\u0002J\u0006\u0010<\u001a\u000201R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR \u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fX\u0080.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u000e\u0010\u0015\u001a\u00020\u0016X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0018X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u001aX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u001cX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u001eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020 X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020\"X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010#\u001a\u00020$X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010%\u001a\u00020&X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010'\u001a\u00020(X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010)\u001a\n +*\u0004\u0018\u00010*0*X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006?"}, d2 = {"Lcom/amazon/rabbit/android/dvic/presentation/vehicleinspection/newsummary/NewSummaryView;", "Landroid/widget/FrameLayout;", "context", "Landroid/content/Context;", "featureGate", "Lcom/amazon/rabbit/android/dvic/business/FeatureGate;", "serverFeatureGate", "Lcom/amazon/rabbit/android/dvic/business/ServerFeatureGate;", "<init>", "(Landroid/content/Context;Lcom/amazon/rabbit/android/dvic/business/FeatureGate;Lcom/amazon/rabbit/android/dvic/business/ServerFeatureGate;)V", "getFeatureGate", "()Lcom/amazon/rabbit/android/dvic/business/FeatureGate;", "getServerFeatureGate", "()Lcom/amazon/rabbit/android/dvic/business/ServerFeatureGate;", "dispatcher", "Lcom/amazon/simplex/EventDispatcher;", "Lcom/amazon/rabbit/android/dvic/presentation/vehicleinspection/newsummary/SummaryEvent;", "getDispatcher$RabbitDriverToVehicle_Android_release", "()Lcom/amazon/simplex/EventDispatcher;", "setDispatcher$RabbitDriverToVehicle_Android_release", "(Lcom/amazon/simplex/EventDispatcher;)V", "summaryContract", "Lcom/amazon/rabbit/android/dvic/presentation/vehicleinspection/newsummary/NewSummaryContract;", "isAVIEnableAndScanPresent", "", "binding", "Lcom/amazon/rabbit/android/dvic/databinding/FragmentVehicleInspectionSummaryNewBinding;", "alertBox", "Lcom/amazon/rabbit/android/presentation/core/AlertBox;", "listView", "Landroid/widget/ListView;", "confirmCheckBox", "Lcom/amazon/meridian/checkbox/MeridianCheckbox;", "nextButton", "Lcom/amazon/meridian/button/MeridianButton;", "noIssueText", "Lcom/amazon/meridian/text/MeridianText;", "rootView", "Landroidx/constraintlayout/widget/ConstraintLayout;", "reportToggle", "Lcom/amazon/meridian/toggle/MeridianToggle;", "sharedPreferences", "Landroid/content/SharedPreferences;", "kotlin.jvm.PlatformType", "getErrorMessage", "", "recertifyError", "getToggleStateFromPreferences", "render", "", "viewState", "Lcom/amazon/rabbit/android/dvic/presentation/vehicleinspection/newsummary/SummaryViewState;", "render$RabbitDriverToVehicle_Android_release", "updateNoIssueSelectedTextVisibility", "reportedIssues", "", "Lcom/amazon/rabbit/android/dvic/presentation/vehicleinspection/models/Category;", "getCategories", "getFilteredCategories", "showAll", "notifyNewSummaryList", "SummaryListAdapter", "Companion", "RabbitDriverToVehicle-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class NewSummaryView extends FrameLayout {
    private static final String APP_PREFS = "AppPrefs";
    private static final String DVIC_SUMMARY_PAGE_TOGGLE_STATE = "DVIC_SummaryPage_ToggleState";
    private final AlertBox alertBox;
    private final FragmentVehicleInspectionSummaryNewBinding binding;
    private final MeridianCheckbox confirmCheckBox;
    public EventDispatcher<? super SummaryEvent> dispatcher;
    private final FeatureGate featureGate;
    private final boolean isAVIEnableAndScanPresent;
    private final ListView listView;
    private final MeridianButton nextButton;
    private final MeridianText noIssueText;
    private final MeridianToggle reportToggle;
    private final ConstraintLayout rootView;
    private final ServerFeatureGate serverFeatureGate;
    private final SharedPreferences sharedPreferences;
    private NewSummaryContract summaryContract;
    public static final int $stable = 8;

    /* JADX INFO: compiled from: NewSummaryView.kt */
    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0082\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0015B\u0015\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\"\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\n2\u0006\u0010\u000e\u001a\u00020\u000fH\u0016J\u0010\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0002H\u0002J\u0010\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u000b\u001a\u00020\fH\u0016R\u0017\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0016"}, d2 = {"Lcom/amazon/rabbit/android/dvic/presentation/vehicleinspection/newsummary/NewSummaryView$SummaryListAdapter;", "Landroid/widget/ArrayAdapter;", "Lcom/amazon/rabbit/android/dvic/presentation/vehicleinspection/models/Category;", "filteredCategories", "", "<init>", "(Lcom/amazon/rabbit/android/dvic/presentation/vehicleinspection/newsummary/NewSummaryView;Ljava/util/List;)V", "getFilteredCategories", "()Ljava/util/List;", "getView", "Landroid/view/View;", ViewProps.POSITION, "", "convertView", "parent", "Landroid/view/ViewGroup;", "getSelectedIssuesString", "", "category", "isEnabled", "", "ViewHolder", "RabbitDriverToVehicle-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public final class SummaryListAdapter extends ArrayAdapter<Category> {
        private final List<Category> filteredCategories;
        final /* synthetic */ NewSummaryView this$0;

        /* JADX INFO: compiled from: NewSummaryView.kt */
        @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0082\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001a\u0010\n\u001a\u00020\u0005X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\u0007\"\u0004\b\f\u0010\tR\u001a\u0010\r\u001a\u00020\u0005X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u0007\"\u0004\b\u000f\u0010\tR\u001a\u0010\u0010\u001a\u00020\u0011X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u001a\u0010\u0016\u001a\u00020\u0017X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001b¨\u0006\u001c"}, d2 = {"Lcom/amazon/rabbit/android/dvic/presentation/vehicleinspection/newsummary/NewSummaryView$SummaryListAdapter$ViewHolder;", "", "<init>", "(Lcom/amazon/rabbit/android/dvic/presentation/vehicleinspection/newsummary/NewSummaryView$SummaryListAdapter;)V", "locationTitle", "Lcom/amazon/meridian/text/MeridianText;", "getLocationTitle", "()Lcom/amazon/meridian/text/MeridianText;", "setLocationTitle", "(Lcom/amazon/meridian/text/MeridianText;)V", "categoryTitle", "getCategoryTitle", "setCategoryTitle", "selectedIssueText", "getSelectedIssueText", "setSelectedIssueText", "chevronView", "Landroid/widget/ImageView;", "getChevronView", "()Landroid/widget/ImageView;", "setChevronView", "(Landroid/widget/ImageView;)V", "divider", "Landroid/view/View;", "getDivider", "()Landroid/view/View;", "setDivider", "(Landroid/view/View;)V", "RabbitDriverToVehicle-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public final class ViewHolder {
            public MeridianText categoryTitle;
            public ImageView chevronView;
            public View divider;
            public MeridianText locationTitle;
            public MeridianText selectedIssueText;

            public ViewHolder() {
            }

            public final MeridianText getCategoryTitle() {
                MeridianText meridianText = this.categoryTitle;
                if (meridianText != null) {
                    return meridianText;
                }
                Intrinsics.throwUninitializedPropertyAccessException("categoryTitle");
                return null;
            }

            public final ImageView getChevronView() {
                ImageView imageView = this.chevronView;
                if (imageView != null) {
                    return imageView;
                }
                Intrinsics.throwUninitializedPropertyAccessException("chevronView");
                return null;
            }

            public final View getDivider() {
                View view = this.divider;
                if (view != null) {
                    return view;
                }
                Intrinsics.throwUninitializedPropertyAccessException("divider");
                return null;
            }

            public final MeridianText getLocationTitle() {
                MeridianText meridianText = this.locationTitle;
                if (meridianText != null) {
                    return meridianText;
                }
                Intrinsics.throwUninitializedPropertyAccessException("locationTitle");
                return null;
            }

            public final MeridianText getSelectedIssueText() {
                MeridianText meridianText = this.selectedIssueText;
                if (meridianText != null) {
                    return meridianText;
                }
                Intrinsics.throwUninitializedPropertyAccessException("selectedIssueText");
                return null;
            }

            public final void setCategoryTitle(MeridianText meridianText) {
                Intrinsics.checkNotNullParameter(meridianText, "<set-?>");
                this.categoryTitle = meridianText;
            }

            public final void setChevronView(ImageView imageView) {
                Intrinsics.checkNotNullParameter(imageView, "<set-?>");
                this.chevronView = imageView;
            }

            public final void setDivider(View view) {
                Intrinsics.checkNotNullParameter(view, "<set-?>");
                this.divider = view;
            }

            public final void setLocationTitle(MeridianText meridianText) {
                Intrinsics.checkNotNullParameter(meridianText, "<set-?>");
                this.locationTitle = meridianText;
            }

            public final void setSelectedIssueText(MeridianText meridianText) {
                Intrinsics.checkNotNullParameter(meridianText, "<set-?>");
                this.selectedIssueText = meridianText;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SummaryListAdapter(NewSummaryView newSummaryView, List<Category> filteredCategories) {
            super(newSummaryView.getContext(), R.layout.row_vehicle_inspection_summary_new, filteredCategories);
            Intrinsics.checkNotNullParameter(filteredCategories, "filteredCategories");
            this.this$0 = newSummaryView;
            this.filteredCategories = filteredCategories;
        }

        private final CharSequence getSelectedIssuesString(Category category) {
            String quantityString;
            List<ChecklistItem> checklist = category.getChecklist();
            ArrayList arrayList = new ArrayList();
            for (Object obj : checklist) {
                if (((ChecklistItem) obj).getFlaggedByAvi()) {
                    arrayList.add(obj);
                }
            }
            int size = arrayList.size();
            List<ChecklistItem> checklist2 = category.getChecklist();
            ArrayList arrayList2 = new ArrayList();
            for (Object obj2 : checklist2) {
                if (((ChecklistItem) obj2).getValue()) {
                    arrayList2.add(obj2);
                }
            }
            int size2 = arrayList2.size();
            if (!this.this$0.isAVIEnableAndScanPresent) {
                String quantityString2 = this.this$0.getResources().getQuantityString(R.plurals.vehicle_inspection_new_summary_page_issues, size2, Integer.valueOf(size2));
                Intrinsics.checkNotNull(quantityString2);
                return quantityString2;
            }
            if (size > 0 && size2 == 0) {
                quantityString = this.this$0.getResources().getQuantityString(R.plurals.AVI_vehicle_inspection_new_summary_page_issues_scanner, size, Integer.valueOf(size));
            } else if (size != 0 || size2 <= 0) {
                int i2 = size2 + size;
                quantityString = this.this$0.getResources().getQuantityString(R.plurals.AVI_vehicle_inspection_new_summary_page_issues_mixed, i2, Integer.valueOf(i2));
            } else {
                quantityString = this.this$0.getResources().getQuantityString(R.plurals.vehicle_inspection_new_summary_page_issues_manual, size2, Integer.valueOf(size2));
            }
            Intrinsics.checkNotNull(quantityString);
            return quantityString;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void getView$lambda$2(SummaryListAdapter summaryListAdapter, int i2, NewSummaryView newSummaryView, View view) {
            newSummaryView.getDispatcher$RabbitDriverToVehicle_Android_release().dispatchEvent(new SummaryEvent.CheckListCategorySelected(new IssueIds(summaryListAdapter.filteredCategories.get(i2).getCategoryId(), summaryListAdapter.filteredCategories.get(i2).getLocationTitle())));
        }

        public final List<Category> getFilteredCategories() {
            return this.filteredCategories;
        }

        @Override // android.widget.ArrayAdapter, android.widget.Adapter
        public View getView(final int position, View convertView, ViewGroup parent) {
            ViewHolder viewHolder;
            Intrinsics.checkNotNullParameter(parent, "parent");
            if (convertView == null) {
                convertView = LayoutInflater.from(getContext()).inflate(R.layout.row_vehicle_inspection_summary_new, parent, false);
                Intrinsics.checkNotNull(convertView);
                viewHolder = new ViewHolder();
                View viewFindViewById = convertView.findViewById(R.id.location_title);
                Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
                viewHolder.setLocationTitle((MeridianText) viewFindViewById);
                View viewFindViewById2 = convertView.findViewById(R.id.category_title);
                Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
                viewHolder.setCategoryTitle((MeridianText) viewFindViewById2);
                View viewFindViewById3 = convertView.findViewById(R.id.selected_issues_text);
                Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
                viewHolder.setSelectedIssueText((MeridianText) viewFindViewById3);
                View viewFindViewById4 = convertView.findViewById(R.id.category_title_chevron);
                Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
                viewHolder.setChevronView((ImageView) viewFindViewById4);
                View viewFindViewById5 = convertView.findViewById(R.id.divider);
                Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "findViewById(...)");
                viewHolder.setDivider(viewFindViewById5);
                convertView.setTag(viewHolder);
            } else {
                Object tag = convertView.getTag();
                Intrinsics.checkNotNull(tag, "null cannot be cast to non-null type com.amazon.rabbit.android.dvic.presentation.vehicleinspection.newsummary.NewSummaryView.SummaryListAdapter.ViewHolder");
                viewHolder = (ViewHolder) tag;
            }
            if (position <= 0 || !Intrinsics.areEqual(this.filteredCategories.get(position).getLocationTitle(), this.filteredCategories.get(position - 1).getLocationTitle())) {
                viewHolder.getLocationTitle().setVisibility(0);
            } else {
                viewHolder.getLocationTitle().setVisibility(8);
            }
            viewHolder.getLocationTitle().setText(this.filteredCategories.get(position).getLocationTitle());
            viewHolder.getCategoryTitle().setText(this.filteredCategories.get(position).getCategoryTitle());
            List<ChecklistItem> checklist = this.filteredCategories.get(position).getChecklist();
            NewSummaryView newSummaryView = this.this$0;
            if ((checklist instanceof Collection) && checklist.isEmpty()) {
                viewHolder.getSelectedIssueText().setVisibility(8);
            } else {
                for (ChecklistItem checklistItem : checklist) {
                    if (checklistItem.getValue() || (newSummaryView.isAVIEnableAndScanPresent && checklistItem.getFlaggedByAvi())) {
                        viewHolder.getSelectedIssueText().setVisibility(0);
                        MeridianText selectedIssueText = viewHolder.getSelectedIssueText();
                        selectedIssueText.setTextSize(this.this$0.getResources().getDimension(R.dimen.selected_issues_text_size));
                        selectedIssueText.setText(" " + ((Object) getSelectedIssuesString(this.filteredCategories.get(position))));
                    }
                }
                viewHolder.getSelectedIssueText().setVisibility(8);
            }
            MeridianText categoryTitle = viewHolder.getCategoryTitle();
            final NewSummaryView newSummaryView2 = this.this$0;
            categoryTitle.setOnClickListener(new View.OnClickListener() { // from class: com.amazon.rabbit.android.dvic.presentation.vehicleinspection.newsummary.NewSummaryView$SummaryListAdapter$$ExternalSyntheticLambda0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    NewSummaryView.SummaryListAdapter.getView$lambda$2(this.f$0, position, newSummaryView2, view);
                }
            });
            return convertView;
        }

        @Override // android.widget.BaseAdapter, android.widget.ListAdapter
        public boolean isEnabled(int position) {
            return false;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NewSummaryView(Context context, FeatureGate featureGate, ServerFeatureGate serverFeatureGate) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(featureGate, "featureGate");
        Intrinsics.checkNotNullParameter(serverFeatureGate, "serverFeatureGate");
        this.featureGate = featureGate;
        this.serverFeatureGate = serverFeatureGate;
        this.isAVIEnableAndScanPresent = serverFeatureGate.isUsingPostTripAvi() && featureGate.getIsAviWebLabEnabledFirstVariation() && serverFeatureGate.isAviScanPresent();
        FragmentVehicleInspectionSummaryNewBinding fragmentVehicleInspectionSummaryNewBindingInflate = FragmentVehicleInspectionSummaryNewBinding.inflate(LayoutInflater.from(context), this, true);
        Intrinsics.checkNotNullExpressionValue(fragmentVehicleInspectionSummaryNewBindingInflate, "inflate(...)");
        this.binding = fragmentVehicleInspectionSummaryNewBindingInflate;
        AlertBox summaryAlertNotification = fragmentVehicleInspectionSummaryNewBindingInflate.summaryAlertNotification;
        Intrinsics.checkNotNullExpressionValue(summaryAlertNotification, "summaryAlertNotification");
        this.alertBox = summaryAlertNotification;
        ListView summaryListview = fragmentVehicleInspectionSummaryNewBindingInflate.summaryListview;
        Intrinsics.checkNotNullExpressionValue(summaryListview, "summaryListview");
        this.listView = summaryListview;
        MeridianCheckbox confirmCheckbox = fragmentVehicleInspectionSummaryNewBindingInflate.confirmCheckbox;
        Intrinsics.checkNotNullExpressionValue(confirmCheckbox, "confirmCheckbox");
        this.confirmCheckBox = confirmCheckbox;
        MeridianButton summaryNextButton = fragmentVehicleInspectionSummaryNewBindingInflate.summaryNextButton;
        Intrinsics.checkNotNullExpressionValue(summaryNextButton, "summaryNextButton");
        this.nextButton = summaryNextButton;
        MeridianText noInspectionIssueBody = fragmentVehicleInspectionSummaryNewBindingInflate.noInspectionIssueBody;
        Intrinsics.checkNotNullExpressionValue(noInspectionIssueBody, "noInspectionIssueBody");
        this.noIssueText = noInspectionIssueBody;
        ConstraintLayout summaryRootView = fragmentVehicleInspectionSummaryNewBindingInflate.summaryRootView;
        Intrinsics.checkNotNullExpressionValue(summaryRootView, "summaryRootView");
        this.rootView = summaryRootView;
        MeridianToggle reportToggle = fragmentVehicleInspectionSummaryNewBindingInflate.reportToggle;
        Intrinsics.checkNotNullExpressionValue(reportToggle, "reportToggle");
        this.reportToggle = reportToggle;
        this.sharedPreferences = context.getSharedPreferences(APP_PREFS, 0);
        confirmCheckbox.setOnCheckedChangeListener(new MeridianCheckbox.OnCheckedChangeListener() { // from class: com.amazon.rabbit.android.dvic.presentation.vehicleinspection.newsummary.NewSummaryView$checkBoxListener$1
            @Override // com.amazon.meridian.checkbox.MeridianCheckbox.OnCheckedChangeListener
            public void onCheckedChanged(MeridianCheckbox view, boolean isChecked) {
                Intrinsics.checkNotNullParameter(view, "view");
                this.this$0.nextButton.setEnabled(isChecked);
            }
        });
        reportToggle.setChecked(getToggleStateFromPreferences());
        summaryNextButton.setOnClickListener(new RDSAlert$$ExternalSyntheticLambda0(this, 1));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void _init_$lambda$0(NewSummaryView newSummaryView, View view) {
        newSummaryView.nextButton.setEnabled(false);
        newSummaryView.getDispatcher$RabbitDriverToVehicle_Android_release().dispatchEvent(SummaryEvent.Confirmed.INSTANCE);
    }

    private final List<Category> getCategories(NewSummaryContract newSummaryContract) {
        List<Location> locations = newSummaryContract.getInspectionTemplate().getLocations();
        ArrayList arrayList = new ArrayList();
        for (Location location : locations) {
            Iterator<T> it = location.getCategories().iterator();
            while (it.hasNext()) {
                ((Category) it.next()).setLocationTitle(location.getLocationTitle());
            }
            CollectionsKt__MutableCollectionsKt.addAll(arrayList, location.getCategories());
        }
        return arrayList;
    }

    private final String getErrorMessage(String recertifyError) {
        if (Intrinsics.areEqual(recertifyError, ReinspectErrorType.OFFLINE.getErrorType())) {
            String string = getContext().getString(R.string.reinspect_offline);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            return string;
        }
        String string2 = getContext().getString(R.string.reinspect_default_message);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        return string2;
    }

    private final List<Category> getFilteredCategories(boolean showAll) {
        NewSummaryContract newSummaryContract = null;
        if (showAll) {
            NewSummaryContract newSummaryContract2 = this.summaryContract;
            if (newSummaryContract2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("summaryContract");
            } else {
                newSummaryContract = newSummaryContract2;
            }
            return getCategories(newSummaryContract);
        }
        NewSummaryContract newSummaryContract3 = this.summaryContract;
        if (newSummaryContract3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("summaryContract");
        } else {
            newSummaryContract = newSummaryContract3;
        }
        List<Category> categories = getCategories(newSummaryContract);
        ArrayList arrayList = new ArrayList();
        for (Object obj : categories) {
            List<ChecklistItem> checklist = ((Category) obj).getChecklist();
            boolean z2 = false;
            if (!(checklist instanceof Collection) || !checklist.isEmpty()) {
                for (ChecklistItem checklistItem : checklist) {
                    if (this.isAVIEnableAndScanPresent ? checklistItem.getValue() || checklistItem.getFlaggedByAvi() : checklistItem.getValue()) {
                        z2 = true;
                        break;
                    }
                }
            }
            if (z2) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    private final boolean getToggleStateFromPreferences() {
        return this.sharedPreferences.getBoolean(DVIC_SUMMARY_PAGE_TOGGLE_STATE, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean render$lambda$0(View view, MotionEvent motionEvent) {
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void render$lambda$1(NewSummaryView newSummaryView, CompoundButton compoundButton, boolean z2) {
        Intrinsics.checkNotNullParameter(compoundButton, "<unused var>");
        AppLaunchChecker$$ExternalSyntheticOutline0.m(newSummaryView.sharedPreferences, DVIC_SUMMARY_PAGE_TOGGLE_STATE, z2);
        ListAdapter adapter = newSummaryView.listView.getAdapter();
        Intrinsics.checkNotNull(adapter, "null cannot be cast to non-null type com.amazon.rabbit.android.dvic.presentation.vehicleinspection.newsummary.NewSummaryView.SummaryListAdapter");
        SummaryListAdapter summaryListAdapter = (SummaryListAdapter) adapter;
        List<Category> filteredCategories = newSummaryView.getFilteredCategories(z2);
        summaryListAdapter.getFilteredCategories().clear();
        summaryListAdapter.getFilteredCategories().addAll(filteredCategories);
        newSummaryView.updateNoIssueSelectedTextVisibility(filteredCategories);
        summaryListAdapter.notifyDataSetChanged();
    }

    private final void updateNoIssueSelectedTextVisibility(List<Category> reportedIssues) {
        if (reportedIssues.isEmpty()) {
            this.noIssueText.setVisibility(0);
        } else {
            this.noIssueText.setVisibility(8);
        }
    }

    public final EventDispatcher<SummaryEvent> getDispatcher$RabbitDriverToVehicle_Android_release() {
        EventDispatcher eventDispatcher = this.dispatcher;
        if (eventDispatcher != null) {
            return eventDispatcher;
        }
        Intrinsics.throwUninitializedPropertyAccessException("dispatcher");
        return null;
    }

    public final FeatureGate getFeatureGate() {
        return this.featureGate;
    }

    public final ServerFeatureGate getServerFeatureGate() {
        return this.serverFeatureGate;
    }

    public final void notifyNewSummaryList() {
        List<Category> filteredCategories = getFilteredCategories(this.reportToggle.isChecked());
        updateNoIssueSelectedTextVisibility(filteredCategories);
        this.listView.setAdapter((ListAdapter) new SummaryListAdapter(this, CollectionsKt___CollectionsKt.toMutableList((Collection) filteredCategories)));
    }

    @SuppressLint({"ClickableViewAccessibility"})
    public final void render$RabbitDriverToVehicle_Android_release(SummaryViewState viewState) {
        Intrinsics.checkNotNullParameter(viewState, "viewState");
        this.rootView.setOnTouchListener(new NewSummaryView$$ExternalSyntheticLambda1());
        if (!(viewState instanceof SummaryViewState.Setup)) {
            if (!(viewState instanceof SummaryViewState.NetworkError)) {
                throw new NoWhenBranchMatchedException();
            }
            this.alertBox.setMessage(getErrorMessage(ReinspectErrorType.OFFLINE.getErrorType()));
            this.alertBox.setVisibility(0);
            this.nextButton.setEnabled(this.confirmCheckBox.getMChecked());
            return;
        }
        NewSummaryContract summaryContract = ((SummaryViewState.Setup) viewState).getSummaryContract();
        this.summaryContract = summaryContract;
        NewSummaryContract newSummaryContract = null;
        if (summaryContract == null) {
            Intrinsics.throwUninitializedPropertyAccessException("summaryContract");
            summaryContract = null;
        }
        if (summaryContract.getReinspectError() != null) {
            AlertBox alertBox = this.alertBox;
            NewSummaryContract newSummaryContract2 = this.summaryContract;
            if (newSummaryContract2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("summaryContract");
            } else {
                newSummaryContract = newSummaryContract2;
            }
            String reinspectError = newSummaryContract.getReinspectError();
            Intrinsics.checkNotNull(reinspectError);
            alertBox.setMessage(getErrorMessage(reinspectError));
            this.alertBox.setVisibility(0);
        } else {
            this.alertBox.setVisibility(8);
        }
        this.confirmCheckBox.setChecked(false);
        this.nextButton.setEnabled(false);
        this.reportToggle.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.amazon.rabbit.android.dvic.presentation.vehicleinspection.newsummary.NewSummaryView$$ExternalSyntheticLambda2
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z2) {
                NewSummaryView.render$lambda$1(this.f$0, compoundButton, z2);
            }
        });
        List<Category> filteredCategories = getFilteredCategories(this.reportToggle.isChecked());
        updateNoIssueSelectedTextVisibility(filteredCategories);
        this.listView.setAdapter((ListAdapter) new SummaryListAdapter(this, CollectionsKt___CollectionsKt.toMutableList((Collection) filteredCategories)));
    }

    public final void setDispatcher$RabbitDriverToVehicle_Android_release(EventDispatcher<? super SummaryEvent> eventDispatcher) {
        Intrinsics.checkNotNullParameter(eventDispatcher, "<set-?>");
        this.dispatcher = eventDispatcher;
    }
}

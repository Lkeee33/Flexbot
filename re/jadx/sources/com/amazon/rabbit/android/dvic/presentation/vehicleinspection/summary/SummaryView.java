package com.amazon.rabbit.android.dvic.presentation.vehicleinspection.summary;

import android.annotation.SuppressLint;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.FrameLayout;
import android.widget.ListAdapter;
import android.widget.ListView;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.amazon.meridian.button.MeridianButton;
import com.amazon.meridian.checkbox.MeridianCheckbox;
import com.amazon.meridian.text.MeridianText;
import com.amazon.rabbit.android.dvic.R;
import com.amazon.rabbit.android.dvic.databinding.FragmentVehicleInspectionSummaryBinding;
import com.amazon.rabbit.android.dvic.presentation.vehicleinspection.models.Category;
import com.amazon.rabbit.android.dvic.presentation.vehicleinspection.models.ChecklistItem;
import com.amazon.rabbit.android.dvic.presentation.vehicleinspection.models.Location;
import com.amazon.rabbit.android.dvic.presentation.vehicleinspection.overview.ReinspectErrorType;
import com.amazon.rabbit.android.presentation.core.AlertBox;
import com.amazon.rabbit.android.shared.view.InfoTipOverlay$$ExternalSyntheticLambda1;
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
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SummaryView.kt */
/* JADX INFO: loaded from: classes4.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001:\u0001%B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020\u001eH\u0002J\u0015\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020#H\u0001¢\u0006\u0002\b$R \u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0080.¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u000e\u0010\r\u001a\u00020\u000eX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0016X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0018X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u001aX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u001cX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006&"}, d2 = {"Lcom/amazon/rabbit/android/dvic/presentation/vehicleinspection/summary/SummaryView;", "Landroid/widget/FrameLayout;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "dispatcher", "Lcom/amazon/simplex/EventDispatcher;", "Lcom/amazon/rabbit/android/dvic/presentation/vehicleinspection/summary/SummaryEvent;", "getDispatcher$RabbitDriverToVehicle_Android_release", "()Lcom/amazon/simplex/EventDispatcher;", "setDispatcher$RabbitDriverToVehicle_Android_release", "(Lcom/amazon/simplex/EventDispatcher;)V", "summaryContract", "Lcom/amazon/rabbit/android/dvic/presentation/vehicleinspection/summary/SummaryContract;", "binding", "Lcom/amazon/rabbit/android/dvic/databinding/FragmentVehicleInspectionSummaryBinding;", "alertBox", "Lcom/amazon/rabbit/android/presentation/core/AlertBox;", "listView", "Landroid/widget/ListView;", "confirmCheckBox", "Lcom/amazon/meridian/checkbox/MeridianCheckbox;", "nextButton", "Lcom/amazon/meridian/button/MeridianButton;", "noIssueText", "Lcom/amazon/meridian/text/MeridianText;", "rootView", "Landroidx/constraintlayout/widget/ConstraintLayout;", "getErrorMessage", "", "recertifyError", "render", "", "viewState", "Lcom/amazon/rabbit/android/dvic/presentation/vehicleinspection/summary/SummaryViewState;", "render$RabbitDriverToVehicle_Android_release", "SummaryListAdapter", "RabbitDriverToVehicle-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class SummaryView extends FrameLayout {
    public static final int $stable = 8;
    private final AlertBox alertBox;
    private final FragmentVehicleInspectionSummaryBinding binding;
    private final MeridianCheckbox confirmCheckBox;
    public EventDispatcher<? super SummaryEvent> dispatcher;
    private final ListView listView;
    private final MeridianButton nextButton;
    private final MeridianText noIssueText;
    private final ConstraintLayout rootView;
    private SummaryContract summaryContract;

    /* JADX INFO: compiled from: SummaryView.kt */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0082\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0012B\u0015\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\"\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\n2\u0006\u0010\u000e\u001a\u00020\u000fH\u0016J\u0010\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u000b\u001a\u00020\fH\u0016R\u0017\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/amazon/rabbit/android/dvic/presentation/vehicleinspection/summary/SummaryView$SummaryListAdapter;", "Landroid/widget/ArrayAdapter;", "Lcom/amazon/rabbit/android/dvic/presentation/vehicleinspection/models/Category;", "filteredCategories", "", "<init>", "(Lcom/amazon/rabbit/android/dvic/presentation/vehicleinspection/summary/SummaryView;Ljava/util/List;)V", "getFilteredCategories", "()Ljava/util/List;", "getView", "Landroid/view/View;", ViewProps.POSITION, "", "convertView", "parent", "Landroid/view/ViewGroup;", "isEnabled", "", "ViewHolder", "RabbitDriverToVehicle-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public final class SummaryListAdapter extends ArrayAdapter<Category> {
        private final List<Category> filteredCategories;
        final /* synthetic */ SummaryView this$0;

        /* JADX INFO: compiled from: SummaryView.kt */
        @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0082\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001a\u0010\n\u001a\u00020\u0005X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\u0007\"\u0004\b\f\u0010\tR\u001a\u0010\r\u001a\u00020\u0005X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u0007\"\u0004\b\u000f\u0010\tR\u001a\u0010\u0010\u001a\u00020\u0011X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"Lcom/amazon/rabbit/android/dvic/presentation/vehicleinspection/summary/SummaryView$SummaryListAdapter$ViewHolder;", "", "<init>", "(Lcom/amazon/rabbit/android/dvic/presentation/vehicleinspection/summary/SummaryView$SummaryListAdapter;)V", "locationTitle", "Lcom/amazon/meridian/text/MeridianText;", "getLocationTitle", "()Lcom/amazon/meridian/text/MeridianText;", "setLocationTitle", "(Lcom/amazon/meridian/text/MeridianText;)V", "categoryTitle", "getCategoryTitle", "setCategoryTitle", "checklistItems", "getChecklistItems", "setChecklistItems", "divider", "Landroid/view/View;", "getDivider", "()Landroid/view/View;", "setDivider", "(Landroid/view/View;)V", "RabbitDriverToVehicle-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public final class ViewHolder {
            public MeridianText categoryTitle;
            public MeridianText checklistItems;
            public View divider;
            public MeridianText locationTitle;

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

            public final MeridianText getChecklistItems() {
                MeridianText meridianText = this.checklistItems;
                if (meridianText != null) {
                    return meridianText;
                }
                Intrinsics.throwUninitializedPropertyAccessException("checklistItems");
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

            public final void setCategoryTitle(MeridianText meridianText) {
                Intrinsics.checkNotNullParameter(meridianText, "<set-?>");
                this.categoryTitle = meridianText;
            }

            public final void setChecklistItems(MeridianText meridianText) {
                Intrinsics.checkNotNullParameter(meridianText, "<set-?>");
                this.checklistItems = meridianText;
            }

            public final void setDivider(View view) {
                Intrinsics.checkNotNullParameter(view, "<set-?>");
                this.divider = view;
            }

            public final void setLocationTitle(MeridianText meridianText) {
                Intrinsics.checkNotNullParameter(meridianText, "<set-?>");
                this.locationTitle = meridianText;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SummaryListAdapter(SummaryView summaryView, List<Category> filteredCategories) {
            super(summaryView.getContext(), R.layout.row_vehicle_inspection_summary, filteredCategories);
            Intrinsics.checkNotNullParameter(filteredCategories, "filteredCategories");
            this.this$0 = summaryView;
            this.filteredCategories = filteredCategories;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final CharSequence getView$lambda$1(SummaryListAdapter summaryListAdapter, ChecklistItem it) {
            Intrinsics.checkNotNullParameter(it, "it");
            String string = summaryListAdapter.getContext().getString(R.string.vehicle_inspection_summary_checklist_item, it.getChecklistDescription());
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            return string;
        }

        public final List<Category> getFilteredCategories() {
            return this.filteredCategories;
        }

        @Override // android.widget.ArrayAdapter, android.widget.Adapter
        public View getView(int position, View convertView, ViewGroup parent) {
            ViewHolder viewHolder;
            Intrinsics.checkNotNullParameter(parent, "parent");
            if (convertView == null) {
                convertView = LayoutInflater.from(getContext()).inflate(R.layout.row_vehicle_inspection_summary, parent, false);
                Intrinsics.checkNotNull(convertView);
                viewHolder = new ViewHolder();
                View viewFindViewById = convertView.findViewById(R.id.location_title);
                Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
                viewHolder.setLocationTitle((MeridianText) viewFindViewById);
                View viewFindViewById2 = convertView.findViewById(R.id.category_title);
                Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
                viewHolder.setCategoryTitle((MeridianText) viewFindViewById2);
                View viewFindViewById3 = convertView.findViewById(R.id.checklist_items);
                Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
                viewHolder.setChecklistItems((MeridianText) viewFindViewById3);
                View viewFindViewById4 = convertView.findViewById(R.id.divider);
                Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
                viewHolder.setDivider(viewFindViewById4);
                convertView.setTag(viewHolder);
            } else {
                Object tag = convertView.getTag();
                Intrinsics.checkNotNull(tag, "null cannot be cast to non-null type com.amazon.rabbit.android.dvic.presentation.vehicleinspection.summary.SummaryView.SummaryListAdapter.ViewHolder");
                viewHolder = (ViewHolder) tag;
            }
            if (position <= 0 || !Intrinsics.areEqual(this.filteredCategories.get(position).getLocationTitle(), this.filteredCategories.get(position - 1).getLocationTitle())) {
                viewHolder.getLocationTitle().setVisibility(0);
            } else {
                viewHolder.getLocationTitle().setVisibility(8);
            }
            if (position >= this.filteredCategories.size() - 1 || !Intrinsics.areEqual(this.filteredCategories.get(position).getLocationTitle(), this.filteredCategories.get(position + 1).getLocationTitle())) {
                viewHolder.getDivider().setVisibility(0);
            } else {
                viewHolder.getDivider().setVisibility(8);
            }
            viewHolder.getLocationTitle().setText(this.filteredCategories.get(position).getLocationTitle());
            viewHolder.getCategoryTitle().setText(this.filteredCategories.get(position).getCategoryTitle());
            MeridianText checklistItems = viewHolder.getChecklistItems();
            List<ChecklistItem> checklist = this.filteredCategories.get(position).getChecklist();
            ArrayList arrayList = new ArrayList();
            for (Object obj : checklist) {
                if (((ChecklistItem) obj).getValue()) {
                    arrayList.add(obj);
                }
            }
            checklistItems.setText(CollectionsKt___CollectionsKt.joinToString$default(arrayList, "\n", null, null, 0, null, new Function1() { // from class: com.amazon.rabbit.android.dvic.presentation.vehicleinspection.summary.SummaryView$SummaryListAdapter$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return SummaryView.SummaryListAdapter.getView$lambda$1(this.f$0, (ChecklistItem) obj2);
                }
            }, 30, null));
            return convertView;
        }

        @Override // android.widget.BaseAdapter, android.widget.ListAdapter
        public boolean isEnabled(int position) {
            return false;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SummaryView(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        FragmentVehicleInspectionSummaryBinding fragmentVehicleInspectionSummaryBindingInflate = FragmentVehicleInspectionSummaryBinding.inflate(LayoutInflater.from(context), this, true);
        Intrinsics.checkNotNullExpressionValue(fragmentVehicleInspectionSummaryBindingInflate, "inflate(...)");
        this.binding = fragmentVehicleInspectionSummaryBindingInflate;
        AlertBox summaryAlertNotification = fragmentVehicleInspectionSummaryBindingInflate.summaryAlertNotification;
        Intrinsics.checkNotNullExpressionValue(summaryAlertNotification, "summaryAlertNotification");
        this.alertBox = summaryAlertNotification;
        ListView summaryListview = fragmentVehicleInspectionSummaryBindingInflate.summaryListview;
        Intrinsics.checkNotNullExpressionValue(summaryListview, "summaryListview");
        this.listView = summaryListview;
        MeridianCheckbox confirmCheckbox = fragmentVehicleInspectionSummaryBindingInflate.confirmCheckbox;
        Intrinsics.checkNotNullExpressionValue(confirmCheckbox, "confirmCheckbox");
        this.confirmCheckBox = confirmCheckbox;
        MeridianButton summaryNextButton = fragmentVehicleInspectionSummaryBindingInflate.summaryNextButton;
        Intrinsics.checkNotNullExpressionValue(summaryNextButton, "summaryNextButton");
        this.nextButton = summaryNextButton;
        MeridianText noInspectionIssueBody = fragmentVehicleInspectionSummaryBindingInflate.noInspectionIssueBody;
        Intrinsics.checkNotNullExpressionValue(noInspectionIssueBody, "noInspectionIssueBody");
        this.noIssueText = noInspectionIssueBody;
        ConstraintLayout summaryRootView = fragmentVehicleInspectionSummaryBindingInflate.summaryRootView;
        Intrinsics.checkNotNullExpressionValue(summaryRootView, "summaryRootView");
        this.rootView = summaryRootView;
        confirmCheckbox.setOnCheckedChangeListener(new MeridianCheckbox.OnCheckedChangeListener() { // from class: com.amazon.rabbit.android.dvic.presentation.vehicleinspection.summary.SummaryView$checkBoxListener$1
            @Override // com.amazon.meridian.checkbox.MeridianCheckbox.OnCheckedChangeListener
            public void onCheckedChanged(MeridianCheckbox view, boolean isChecked) {
                Intrinsics.checkNotNullParameter(view, "view");
                this.this$0.nextButton.setEnabled(isChecked);
            }
        });
        summaryNextButton.setOnClickListener(new InfoTipOverlay$$ExternalSyntheticLambda1(this, 2));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void _init_$lambda$0(SummaryView summaryView, View view) {
        summaryView.nextButton.setEnabled(false);
        summaryView.getDispatcher$RabbitDriverToVehicle_Android_release().dispatchEvent(SummaryEvent.Confirmed.INSTANCE);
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

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean render$lambda$0(View view, MotionEvent motionEvent) {
        return true;
    }

    public final EventDispatcher<SummaryEvent> getDispatcher$RabbitDriverToVehicle_Android_release() {
        EventDispatcher eventDispatcher = this.dispatcher;
        if (eventDispatcher != null) {
            return eventDispatcher;
        }
        Intrinsics.throwUninitializedPropertyAccessException("dispatcher");
        return null;
    }

    @SuppressLint({"ClickableViewAccessibility"})
    public final void render$RabbitDriverToVehicle_Android_release(SummaryViewState viewState) {
        Intrinsics.checkNotNullParameter(viewState, "viewState");
        this.rootView.setOnTouchListener(new SummaryView$$ExternalSyntheticLambda1());
        if (!(viewState instanceof SummaryViewState.Setup)) {
            if (!(viewState instanceof SummaryViewState.NetworkError)) {
                throw new NoWhenBranchMatchedException();
            }
            this.alertBox.setMessage(getErrorMessage(ReinspectErrorType.OFFLINE.getErrorType()));
            this.alertBox.setVisibility(0);
            this.nextButton.setEnabled(this.confirmCheckBox.getMChecked());
            return;
        }
        SummaryContract summaryContract = ((SummaryViewState.Setup) viewState).getSummaryContract();
        this.summaryContract = summaryContract;
        SummaryContract summaryContract2 = null;
        if (summaryContract == null) {
            Intrinsics.throwUninitializedPropertyAccessException("summaryContract");
            summaryContract = null;
        }
        String reinspectError = summaryContract.getReinspectError();
        if (reinspectError != null) {
            this.alertBox.setMessage(getErrorMessage(reinspectError));
            this.alertBox.setVisibility(0);
        } else {
            this.alertBox.setVisibility(8);
        }
        this.confirmCheckBox.setChecked(false);
        this.nextButton.setEnabled(false);
        SummaryContract summaryContract3 = this.summaryContract;
        if (summaryContract3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("summaryContract");
        } else {
            summaryContract2 = summaryContract3;
        }
        List<Location> locations = summaryContract2.getInspectionTemplate().getLocations();
        ArrayList arrayList = new ArrayList();
        for (Location location : locations) {
            Iterator<T> it = location.getCategories().iterator();
            while (it.hasNext()) {
                ((Category) it.next()).setLocationTitle(location.getLocationTitle());
            }
            CollectionsKt__MutableCollectionsKt.addAll(arrayList, location.getCategories());
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            List<ChecklistItem> checklist = ((Category) obj).getChecklist();
            if (!(checklist instanceof Collection) || !checklist.isEmpty()) {
                Iterator<T> it2 = checklist.iterator();
                while (it2.hasNext()) {
                    if (((ChecklistItem) it2.next()).getValue()) {
                        arrayList2.add(obj);
                        break;
                    }
                }
            }
        }
        if (arrayList2.isEmpty()) {
            this.noIssueText.setVisibility(0);
        } else {
            this.noIssueText.setVisibility(8);
            this.listView.setAdapter((ListAdapter) new SummaryListAdapter(this, arrayList2));
        }
    }

    public final void setDispatcher$RabbitDriverToVehicle_Android_release(EventDispatcher<? super SummaryEvent> eventDispatcher) {
        Intrinsics.checkNotNullParameter(eventDispatcher, "<set-?>");
        this.dispatcher = eventDispatcher;
    }
}

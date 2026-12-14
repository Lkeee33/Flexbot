package com.amazon.rabbit.android.presentation.delivery.group.row;

import a.G$$ExternalSyntheticOutline0;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import com.amazon.meridian.checkbox.MeridianCheckbox;
import com.amazon.rabbit.android.data.ptrs.model.TransportRequest;
import com.amazon.rabbit.android.data.stops.model.Substop;
import com.amazon.rabbit.android.lasthundredyards.models.legacy.StopDetailType;
import com.amazon.rabbit.android.lasthundredyards.shared.notes.ui.AccessInfoDisplayConfig;
import com.amazon.rabbit.android.lasthundredyards.shared.notes.ui.PackageNoteDetailsView;
import com.amazon.rabbit.android.presentation.view.SubstopAddressDetailsView;
import com.amazon.rabbit.databinding.RowGroupSelectionActionableDeliveryBinding;
import java.util.List;

/* JADX INFO: loaded from: classes9.dex */
public class ActionableDeliveryRow implements DeliveryRow {
    private static final String METRIC_SCREEN_TAG = "actionable_delivery_row";
    private static final String TAG = "ActionableDeliveryRow";
    RowGroupSelectionActionableDeliveryBinding binding;
    private final Callbacks mCallbacks;
    private final Context mContext;
    public boolean mIsSelected;
    public final Substop mSubstop;
    private final List<TransportRequest> mTransportRequests;

    public interface Callbacks {
        void onChangeCheckboxSelection(ActionableDeliveryRow actionableDeliveryRow);

        void onSubstopSelection(Substop substop);
    }

    public static class ViewHolder {
        SubstopAddressDetailsView addressDetailsView;
        PackageNoteDetailsView instructionsDetailView;
        LinearLayout instructionsLayout;
        ActionableDeliveryRow rowData;
        MeridianCheckbox selectCheckBox;

        public ViewHolder(RowGroupSelectionActionableDeliveryBinding rowGroupSelectionActionableDeliveryBinding) {
            MeridianCheckbox meridianCheckbox = rowGroupSelectionActionableDeliveryBinding.groupSelectionCheckbox;
            this.selectCheckBox = meridianCheckbox;
            this.addressDetailsView = rowGroupSelectionActionableDeliveryBinding.groupSelectionPendingDeliveryAddressView;
            this.instructionsDetailView = rowGroupSelectionActionableDeliveryBinding.groupSelectionCustomerInstructions;
            this.instructionsLayout = rowGroupSelectionActionableDeliveryBinding.groupSelectionInstructionsLayout;
            meridianCheckbox.setOnClickListener(new View.OnClickListener() { // from class: com.amazon.rabbit.android.presentation.delivery.group.row.ActionableDeliveryRow$ViewHolder$$ExternalSyntheticLambda0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.f$0.lambda$new$0(view);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void bindData(ActionableDeliveryRow actionableDeliveryRow) {
            this.rowData = actionableDeliveryRow;
            this.addressDetailsView.setData(actionableDeliveryRow.mSubstop, actionableDeliveryRow.mTransportRequests);
            this.selectCheckBox.setChecked(actionableDeliveryRow.mIsSelected);
            if (actionableDeliveryRow.mSubstop == null ? this.instructionsDetailView.bindInstructionsForTR(StopDetailType.DELIVERY, actionableDeliveryRow.mTransportRequests, AccessInfoDisplayConfig.SHOW_ALL, ActionableDeliveryRow.METRIC_SCREEN_TAG) : this.instructionsDetailView.bindInstructionsForSubstop(StopDetailType.DELIVERY, actionableDeliveryRow.mTransportRequests, actionableDeliveryRow.mSubstop, AccessInfoDisplayConfig.SHOW_ALL, ActionableDeliveryRow.METRIC_SCREEN_TAG, null)) {
                this.instructionsLayout.setVisibility(0);
            } else {
                this.instructionsLayout.setVisibility(8);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$new$0(View view) {
            if (view instanceof MeridianCheckbox) {
                onSelectCheckbox((MeridianCheckbox) view);
            }
        }

        public void onSelectCheckbox(MeridianCheckbox meridianCheckbox) {
            ActionableDeliveryRow actionableDeliveryRow = this.rowData;
            if (actionableDeliveryRow != null) {
                actionableDeliveryRow.mIsSelected = meridianCheckbox.isChecked();
                this.rowData.mCallbacks.onChangeCheckboxSelection(this.rowData);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ActionableDeliveryRow(@NonNull Context context, @NonNull Substop substop, @NonNull List<TransportRequest> list, @NonNull BaseAdapter baseAdapter) {
        this.mContext = context;
        this.mSubstop = substop;
        this.mTransportRequests = list;
        if (!(baseAdapter instanceof Callbacks)) {
            throw new IllegalArgumentException(G$$ExternalSyntheticOutline0.m(new StringBuilder("Fragment must implement "), TAG, "'s callbacks."));
        }
        this.mCallbacks = (Callbacks) baseAdapter;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$getView$0(View view) {
        ActionableDeliveryRow actionableDeliveryRow = ((ViewHolder) view.getTag()).rowData;
        actionableDeliveryRow.mCallbacks.onSubstopSelection(actionableDeliveryRow.mSubstop);
    }

    @Override // com.amazon.rabbit.android.presentation.delivery.group.row.DeliveryRow
    public View getView(LayoutInflater layoutInflater, View view, ViewGroup viewGroup) {
        ViewHolder viewHolder;
        if (view == null) {
            RowGroupSelectionActionableDeliveryBinding rowGroupSelectionActionableDeliveryBindingInflate = RowGroupSelectionActionableDeliveryBinding.inflate(layoutInflater, viewGroup, false);
            this.binding = rowGroupSelectionActionableDeliveryBindingInflate;
            view = rowGroupSelectionActionableDeliveryBindingInflate.getRoot();
            viewHolder = new ViewHolder(this.binding);
            view.setTag(viewHolder);
            view.setOnClickListener(new ActionableDeliveryRow$$ExternalSyntheticLambda0());
        } else {
            viewHolder = (ViewHolder) view.getTag();
        }
        viewHolder.bindData(this);
        return view;
    }

    @Override // com.amazon.rabbit.android.presentation.delivery.group.row.DeliveryRow
    public int getViewType() {
        return DeliveryRow.ViewType.ACTIONABLE_DELIVERY_ROW.ordinal();
    }
}

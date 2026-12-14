package com.amazon.rabbit.android.presentation.delivery.group.row;

import a.G$$ExternalSyntheticOutline0;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.Button;
import androidx.annotation.NonNull;
import com.amazon.rabbit.R;
import com.amazon.rabbit.breaks.debug.DebugTimeConfigDialog$$ExternalSyntheticLambda4;

/* JADX INFO: loaded from: classes9.dex */
public class AddDeliveriesButtonRow implements DeliveryRow {
    private static final String TAG = "AddDeliveriesButtonRow";
    private final Callbacks mCallbacks;

    public interface Callbacks {
        void onAddDeliveriesButtonClick();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public AddDeliveriesButtonRow(@NonNull BaseAdapter baseAdapter) {
        if (!(baseAdapter instanceof Callbacks)) {
            throw new IllegalArgumentException(G$$ExternalSyntheticOutline0.m(new StringBuilder("Fragment must implement "), TAG, "'s callbacks."));
        }
        this.mCallbacks = (Callbacks) baseAdapter;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$getView$0(View view) {
        this.mCallbacks.onAddDeliveriesButtonClick();
    }

    @Override // com.amazon.rabbit.android.presentation.delivery.group.row.DeliveryRow
    public View getView(LayoutInflater layoutInflater, View view, ViewGroup viewGroup) {
        if (view != null) {
            return view;
        }
        View viewInflate = layoutInflater.inflate(R.layout.row_group_selection_add_deliveries, viewGroup, false);
        ((Button) viewInflate.findViewById(R.id.group_selection_add_deliveries_button)).setOnClickListener(new DebugTimeConfigDialog$$ExternalSyntheticLambda4(this, 4));
        return viewInflate;
    }

    @Override // com.amazon.rabbit.android.presentation.delivery.group.row.DeliveryRow
    public int getViewType() {
        return DeliveryRow.ViewType.ADD_DELIVERIES_BUTTON.ordinal();
    }
}

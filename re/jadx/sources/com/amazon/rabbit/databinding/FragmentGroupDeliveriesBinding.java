package com.amazon.rabbit.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.ListView;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.amazon.meridian.button.MeridianButton;
import com.amazon.rabbit.R;
import com.amazon.rabbit.android.presentation.view.NextDeliveryDistanceView;

/* JADX INFO: loaded from: classes26.dex */
public final class FragmentGroupDeliveriesBinding implements ViewBinding {

    @NonNull
    public final MeridianButton batchScanButton;

    @NonNull
    public final LinearLayout groupDeliveriesConfirmationBottomLayout;

    @NonNull
    public final LinearLayout groupDeliveriesContainer;

    @NonNull
    public final ListView groupDeliveriesListView;

    @NonNull
    public final NextDeliveryDistanceView groupDeliveriesNextDeliveryDistanceView;

    @NonNull
    public final ProgressBar groupDeliveriesProgress;

    @NonNull
    private final RelativeLayout rootView;

    private FragmentGroupDeliveriesBinding(@NonNull RelativeLayout relativeLayout, @NonNull MeridianButton meridianButton, @NonNull LinearLayout linearLayout, @NonNull LinearLayout linearLayout2, @NonNull ListView listView, @NonNull NextDeliveryDistanceView nextDeliveryDistanceView, @NonNull ProgressBar progressBar) {
        this.rootView = relativeLayout;
        this.batchScanButton = meridianButton;
        this.groupDeliveriesConfirmationBottomLayout = linearLayout;
        this.groupDeliveriesContainer = linearLayout2;
        this.groupDeliveriesListView = listView;
        this.groupDeliveriesNextDeliveryDistanceView = nextDeliveryDistanceView;
        this.groupDeliveriesProgress = progressBar;
    }

    @NonNull
    public static FragmentGroupDeliveriesBinding bind(@NonNull View view) {
        int i2 = R.id.batch_scan_button;
        MeridianButton meridianButton = (MeridianButton) ViewBindings.findChildViewById(view, i2);
        if (meridianButton != null) {
            i2 = R.id.group_deliveries_confirmation_bottom_layout;
            LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, i2);
            if (linearLayout != null) {
                i2 = R.id.group_deliveries_container;
                LinearLayout linearLayout2 = (LinearLayout) ViewBindings.findChildViewById(view, i2);
                if (linearLayout2 != null) {
                    i2 = R.id.group_deliveries_list_view;
                    ListView listView = (ListView) ViewBindings.findChildViewById(view, i2);
                    if (listView != null) {
                        i2 = R.id.group_deliveries_next_delivery_distance_view;
                        NextDeliveryDistanceView nextDeliveryDistanceView = (NextDeliveryDistanceView) ViewBindings.findChildViewById(view, i2);
                        if (nextDeliveryDistanceView != null) {
                            i2 = R.id.group_deliveries_progress;
                            ProgressBar progressBar = (ProgressBar) ViewBindings.findChildViewById(view, i2);
                            if (progressBar != null) {
                                return new FragmentGroupDeliveriesBinding((RelativeLayout) view, meridianButton, linearLayout, linearLayout2, listView, nextDeliveryDistanceView, progressBar);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i2)));
    }

    @NonNull
    public static FragmentGroupDeliveriesBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static FragmentGroupDeliveriesBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2) {
        View viewInflate = layoutInflater.inflate(R.layout.fragment_group_deliveries, viewGroup, false);
        if (z2) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    @NonNull
    public RelativeLayout getRoot() {
        return this.rootView;
    }
}

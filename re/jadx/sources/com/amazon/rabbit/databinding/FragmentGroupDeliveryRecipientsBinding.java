package com.amazon.rabbit.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.ListView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.amazon.rabbit.R;
import com.amazon.rabbit.android.presentation.widget.RabbitRadioList;

/* JADX INFO: loaded from: classes26.dex */
public final class FragmentGroupDeliveryRecipientsBinding implements ViewBinding {

    @NonNull
    public final RabbitRadioList deliveryRecipientList;

    @NonNull
    public final ListView groupCustomerInstructionsListView;

    @NonNull
    private final LinearLayout rootView;

    private FragmentGroupDeliveryRecipientsBinding(@NonNull LinearLayout linearLayout, @NonNull RabbitRadioList rabbitRadioList, @NonNull ListView listView) {
        this.rootView = linearLayout;
        this.deliveryRecipientList = rabbitRadioList;
        this.groupCustomerInstructionsListView = listView;
    }

    @NonNull
    public static FragmentGroupDeliveryRecipientsBinding bind(@NonNull View view) {
        int i2 = R.id.delivery_recipient_list;
        RabbitRadioList rabbitRadioList = (RabbitRadioList) ViewBindings.findChildViewById(view, i2);
        if (rabbitRadioList != null) {
            i2 = R.id.group_customer_instructions_list_view;
            ListView listView = (ListView) ViewBindings.findChildViewById(view, i2);
            if (listView != null) {
                return new FragmentGroupDeliveryRecipientsBinding((LinearLayout) view, rabbitRadioList, listView);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i2)));
    }

    @NonNull
    public static FragmentGroupDeliveryRecipientsBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static FragmentGroupDeliveryRecipientsBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2) {
        View viewInflate = layoutInflater.inflate(R.layout.fragment_group_delivery_recipients, viewGroup, false);
        if (z2) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    @NonNull
    public LinearLayout getRoot() {
        return this.rootView;
    }
}

package com.amazon.rabbit.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.amazon.rabbit.R;

/* JADX INFO: loaded from: classes26.dex */
public final class StopsStartWorkViewBinding implements ViewBinding {

    @NonNull
    private final View rootView;

    @NonNull
    public final LinearLayout transportRequestListCompletedOffDuty;

    @NonNull
    public final LinearLayout transportRequestListCompletedOnDuty;

    @NonNull
    public final Button transportRequestListOffDutyButton;

    @NonNull
    public final Button transportRequestListOnDutyButton;

    @NonNull
    public final Button transportRequestListStartPickupButton;

    private StopsStartWorkViewBinding(@NonNull View view, @NonNull LinearLayout linearLayout, @NonNull LinearLayout linearLayout2, @NonNull Button button, @NonNull Button button2, @NonNull Button button3) {
        this.rootView = view;
        this.transportRequestListCompletedOffDuty = linearLayout;
        this.transportRequestListCompletedOnDuty = linearLayout2;
        this.transportRequestListOffDutyButton = button;
        this.transportRequestListOnDutyButton = button2;
        this.transportRequestListStartPickupButton = button3;
    }

    @NonNull
    public static StopsStartWorkViewBinding bind(@NonNull View view) {
        int i2 = R.id.transport_request_list_completed_off_duty;
        LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, i2);
        if (linearLayout != null) {
            i2 = R.id.transport_request_list_completed_on_duty;
            LinearLayout linearLayout2 = (LinearLayout) ViewBindings.findChildViewById(view, i2);
            if (linearLayout2 != null) {
                i2 = R.id.transport_request_list_off_duty_button;
                Button button = (Button) ViewBindings.findChildViewById(view, i2);
                if (button != null) {
                    i2 = R.id.transport_request_list_on_duty_button;
                    Button button2 = (Button) ViewBindings.findChildViewById(view, i2);
                    if (button2 != null) {
                        i2 = R.id.transport_request_list_start_pickup_button;
                        Button button3 = (Button) ViewBindings.findChildViewById(view, i2);
                        if (button3 != null) {
                            return new StopsStartWorkViewBinding(view, linearLayout, linearLayout2, button, button2, button3);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i2)));
    }

    @NonNull
    public static StopsStartWorkViewBinding inflate(@NonNull LayoutInflater layoutInflater, @NonNull ViewGroup viewGroup) {
        if (viewGroup == null) {
            throw new NullPointerException("parent");
        }
        layoutInflater.inflate(R.layout.stops_start_work_view, viewGroup);
        return bind(viewGroup);
    }

    @Override // androidx.viewbinding.ViewBinding
    @NonNull
    public View getRoot() {
        return this.rootView;
    }
}

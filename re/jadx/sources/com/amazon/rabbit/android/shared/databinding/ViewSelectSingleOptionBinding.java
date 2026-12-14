package com.amazon.rabbit.android.shared.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import androidx.annotation.NonNull;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.amazon.rabbit.android.shared.R;
import com.amazon.rds.list.RDSList;

/* JADX INFO: loaded from: classes11.dex */
public final class ViewSelectSingleOptionBinding implements ViewBinding {

    @NonNull
    private final View rootView;

    @NonNull
    public final RDSList selectSingleOptionRadioList;

    @NonNull
    public final Button showMoreOptionsButton;

    private ViewSelectSingleOptionBinding(@NonNull View view, @NonNull RDSList rDSList, @NonNull Button button) {
        this.rootView = view;
        this.selectSingleOptionRadioList = rDSList;
        this.showMoreOptionsButton = button;
    }

    @NonNull
    public static ViewSelectSingleOptionBinding bind(@NonNull View view) {
        int i2 = R.id.select_single_option_radio_list;
        RDSList rDSList = (RDSList) ViewBindings.findChildViewById(view, i2);
        if (rDSList != null) {
            i2 = R.id.show_more_options_button;
            Button button = (Button) ViewBindings.findChildViewById(view, i2);
            if (button != null) {
                return new ViewSelectSingleOptionBinding(view, rDSList, button);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i2)));
    }

    @NonNull
    public static ViewSelectSingleOptionBinding inflate(@NonNull LayoutInflater layoutInflater, @NonNull ViewGroup viewGroup) {
        if (viewGroup == null) {
            throw new NullPointerException("parent");
        }
        layoutInflater.inflate(R.layout.view_select_single_option, viewGroup);
        return bind(viewGroup);
    }

    @Override // androidx.viewbinding.ViewBinding
    @NonNull
    public View getRoot() {
        return this.rootView;
    }
}

package com.amazon.rabbit.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ListView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.amazon.rabbit.R;

/* JADX INFO: loaded from: classes26.dex */
public final class FragmentScanErrorBinding implements ViewBinding {

    @NonNull
    public final Button errorAckButton;

    @NonNull
    public final TextView errorTextLarge;

    @NonNull
    public final TextView errorTextSmall;

    @NonNull
    private final RelativeLayout rootView;

    @NonNull
    public final ListView scanPackageList;

    @NonNull
    public final ScanRowErrorBinding scanRowError;

    private FragmentScanErrorBinding(@NonNull RelativeLayout relativeLayout, @NonNull Button button, @NonNull TextView textView, @NonNull TextView textView2, @NonNull ListView listView, @NonNull ScanRowErrorBinding scanRowErrorBinding) {
        this.rootView = relativeLayout;
        this.errorAckButton = button;
        this.errorTextLarge = textView;
        this.errorTextSmall = textView2;
        this.scanPackageList = listView;
        this.scanRowError = scanRowErrorBinding;
    }

    @NonNull
    public static FragmentScanErrorBinding bind(@NonNull View view) {
        View viewFindChildViewById;
        int i2 = R.id.error_ack_button;
        Button button = (Button) ViewBindings.findChildViewById(view, i2);
        if (button != null) {
            i2 = R.id.error_text_large;
            TextView textView = (TextView) ViewBindings.findChildViewById(view, i2);
            if (textView != null) {
                i2 = R.id.error_text_small;
                TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i2);
                if (textView2 != null) {
                    i2 = R.id.scan_package_list;
                    ListView listView = (ListView) ViewBindings.findChildViewById(view, i2);
                    if (listView != null && (viewFindChildViewById = ViewBindings.findChildViewById(view, (i2 = R.id.scan_row_error))) != null) {
                        return new FragmentScanErrorBinding((RelativeLayout) view, button, textView, textView2, listView, ScanRowErrorBinding.bind(viewFindChildViewById));
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i2)));
    }

    @NonNull
    public static FragmentScanErrorBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static FragmentScanErrorBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2) {
        View viewInflate = layoutInflater.inflate(R.layout.fragment_scan_error, viewGroup, false);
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

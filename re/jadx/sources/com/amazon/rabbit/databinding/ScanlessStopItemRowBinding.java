package com.amazon.rabbit.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.amazon.rabbit.R;

/* JADX INFO: loaded from: classes26.dex */
public final class ScanlessStopItemRowBinding implements ViewBinding {

    @NonNull
    private final View rootView;

    @NonNull
    public final TextView scanlessStopItems;

    @NonNull
    public final CheckBox scanlessStopItemsCheckbox;

    @NonNull
    public final TextView scanlessStopItemsRecipient;

    private ScanlessStopItemRowBinding(@NonNull View view, @NonNull TextView textView, @NonNull CheckBox checkBox, @NonNull TextView textView2) {
        this.rootView = view;
        this.scanlessStopItems = textView;
        this.scanlessStopItemsCheckbox = checkBox;
        this.scanlessStopItemsRecipient = textView2;
    }

    @NonNull
    public static ScanlessStopItemRowBinding bind(@NonNull View view) {
        int i2 = R.id.scanless_stop_items;
        TextView textView = (TextView) ViewBindings.findChildViewById(view, i2);
        if (textView != null) {
            i2 = R.id.scanless_stop_items_checkbox;
            CheckBox checkBox = (CheckBox) ViewBindings.findChildViewById(view, i2);
            if (checkBox != null) {
                i2 = R.id.scanless_stop_items_recipient;
                TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i2);
                if (textView2 != null) {
                    return new ScanlessStopItemRowBinding(view, textView, checkBox, textView2);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i2)));
    }

    @NonNull
    public static ScanlessStopItemRowBinding inflate(@NonNull LayoutInflater layoutInflater, @NonNull ViewGroup viewGroup) {
        if (viewGroup == null) {
            throw new NullPointerException("parent");
        }
        layoutInflater.inflate(R.layout.scanless_stop_item_row, viewGroup);
        return bind(viewGroup);
    }

    @Override // androidx.viewbinding.ViewBinding
    @NonNull
    public View getRoot() {
        return this.rootView;
    }
}

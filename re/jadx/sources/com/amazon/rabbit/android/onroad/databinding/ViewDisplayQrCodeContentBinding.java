package com.amazon.rabbit.android.onroad.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ListView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import com.amazon.rabbit.android.onroad.R;

/* JADX INFO: loaded from: classes8.dex */
public final class ViewDisplayQrCodeContentBinding implements ViewBinding {

    @NonNull
    private final ListView rootView;

    @NonNull
    public final ListView showQrCodeList;

    private ViewDisplayQrCodeContentBinding(@NonNull ListView listView, @NonNull ListView listView2) {
        this.rootView = listView;
        this.showQrCodeList = listView2;
    }

    @NonNull
    public static ViewDisplayQrCodeContentBinding bind(@NonNull View view) {
        if (view == null) {
            throw new NullPointerException("rootView");
        }
        ListView listView = (ListView) view;
        return new ViewDisplayQrCodeContentBinding(listView, listView);
    }

    @NonNull
    public static ViewDisplayQrCodeContentBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static ViewDisplayQrCodeContentBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2) {
        View viewInflate = layoutInflater.inflate(R.layout.view_display_qr_code_content, viewGroup, false);
        if (z2) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    @NonNull
    public ListView getRoot() {
        return this.rootView;
    }
}

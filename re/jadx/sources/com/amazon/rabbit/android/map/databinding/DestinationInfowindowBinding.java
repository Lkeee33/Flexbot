package com.amazon.rabbit.android.map.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import com.amazon.rabbit.android.map.R;

/* JADX INFO: loaded from: classes28.dex */
public final class DestinationInfowindowBinding implements ViewBinding {

    @NonNull
    private final TextView rootView;

    private DestinationInfowindowBinding(@NonNull TextView textView) {
        this.rootView = textView;
    }

    @NonNull
    public static DestinationInfowindowBinding bind(@NonNull View view) {
        if (view != null) {
            return new DestinationInfowindowBinding((TextView) view);
        }
        throw new NullPointerException("rootView");
    }

    @NonNull
    public static DestinationInfowindowBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static DestinationInfowindowBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2) {
        View viewInflate = layoutInflater.inflate(R.layout.destination_infowindow, viewGroup, false);
        if (z2) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    @NonNull
    public TextView getRoot() {
        return this.rootView;
    }
}

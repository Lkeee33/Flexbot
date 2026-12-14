package com.amazon.rabbit.android.stopdetail.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import com.amazon.meridian.text.MeridianText;
import com.amazon.rabbit.android.stopdetail.R;

/* JADX INFO: loaded from: classes11.dex */
public final class RowStopDetailContainerPillBinding implements ViewBinding {

    @NonNull
    private final MeridianText rootView;

    private RowStopDetailContainerPillBinding(@NonNull MeridianText meridianText) {
        this.rootView = meridianText;
    }

    @NonNull
    public static RowStopDetailContainerPillBinding bind(@NonNull View view) {
        if (view != null) {
            return new RowStopDetailContainerPillBinding((MeridianText) view);
        }
        throw new NullPointerException("rootView");
    }

    @NonNull
    public static RowStopDetailContainerPillBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static RowStopDetailContainerPillBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2) {
        View viewInflate = layoutInflater.inflate(R.layout.row_stop_detail_container_pill, viewGroup, false);
        if (z2) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    @NonNull
    public MeridianText getRoot() {
        return this.rootView;
    }
}

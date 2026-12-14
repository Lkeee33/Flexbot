package com.amazon.rabbit.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import com.amazon.rabbit.R;
import com.amazon.rabbit.android.presentation.view.ShortListView;

/* JADX INFO: loaded from: classes26.dex */
public final class FragmentGlobalNotificationBinding implements ViewBinding {

    @NonNull
    public final ShortListView globalNotificationList;

    @NonNull
    private final ShortListView rootView;

    private FragmentGlobalNotificationBinding(@NonNull ShortListView shortListView, @NonNull ShortListView shortListView2) {
        this.rootView = shortListView;
        this.globalNotificationList = shortListView2;
    }

    @NonNull
    public static FragmentGlobalNotificationBinding bind(@NonNull View view) {
        if (view == null) {
            throw new NullPointerException("rootView");
        }
        ShortListView shortListView = (ShortListView) view;
        return new FragmentGlobalNotificationBinding(shortListView, shortListView);
    }

    @NonNull
    public static FragmentGlobalNotificationBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static FragmentGlobalNotificationBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2) {
        View viewInflate = layoutInflater.inflate(R.layout.fragment_global_notification, viewGroup, false);
        if (z2) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    @NonNull
    public ShortListView getRoot() {
        return this.rootView;
    }
}

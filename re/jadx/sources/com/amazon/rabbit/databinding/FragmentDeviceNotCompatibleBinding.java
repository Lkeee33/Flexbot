package com.amazon.rabbit.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.amazon.meridian.button.MeridianButton;
import com.amazon.rabbit.R;

/* JADX INFO: loaded from: classes26.dex */
public final class FragmentDeviceNotCompatibleBinding implements ViewBinding {

    @NonNull
    public final MeridianButton gotIt;

    @NonNull
    private final LinearLayout rootView;

    private FragmentDeviceNotCompatibleBinding(@NonNull LinearLayout linearLayout, @NonNull MeridianButton meridianButton) {
        this.rootView = linearLayout;
        this.gotIt = meridianButton;
    }

    @NonNull
    public static FragmentDeviceNotCompatibleBinding bind(@NonNull View view) {
        int i2 = R.id.got_it;
        MeridianButton meridianButton = (MeridianButton) ViewBindings.findChildViewById(view, i2);
        if (meridianButton != null) {
            return new FragmentDeviceNotCompatibleBinding((LinearLayout) view, meridianButton);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i2)));
    }

    @NonNull
    public static FragmentDeviceNotCompatibleBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static FragmentDeviceNotCompatibleBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2) {
        View viewInflate = layoutInflater.inflate(R.layout.fragment_device_not_compatible, viewGroup, false);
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

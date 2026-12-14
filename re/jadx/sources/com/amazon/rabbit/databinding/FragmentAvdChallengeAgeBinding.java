package com.amazon.rabbit.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.RelativeLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.amazon.rabbit.R;

/* JADX INFO: loaded from: classes26.dex */
public final class FragmentAvdChallengeAgeBinding implements ViewBinding {

    @NonNull
    public final Button avdChallengeFailure;

    @NonNull
    public final Button avdChallengeSuccess;

    @NonNull
    private final RelativeLayout rootView;

    private FragmentAvdChallengeAgeBinding(@NonNull RelativeLayout relativeLayout, @NonNull Button button, @NonNull Button button2) {
        this.rootView = relativeLayout;
        this.avdChallengeFailure = button;
        this.avdChallengeSuccess = button2;
    }

    @NonNull
    public static FragmentAvdChallengeAgeBinding bind(@NonNull View view) {
        int i2 = R.id.avd_challenge_failure;
        Button button = (Button) ViewBindings.findChildViewById(view, i2);
        if (button != null) {
            i2 = R.id.avd_challenge_success;
            Button button2 = (Button) ViewBindings.findChildViewById(view, i2);
            if (button2 != null) {
                return new FragmentAvdChallengeAgeBinding((RelativeLayout) view, button, button2);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i2)));
    }

    @NonNull
    public static FragmentAvdChallengeAgeBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static FragmentAvdChallengeAgeBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2) {
        View viewInflate = layoutInflater.inflate(R.layout.fragment_avd_challenge_age, viewGroup, false);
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

package com.amazon.rabbit.android.itinerary.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import com.amazon.rabbit.android.itinerary.R;

/* JADX INFO: loaded from: classes6.dex */
public final class ButtonItineraryTabBinding implements ViewBinding {

    @NonNull
    public final Button itineraryButton;

    @NonNull
    private final Button rootView;

    private ButtonItineraryTabBinding(@NonNull Button button, @NonNull Button button2) {
        this.rootView = button;
        this.itineraryButton = button2;
    }

    @NonNull
    public static ButtonItineraryTabBinding bind(@NonNull View view) {
        if (view == null) {
            throw new NullPointerException("rootView");
        }
        Button button = (Button) view;
        return new ButtonItineraryTabBinding(button, button);
    }

    @NonNull
    public static ButtonItineraryTabBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static ButtonItineraryTabBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2) {
        View viewInflate = layoutInflater.inflate(R.layout.button_itinerary_tab, viewGroup, false);
        if (z2) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    @NonNull
    public Button getRoot() {
        return this.rootView;
    }
}

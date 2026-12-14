package com.amazon.rabbit.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.amazon.meridian.text.MeridianText;
import com.amazon.rabbit.R;

/* JADX INFO: loaded from: classes26.dex */
public final class HelpMenuInstructionsViewBinding implements ViewBinding {

    @NonNull
    public final MeridianText helpMenuInstructionsContent;

    @NonNull
    public final LinearLayout helpMenuInstructionsLayout;

    @NonNull
    private final LinearLayout rootView;

    private HelpMenuInstructionsViewBinding(@NonNull LinearLayout linearLayout, @NonNull MeridianText meridianText, @NonNull LinearLayout linearLayout2) {
        this.rootView = linearLayout;
        this.helpMenuInstructionsContent = meridianText;
        this.helpMenuInstructionsLayout = linearLayout2;
    }

    @NonNull
    public static HelpMenuInstructionsViewBinding bind(@NonNull View view) {
        int i2 = R.id.help_menu_instructions_content;
        MeridianText meridianText = (MeridianText) ViewBindings.findChildViewById(view, i2);
        if (meridianText == null) {
            throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i2)));
        }
        LinearLayout linearLayout = (LinearLayout) view;
        return new HelpMenuInstructionsViewBinding(linearLayout, meridianText, linearLayout);
    }

    @NonNull
    public static HelpMenuInstructionsViewBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static HelpMenuInstructionsViewBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2) {
        View viewInflate = layoutInflater.inflate(R.layout.help_menu_instructions_view, viewGroup, false);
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

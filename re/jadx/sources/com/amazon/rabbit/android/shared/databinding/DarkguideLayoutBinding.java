package com.amazon.rabbit.android.shared.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.LinearLayout;
import android.widget.ListView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.amazon.rabbit.android.shared.R;

/* JADX INFO: loaded from: classes11.dex */
public final class DarkguideLayoutBinding implements ViewBinding {

    @NonNull
    public final CheckBox acknowledgement;

    @NonNull
    public final TextView checklistTitle;

    @NonNull
    public final Button continueBtn;

    @NonNull
    public final ListView instructionsChecklist;

    @NonNull
    private final LinearLayout rootView;

    private DarkguideLayoutBinding(@NonNull LinearLayout linearLayout, @NonNull CheckBox checkBox, @NonNull TextView textView, @NonNull Button button, @NonNull ListView listView) {
        this.rootView = linearLayout;
        this.acknowledgement = checkBox;
        this.checklistTitle = textView;
        this.continueBtn = button;
        this.instructionsChecklist = listView;
    }

    @NonNull
    public static DarkguideLayoutBinding bind(@NonNull View view) {
        int i2 = R.id.acknowledgement;
        CheckBox checkBox = (CheckBox) ViewBindings.findChildViewById(view, i2);
        if (checkBox != null) {
            i2 = R.id.checklist_title;
            TextView textView = (TextView) ViewBindings.findChildViewById(view, i2);
            if (textView != null) {
                i2 = R.id.continue_btn;
                Button button = (Button) ViewBindings.findChildViewById(view, i2);
                if (button != null) {
                    i2 = R.id.instructions_checklist;
                    ListView listView = (ListView) ViewBindings.findChildViewById(view, i2);
                    if (listView != null) {
                        return new DarkguideLayoutBinding((LinearLayout) view, checkBox, textView, button, listView);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i2)));
    }

    @NonNull
    public static DarkguideLayoutBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static DarkguideLayoutBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2) {
        View viewInflate = layoutInflater.inflate(R.layout.darkguide_layout, viewGroup, false);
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

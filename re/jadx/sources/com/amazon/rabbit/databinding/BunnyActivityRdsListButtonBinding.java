package com.amazon.rabbit.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.amazon.rabbit.R;
import com.amazon.rds.list.item.RDSCustomListItemContent;

/* JADX INFO: loaded from: classes26.dex */
public final class BunnyActivityRdsListButtonBinding implements ViewBinding {

    @NonNull
    public final Button bunnyActivityRdsListButtonId;

    @NonNull
    private final RDSCustomListItemContent rootView;

    private BunnyActivityRdsListButtonBinding(@NonNull RDSCustomListItemContent rDSCustomListItemContent, @NonNull Button button) {
        this.rootView = rDSCustomListItemContent;
        this.bunnyActivityRdsListButtonId = button;
    }

    @NonNull
    public static BunnyActivityRdsListButtonBinding bind(@NonNull View view) {
        int i2 = R.id.bunny_activity_rds_list_button_id;
        Button button = (Button) ViewBindings.findChildViewById(view, i2);
        if (button != null) {
            return new BunnyActivityRdsListButtonBinding((RDSCustomListItemContent) view, button);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i2)));
    }

    @NonNull
    public static BunnyActivityRdsListButtonBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static BunnyActivityRdsListButtonBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2) {
        View viewInflate = layoutInflater.inflate(R.layout.bunny_activity_rds_list_button, viewGroup, false);
        if (z2) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    @NonNull
    public RDSCustomListItemContent getRoot() {
        return this.rootView;
    }
}

package com.amazon.rabbit.android.communication.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.amazon.rabbit.android.communication.R;

/* JADX INFO: loaded from: classes3.dex */
public final class ConversationCoordinatorLayoutNoToolbarBinding implements ViewBinding {

    @NonNull
    public final FrameLayout childView;

    @NonNull
    public final RelativeLayout conversationCoordinatorView;

    @NonNull
    private final RelativeLayout rootView;

    private ConversationCoordinatorLayoutNoToolbarBinding(@NonNull RelativeLayout relativeLayout, @NonNull FrameLayout frameLayout, @NonNull RelativeLayout relativeLayout2) {
        this.rootView = relativeLayout;
        this.childView = frameLayout;
        this.conversationCoordinatorView = relativeLayout2;
    }

    @NonNull
    public static ConversationCoordinatorLayoutNoToolbarBinding bind(@NonNull View view) {
        int i2 = R.id.child_view;
        FrameLayout frameLayout = (FrameLayout) ViewBindings.findChildViewById(view, i2);
        if (frameLayout == null) {
            throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i2)));
        }
        RelativeLayout relativeLayout = (RelativeLayout) view;
        return new ConversationCoordinatorLayoutNoToolbarBinding(relativeLayout, frameLayout, relativeLayout);
    }

    @NonNull
    public static ConversationCoordinatorLayoutNoToolbarBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static ConversationCoordinatorLayoutNoToolbarBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2) {
        View viewInflate = layoutInflater.inflate(R.layout.conversation_coordinator_layout_no_toolbar, viewGroup, false);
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

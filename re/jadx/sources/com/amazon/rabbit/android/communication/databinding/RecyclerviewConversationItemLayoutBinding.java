package com.amazon.rabbit.android.communication.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.amazon.meridian.text.MeridianText;
import com.amazon.rabbit.android.communication.R;

/* JADX INFO: loaded from: classes3.dex */
public final class RecyclerviewConversationItemLayoutBinding implements ViewBinding {

    @NonNull
    public final ImageView conversationImg;

    @NonNull
    public final LinearLayout conversationTexts;

    @NonNull
    public final MeridianText firstLine;

    @NonNull
    public final ImageView newMessageIndicator;

    @NonNull
    public final RelativeLayout newMessageIndicatorHolder;

    @NonNull
    public final ImageView proceedIcon;

    @NonNull
    private final RelativeLayout rootView;

    @NonNull
    public final MeridianText secondLine;

    @NonNull
    public final MeridianText thirdLine;

    private RecyclerviewConversationItemLayoutBinding(@NonNull RelativeLayout relativeLayout, @NonNull ImageView imageView, @NonNull LinearLayout linearLayout, @NonNull MeridianText meridianText, @NonNull ImageView imageView2, @NonNull RelativeLayout relativeLayout2, @NonNull ImageView imageView3, @NonNull MeridianText meridianText2, @NonNull MeridianText meridianText3) {
        this.rootView = relativeLayout;
        this.conversationImg = imageView;
        this.conversationTexts = linearLayout;
        this.firstLine = meridianText;
        this.newMessageIndicator = imageView2;
        this.newMessageIndicatorHolder = relativeLayout2;
        this.proceedIcon = imageView3;
        this.secondLine = meridianText2;
        this.thirdLine = meridianText3;
    }

    @NonNull
    public static RecyclerviewConversationItemLayoutBinding bind(@NonNull View view) {
        int i2 = R.id.conversationImg;
        ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i2);
        if (imageView != null) {
            i2 = R.id.conversationTexts;
            LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, i2);
            if (linearLayout != null) {
                i2 = R.id.firstLine;
                MeridianText meridianText = (MeridianText) ViewBindings.findChildViewById(view, i2);
                if (meridianText != null) {
                    i2 = R.id.newMessageIndicator;
                    ImageView imageView2 = (ImageView) ViewBindings.findChildViewById(view, i2);
                    if (imageView2 != null) {
                        i2 = R.id.newMessageIndicatorHolder;
                        RelativeLayout relativeLayout = (RelativeLayout) ViewBindings.findChildViewById(view, i2);
                        if (relativeLayout != null) {
                            i2 = R.id.proceedIcon;
                            ImageView imageView3 = (ImageView) ViewBindings.findChildViewById(view, i2);
                            if (imageView3 != null) {
                                i2 = R.id.secondLine;
                                MeridianText meridianText2 = (MeridianText) ViewBindings.findChildViewById(view, i2);
                                if (meridianText2 != null) {
                                    i2 = R.id.thirdLine;
                                    MeridianText meridianText3 = (MeridianText) ViewBindings.findChildViewById(view, i2);
                                    if (meridianText3 != null) {
                                        return new RecyclerviewConversationItemLayoutBinding((RelativeLayout) view, imageView, linearLayout, meridianText, imageView2, relativeLayout, imageView3, meridianText2, meridianText3);
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i2)));
    }

    @NonNull
    public static RecyclerviewConversationItemLayoutBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static RecyclerviewConversationItemLayoutBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2) {
        View viewInflate = layoutInflater.inflate(R.layout.recyclerview_conversation_item_layout, viewGroup, false);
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

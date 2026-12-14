package com.amazon.rabbit.androidPokedexLibrary.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.amazon.meridian.card.MeridianCard;
import com.amazon.meridian.text.MeridianText;
import com.amazon.rabbit.androidPokedexLibrary.R;

/* JADX INFO: loaded from: classes14.dex */
public final class ItemAlmAemArticleBinding implements ViewBinding {

    @NonNull
    public final MeridianCard card;

    @NonNull
    public final MeridianText cardDescription;

    @NonNull
    public final MeridianText cardTitle;

    @NonNull
    public final LinearLayout contentHeader;

    @NonNull
    public final LinearLayout contentWrapper;

    @NonNull
    public final MeridianText duration;

    @NonNull
    public final ImageView image;

    @NonNull
    public final LinearLayout imageContainer;

    @NonNull
    private final MeridianCard rootView;

    private ItemAlmAemArticleBinding(@NonNull MeridianCard meridianCard, @NonNull MeridianCard meridianCard2, @NonNull MeridianText meridianText, @NonNull MeridianText meridianText2, @NonNull LinearLayout linearLayout, @NonNull LinearLayout linearLayout2, @NonNull MeridianText meridianText3, @NonNull ImageView imageView, @NonNull LinearLayout linearLayout3) {
        this.rootView = meridianCard;
        this.card = meridianCard2;
        this.cardDescription = meridianText;
        this.cardTitle = meridianText2;
        this.contentHeader = linearLayout;
        this.contentWrapper = linearLayout2;
        this.duration = meridianText3;
        this.image = imageView;
        this.imageContainer = linearLayout3;
    }

    @NonNull
    public static ItemAlmAemArticleBinding bind(@NonNull View view) {
        MeridianCard meridianCard = (MeridianCard) view;
        int i2 = R.id.cardDescription;
        MeridianText meridianText = (MeridianText) ViewBindings.findChildViewById(view, i2);
        if (meridianText != null) {
            i2 = R.id.cardTitle;
            MeridianText meridianText2 = (MeridianText) ViewBindings.findChildViewById(view, i2);
            if (meridianText2 != null) {
                i2 = R.id.content_header;
                LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, i2);
                if (linearLayout != null) {
                    i2 = R.id.content_wrapper;
                    LinearLayout linearLayout2 = (LinearLayout) ViewBindings.findChildViewById(view, i2);
                    if (linearLayout2 != null) {
                        i2 = R.id.duration;
                        MeridianText meridianText3 = (MeridianText) ViewBindings.findChildViewById(view, i2);
                        if (meridianText3 != null) {
                            i2 = R.id.image;
                            ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i2);
                            if (imageView != null) {
                                i2 = R.id.imageContainer;
                                LinearLayout linearLayout3 = (LinearLayout) ViewBindings.findChildViewById(view, i2);
                                if (linearLayout3 != null) {
                                    return new ItemAlmAemArticleBinding(meridianCard, meridianCard, meridianText, meridianText2, linearLayout, linearLayout2, meridianText3, imageView, linearLayout3);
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
    public static ItemAlmAemArticleBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static ItemAlmAemArticleBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2) {
        View viewInflate = layoutInflater.inflate(R.layout.item_alm_aem_article, viewGroup, false);
        if (z2) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    @NonNull
    public MeridianCard getRoot() {
        return this.rootView;
    }
}

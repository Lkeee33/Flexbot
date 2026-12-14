package com.amazon.rabbit.activityhub.rewards.levelDetails.bric.view;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.LinearLayout;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.activityhub.R;
import com.amazon.rabbit.activityhub.databinding.ViewActivityhubRewardsLevelDetailsRowBinding;
import com.amazon.rabbit.communication.homescreen.data.ExtendedNewsfeedRow;
import com.amazon.rabbit.lapin.presentation.view.MarkdownTextView;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RewardsLevelDetailRowView.kt */
/* JADX INFO: loaded from: classes26.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005B\u0019\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\u0004\u0010\bB!\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u0004\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\nH\u0002J\u0010\u0010\u0010\u001a\u00020\u000f2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012J\u0010\u0010\u0013\u001a\u00020\u000f2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015J\u001e\u0010\u0016\u001a\u00020\u000f2\u0006\u0010\u0017\u001a\u00020\u00122\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001bR\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001c"}, d2 = {"Lcom/amazon/rabbit/activityhub/rewards/levelDetails/bric/view/RewardsLevelDetailRowView;", "Landroid/widget/LinearLayout;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "attrs", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyleAttr", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "binding", "Lcom/amazon/rabbit/activityhub/databinding/ViewActivityhubRewardsLevelDetailsRowBinding;", "initView", "", "setDetailText", "text", "", "setDetailIcon", ExtendedNewsfeedRow.ICON, "Landroid/graphics/drawable/Drawable;", "setHyperlinkText", "linkText", "isEnabled", "", "clickListener", "Landroid/view/View$OnClickListener;", "FlexDriverPerformanceActivityHub-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class RewardsLevelDetailRowView extends LinearLayout {
    public static final int $stable = 8;
    private final ViewActivityhubRewardsLevelDetailsRowBinding binding;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RewardsLevelDetailRowView(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        ViewActivityhubRewardsLevelDetailsRowBinding viewActivityhubRewardsLevelDetailsRowBindingInflate = ViewActivityhubRewardsLevelDetailsRowBinding.inflate(LayoutInflater.from(getContext()), this);
        Intrinsics.checkNotNullExpressionValue(viewActivityhubRewardsLevelDetailsRowBindingInflate, "inflate(...)");
        this.binding = viewActivityhubRewardsLevelDetailsRowBindingInflate;
        setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RewardsLevelDetailRowView(Context context, AttributeSet attrs) {
        super(context, attrs);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attrs, "attrs");
        ViewActivityhubRewardsLevelDetailsRowBinding viewActivityhubRewardsLevelDetailsRowBindingInflate = ViewActivityhubRewardsLevelDetailsRowBinding.inflate(LayoutInflater.from(getContext()), this);
        Intrinsics.checkNotNullExpressionValue(viewActivityhubRewardsLevelDetailsRowBindingInflate, "inflate(...)");
        this.binding = viewActivityhubRewardsLevelDetailsRowBindingInflate;
        setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
        initView$default(this, attrs, 0, 2, null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RewardsLevelDetailRowView(Context context, AttributeSet attrs, int i2) {
        super(context, attrs, i2);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attrs, "attrs");
        ViewActivityhubRewardsLevelDetailsRowBinding viewActivityhubRewardsLevelDetailsRowBindingInflate = ViewActivityhubRewardsLevelDetailsRowBinding.inflate(LayoutInflater.from(getContext()), this);
        Intrinsics.checkNotNullExpressionValue(viewActivityhubRewardsLevelDetailsRowBindingInflate, "inflate(...)");
        this.binding = viewActivityhubRewardsLevelDetailsRowBindingInflate;
        setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
        initView(attrs, i2);
    }

    private final void initView(AttributeSet attrs, int defStyleAttr) {
        this.binding.activityHubRewardsLevelDetailsRewardsRowLink.setVisibility(8);
        TypedArray typedArrayObtainStyledAttributes = getContext().getTheme().obtainStyledAttributes(attrs, R.styleable.RewardsLevelRowView, defStyleAttr, 0);
        try {
            setDetailText(typedArrayObtainStyledAttributes.getString(R.styleable.RewardsLevelRowView_detailText));
            setDetailIcon(typedArrayObtainStyledAttributes.getDrawable(R.styleable.RewardsLevelRowView_detailIcon));
        } finally {
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    public static /* synthetic */ void initView$default(RewardsLevelDetailRowView rewardsLevelDetailRowView, AttributeSet attributeSet, int i2, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            i2 = 0;
        }
        rewardsLevelDetailRowView.initView(attributeSet, i2);
    }

    public final void setDetailIcon(Drawable icon) {
        this.binding.activityHubRewardsLevelDetailsRewardsRowIcon.setImageDrawable(icon);
    }

    public final void setDetailText(String text) {
        this.binding.activityHubRewardsLevelDetailsRewardsRowText.setText(text);
    }

    public final void setHyperlinkText(String linkText, boolean isEnabled, View.OnClickListener clickListener) {
        Intrinsics.checkNotNullParameter(linkText, "linkText");
        Intrinsics.checkNotNullParameter(clickListener, "clickListener");
        this.binding.activityHubRewardsLevelDetailsRewardsRowLink.setVisibility(0);
        this.binding.activityHubRewardsLevelDetailsRewardsRowLink.setText(linkText);
        MarkdownTextView activityHubRewardsLevelDetailsRewardsRowLink = this.binding.activityHubRewardsLevelDetailsRewardsRowLink;
        Intrinsics.checkNotNullExpressionValue(activityHubRewardsLevelDetailsRewardsRowLink, "activityHubRewardsLevelDetailsRewardsRowLink");
        MarkdownTextView.setHyperlink$default(activityHubRewardsLevelDetailsRewardsRowLink, linkText, isEnabled, false, clickListener, 4, null);
    }
}

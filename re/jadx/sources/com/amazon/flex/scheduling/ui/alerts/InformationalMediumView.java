package com.amazon.flex.scheduling.ui.alerts;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.flex.scheduling.R;
import com.amazon.meridian.text.MeridianText;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: InformationalMediumView.kt */
/* JADX INFO: loaded from: classes24.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0006\u0010\u001f\u001a\u00020 R\u001a\u0010\b\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u001a\u0010\u000e\u001a\u00020\u000fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0014\u001a\u00020\u000fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0011\"\u0004\b\u0016\u0010\u0013R\u001a\u0010\u0017\u001a\u00020\u000fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0011\"\u0004\b\u0019\u0010\u0013R\u000e\u0010\u001a\u001a\u00020\u001bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u001dX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006!"}, d2 = {"Lcom/amazon/flex/scheduling/ui/alerts/InformationalMediumView;", "Landroid/widget/LinearLayout;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "titleString", "", "getTitleString", "()Ljava/lang/String;", "setTitleString", "(Ljava/lang/String;)V", "iconResourceId", "", "getIconResourceId", "()I", "setIconResourceId", "(I)V", "backgroundResourceId", "getBackgroundResourceId", "setBackgroundResourceId", "textColorResourceId", "getTextColorResourceId", "setTextColorResourceId", "imageView", "Landroid/widget/ImageView;", "textView", "Lcom/amazon/meridian/text/MeridianText;", "linearLayout", "initViews", "", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class InformationalMediumView extends LinearLayout {
    public static final int $stable = 8;
    private int backgroundResourceId;
    private int iconResourceId;
    private final ImageView imageView;
    private final LinearLayout linearLayout;
    private int textColorResourceId;
    private final MeridianText textView;
    private String titleString;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InformationalMediumView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.titleString = "";
        this.textColorResourceId = R.color.meridianSquidInk;
        LayoutInflater.from(context).inflate(R.layout.informational_medium_view, this);
        View viewFindViewById = findViewById(R.id.scheduling_informational_medium_image_view);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.imageView = (ImageView) viewFindViewById;
        View viewFindViewById2 = findViewById(R.id.scheduling_informational_medium_text_view);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.textView = (MeridianText) viewFindViewById2;
        View viewFindViewById3 = findViewById(R.id.scheduling_informational_medium_linear_layout);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        this.linearLayout = (LinearLayout) viewFindViewById3;
        initViews();
    }

    public /* synthetic */ InformationalMediumView(Context context, AttributeSet attributeSet, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet);
    }

    public final int getBackgroundResourceId() {
        return this.backgroundResourceId;
    }

    public final int getIconResourceId() {
        return this.iconResourceId;
    }

    public final int getTextColorResourceId() {
        return this.textColorResourceId;
    }

    public final String getTitleString() {
        return this.titleString;
    }

    public final void initViews() {
        this.imageView.setBackgroundResource(this.iconResourceId);
        this.linearLayout.setBackgroundResource(this.backgroundResourceId);
        this.textView.setTextColor(getResources().getColor(this.textColorResourceId, null));
        this.textView.setText(this.titleString);
        this.linearLayout.setVisibility(0);
    }

    public final void setBackgroundResourceId(int i2) {
        this.backgroundResourceId = i2;
    }

    public final void setIconResourceId(int i2) {
        this.iconResourceId = i2;
    }

    public final void setTextColorResourceId(int i2) {
        this.textColorResourceId = i2;
    }

    public final void setTitleString(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.titleString = str;
    }
}

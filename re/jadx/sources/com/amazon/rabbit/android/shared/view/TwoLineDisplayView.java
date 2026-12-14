package com.amazon.rabbit.android.shared.view;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.ColorInt;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.meridian.alert.MeridianAlert$$ExternalSyntheticLambda25;
import com.amazon.meridian.text.MeridianText;
import com.amazon.rabbit.android.shared.R;
import com.facebook.react.uimanager.ViewProps;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* JADX INFO: compiled from: TwoLineDisplayView.kt */
/* JADX INFO: loaded from: classes11.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005B\u0019\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\u0004\u0010\bB!\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u0004\u0010\u000bJ\u0010\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015J\u0010\u0010\u0016\u001a\u00020\u00132\b\b\u0001\u0010\u0017\u001a\u00020\nJ\u0010\u0010\u0018\u001a\u00020\u00132\b\u0010\u0019\u001a\u0004\u0018\u00010\u0015J\u0010\u0010\u001a\u001a\u00020\u00132\b\b\u0001\u0010\u0017\u001a\u00020\nJ\u001c\u0010\u001b\u001a\u00020\u00132\u0006\u0010\u001c\u001a\u00020\u00152\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00130\u001eJ\b\u0010\u001f\u001a\u00020\u0013H\u0002J\u001a\u0010 \u001a\u00020\u00132\u0006\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\nH\u0002R\u000e\u0010\f\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006!"}, d2 = {"Lcom/amazon/rabbit/android/shared/view/TwoLineDisplayView;", "Landroid/widget/LinearLayout;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "attrs", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyleAttr", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "rootLayout", "titleTextView", "Lcom/amazon/meridian/text/MeridianText;", "bodyTextView", "linkTextView", "Landroid/widget/TextView;", "setTitle", "", "title", "", "setTitleColor", "color", "setText", "text", "setDisplayBackgroundColor", "setLinkView", "linkText", ViewProps.ON_CLICK, "Lkotlin/Function0;", "onViewUpdated", "initView", "RabbitAndroidCommon_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class TwoLineDisplayView extends LinearLayout {
    public static final int $stable = 8;
    private final MeridianText bodyTextView;
    private final TextView linkTextView;
    private final LinearLayout rootLayout;
    private final MeridianText titleTextView;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TwoLineDisplayView(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        View.inflate(getContext(), R.layout.two_line_display_view, this);
        View viewFindViewById = findViewById(R.id.two_line_display_root);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.rootLayout = (LinearLayout) viewFindViewById;
        View viewFindViewById2 = findViewById(R.id.two_line_display_title);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.titleTextView = (MeridianText) viewFindViewById2;
        View viewFindViewById3 = findViewById(R.id.two_line_display_text);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        this.bodyTextView = (MeridianText) viewFindViewById3;
        View viewFindViewById4 = findViewById(R.id.two_line_link_text);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
        this.linkTextView = (TextView) viewFindViewById4;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TwoLineDisplayView(Context context, AttributeSet attrs) {
        super(context, attrs);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attrs, "attrs");
        View.inflate(getContext(), R.layout.two_line_display_view, this);
        View viewFindViewById = findViewById(R.id.two_line_display_root);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.rootLayout = (LinearLayout) viewFindViewById;
        View viewFindViewById2 = findViewById(R.id.two_line_display_title);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.titleTextView = (MeridianText) viewFindViewById2;
        View viewFindViewById3 = findViewById(R.id.two_line_display_text);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        this.bodyTextView = (MeridianText) viewFindViewById3;
        View viewFindViewById4 = findViewById(R.id.two_line_link_text);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
        this.linkTextView = (TextView) viewFindViewById4;
        initView$default(this, attrs, 0, 2, null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TwoLineDisplayView(Context context, AttributeSet attrs, int i2) {
        super(context, attrs, i2);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attrs, "attrs");
        View.inflate(getContext(), R.layout.two_line_display_view, this);
        View viewFindViewById = findViewById(R.id.two_line_display_root);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.rootLayout = (LinearLayout) viewFindViewById;
        View viewFindViewById2 = findViewById(R.id.two_line_display_title);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.titleTextView = (MeridianText) viewFindViewById2;
        View viewFindViewById3 = findViewById(R.id.two_line_display_text);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        this.bodyTextView = (MeridianText) viewFindViewById3;
        View viewFindViewById4 = findViewById(R.id.two_line_link_text);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
        this.linkTextView = (TextView) viewFindViewById4;
        initView(attrs, i2);
    }

    private final void initView(AttributeSet attrs, int defStyleAttr) {
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attrs, R.styleable.TwoLineDisplayView, defStyleAttr, 0);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        setTitle(typedArrayObtainStyledAttributes.getString(R.styleable.TwoLineDisplayView_displayTitle));
        setText(typedArrayObtainStyledAttributes.getString(R.styleable.TwoLineDisplayView_displayText));
        Unit unit = Unit.INSTANCE;
        typedArrayObtainStyledAttributes.recycle();
    }

    public static /* synthetic */ void initView$default(TwoLineDisplayView twoLineDisplayView, AttributeSet attributeSet, int i2, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            i2 = 0;
        }
        twoLineDisplayView.initView(attributeSet, i2);
    }

    private final void onViewUpdated() {
        invalidate();
        requestLayout();
    }

    public final void setDisplayBackgroundColor(@ColorInt int color) {
        this.rootLayout.setBackgroundColor(color);
        setBackgroundColor(color);
    }

    public final void setLinkView(String linkText, Function0<Unit> onClick) {
        Intrinsics.checkNotNullParameter(linkText, "linkText");
        Intrinsics.checkNotNullParameter(onClick, "onClick");
        this.linkTextView.setText(linkText);
        this.linkTextView.setOnClickListener(new MeridianAlert$$ExternalSyntheticLambda25(onClick, 3));
        this.linkTextView.setVisibility(0);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final void setText(String text) {
        boolean z2;
        this.bodyTextView.setText(text);
        MeridianText meridianText = this.bodyTextView;
        if (text != null) {
            z2 = StringsKt__StringsKt.isBlank(text) ^ true;
        }
        meridianText.setVisibility(z2 ? 0 : 8);
        onViewUpdated();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final void setTitle(String title) {
        boolean z2;
        this.titleTextView.setText(title);
        MeridianText meridianText = this.titleTextView;
        if (title != null) {
            z2 = StringsKt__StringsKt.isBlank(title) ^ true;
        }
        meridianText.setVisibility(z2 ? 0 : 8);
        onViewUpdated();
    }

    public final void setTitleColor(@ColorInt int color) {
        this.titleTextView.setTextColor(color);
        onViewUpdated();
    }
}

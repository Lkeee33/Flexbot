package com.amazon.rabbit.android.shared.view;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.widget.RelativeLayout;
import androidx.annotation.AttrRes;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.shared.R;
import com.amazon.rds.toolbar.RDSToolbar;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DialogToolbar.kt */
/* JADX INFO: loaded from: classes11.dex */
@StabilityInferred(parameters = 0)
@Deprecated
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005B\u001b\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\u0004\u0010\bB%\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\b\u0001\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u0004\u0010\u000bJ\u0018\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0007H\u0002J\u000e\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u0016J\u001a\u0010\u0014\u001a\u00020\u00132\u0012\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u00130\u0017J\u000e\u0010\u0019\u001a\u00020\u00132\u0006\u0010\u001a\u001a\u00020\u001bR\u001a\u0010\f\u001a\u00020\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011¨\u0006\u001c"}, d2 = {"Lcom/amazon/rabbit/android/shared/view/DialogToolbar;", "Landroid/widget/RelativeLayout;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "attrs", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyleAttr", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "toolbar", "Lcom/amazon/rds/toolbar/RDSToolbar;", "getToolbar", "()Lcom/amazon/rds/toolbar/RDSToolbar;", "setToolbar", "(Lcom/amazon/rds/toolbar/RDSToolbar;)V", "readAttrs", "", "setCloseListener", "listener", "Landroid/view/View$OnClickListener;", "Lkotlin/Function1;", "Landroid/view/View;", "setTitle", "title", "", "RabbitAndroidCommon_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class DialogToolbar extends RelativeLayout {
    public static final int $stable = 8;
    private RDSToolbar toolbar;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public DialogToolbar(Context context) {
        this(context, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DialogToolbar(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0, R.style.DialogToolbar);
        Intrinsics.checkNotNullParameter(context, "context");
        View.inflate(getContext(), R.layout.toolbar_view, this);
        View viewFindViewById = findViewById(R.id.toolbar);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        RDSToolbar rDSToolbar = (RDSToolbar) viewFindViewById;
        this.toolbar = rDSToolbar;
        rDSToolbar.setCloseIconVisible(true);
        if (attributeSet != null) {
            readAttrs(context, attributeSet);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DialogToolbar(Context context, AttributeSet attributeSet, @AttrRes int i2) {
        super(context, attributeSet, i2, R.style.DialogToolbar);
        Intrinsics.checkNotNullParameter(context, "context");
        View.inflate(getContext(), R.layout.toolbar_view, this);
        View viewFindViewById = findViewById(R.id.toolbar);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        RDSToolbar rDSToolbar = (RDSToolbar) viewFindViewById;
        this.toolbar = rDSToolbar;
        rDSToolbar.setCloseIconVisible(true);
        if (attributeSet != null) {
            readAttrs(context, attributeSet);
        }
    }

    private final void readAttrs(Context context, AttributeSet attrs) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attrs, R.styleable.DialogToolbar);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        this.toolbar.setTitle(typedArrayObtainStyledAttributes.getText(R.styleable.DialogToolbar_title));
        Unit unit = Unit.INSTANCE;
        typedArrayObtainStyledAttributes.recycle();
        int attributeResourceValue = attrs.getAttributeResourceValue("http://schemas.android.com/apk/res/android", "background", R.color.hero);
        if (attributeResourceValue == R.color.hero) {
            this.toolbar.setColorStyle(RDSToolbar.ColorStyle.STANDARD);
        } else if (attributeResourceValue == R.color.transparent) {
            this.toolbar.setColorStyle(RDSToolbar.ColorStyle.TRANSPARENT);
        } else {
            this.toolbar.setColorStyle(RDSToolbar.ColorStyle.TRANSPARENT);
        }
    }

    public final RDSToolbar getToolbar() {
        return this.toolbar;
    }

    public final void setCloseListener(View.OnClickListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.toolbar.setCloseListener(listener);
    }

    public final void setCloseListener(Function1<? super View, Unit> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.toolbar.setCloseListener(listener);
    }

    public final void setTitle(String title) {
        Intrinsics.checkNotNullParameter(title, "title");
        this.toolbar.setTitle(title);
    }

    public final void setToolbar(RDSToolbar rDSToolbar) {
        Intrinsics.checkNotNullParameter(rDSToolbar, "<set-?>");
        this.toolbar = rDSToolbar;
    }
}

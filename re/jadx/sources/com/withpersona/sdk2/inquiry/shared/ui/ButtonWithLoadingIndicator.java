package com.withpersona.sdk2.inquiry.shared.ui;

import android.content.Context;
import android.content.res.ColorStateList;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ProgressBar;
import com.google.android.material.button.MaterialButton;
import com.withpersona.sdk2.inquiry.shared.databinding.Pi2UiButtonWithLoadingIndicatorBinding;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ButtonWithLoadingIndicator.kt */
/* JADX INFO: loaded from: classes19.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\r\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\u001b\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0004\u0010\bB#\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u0004\u0010\u000bJ\u0019\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0015\u0010\u0016\u001a\u00020\u000e2\u0006\u0010\u0015\u001a\u00020\u0011¢\u0006\u0004\b\u0016\u0010\u0014R$\u0010\u001d\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00178F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001c¨\u0006\u001e"}, d2 = {"Lcom/withpersona/sdk2/inquiry/shared/ui/ButtonWithLoadingIndicator;", "Landroid/widget/FrameLayout;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attrs", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Landroid/view/View$OnClickListener;", "l", "", "setOnClickListener", "(Landroid/view/View$OnClickListener;)V", "", "enabled", "setEnabled", "(Z)V", "isLoading", "setIsLoading", "", "value", "getText", "()Ljava/lang/CharSequence;", "setText", "(Ljava/lang/CharSequence;)V", "text", "shared_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ButtonWithLoadingIndicator extends FrameLayout {
    public final Pi2UiButtonWithLoadingIndicatorBinding binding;
    public final PersonaMaterialButton button;
    public boolean isLoading;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ButtonWithLoadingIndicator(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Pi2UiButtonWithLoadingIndicatorBinding pi2UiButtonWithLoadingIndicatorBindingInflate = Pi2UiButtonWithLoadingIndicatorBinding.inflate(LayoutInflater.from(getContext()), this);
        Intrinsics.checkNotNullExpressionValue(pi2UiButtonWithLoadingIndicatorBindingInflate, "inflate(...)");
        this.binding = pi2UiButtonWithLoadingIndicatorBindingInflate;
        this.button = addButton(0);
        initiate();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ButtonWithLoadingIndicator(Context context, int i2) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Pi2UiButtonWithLoadingIndicatorBinding pi2UiButtonWithLoadingIndicatorBindingInflate = Pi2UiButtonWithLoadingIndicatorBinding.inflate(LayoutInflater.from(getContext()), this);
        Intrinsics.checkNotNullExpressionValue(pi2UiButtonWithLoadingIndicatorBindingInflate, "inflate(...)");
        this.binding = pi2UiButtonWithLoadingIndicatorBindingInflate;
        this.button = addButton(Integer.valueOf(i2));
        initiate();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ButtonWithLoadingIndicator(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        Pi2UiButtonWithLoadingIndicatorBinding pi2UiButtonWithLoadingIndicatorBindingInflate = Pi2UiButtonWithLoadingIndicatorBinding.inflate(LayoutInflater.from(getContext()), this);
        Intrinsics.checkNotNullExpressionValue(pi2UiButtonWithLoadingIndicatorBindingInflate, "inflate(...)");
        this.binding = pi2UiButtonWithLoadingIndicatorBindingInflate;
        this.button = addButton(0);
        initiate();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ButtonWithLoadingIndicator(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        Intrinsics.checkNotNullParameter(context, "context");
        Pi2UiButtonWithLoadingIndicatorBinding pi2UiButtonWithLoadingIndicatorBindingInflate = Pi2UiButtonWithLoadingIndicatorBinding.inflate(LayoutInflater.from(getContext()), this);
        Intrinsics.checkNotNullExpressionValue(pi2UiButtonWithLoadingIndicatorBindingInflate, "inflate(...)");
        this.binding = pi2UiButtonWithLoadingIndicatorBindingInflate;
        this.button = addButton(0);
        initiate();
    }

    public static /* synthetic */ MaterialButton addButton$default(ButtonWithLoadingIndicator buttonWithLoadingIndicator, Integer num, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            num = null;
        }
        return buttonWithLoadingIndicator.addButton(num);
    }

    public final PersonaMaterialButton addButton(Integer num) {
        PersonaMaterialButton personaMaterialButton;
        if (num == null || num.intValue() == 0) {
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            personaMaterialButton = new PersonaMaterialButton(context);
        } else {
            Context context2 = getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            personaMaterialButton = new PersonaMaterialButton(context2, null, num.intValue());
        }
        addView(personaMaterialButton, 0);
        return personaMaterialButton;
    }

    public final ProgressBar getProgressBar() {
        ProgressBar progressBar = this.binding.progressBar;
        Intrinsics.checkNotNullExpressionValue(progressBar, "progressBar");
        return progressBar;
    }

    public final void initiate() {
        getProgressBar().setIndeterminateTintList(ColorStateList.valueOf(this.button.getCurrentTextColor()));
    }

    @Override // android.view.View
    public void setEnabled(boolean enabled) {
        if (isEnabled() == enabled) {
            return;
        }
        super.setEnabled(enabled);
        this.button.setEnabled(enabled);
        update();
    }

    public final void setIsLoading(boolean isLoading) {
        if (this.isLoading == isLoading) {
            return;
        }
        this.isLoading = isLoading;
        this.button.setActivated(isLoading);
        update();
    }

    @Override // android.view.View
    public void setOnClickListener(View.OnClickListener l2) {
        this.button.setOnClickListener(l2);
    }

    public final void setText(CharSequence value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.button.setText(value);
    }

    public final void update() {
        boolean z2 = this.isLoading;
        PersonaMaterialButton personaMaterialButton = this.button;
        if (z2) {
            personaMaterialButton.setTextScaleX(0.0f);
            getProgressBar().setVisibility(0);
        } else {
            personaMaterialButton.setTextScaleX(1.0f);
            getProgressBar().setVisibility(8);
        }
    }
}

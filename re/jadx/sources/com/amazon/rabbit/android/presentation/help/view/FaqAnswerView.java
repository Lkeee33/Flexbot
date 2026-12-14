package com.amazon.rabbit.android.presentation.help.view;

import android.content.Context;
import android.text.method.LinkMovementMethod;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.FrameLayout;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.meridian.text.MeridianText;
import com.amazon.rabbit.databinding.FaqAnswerBinding;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FaqAnswerView.kt */
/* JADX INFO: loaded from: classes9.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\r\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005B\u001b\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\u0004\u0010\bB#\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u0004\u0010\u000bJ\u0006\u0010\u000e\u001a\u00020\u000fJ\u0010\u0010\u0010\u001a\u00020\u000f2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012R\u000e\u0010\f\u001a\u00020\rX\u0082.¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lcom/amazon/rabbit/android/presentation/help/view/FaqAnswerView;", "Landroid/widget/FrameLayout;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "attrs", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyleAttr", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "mAnswerText", "Lcom/amazon/meridian/text/MeridianText;", "initialize", "", "setAnswerText", "answer", "", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class FaqAnswerView extends FrameLayout {
    public static final int $stable = 8;
    private MeridianText mAnswerText;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FaqAnswerView(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        initialize();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FaqAnswerView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        initialize();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FaqAnswerView(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        Intrinsics.checkNotNullParameter(context, "context");
        initialize();
    }

    public final void initialize() {
        MeridianText faqAnswerText = FaqAnswerBinding.inflate(LayoutInflater.from(getContext()), this, true).faqAnswerText;
        Intrinsics.checkNotNullExpressionValue(faqAnswerText, "faqAnswerText");
        this.mAnswerText = faqAnswerText;
        if (faqAnswerText == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mAnswerText");
            faqAnswerText = null;
        }
        faqAnswerText.setMovementMethod(LinkMovementMethod.getInstance());
    }

    public final void setAnswerText(CharSequence answer) {
        MeridianText meridianText = this.mAnswerText;
        if (meridianText == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mAnswerText");
            meridianText = null;
        }
        meridianText.setText(answer);
    }
}

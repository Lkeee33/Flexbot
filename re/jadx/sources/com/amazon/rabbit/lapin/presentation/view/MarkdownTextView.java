package com.amazon.rabbit.lapin.presentation.view;

import android.content.Context;
import android.graphics.Typeface;
import android.text.SpannableString;
import android.text.TextPaint;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.text.style.MetricAffectingSpan;
import android.util.AttributeSet;
import android.view.View;
import android.widget.TextView;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.meridian.text.MeridianText;
import com.amazon.rabbit.lapin.utils.StringUtils;
import com.amazon.rds.R;
import com.jayway.jsonpath.internal.function.text.Length;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* JADX INFO: compiled from: MarkdownTextView.kt */
/* JADX INFO: loaded from: classes8.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\r\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005B\u0019\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\u0004\u0010\bB!\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u0004\u0010\u000bJ\u001c\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013H\u0016J.\u0010\u0014\u001a\u00020\u000f2\u0006\u0010\u0015\u001a\u00020\u00162\b\b\u0002\u0010\u0017\u001a\u00020\u00182\b\b\u0002\u0010\u0019\u001a\u00020\u00182\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u001bJ6\u0010\u0014\u001a\u00020\u000f2\u0006\u0010\u001c\u001a\u00020\n2\u0006\u0010\u001d\u001a\u00020\n2\b\b\u0002\u0010\u0017\u001a\u00020\u00182\b\b\u0002\u0010\u0019\u001a\u00020\u00182\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u001bJ\b\u0010\u001e\u001a\u00020\u001fH\u0002R\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006 "}, d2 = {"Lcom/amazon/rabbit/lapin/presentation/view/MarkdownTextView;", "Lcom/amazon/meridian/text/MeridianText;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "attrs", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyleAttr", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "spannableContent", "Landroid/text/SpannableString;", "setText", "", "text", "", "type", "Landroid/widget/TextView$BufferType;", "setHyperlink", "link", "", "enabled", "", "underlineLink", "clickListener", "Landroid/view/View$OnClickListener;", "startIndexOfLink", Length.TOKEN_NAME, "getTypefaceSpan", "Landroid/text/style/MetricAffectingSpan;", "LapinCommon-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class MarkdownTextView extends MeridianText {
    public static final int $stable = 8;
    private SpannableString spannableContent;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MarkdownTextView(Context context) {
        super(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MarkdownTextView(Context context, AttributeSet attrs) {
        super(context, attrs, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attrs, "attrs");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MarkdownTextView(Context context, AttributeSet attrs, int i2) {
        super(context, attrs, i2);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attrs, "attrs");
    }

    private final MetricAffectingSpan getTypefaceSpan() {
        return new MetricAffectingSpan() { // from class: com.amazon.rabbit.lapin.presentation.view.MarkdownTextView.getTypefaceSpan.1
            @Override // android.text.style.CharacterStyle
            public void updateDrawState(TextPaint paint) {
                Intrinsics.checkNotNullParameter(paint, "paint");
                paint.setTypeface(Typeface.defaultFromStyle(1));
            }

            @Override // android.text.style.MetricAffectingSpan
            public void updateMeasureState(TextPaint paint) {
                Intrinsics.checkNotNullParameter(paint, "paint");
                paint.setTypeface(Typeface.defaultFromStyle(1));
            }
        };
    }

    public static /* synthetic */ void setHyperlink$default(MarkdownTextView markdownTextView, int i2, int i3, boolean z2, boolean z3, View.OnClickListener onClickListener, int i4, Object obj) {
        if ((i4 & 4) != 0) {
            z2 = true;
        }
        boolean z4 = z2;
        if ((i4 & 8) != 0) {
            z3 = false;
        }
        boolean z5 = z3;
        if ((i4 & 16) != 0) {
            onClickListener = null;
        }
        markdownTextView.setHyperlink(i2, i3, z4, z5, onClickListener);
    }

    public static /* synthetic */ void setHyperlink$default(MarkdownTextView markdownTextView, String str, boolean z2, boolean z3, View.OnClickListener onClickListener, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            z2 = true;
        }
        if ((i2 & 4) != 0) {
            z3 = false;
        }
        if ((i2 & 8) != 0) {
            onClickListener = null;
        }
        markdownTextView.setHyperlink(str, z2, z3, onClickListener);
    }

    public final void setHyperlink(int startIndexOfLink, int length, final boolean enabled, final boolean underlineLink, final View.OnClickListener clickListener) {
        if (this.spannableContent == null) {
            this.spannableContent = new SpannableString(getText());
        }
        ClickableSpan clickableSpan = new ClickableSpan() { // from class: com.amazon.rabbit.lapin.presentation.view.MarkdownTextView$setHyperlink$clickableSpan$1
            @Override // android.text.style.ClickableSpan
            public void onClick(View view) {
                View.OnClickListener onClickListener;
                Intrinsics.checkNotNullParameter(view, "view");
                view.invalidate();
                if (!enabled || (onClickListener = clickListener) == null) {
                    return;
                }
                onClickListener.onClick(view);
            }

            @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
            public void updateDrawState(TextPaint text) {
                int iResolveColor;
                Intrinsics.checkNotNullParameter(text, "text");
                text.setUnderlineText(underlineLink);
                if (enabled) {
                    ViewUtils viewUtils = ViewUtils.INSTANCE;
                    Context context = this.getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                    iResolveColor = viewUtils.resolveColor(context, R.attr.meridianThemeForegroundAccentDefault);
                } else {
                    ViewUtils viewUtils2 = ViewUtils.INSTANCE;
                    Context context2 = this.getContext();
                    Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                    iResolveColor = viewUtils2.resolveColor(context2, R.attr.meridianThemeForegroundAccentDisabled);
                }
                text.setColor(iResolveColor);
            }
        };
        SpannableString spannableString = this.spannableContent;
        Intrinsics.checkNotNull(spannableString);
        spannableString.setSpan(clickableSpan, startIndexOfLink, length + startIndexOfLink, 33);
        setMovementMethod(LinkMovementMethod.getInstance());
        super.setText(this.spannableContent, TextView.BufferType.SPANNABLE);
    }

    public final void setHyperlink(String link, boolean enabled, boolean underlineLink, View.OnClickListener clickListener) {
        Intrinsics.checkNotNullParameter(link, "link");
        int iIndexOf$default = StringsKt__StringsKt.indexOf$default((CharSequence) getText().toString(), link, 0, false, 6, (Object) null);
        if (iIndexOf$default == -1) {
            return;
        }
        setHyperlink(iIndexOf$default, link.length(), enabled, underlineLink, clickListener);
    }

    @Override // android.widget.TextView
    public void setText(CharSequence text, TextView.BufferType type) {
        super.setText(text, type);
        if (text != null) {
            StringUtils.StyledText styledText = StringUtils.INSTANCE.getStyledText(text.toString());
            this.spannableContent = new SpannableString(styledText.getText());
            for (Pair<Integer, Integer> pair : styledText.getBoldSections()) {
                SpannableString spannableString = this.spannableContent;
                Intrinsics.checkNotNull(spannableString);
                spannableString.setSpan(getTypefaceSpan(), pair.first.intValue(), pair.second.intValue(), 33);
            }
            super.setText(this.spannableContent, TextView.BufferType.SPANNABLE);
        }
    }
}

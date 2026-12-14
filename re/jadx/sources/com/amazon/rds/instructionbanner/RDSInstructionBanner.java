package com.amazon.rds.instructionbanner;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.core.content.ContextCompat;
import androidx.core.content.res.ResourcesCompat;
import com.amazon.rds.R;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RDSInstructionBanner.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\u0018\u0000 \f2\u00020\u0001:\u0001\fB\u001b\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\b\u0010\b\u001a\u00020\tH\u0002J\b\u0010\n\u001a\u00020\tH\u0002J\b\u0010\u000b\u001a\u00020\tH\u0002¨\u0006\r"}, d2 = {"Lcom/amazon/rds/instructionbanner/RDSInstructionBanner;", "Landroidx/appcompat/widget/AppCompatTextView;", "context", "Landroid/content/Context;", "attributeSet", "Landroid/util/AttributeSet;", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "setViewProperties", "", "setTextProperties", "setMeridianB300", "Companion", "RDSCustomComponentsAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class RDSInstructionBanner extends AppCompatTextView {
    private static final int INSTRUCTION_BANNER_MAX_LINES = 2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RDSInstructionBanner(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        setViewProperties();
        setTextProperties();
        setMeridianB300();
    }

    public /* synthetic */ RDSInstructionBanner(Context context, AttributeSet attributeSet, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet);
    }

    private final void setMeridianB300() {
        setTypeface(ResourcesCompat.getFont(getContext(), R.font.amazon_ember_regular));
        setLineHeight(getResources().getDimensionPixelSize(R.dimen.meridianTextLineHeightB300));
        setTextSize(0, getResources().getDimension(R.dimen.meridianTextFontSizeB300));
    }

    private final void setTextProperties() {
        setTextColor(getContext().getColor(R.color.meridianGray0));
        setMaxLines(2);
        setEllipsize(TextUtils.TruncateAt.END);
        setTextDirection(getResources().getConfiguration().getLayoutDirection() == 1 ? 4 : 3);
    }

    private final void setViewProperties() {
        setBackgroundColor(ContextCompat.getColor(getContext(), R.color.meridianGray700));
        setPadding((int) getResources().getDimension(R.dimen.meridianSpacing400), (int) getResources().getDimension(R.dimen.meridianSpacing300), (int) getResources().getDimension(R.dimen.meridianSpacing400), (int) getResources().getDimension(R.dimen.meridianSpacing300));
        setGravity(16);
    }
}

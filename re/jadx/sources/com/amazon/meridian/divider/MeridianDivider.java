package com.amazon.meridian.divider;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import androidx.databinding.BindingMethod;
import androidx.databinding.BindingMethods;
import com.amazon.client.metrics.thirdparty.configuration.MetricsConfigurationConstants;
import com.amazon.meridian.R;
import com.amazon.meridian.theme.MeridianThemeKt;
import java.util.NoSuchElementException;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MeridianDivider.kt */
/* JADX INFO: loaded from: classes26.dex */
@BindingMethods({@BindingMethod(attribute = "meridianDividerSize", method = "setSize", type = MeridianDivider.class)})
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0012B\u001d\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000e\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\tJ\u0018\u0010\u000e\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0010H\u0014R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lcom/amazon/meridian/divider/MeridianDivider;", "Landroid/view/View;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "mDefaultSize", "Lcom/amazon/meridian/divider/MeridianDivider$Size;", "mSize", "setSize", "", MetricsConfigurationConstants.SIZE_KEY, "onMeasure", "widthMeasureSpec", "", "heightMeasureSpec", "Size", "RDSMeridianAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class MeridianDivider extends View {
    private final Size mDefaultSize;
    private Size mSize;

    /* JADX INFO: compiled from: MeridianDivider.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b¨\u0006\f"}, d2 = {"Lcom/amazon/meridian/divider/MeridianDivider$Size;", "", "value", "", "<init>", "(Ljava/lang/String;II)V", "getValue", "()I", "SMALL", "MEDIUM", "LARGE", "XLARGE", "RDSMeridianAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public enum Size {
        SMALL(0),
        MEDIUM(1),
        LARGE(2),
        XLARGE(3);

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
        private final int value;

        Size(int i2) {
            this.value = i2;
        }

        public static EnumEntries<Size> getEntries() {
            return $ENTRIES;
        }

        public final int getValue() {
            return this.value;
        }
    }

    /* JADX INFO: compiled from: MeridianDivider.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[Size.values().length];
            try {
                iArr[Size.SMALL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Size.MEDIUM.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[Size.LARGE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[Size.XLARGE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public MeridianDivider(Context context) {
        this(context, null, 2, 0 == true ? 1 : 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MeridianDivider(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, R.attr.meridianDividerStyle);
        Intrinsics.checkNotNullParameter(context, "context");
        Size size = Size.SMALL;
        this.mDefaultSize = size;
        this.mSize = size;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.MeridianDivider);
        for (Size size2 : Size.values()) {
            if (size2.getValue() == typedArrayObtainStyledAttributes.getInt(R.styleable.MeridianDivider_meridianDividerSize, this.mDefaultSize.getValue())) {
                this.mSize = size2;
                typedArrayObtainStyledAttributes.recycle();
                setBackgroundColor(MeridianThemeKt.themeColor(context, R.attr.meridianDivider));
                return;
            }
        }
        throw new NoSuchElementException("Array contains no element matching the predicate.");
    }

    public /* synthetic */ MeridianDivider(Context context, AttributeSet attributeSet, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet);
    }

    @Override // android.view.View
    public void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        int i2;
        Resources resources = getResources();
        int i3 = WhenMappings.$EnumSwitchMapping$0[this.mSize.ordinal()];
        if (i3 == 1) {
            i2 = R.dimen.meridianDividerSizeSmall;
        } else if (i3 == 2) {
            i2 = R.dimen.meridianDividerSizeMedium;
        } else if (i3 == 3) {
            i2 = R.dimen.meridianDividerSizeLarge;
        } else {
            if (i3 != 4) {
                throw new NoWhenBranchMatchedException();
            }
            i2 = R.dimen.meridianDividerSizeXlarge;
        }
        setMeasuredDimension(View.MeasureSpec.getSize(widthMeasureSpec), resources.getDimensionPixelSize(i2));
    }

    public final void setSize(Size size) {
        Intrinsics.checkNotNullParameter(size, "size");
        this.mSize = size;
        requestLayout();
        invalidate();
    }
}

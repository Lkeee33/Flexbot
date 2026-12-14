package com.amazon.meridian.loader;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.AnimatedVectorDrawable;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.view.animation.LinearInterpolator;
import android.widget.ProgressBar;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.ConstraintSet;
import androidx.core.content.ContextCompat;
import androidx.core.content.LocusIdCompat$$ExternalSyntheticOutline0;
import androidx.databinding.BindingMethod;
import androidx.databinding.BindingMethods;
import coil3.ComponentRegistry$$ExternalSyntheticLambda0;
import com.amazon.client.metrics.thirdparty.configuration.MetricsConfigurationConstants;
import com.amazon.meridian.R;
import com.amazon.meridian.text.MeridianText;
import java.util.NoSuchElementException;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.SerializersCacheKt$$ExternalSyntheticLambda5;

/* JADX INFO: compiled from: MeridianLoader.kt */
/* JADX INFO: loaded from: classes26.dex */
@BindingMethods({@BindingMethod(attribute = "meridianLoaderType", method = "setType", type = MeridianLoader.class), @BindingMethod(attribute = "meridianLoaderSize", method = "setSize", type = MeridianLoader.class), @BindingMethod(attribute = "meridianLoaderPercentage", method = "setPercentage", type = MeridianLoader.class), @BindingMethod(attribute = "meridianLoaderShowPercentageText", method = "setShowPercentageText", type = MeridianLoader.class)})
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0017\b\u0007\u0018\u00002\u00020\u0001:\u000267B\u001d\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000e\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020\u0015J\u000e\u0010#\u001a\u00020!2\u0006\u0010$\u001a\u00020\u0018J\u000e\u0010%\u001a\u00020!2\u0006\u0010&\u001a\u00020\u001bJ\u000e\u0010'\u001a\u00020!2\u0006\u0010(\u001a\u00020\u001eJ\b\u0010)\u001a\u00020!H\u0002J\b\u0010*\u001a\u00020!H\u0002J\b\u0010+\u001a\u00020\u001eH\u0002J\b\u0010,\u001a\u00020!H\u0002J\b\u0010-\u001a\u00020\u001eH\u0002J\b\u0010.\u001a\u00020!H\u0002J\b\u0010/\u001a\u00020!H\u0002J\b\u00100\u001a\u00020!H\u0002J \u00101\u001a\u00020!2\u0006\u00102\u001a\u00020\u001b2\u0006\u00103\u001a\u00020\u001b2\u0006\u00104\u001a\u00020\u001bH\u0002J\b\u00105\u001a\u00020!H\u0002R#\u0010\b\u001a\n \n*\u0004\u0018\u00010\t0\t8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000b\u0010\fR#\u0010\u000f\u001a\n \n*\u0004\u0018\u00010\u00100\u00108BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0013\u0010\u000e\u001a\u0004\b\u0011\u0010\u0012R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0018X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u0018X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u001bX\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u001bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u001eX\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020\u001eX\u0082\u000e¢\u0006\u0002\n\u0000¨\u00068"}, d2 = {"Lcom/amazon/meridian/loader/MeridianLoader;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "mProgressBar", "Landroid/widget/ProgressBar;", "kotlin.jvm.PlatformType", "getMProgressBar", "()Landroid/widget/ProgressBar;", "mProgressBar$delegate", "Lkotlin/Lazy;", "mText", "Lcom/amazon/meridian/text/MeridianText;", "getMText", "()Lcom/amazon/meridian/text/MeridianText;", "mText$delegate", "mDefaultType", "Lcom/amazon/meridian/loader/MeridianLoader$Type;", "mType", "mDefaultSize", "Lcom/amazon/meridian/loader/MeridianLoader$Size;", "mSize", "mDefaultPercentage", "", "mPercentage", "mDefaultShowPercentageText", "", "mShowPercentageText", "setType", "", "type", "setSize", MetricsConfigurationConstants.SIZE_KEY, "setPercentage", "percentage", "setShowPercentageText", "showPercentageText", "setProgressIfDeterminate", "showPercentageTextIfPercentInRangeAndBooleanTrue", "percentageIsInRange", "startProgressBarIndeterminateIfNeeded", "isAnimationEnabledPreMarshmallow", "setCenterProgressBarAndText", "setHorizontalChainProgressBarAndText", "setVerticalChainProgressBarAndText", "setIndeterminateDrawable", "width", "height", "drawableRef", "setDrawableAndConstraintsBasedOnSizeAndType", "Type", "Size", "RDSMeridianAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class MeridianLoader extends ConstraintLayout {
    private final int mDefaultPercentage;
    private final boolean mDefaultShowPercentageText;
    private final Size mDefaultSize;
    private final Type mDefaultType;
    private int mPercentage;

    /* JADX INFO: renamed from: mProgressBar$delegate, reason: from kotlin metadata */
    private final Lazy mProgressBar;
    private boolean mShowPercentageText;
    private Size mSize;

    /* JADX INFO: renamed from: mText$delegate, reason: from kotlin metadata */
    private final Lazy mText;
    private Type mType;

    /* JADX INFO: compiled from: MeridianLoader.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, d2 = {"Lcom/amazon/meridian/loader/MeridianLoader$Size;", "", "value", "", "<init>", "(Ljava/lang/String;II)V", "getValue", "()I", "SMALL", "MEDIUM", "LARGE", "RDSMeridianAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public enum Size {
        SMALL(0),
        MEDIUM(1),
        LARGE(2);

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

    /* JADX INFO: compiled from: MeridianLoader.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, d2 = {"Lcom/amazon/meridian/loader/MeridianLoader$Type;", "", "value", "", "<init>", "(Ljava/lang/String;II)V", "getValue", "()I", "CIRCULAR", "LINEAR", "RDSMeridianAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public enum Type {
        CIRCULAR(0),
        LINEAR(1);

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
        private final int value;

        Type(int i2) {
            this.value = i2;
        }

        public static EnumEntries<Type> getEntries() {
            return $ENTRIES;
        }

        public final int getValue() {
            return this.value;
        }
    }

    /* JADX INFO: compiled from: MeridianLoader.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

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
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[Type.values().length];
            try {
                iArr2[Type.CIRCULAR.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[Type.LINEAR.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public MeridianLoader(Context context) {
        this(context, null, 2, 0 == true ? 1 : 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MeridianLoader(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, R.attr.meridianLoaderStyle);
        Intrinsics.checkNotNullParameter(context, "context");
        this.mProgressBar = LazyKt.lazy(new SerializersCacheKt$$ExternalSyntheticLambda5(this, 5));
        this.mText = LazyKt.lazy(new ComponentRegistry$$ExternalSyntheticLambda0(this, 6));
        Type type = Type.CIRCULAR;
        this.mDefaultType = type;
        this.mType = type;
        Size size = Size.LARGE;
        this.mDefaultSize = size;
        this.mSize = size;
        this.mDefaultPercentage = -1;
        this.mPercentage = -1;
        this.mShowPercentageText = this.mDefaultShowPercentageText;
        LayoutInflater.from(context).inflate(R.layout.meridian_loader, (ViewGroup) this, true);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.MeridianLoader);
        for (Type type2 : Type.values()) {
            if (type2.getValue() == typedArrayObtainStyledAttributes.getInt(R.styleable.MeridianLoader_meridianLoaderType, this.mDefaultType.getValue())) {
                this.mType = type2;
                for (Size size2 : Size.values()) {
                    if (size2.getValue() == typedArrayObtainStyledAttributes.getInt(R.styleable.MeridianLoader_meridianLoaderSize, this.mDefaultSize.getValue())) {
                        this.mSize = size2;
                        this.mPercentage = typedArrayObtainStyledAttributes.getInt(R.styleable.MeridianLoader_meridianLoaderPercentage, this.mDefaultPercentage);
                        this.mShowPercentageText = typedArrayObtainStyledAttributes.getBoolean(R.styleable.MeridianLoader_meridianLoaderShowPercentageText, this.mDefaultShowPercentageText);
                        typedArrayObtainStyledAttributes.recycle();
                        setDrawableAndConstraintsBasedOnSizeAndType();
                        startProgressBarIndeterminateIfNeeded();
                        showPercentageTextIfPercentInRangeAndBooleanTrue();
                        setProgressIfDeterminate();
                        return;
                    }
                }
                throw new NoSuchElementException("Array contains no element matching the predicate.");
            }
        }
        throw new NoSuchElementException("Array contains no element matching the predicate.");
    }

    public /* synthetic */ MeridianLoader(Context context, AttributeSet attributeSet, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet);
    }

    private final ProgressBar getMProgressBar() {
        return (ProgressBar) this.mProgressBar.getValue();
    }

    private final MeridianText getMText() {
        return (MeridianText) this.mText.getValue();
    }

    private final boolean isAnimationEnabledPreMarshmallow() {
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ProgressBar mProgressBar_delegate$lambda$0(MeridianLoader meridianLoader) {
        return (ProgressBar) meridianLoader.findViewById(R.id.meridian_loader_progress_bar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MeridianText mText_delegate$lambda$0(MeridianLoader meridianLoader) {
        return (MeridianText) meridianLoader.findViewById(R.id.meridian_loader_text);
    }

    private final boolean percentageIsInRange() {
        int i2 = this.mPercentage;
        return i2 >= 0 && i2 < 101;
    }

    private final void setCenterProgressBarAndText() {
        Intrinsics.checkNotNull(this, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout");
        ConstraintSet constraintSet = new ConstraintSet();
        constraintSet.clone(this);
        constraintSet.connect(getMProgressBar().getId(), 7, 0, 7);
        constraintSet.connect(getMProgressBar().getId(), 4, 0, 4);
        constraintSet.connect(getMText().getId(), 3, 0, 3);
        constraintSet.connect(getMText().getId(), 6, 0, 6);
        constraintSet.applyTo(this);
    }

    private final void setDrawableAndConstraintsBasedOnSizeAndType() {
        int dimensionPixelOffset;
        int i2;
        int i3;
        int dimensionPixelOffset2;
        getResources().getDimensionPixelOffset(R.dimen.meridian_loader_spinner_height_width_large);
        getResources().getDimensionPixelOffset(R.dimen.meridian_loader_horizontal_height_large);
        Size size = this.mSize;
        int[] iArr = WhenMappings.$EnumSwitchMapping$0;
        int i4 = iArr[size.ordinal()];
        if (i4 == 1) {
            dimensionPixelOffset = getResources().getDimensionPixelOffset(R.dimen.meridian_loader_spinner_height_width_small);
            i2 = R.drawable.meridian_loader_circular_indeterminate_medium;
            i3 = R.drawable.meridian_loader_circular_determinate_small;
            dimensionPixelOffset2 = getResources().getDimensionPixelOffset(R.dimen.meridian_loader_horizontal_height_small);
        } else if (i4 == 2) {
            dimensionPixelOffset = getResources().getDimensionPixelOffset(R.dimen.meridian_loader_spinner_height_width_medium);
            i2 = R.drawable.meridian_loader_circular_indeterminate_medium;
            i3 = R.drawable.meridian_loader_circular_determinate_medium;
            dimensionPixelOffset2 = getResources().getDimensionPixelOffset(R.dimen.meridian_loader_horizontal_height_large);
        } else {
            if (i4 != 3) {
                throw new NoWhenBranchMatchedException();
            }
            dimensionPixelOffset = getResources().getDimensionPixelOffset(R.dimen.meridian_loader_spinner_height_width_large);
            i2 = R.drawable.meridian_loader_circular_indeterminate_large;
            i3 = R.drawable.meridian_loader_circular_determinate_large;
            dimensionPixelOffset2 = getResources().getDimensionPixelOffset(R.dimen.meridian_loader_horizontal_height_large);
        }
        int i5 = WhenMappings.$EnumSwitchMapping$1[this.mType.ordinal()];
        if (i5 != 1) {
            if (i5 != 2) {
                throw new NoWhenBranchMatchedException();
            }
            setVerticalChainProgressBarAndText();
            int width = getWidth();
            ViewGroup.LayoutParams layoutParams = getMProgressBar().getLayoutParams();
            layoutParams.height = dimensionPixelOffset2;
            layoutParams.width = width;
            getMProgressBar().setProgressDrawable(ContextCompat.getDrawable(getContext(), R.drawable.meridian_loader_linear_determinate));
            setIndeterminateDrawable(getWidth(), dimensionPixelOffset2, R.drawable.meridian_loader_linear_indeterminate);
            return;
        }
        int i6 = iArr[this.mSize.ordinal()];
        if (i6 == 1) {
            setVerticalChainProgressBarAndText();
        } else if (i6 == 2) {
            setHorizontalChainProgressBarAndText();
        } else {
            if (i6 != 3) {
                throw new NoWhenBranchMatchedException();
            }
            setCenterProgressBarAndText();
        }
        ViewGroup.LayoutParams layoutParams2 = getMProgressBar().getLayoutParams();
        layoutParams2.height = dimensionPixelOffset;
        layoutParams2.width = dimensionPixelOffset;
        getMProgressBar().setProgressDrawable(ContextCompat.getDrawable(getContext(), i3));
        setIndeterminateDrawable(dimensionPixelOffset, dimensionPixelOffset, i2);
    }

    private final void setHorizontalChainProgressBarAndText() {
        Intrinsics.checkNotNull(this, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout");
        ConstraintSet constraintSet = new ConstraintSet();
        constraintSet.clone(this);
        constraintSet.connect(getMProgressBar().getId(), 7, getMText().getId(), 6);
        constraintSet.connect(getMProgressBar().getId(), 4, 0, 4);
        constraintSet.connect(getMText().getId(), 3, 0, 3);
        constraintSet.connect(getMText().getId(), 6, getMProgressBar().getId(), 7);
        constraintSet.applyTo(this);
    }

    private final void setIndeterminateDrawable(int width, int height, int drawableRef) {
        getMProgressBar().setIndeterminateDrawable(ContextCompat.getDrawable(getContext(), drawableRef));
        getMProgressBar().getIndeterminateDrawable().setBounds(new Rect(0, 0, width, height));
    }

    private final void setProgressIfDeterminate() {
        if (percentageIsInRange()) {
            getMText().setText(LocusIdCompat$$ExternalSyntheticOutline0.m(this.mPercentage, "%"));
            getMProgressBar().setIndeterminate(false);
            ObjectAnimator objectAnimatorOfInt = ObjectAnimator.ofInt(getMProgressBar(), "progress", this.mPercentage);
            objectAnimatorOfInt.setDuration(getResources().getInteger(R.integer.meridianLoaderIndicatorMotionDeterminateDuration));
            objectAnimatorOfInt.setInterpolator(new LinearInterpolator());
            objectAnimatorOfInt.start();
        }
    }

    private final void setVerticalChainProgressBarAndText() {
        Intrinsics.checkNotNull(this, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout");
        ConstraintSet constraintSet = new ConstraintSet();
        constraintSet.clone(this);
        constraintSet.connect(getMProgressBar().getId(), 7, 0, 7);
        constraintSet.connect(getMProgressBar().getId(), 4, getMText().getId(), 3);
        constraintSet.connect(getMText().getId(), 3, getMProgressBar().getId(), 4);
        constraintSet.connect(getMText().getId(), 6, 0, 6);
        constraintSet.applyTo(this);
    }

    private final void showPercentageTextIfPercentInRangeAndBooleanTrue() {
        getMText().setVisibility((this.mShowPercentageText && percentageIsInRange()) ? 0 : 8);
    }

    private final void startProgressBarIndeterminateIfNeeded() {
        if (percentageIsInRange() || !isAnimationEnabledPreMarshmallow()) {
            return;
        }
        ProgressBar mProgressBar = getMProgressBar();
        mProgressBar.setIndeterminate(true);
        Drawable indeterminateDrawable = mProgressBar.getIndeterminateDrawable();
        Intrinsics.checkNotNull(indeterminateDrawable, "null cannot be cast to non-null type android.graphics.drawable.AnimatedVectorDrawable");
        ((AnimatedVectorDrawable) indeterminateDrawable).start();
    }

    public final void setPercentage(int percentage) {
        this.mPercentage = percentage;
        setProgressIfDeterminate();
        showPercentageTextIfPercentInRangeAndBooleanTrue();
        startProgressBarIndeterminateIfNeeded();
        requestLayout();
        invalidate();
    }

    public final void setShowPercentageText(boolean showPercentageText) {
        this.mShowPercentageText = showPercentageText;
        showPercentageTextIfPercentInRangeAndBooleanTrue();
        requestLayout();
        invalidate();
    }

    public final void setSize(Size size) {
        Intrinsics.checkNotNullParameter(size, "size");
        this.mSize = size;
        setDrawableAndConstraintsBasedOnSizeAndType();
        startProgressBarIndeterminateIfNeeded();
        requestLayout();
        invalidate();
    }

    public final void setType(Type type) {
        Intrinsics.checkNotNullParameter(type, "type");
        this.mType = type;
        setDrawableAndConstraintsBasedOnSizeAndType();
        startProgressBarIndeterminateIfNeeded();
        requestLayout();
        invalidate();
    }
}

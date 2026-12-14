package com.amazon.rds.swipebutton;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.GestureDetector;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.core.view.GestureDetectorCompat;
import com.amazon.meridian.icon.MeridianIcon;
import com.amazon.meridian.input.MeridianInput$$ExternalSyntheticLambda12;
import com.amazon.meridian.input.MeridianInput$$ExternalSyntheticLambda13;
import com.amazon.meridian.input.MeridianInput$$ExternalSyntheticLambda14;
import com.amazon.meridian.text.MeridianText;
import com.amazon.rds.R;
import com.amazon.rds.RDSExtensionsKt;
import java.util.NoSuchElementException;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import u.a$$ExternalSyntheticLambda0;

/* JADX INFO: compiled from: RDSSwipeButton.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u0000\u008e\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u000b\n\u0002\u0010\u0015\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0011\u0018\u00002\u00020\u00012\u00020\u0002:\u0003^_`B\u001d\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u0006\u00100\u001a\u00020,J\u0006\u00101\u001a\u00020,J\u0006\u00102\u001a\u00020,J\u0006\u00103\u001a\u000204J\u0010\u00103\u001a\u0002042\b\b\u0002\u00105\u001a\u00020,J\u0010\u00106\u001a\u0002042\b\u00107\u001a\u0004\u0018\u00010.J\u0010\u00108\u001a\u0002042\b\u00109\u001a\u0004\u0018\u00010&J\u000e\u0010:\u001a\u0002042\u0006\u0010;\u001a\u00020(J\b\u0010<\u001a\u000204H\u0002J\b\u0010=\u001a\u000204H\u0002J\b\u0010>\u001a\u000204H\u0002J\b\u0010?\u001a\u00020@H\u0002J\b\u0010A\u001a\u000204H\u0003J\b\u0010B\u001a\u000204H\u0002J\u0010\u0010C\u001a\u0002042\u0006\u0010D\u001a\u00020EH\u0002J\u0010\u0010F\u001a\u0002042\u0006\u0010D\u001a\u00020EH\u0002J\b\u0010G\u001a\u000204H\u0002J\b\u0010H\u001a\u000204H\u0002J\b\u0010I\u001a\u000204H\u0002J\b\u0010J\u001a\u000204H\u0002J\u0010\u0010K\u001a\u00020,2\u0006\u0010D\u001a\u00020EH\u0002J\b\u0010L\u001a\u000204H\u0002J\b\u0010M\u001a\u000204H\u0002J\b\u0010N\u001a\u000204H\u0002J\b\u0010O\u001a\u00020PH\u0002J\b\u0010Q\u001a\u00020PH\u0002J\b\u0010R\u001a\u000204H\u0014J\u0010\u0010S\u001a\u00020,2\u0006\u0010T\u001a\u00020EH\u0016J\u0010\u0010U\u001a\u0002042\u0006\u0010V\u001a\u00020EH\u0016J\u0010\u0010W\u001a\u00020,2\u0006\u0010V\u001a\u00020EH\u0016J*\u0010X\u001a\u00020,2\b\u0010V\u001a\u0004\u0018\u00010E2\u0006\u0010Y\u001a\u00020E2\u0006\u0010Z\u001a\u00020*2\u0006\u0010[\u001a\u00020*H\u0016J\u0010\u0010\\\u001a\u0002042\u0006\u0010V\u001a\u00020EH\u0016J*\u0010]\u001a\u00020,2\b\u0010V\u001a\u0004\u0018\u00010E2\u0006\u0010Y\u001a\u00020E2\u0006\u0010Z\u001a\u00020*2\u0006\u0010[\u001a\u00020*H\u0016R\u000e\u0010\t\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R#\u0010\r\u001a\n \u000f*\u0004\u0018\u00010\u000e0\u000e8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0010\u0010\u0011R#\u0010\u0014\u001a\n \u000f*\u0004\u0018\u00010\u00150\u00158BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0018\u0010\u0013\u001a\u0004\b\u0016\u0010\u0017R#\u0010\u0019\u001a\n \u000f*\u0004\u0018\u00010\u001a0\u001a8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001d\u0010\u0013\u001a\u0004\b\u001b\u0010\u001cR#\u0010\u001e\u001a\n \u000f*\u0004\u0018\u00010\u001f0\u001f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\"\u0010\u0013\u001a\u0004\b \u0010!R\u000e\u0010#\u001a\u00020$X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010%\u001a\u0004\u0018\u00010&X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010'\u001a\u00020(X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010)\u001a\u00020*X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010+\u001a\u00020,X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010-\u001a\u0004\u0018\u00010.X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010/\u001a\u00020,X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006a"}, d2 = {"Lcom/amazon/rds/swipebutton/RDSSwipeButton;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Landroid/view/GestureDetector$OnGestureListener;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "gestureState", "Lcom/amazon/rds/swipebutton/RDSSwipeButton$GestureState;", "gestureDetector", "Landroidx/core/view/GestureDetectorCompat;", "swipeButtonLabel", "Lcom/amazon/meridian/text/MeridianText;", "kotlin.jvm.PlatformType", "getSwipeButtonLabel", "()Lcom/amazon/meridian/text/MeridianText;", "swipeButtonLabel$delegate", "Lkotlin/Lazy;", "completedIcon", "Lcom/amazon/meridian/icon/MeridianIcon;", "getCompletedIcon", "()Lcom/amazon/meridian/icon/MeridianIcon;", "completedIcon$delegate", "chevronView", "Landroidx/appcompat/widget/AppCompatImageView;", "getChevronView", "()Landroidx/appcompat/widget/AppCompatImageView;", "chevronView$delegate", "swipeBackground", "Landroid/view/View;", "getSwipeBackground", "()Landroid/view/View;", "swipeBackground$delegate", "completedCheckIcon", "Lcom/amazon/meridian/icon/MeridianIcon$Icon;", "buttonLabel", "", "buttonType", "Lcom/amazon/rds/swipebutton/RDSSwipeButton$Type;", "mInitialX", "", "swipeFinished", "", "swipedListener", "Lcom/amazon/rds/swipebutton/RDSSwipeButton$OnSwipeListener;", "minSwipeCompleted", "isInactiveState", "isScrollingState", "isCompletedState", "resetButton", "", "shouldAnimate", "setOnSwipedChangeListener", "listener", "setLabel", "label", "setType", "type", "updateBackground", "updateLabel", "updateCompletedIcon", "getButtonState", "", "setUpTouchListener", "completeOrResetSwipe", "updateTextAlpha", "event", "Landroid/view/MotionEvent;", "updateChevronPosition", "updateSwipeBackgroundWidth", "completeSwipe", "resetSwipe", "resetSwipeNonAnimated", "isTouchOutsideInitialPosition", "updateTextColor", "updateChevronIconColor", "updateCompletedIconColor", "textColorStateList", "Landroid/content/res/ColorStateList;", "iconColorStateList", "onAttachedToWindow", "onDown", "e", "onShowPress", "p0", "onSingleTapUp", "onScroll", "p1", "p2", "p3", "onLongPress", "onFling", "Type", "GestureState", "OnSwipeListener", "RDSCustomComponentsAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class RDSSwipeButton extends ConstraintLayout implements GestureDetector.OnGestureListener {
    private String buttonLabel;
    private Type buttonType;

    /* JADX INFO: renamed from: chevronView$delegate, reason: from kotlin metadata */
    private final Lazy chevronView;
    private MeridianIcon.Icon completedCheckIcon;

    /* JADX INFO: renamed from: completedIcon$delegate, reason: from kotlin metadata */
    private final Lazy completedIcon;
    private final GestureDetectorCompat gestureDetector;
    private GestureState gestureState;
    private float mInitialX;
    private boolean minSwipeCompleted;

    /* JADX INFO: renamed from: swipeBackground$delegate, reason: from kotlin metadata */
    private final Lazy swipeBackground;

    /* JADX INFO: renamed from: swipeButtonLabel$delegate, reason: from kotlin metadata */
    private final Lazy swipeButtonLabel;
    private boolean swipeFinished;
    private OnSwipeListener swipedListener;

    /* JADX INFO: compiled from: RDSSwipeButton.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0082\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/amazon/rds/swipebutton/RDSSwipeButton$GestureState;", "", "<init>", "(Ljava/lang/String;I)V", "IDLE", "SCROLLING", "COMPLETE", "RDSCustomComponentsAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public enum GestureState {
        IDLE,
        SCROLLING,
        COMPLETE;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        public static EnumEntries<GestureState> getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX INFO: compiled from: RDSSwipeButton.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0006À\u0006\u0003"}, d2 = {"Lcom/amazon/rds/swipebutton/RDSSwipeButton$OnSwipeListener;", "", "onSwipe", "", "isComplete", "", "RDSCustomComponentsAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public interface OnSwipeListener {
        void onSwipe(boolean isComplete);
    }

    /* JADX INFO: compiled from: RDSSwipeButton.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, d2 = {"Lcom/amazon/rds/swipebutton/RDSSwipeButton$Type;", "", "value", "", "<init>", "(Ljava/lang/String;II)V", "getValue", "()I", "PRIMARY", "SECONDARY", "RDSCustomComponentsAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public enum Type {
        PRIMARY(0),
        SECONDARY(1);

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

    /* JADX INFO: compiled from: RDSSwipeButton.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[Type.values().length];
            try {
                iArr[Type.PRIMARY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Type.SECONDARY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public RDSSwipeButton(Context context) {
        this(context, null, 2, 0 == true ? 1 : 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RDSSwipeButton(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, R.attr.rdsSwipeButtonStyle);
        Intrinsics.checkNotNullParameter(context, "context");
        this.gestureState = GestureState.IDLE;
        this.gestureDetector = new GestureDetectorCompat(context, this);
        this.swipeButtonLabel = LazyKt.lazy(new MeridianInput$$ExternalSyntheticLambda12(this, 12));
        this.completedIcon = LazyKt.lazy(new MeridianInput$$ExternalSyntheticLambda13(this, 14));
        this.chevronView = LazyKt.lazy(new MeridianInput$$ExternalSyntheticLambda14(this, 7));
        this.swipeBackground = LazyKt.lazy(new a$$ExternalSyntheticLambda0(this, 11));
        this.completedCheckIcon = MeridianIcon.Icon.CHECK_CIRCLE;
        this.buttonType = Type.PRIMARY;
        LayoutInflater.from(context).inflate(R.layout.view_rds_swipe_button, (ViewGroup) this, true);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.RDSSwipeButton);
        for (Type type : Type.values()) {
            if (type.getValue() == typedArrayObtainStyledAttributes.getInt(R.styleable.RDSSwipeButton_rdsSwipeButtonType, this.buttonType.getValue())) {
                this.buttonType = type;
                this.buttonLabel = typedArrayObtainStyledAttributes.getString(R.styleable.RDSSwipeButton_rdsSwipeButtonLabel);
                typedArrayObtainStyledAttributes.recycle();
                updateBackground();
                updateLabel();
                updateCompletedIcon();
                updateTextColor();
                updateChevronIconColor();
                updateCompletedIconColor();
                setUpTouchListener();
                return;
            }
        }
        throw new NoSuchElementException("Array contains no element matching the predicate.");
    }

    public /* synthetic */ RDSSwipeButton(Context context, AttributeSet attributeSet, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final AppCompatImageView chevronView_delegate$lambda$0(RDSSwipeButton rDSSwipeButton) {
        return (AppCompatImageView) rDSSwipeButton.findViewById(R.id.swipe_chevron);
    }

    private final void completeOrResetSwipe() {
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        if (RDSExtensionsKt.isRTLModeEnabled(context)) {
            if (getChevronView().getX() != 0.0f && !this.minSwipeCompleted) {
                resetSwipe();
                return;
            }
            getChevronView().setX(0.0f);
            updateSwipeBackgroundWidth();
            completeSwipe();
            return;
        }
        if (getChevronView().getX() + getChevronView().getWidth() != getWidth() && !this.minSwipeCompleted) {
            resetSwipe();
            return;
        }
        getChevronView().setX(getWidth());
        updateSwipeBackgroundWidth();
        completeSwipe();
    }

    private final void completeSwipe() {
        this.swipeFinished = true;
        getSwipeButtonLabel().animate().alpha(0.0f).start();
        getChevronView().animate().alpha(0.0f).start();
        updateBackground();
        updateCompletedIcon();
        getCompletedIcon().animate().alpha(1.0f).withEndAction(new RDSSwipeButton$$ExternalSyntheticLambda0(this, 0)).setDuration(getResources().getInteger(R.integer.meridianSwipeButtonTrackMotionDuration)).start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void completeSwipe$lambda$0(RDSSwipeButton rDSSwipeButton) {
        OnSwipeListener onSwipeListener = rDSSwipeButton.swipedListener;
        if (onSwipeListener != null) {
            onSwipeListener.onSwipe(true);
        }
        rDSSwipeButton.gestureState = GestureState.COMPLETE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MeridianIcon completedIcon_delegate$lambda$0(RDSSwipeButton rDSSwipeButton) {
        return (MeridianIcon) rDSSwipeButton.findViewById(R.id.swipe_button_finished_icon);
    }

    private final int[] getButtonState() {
        return isEnabled() ? new int[]{android.R.attr.state_enabled} : new int[]{-16842910};
    }

    private final AppCompatImageView getChevronView() {
        return (AppCompatImageView) this.chevronView.getValue();
    }

    private final MeridianIcon getCompletedIcon() {
        return (MeridianIcon) this.completedIcon.getValue();
    }

    private final View getSwipeBackground() {
        return (View) this.swipeBackground.getValue();
    }

    private final MeridianText getSwipeButtonLabel() {
        return (MeridianText) this.swipeButtonLabel.getValue();
    }

    private final ColorStateList iconColorStateList() {
        int[] iArr;
        int[][] iArr2 = {new int[]{android.R.attr.state_enabled}, new int[]{-16842910}};
        int i2 = WhenMappings.$EnumSwitchMapping$0[this.buttonType.ordinal()];
        if (i2 == 1) {
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            Context context2 = getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            iArr = new int[]{RDSExtensionsKt.themeColor(context, R.attr.meridianSwipeButtonButtonChevronForegroundPrimaryDefault), RDSExtensionsKt.themeColor(context2, R.attr.meridianSwipeButtonButtonChevronForegroundPrimaryDisabled)};
        } else {
            if (i2 != 2) {
                throw new NoWhenBranchMatchedException();
            }
            Context context3 = getContext();
            Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
            Context context4 = getContext();
            Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
            iArr = new int[]{RDSExtensionsKt.themeColor(context3, R.attr.meridianSwipeButtonButtonChevronForegroundSecondaryDefault), RDSExtensionsKt.themeColor(context4, R.attr.meridianSwipeButtonButtonChevronForegroundSecondaryDisabled)};
        }
        return new ColorStateList(iArr2, iArr);
    }

    private final boolean isTouchOutsideInitialPosition(MotionEvent event) {
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        if (RDSExtensionsKt.isRTLModeEnabled(context)) {
            return ((double) event.getX()) < ((double) getWidth()) * 0.15000000000000002d;
        }
        return ((double) event.getX()) > ((double) getWidth()) * 0.85d;
    }

    public static /* synthetic */ void resetButton$default(RDSSwipeButton rDSSwipeButton, boolean z2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            z2 = false;
        }
        rDSSwipeButton.resetButton(z2);
    }

    private final void resetSwipe() {
        final ValueAnimator valueAnimatorOfFloat;
        GestureState gestureState = GestureState.IDLE;
        this.gestureState = gestureState;
        if (gestureState != GestureState.COMPLETE) {
            getSwipeButtonLabel().animate().cancel();
        }
        getSwipeButtonLabel().setAlpha(1.0f);
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        if (RDSExtensionsKt.isRTLModeEnabled(context)) {
            valueAnimatorOfFloat = ValueAnimator.ofFloat(getChevronView().getX(), getWidth() - getChevronView().getWidth());
            Intrinsics.checkNotNull(valueAnimatorOfFloat);
        } else {
            valueAnimatorOfFloat = ValueAnimator.ofFloat(getChevronView().getX(), 0.0f);
            Intrinsics.checkNotNull(valueAnimatorOfFloat);
        }
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.amazon.rds.swipebutton.RDSSwipeButton$$ExternalSyntheticLambda6
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                RDSSwipeButton.resetSwipe$lambda$0(this.f$0, valueAnimatorOfFloat, valueAnimator);
            }
        });
        valueAnimatorOfFloat.setDuration(getResources().getInteger(R.integer.meridianSwipeButtonTrackMotionDuration));
        valueAnimatorOfFloat.addListener(new AnimatorListenerAdapter() { // from class: com.amazon.rds.swipebutton.RDSSwipeButton.resetSwipe.2
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                OnSwipeListener onSwipeListener = RDSSwipeButton.this.swipedListener;
                if (onSwipeListener != null) {
                    onSwipeListener.onSwipe(false);
                }
                super.onAnimationEnd(animation);
            }
        });
        valueAnimatorOfFloat.start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void resetSwipe$lambda$0(RDSSwipeButton rDSSwipeButton, ValueAnimator valueAnimator, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        AppCompatImageView chevronView = rDSSwipeButton.getChevronView();
        Object animatedValue = valueAnimator.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        chevronView.setX(((Float) animatedValue).floatValue());
        rDSSwipeButton.updateSwipeBackgroundWidth();
    }

    private final void resetSwipeNonAnimated() {
        this.gestureState = GestureState.IDLE;
        getSwipeButtonLabel().setAlpha(1.0f);
        AppCompatImageView chevronView = getChevronView();
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        chevronView.setX(RDSExtensionsKt.isRTLModeEnabled(context) ? getWidth() - getChevronView().getWidth() : 0.0f);
        updateSwipeBackgroundWidth();
        OnSwipeListener onSwipeListener = this.swipedListener;
        if (onSwipeListener != null) {
            onSwipeListener.onSwipe(false);
        }
    }

    @SuppressLint({"ClickableViewAccessibility"})
    private final void setUpTouchListener() {
        setOnTouchListener(new View.OnTouchListener() { // from class: com.amazon.rds.swipebutton.RDSSwipeButton$$ExternalSyntheticLambda1
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                return RDSSwipeButton.setUpTouchListener$lambda$0(this.f$0, view, motionEvent);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean setUpTouchListener$lambda$0(RDSSwipeButton rDSSwipeButton, View view, MotionEvent motionEvent) {
        if (!rDSSwipeButton.swipeFinished && rDSSwipeButton.isEnabled()) {
            Integer numValueOf = motionEvent != null ? Integer.valueOf(motionEvent.getAction()) : null;
            if (numValueOf != null && numValueOf.intValue() == 0) {
                if (rDSSwipeButton.isTouchOutsideInitialPosition(motionEvent)) {
                    return false;
                }
                rDSSwipeButton.setPressed(true);
                return rDSSwipeButton.gestureDetector.onTouchEvent(motionEvent);
            }
            if (numValueOf != null && numValueOf.intValue() == 2) {
                rDSSwipeButton.gestureState = GestureState.SCROLLING;
                rDSSwipeButton.updateTextAlpha(motionEvent);
                rDSSwipeButton.updateChevronPosition(motionEvent);
                rDSSwipeButton.updateSwipeBackgroundWidth();
                rDSSwipeButton.gestureDetector.onTouchEvent(motionEvent);
                return true;
            }
            if (numValueOf != null && numValueOf.intValue() == 1) {
                rDSSwipeButton.setPressed(false);
                rDSSwipeButton.completeOrResetSwipe();
                rDSSwipeButton.minSwipeCompleted = false;
                return true;
            }
            if (numValueOf != null && numValueOf.intValue() == 3) {
                rDSSwipeButton.setPressed(false);
                rDSSwipeButton.minSwipeCompleted = false;
                rDSSwipeButton.resetSwipe();
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final View swipeBackground_delegate$lambda$0(RDSSwipeButton rDSSwipeButton) {
        return rDSSwipeButton.findViewById(R.id.swipe_background);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MeridianText swipeButtonLabel_delegate$lambda$0(RDSSwipeButton rDSSwipeButton) {
        return (MeridianText) rDSSwipeButton.findViewById(R.id.swipe_button_label);
    }

    private final ColorStateList textColorStateList() {
        int[] iArr;
        int[][] iArr2 = {new int[]{android.R.attr.state_enabled}, new int[]{-16842910}, new int[]{android.R.attr.state_pressed}};
        int i2 = WhenMappings.$EnumSwitchMapping$0[this.buttonType.ordinal()];
        if (i2 == 1) {
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            Context context2 = getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            Context context3 = getContext();
            Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
            iArr = new int[]{RDSExtensionsKt.themeColor(context, com.amazon.meridian.R.attr.meridianSwipeButtonTextPrimaryDefault), RDSExtensionsKt.themeColor(context2, com.amazon.meridian.R.attr.meridianSwipeButtonTextPrimaryDisabled), RDSExtensionsKt.themeColor(context3, com.amazon.meridian.R.attr.meridianSwipeButtonTextPrimaryCompleted)};
        } else {
            if (i2 != 2) {
                throw new NoWhenBranchMatchedException();
            }
            Context context4 = getContext();
            Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
            Context context5 = getContext();
            Intrinsics.checkNotNullExpressionValue(context5, "getContext(...)");
            Context context6 = getContext();
            Intrinsics.checkNotNullExpressionValue(context6, "getContext(...)");
            iArr = new int[]{RDSExtensionsKt.themeColor(context4, com.amazon.meridian.R.attr.meridianSwipeButtonTextSecondaryDefault), RDSExtensionsKt.themeColor(context5, com.amazon.meridian.R.attr.meridianSwipeButtonTextSecondaryDisabled), RDSExtensionsKt.themeColor(context6, com.amazon.meridian.R.attr.meridianSwipeButtonTextSecondaryCompleted)};
        }
        return new ColorStateList(iArr2, iArr);
    }

    private final void updateBackground() {
        RDSSwipeButtonShape.Companion companion = RDSSwipeButtonShape.INSTANCE;
        Type type = this.buttonType;
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        setBackground(companion.trackDrawable$RDSCustomComponentsAndroid_release(type, context));
        View swipeBackground = getSwipeBackground();
        Type type2 = this.buttonType;
        Context context2 = getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        swipeBackground.setBackground(companion.trackFillDrawable$RDSCustomComponentsAndroid_release(type2, context2, this.swipeFinished));
        AppCompatImageView chevronView = getChevronView();
        Type type3 = this.buttonType;
        Context context3 = getContext();
        Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
        chevronView.setBackground(companion.thumbDrawable$RDSCustomComponentsAndroid_release(type3, context3));
    }

    private final void updateChevronIconColor() {
        DrawableCompat.setTintList(getChevronView().getDrawable(), iconColorStateList());
    }

    private final void updateChevronPosition(MotionEvent event) {
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        if (RDSExtensionsKt.isRTLModeEnabled(context)) {
            if (this.mInitialX == 0.0f) {
                this.mInitialX = getChevronView().getX();
            }
            if (event.getX() > getChevronView().getWidth() / 2 && event.getX() + (getChevronView().getWidth() / 2) < getWidth()) {
                getChevronView().setX(event.getX() - (getChevronView().getWidth() / 2));
            }
            if (event.getX() + (getChevronView().getWidth() / 2) > getWidth() && getChevronView().getX() + (getChevronView().getWidth() / 2) < getWidth()) {
                getChevronView().setX(getWidth() - getChevronView().getWidth());
            }
            if (event.getX() < getChevronView().getWidth() / 2) {
                getChevronView().setX(0.0f);
                return;
            }
            return;
        }
        if (this.mInitialX == 0.0f) {
            this.mInitialX = getChevronView().getX();
        }
        if (event.getX() > getChevronView().getWidth() / 2 && event.getX() + (getChevronView().getWidth() / 2) < getWidth()) {
            getChevronView().setX(event.getX() - (getChevronView().getWidth() / 2));
        }
        if (event.getX() + (getChevronView().getWidth() / 2) > getWidth() && getChevronView().getX() + (getChevronView().getWidth() / 2) < getWidth()) {
            getChevronView().setX(getWidth() - getChevronView().getWidth());
        }
        if (event.getX() < getChevronView().getWidth() / 2) {
            getChevronView().setX(0.0f);
        }
    }

    private final void updateCompletedIcon() {
        getCompletedIcon().setCustomIcon(null);
        getCompletedIcon().setIcon(this.completedCheckIcon);
        if (this.swipeFinished) {
            getCompletedIcon().setVisibility(0);
        } else {
            getCompletedIcon().setVisibility(8);
        }
    }

    private final void updateCompletedIconColor() {
        ColorStateList colorStateListIconColorStateList = iconColorStateList();
        getCompletedIcon().setTint(colorStateListIconColorStateList.getColorForState(getButtonState(), colorStateListIconColorStateList.getDefaultColor()));
    }

    private final void updateLabel() {
        String str = this.buttonLabel;
        if (str == null || StringsKt__StringsKt.isBlank(str)) {
            getSwipeButtonLabel().setVisibility(8);
        } else {
            getSwipeButtonLabel().setVisibility(0);
            getSwipeButtonLabel().setText(this.buttonLabel);
        }
    }

    private final void updateSwipeBackgroundWidth() {
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        if (RDSExtensionsKt.isRTLModeEnabled(context)) {
            getSwipeBackground().setX(getChevronView().getX());
            getSwipeBackground().getLayoutParams().width = getChevronView().getX() == 0.0f ? getWidth() : (getWidth() - ((int) getChevronView().getX())) + getChevronView().getWidth();
            getSwipeBackground().getLayoutParams().width = getWidth();
        } else {
            getSwipeBackground().getLayoutParams().width = (int) (getChevronView().getX() + getChevronView().getWidth());
        }
        getSwipeBackground().requestLayout();
        getSwipeBackground().invalidate();
    }

    private final void updateTextAlpha(MotionEvent event) {
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        if (RDSExtensionsKt.isRTLModeEnabled(context)) {
            getSwipeButtonLabel().setAlpha(event.getX() / getWidth());
        } else {
            getSwipeButtonLabel().setAlpha((getWidth() - event.getX()) / getWidth());
        }
    }

    private final void updateTextColor() {
        getSwipeButtonLabel().setTextColor(textColorStateList());
    }

    public final boolean isCompletedState() {
        return this.gestureState == GestureState.COMPLETE;
    }

    public final boolean isInactiveState() {
        return this.gestureState == GestureState.IDLE;
    }

    public final boolean isScrollingState() {
        return this.gestureState == GestureState.SCROLLING;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        layoutParams.height = getResources().getDimensionPixelOffset(R.dimen.meridianButtonHeightLarge);
        setLayoutParams(layoutParams);
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public boolean onDown(MotionEvent e2) {
        Intrinsics.checkNotNullParameter(e2, "e");
        return true;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public boolean onFling(MotionEvent p0, MotionEvent p1, float p2, float p3) {
        Intrinsics.checkNotNullParameter(p1, "p1");
        return true;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public void onLongPress(MotionEvent p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public boolean onScroll(MotionEvent p0, MotionEvent p1, float p2, float p3) {
        Intrinsics.checkNotNullParameter(p1, "p1");
        double width = ((double) getWidth()) * 0.2d;
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        if (RDSExtensionsKt.isRTLModeEnabled(context)) {
            if (p0 != null && p0.getX() - p1.getX() > width) {
                this.minSwipeCompleted = true;
            }
        } else if (p0 != null && p1.getX() - p0.getX() > width) {
            this.minSwipeCompleted = true;
        }
        return true;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public void onShowPress(MotionEvent p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public boolean onSingleTapUp(MotionEvent p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        return true;
    }

    public final void resetButton() {
        resetButton(false);
    }

    public final void resetButton(boolean shouldAnimate) {
        this.swipeFinished = false;
        updateBackground();
        updateCompletedIcon();
        if (shouldAnimate) {
            getChevronView().animate().alpha(1.0f).start();
            resetSwipe();
        } else {
            getChevronView().setAlpha(1.0f);
            resetSwipeNonAnimated();
        }
    }

    public final void setLabel(String label) {
        this.buttonLabel = label;
        updateLabel();
        requestLayout();
        invalidate();
    }

    public final void setOnSwipedChangeListener(OnSwipeListener listener) {
        this.swipedListener = listener;
    }

    public final void setType(Type type) {
        Intrinsics.checkNotNullParameter(type, "type");
        this.buttonType = type;
        updateBackground();
        updateTextColor();
        updateChevronIconColor();
        updateCompletedIconColor();
        resetSwipe();
    }
}

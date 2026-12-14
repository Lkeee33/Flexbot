package com.amazon.meridian.button;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.databinding.BindingMethod;
import androidx.databinding.BindingMethods;
import com.amazon.client.metrics.thirdparty.configuration.MetricsConfigurationConstants;
import com.amazon.meridian.R;
import com.amazon.meridian.icon.MeridianIcon;
import com.amazon.meridian.text.MeridianText;
import com.amazon.meridian.theme.MeridianThemeKt;
import com.amazon.rabbit.communication.homescreen.data.ExtendedNewsfeedRow;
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

/* JADX INFO: compiled from: MeridianButton.kt */
/* JADX INFO: loaded from: classes26.dex */
@BindingMethods({@BindingMethod(attribute = "android:text", method = "setText", type = MeridianButton.class), @BindingMethod(attribute = "meridianIconIcon", method = "setIcon", type = MeridianButton.class), @BindingMethod(attribute = "meridianIconCustomIcon", method = "setCustomIcon", type = MeridianButton.class), @BindingMethod(attribute = "meridianButtonSize", method = "setSize", type = MeridianButton.class), @BindingMethod(attribute = "meridianButtonType", method = "setType", type = MeridianButton.class)})
@Metadata(d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\r\n\u0002\u0010\u0015\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001:\u0002ABB\u001d\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000e\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020\u0015J\u000e\u0010&\u001a\u00020$2\u0006\u0010'\u001a\u00020\u0018J\u0010\u0010(\u001a\u00020$2\b\u0010)\u001a\u0004\u0018\u00010\u001fJ\u0010\u0010*\u001a\u00020$2\b\u0010+\u001a\u0004\u0018\u00010\u001bJ\u0010\u0010,\u001a\u00020$2\b\u0010-\u001a\u0004\u0018\u00010\u001dJ\b\u0010.\u001a\u00020$H\u0002J\b\u0010/\u001a\u00020$H\u0002J\b\u00100\u001a\u00020$H\u0002J\b\u00101\u001a\u000202H\u0002J\b\u00103\u001a\u00020$H\u0002J\b\u00104\u001a\u00020$H\u0002J\b\u00105\u001a\u000206H\u0002J\b\u00107\u001a\u00020$H\u0002J\b\u00108\u001a\u00020$H\u0002J\b\u00109\u001a\u00020:H\u0002J\b\u0010;\u001a\u00020:H\u0002J\b\u0010<\u001a\u00020:H\u0002J\b\u0010=\u001a\u00020$H\u0002J\u0010\u0010>\u001a\u00020$2\u0006\u0010?\u001a\u00020:H\u0016J\b\u0010@\u001a\u00020$H\u0014R#\u0010\b\u001a\n \n*\u0004\u0018\u00010\t0\t8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000b\u0010\fR#\u0010\u000f\u001a\n \n*\u0004\u0018\u00010\u00100\u00108BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0013\u0010\u000e\u001a\u0004\b\u0011\u0010\u0012R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0018X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u0018X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001a\u001a\u0004\u0018\u00010\u001bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001c\u001a\u0004\u0018\u00010\u001dX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001e\u001a\u0004\u0018\u00010\u001fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020!X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020!X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006C"}, d2 = {"Lcom/amazon/meridian/button/MeridianButton;", "Landroid/widget/LinearLayout;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "mTextView", "Lcom/amazon/meridian/text/MeridianText;", "kotlin.jvm.PlatformType", "getMTextView", "()Lcom/amazon/meridian/text/MeridianText;", "mTextView$delegate", "Lkotlin/Lazy;", "mIconView", "Lcom/amazon/meridian/icon/MeridianIcon;", "getMIconView", "()Lcom/amazon/meridian/icon/MeridianIcon;", "mIconView$delegate", "mDefaultType", "Lcom/amazon/meridian/button/MeridianButton$Type;", "mType", "mDefaultSize", "Lcom/amazon/meridian/button/MeridianButton$Size;", "mSize", "mIcon", "Lcom/amazon/meridian/icon/MeridianIcon$Icon;", "mCustomIcon", "Landroid/graphics/drawable/Drawable;", "mText", "", "mNoMinWidth", "", "mMinWidth", "setType", "", "type", "setSize", MetricsConfigurationConstants.SIZE_KEY, "setText", "text", "setIcon", ExtendedNewsfeedRow.ICON, "setCustomIcon", "customIcon", "updateTextViewSize", "updateText", "updateIconType", "getButtonState", "", "updateIconTintForType", "updateBackgroundAndTextColorForType", "textColorStateList", "Landroid/content/res/ColorStateList;", "setLeftRightPadding", "setTextLeftPadding", "iconAndTextArePresent", "", "textIsBlankAndIconIsPresent", "iconIsPresent", "updateDimensionsForTextOrIconOrSizeChange", "setEnabled", "enabled", "onAttachedToWindow", "Type", "Size", "RDSMeridianAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class MeridianButton extends LinearLayout {
    private Drawable mCustomIcon;
    private final Size mDefaultSize;
    private final Type mDefaultType;
    private MeridianIcon.Icon mIcon;

    /* JADX INFO: renamed from: mIconView$delegate, reason: from kotlin metadata */
    private final Lazy mIconView;
    private int mMinWidth;
    private final int mNoMinWidth;
    private Size mSize;
    private String mText;

    /* JADX INFO: renamed from: mTextView$delegate, reason: from kotlin metadata */
    private final Lazy mTextView;
    private Type mType;

    /* JADX INFO: compiled from: MeridianButton.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, d2 = {"Lcom/amazon/meridian/button/MeridianButton$Size;", "", "value", "", "<init>", "(Ljava/lang/String;II)V", "getValue", "()I", "MEDIUM", "LARGE", "XLARGE", "RDSMeridianAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public enum Size {
        MEDIUM(0),
        LARGE(1),
        XLARGE(2);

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

    /* JADX INFO: compiled from: MeridianButton.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b¨\u0006\f"}, d2 = {"Lcom/amazon/meridian/button/MeridianButton$Type;", "", "value", "", "<init>", "(Ljava/lang/String;II)V", "getValue", "()I", "PRIMARY", "SECONDARY", "TERTIARY", "LINK", "RDSMeridianAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public enum Type {
        PRIMARY(0),
        SECONDARY(1),
        TERTIARY(2),
        LINK(3);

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

    /* JADX INFO: compiled from: MeridianButton.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] iArr = new int[Size.values().length];
            try {
                iArr[Size.MEDIUM.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Size.LARGE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[Size.XLARGE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[Type.values().length];
            try {
                iArr2[Type.PRIMARY.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[Type.SECONDARY.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[Type.TERTIARY.ordinal()] = 3;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr2[Type.LINK.ordinal()] = 4;
            } catch (NoSuchFieldError unused7) {
            }
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public MeridianButton(Context context) {
        this(context, null, 2, 0 == true ? 1 : 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MeridianButton(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, R.attr.meridianButtonStyle);
        Intrinsics.checkNotNullParameter(context, "context");
        int i2 = 0;
        this.mTextView = LazyKt.lazy(new MeridianButton$$ExternalSyntheticLambda0(this, i2));
        this.mIconView = LazyKt.lazy(new MeridianButton$$ExternalSyntheticLambda1(this, i2));
        Type type = Type.PRIMARY;
        this.mDefaultType = type;
        this.mType = type;
        Size size = Size.MEDIUM;
        this.mDefaultSize = size;
        this.mSize = size;
        this.mNoMinWidth = -1;
        this.mMinWidth = -1;
        LayoutInflater.from(context).inflate(R.layout.meridian_button, (ViewGroup) this, true);
        setOrientation(0);
        setClickable(true);
        setGravity(17);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.MeridianButton);
        this.mText = typedArrayObtainStyledAttributes.getString(R.styleable.MeridianButton_android_text);
        this.mMinWidth = typedArrayObtainStyledAttributes.getDimensionPixelSize(R.styleable.MeridianButton_android_minWidth, -1);
        for (Type type2 : Type.values()) {
            if (type2.getValue() == typedArrayObtainStyledAttributes.getInt(R.styleable.MeridianButton_meridianButtonType, this.mDefaultType.getValue())) {
                this.mType = type2;
                for (Size size2 : Size.values()) {
                    if (size2.getValue() == typedArrayObtainStyledAttributes.getInt(R.styleable.MeridianButton_meridianButtonSize, this.mDefaultSize.getValue())) {
                        this.mSize = size2;
                        for (MeridianIcon.Icon icon : MeridianIcon.Icon.values()) {
                            if (icon.getValue() == typedArrayObtainStyledAttributes.getInt(R.styleable.MeridianButton_meridianIconIcon, -1)) {
                                this.mIcon = icon;
                                this.mCustomIcon = typedArrayObtainStyledAttributes.getDrawable(R.styleable.MeridianButton_meridianIconCustomIcon);
                                typedArrayObtainStyledAttributes.recycle();
                                updateText();
                                updateIconType();
                                setLeftRightPadding();
                                setTextLeftPadding();
                                updateTextViewSize();
                                updateBackgroundAndTextColorForType();
                                updateIconTintForType();
                                return;
                            }
                        }
                        icon = null;
                        this.mIcon = icon;
                        this.mCustomIcon = typedArrayObtainStyledAttributes.getDrawable(R.styleable.MeridianButton_meridianIconCustomIcon);
                        typedArrayObtainStyledAttributes.recycle();
                        updateText();
                        updateIconType();
                        setLeftRightPadding();
                        setTextLeftPadding();
                        updateTextViewSize();
                        updateBackgroundAndTextColorForType();
                        updateIconTintForType();
                        return;
                    }
                }
                throw new NoSuchElementException("Array contains no element matching the predicate.");
            }
        }
        throw new NoSuchElementException("Array contains no element matching the predicate.");
    }

    public /* synthetic */ MeridianButton(Context context, AttributeSet attributeSet, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet);
    }

    private final int[] getButtonState() {
        if (isEnabled()) {
            return isPressed() ? new int[]{android.R.attr.state_pressed} : new int[]{android.R.attr.state_enabled};
        }
        return new int[]{-16842910};
    }

    private final MeridianIcon getMIconView() {
        return (MeridianIcon) this.mIconView.getValue();
    }

    private final MeridianText getMTextView() {
        return (MeridianText) this.mTextView.getValue();
    }

    private final boolean iconAndTextArePresent() {
        String str;
        return (!iconIsPresent() || (str = this.mText) == null || StringsKt__StringsKt.isBlank(str)) ? false : true;
    }

    private final boolean iconIsPresent() {
        return (this.mIcon == null && this.mCustomIcon == null) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MeridianIcon mIconView_delegate$lambda$0(MeridianButton meridianButton) {
        return (MeridianIcon) meridianButton.findViewById(R.id.meridian_button_icon);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MeridianText mTextView_delegate$lambda$0(MeridianButton meridianButton) {
        return (MeridianText) meridianButton.findViewById(R.id.meridian_button_text_view);
    }

    private final void setLeftRightPadding() {
        int dimensionPixelOffset;
        if (textIsBlankAndIconIsPresent()) {
            setPadding(0, 0, 0, 0);
            return;
        }
        int i2 = WhenMappings.$EnumSwitchMapping$0[this.mSize.ordinal()];
        if (i2 == 1) {
            dimensionPixelOffset = getResources().getDimensionPixelOffset(R.dimen.meridianButtonSpacingInsetHorizontalMedium);
        } else if (i2 == 2) {
            dimensionPixelOffset = getResources().getDimensionPixelOffset(R.dimen.meridianButtonSpacingInsetHorizontalLarge);
        } else {
            if (i2 != 3) {
                throw new NoWhenBranchMatchedException();
            }
            dimensionPixelOffset = getResources().getDimensionPixelOffset(R.dimen.meridianButtonSpacingInsetHorizontalXlarge);
        }
        setPadding(dimensionPixelOffset, 0, dimensionPixelOffset, 0);
    }

    private final void setTextLeftPadding() {
        int dimensionPixelOffset;
        if (!iconAndTextArePresent()) {
            getMTextView().setPadding(0, 0, 0, 0);
            return;
        }
        int i2 = WhenMappings.$EnumSwitchMapping$0[this.mSize.ordinal()];
        if (i2 == 1 || i2 == 2) {
            dimensionPixelOffset = getResources().getDimensionPixelOffset(R.dimen.meridian_button_text_left_margin);
        } else {
            if (i2 != 3) {
                throw new NoWhenBranchMatchedException();
            }
            dimensionPixelOffset = getResources().getDimensionPixelOffset(R.dimen.meridianButtonSpacingInsetHorizontalMedium);
        }
        if (getResources().getConfiguration().getLayoutDirection() == 0) {
            getMTextView().setPadding(dimensionPixelOffset, 0, 0, 0);
        } else {
            getMTextView().setPadding(0, 0, dimensionPixelOffset, 0);
        }
    }

    private final ColorStateList textColorStateList() {
        int[] iArr;
        int[][] iArr2 = {new int[]{android.R.attr.state_pressed}, new int[]{-16842910}, new int[]{android.R.attr.state_enabled}};
        int i2 = WhenMappings.$EnumSwitchMapping$1[this.mType.ordinal()];
        if (i2 == 1) {
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            Context context2 = getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            Context context3 = getContext();
            Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
            iArr = new int[]{MeridianThemeKt.themeColor(context, R.attr.meridianButtonForegroundPrimaryDefault), MeridianThemeKt.themeColor(context2, R.attr.meridianButtonForegroundPrimaryDisabled), MeridianThemeKt.themeColor(context3, R.attr.meridianButtonForegroundPrimaryDefault)};
        } else if (i2 == 2) {
            Context context4 = getContext();
            Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
            Context context5 = getContext();
            Intrinsics.checkNotNullExpressionValue(context5, "getContext(...)");
            Context context6 = getContext();
            Intrinsics.checkNotNullExpressionValue(context6, "getContext(...)");
            iArr = new int[]{MeridianThemeKt.themeColor(context4, R.attr.meridianButtonForegroundSecondaryDefault), MeridianThemeKt.themeColor(context5, R.attr.meridianButtonForegroundSecondaryDisabled), MeridianThemeKt.themeColor(context6, R.attr.meridianButtonForegroundSecondaryDefault)};
        } else if (i2 == 3) {
            Context context7 = getContext();
            Intrinsics.checkNotNullExpressionValue(context7, "getContext(...)");
            Context context8 = getContext();
            Intrinsics.checkNotNullExpressionValue(context8, "getContext(...)");
            Context context9 = getContext();
            Intrinsics.checkNotNullExpressionValue(context9, "getContext(...)");
            iArr = new int[]{MeridianThemeKt.themeColor(context7, R.attr.meridianButtonForegroundTertiaryPressed), MeridianThemeKt.themeColor(context8, R.attr.meridianButtonForegroundTertiaryDisabled), MeridianThemeKt.themeColor(context9, R.attr.meridianButtonForegroundTertiaryDefault)};
        } else {
            if (i2 != 4) {
                throw new NoWhenBranchMatchedException();
            }
            Context context10 = getContext();
            Intrinsics.checkNotNullExpressionValue(context10, "getContext(...)");
            Context context11 = getContext();
            Intrinsics.checkNotNullExpressionValue(context11, "getContext(...)");
            Context context12 = getContext();
            Intrinsics.checkNotNullExpressionValue(context12, "getContext(...)");
            iArr = new int[]{MeridianThemeKt.themeColor(context10, R.attr.meridianThemeForegroundAccentPressed), MeridianThemeKt.themeColor(context11, R.attr.meridianThemeForegroundAccentDisabled), MeridianThemeKt.themeColor(context12, R.attr.meridianThemeForegroundAccentDefault)};
        }
        return new ColorStateList(iArr2, iArr);
    }

    private final boolean textIsBlankAndIconIsPresent() {
        String str = this.mText;
        return (str == null || StringsKt__StringsKt.isBlank(str)) && iconIsPresent();
    }

    private final void updateBackgroundAndTextColorForType() {
        Drawable drawableBackgroundDrawable;
        if (this.mType == Type.LINK) {
            MeridianButtonShape.Companion companion = MeridianButtonShape.INSTANCE;
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            drawableBackgroundDrawable = companion.rippleDrawable(context);
        } else {
            MeridianButtonShape.Companion companion2 = MeridianButtonShape.INSTANCE;
            Context context2 = getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            drawableBackgroundDrawable = companion2.backgroundDrawable(context2, this.mType);
        }
        setBackground(drawableBackgroundDrawable);
        getMTextView().setTextColor(textColorStateList());
    }

    private final void updateDimensionsForTextOrIconOrSizeChange() {
        int dimensionPixelOffset;
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        int i2 = WhenMappings.$EnumSwitchMapping$0[this.mSize.ordinal()];
        if (i2 == 1) {
            dimensionPixelOffset = getResources().getDimensionPixelOffset(R.dimen.meridianButtonHeightMedium);
        } else if (i2 == 2) {
            dimensionPixelOffset = getResources().getDimensionPixelOffset(R.dimen.meridianButtonHeightLarge);
        } else {
            if (i2 != 3) {
                throw new NoWhenBranchMatchedException();
            }
            dimensionPixelOffset = getResources().getDimensionPixelOffset(R.dimen.meridianButtonHeightXlarge);
        }
        int i3 = this.mMinWidth;
        if (i3 == this.mNoMinWidth) {
            i3 = dimensionPixelOffset;
        }
        setMinimumWidth(i3);
        setMinimumHeight(dimensionPixelOffset);
        setLayoutParams(layoutParams);
    }

    private final void updateIconTintForType() {
        getMIconView().setTintStateList(textColorStateList(), getButtonState());
    }

    private final void updateIconType() {
        if (this.mCustomIcon != null) {
            getMIconView().setVisibility(0);
            getMIconView().setCustomIcon(this.mCustomIcon);
        } else {
            if (this.mIcon == null) {
                getMIconView().setVisibility(8);
                return;
            }
            getMIconView().setVisibility(0);
            getMIconView().setCustomIcon(null);
            MeridianIcon mIconView = getMIconView();
            MeridianIcon.Icon icon = this.mIcon;
            Intrinsics.checkNotNull(icon);
            mIconView.setIcon(icon);
        }
    }

    private final void updateText() {
        String str = this.mText;
        if (str == null || StringsKt__StringsKt.isBlank(str)) {
            getMTextView().setVisibility(8);
        } else {
            getMTextView().setVisibility(0);
            getMTextView().setText(this.mText);
        }
    }

    private final void updateTextViewSize() {
        int i2 = WhenMappings.$EnumSwitchMapping$0[this.mSize.ordinal()];
        if (i2 == 1) {
            getMTextView().setType(MeridianText.Type.B300);
        } else if (i2 == 2) {
            getMTextView().setType(MeridianText.Type.B400);
        } else {
            if (i2 != 3) {
                throw new NoWhenBranchMatchedException();
            }
            getMTextView().setType(MeridianText.Type.B500);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        updateDimensionsForTextOrIconOrSizeChange();
    }

    public final void setCustomIcon(Drawable customIcon) {
        this.mCustomIcon = customIcon;
        updateIconType();
        setTextLeftPadding();
        setLeftRightPadding();
        updateDimensionsForTextOrIconOrSizeChange();
        updateIconTintForType();
        requestLayout();
        invalidate();
    }

    @Override // android.view.View
    public void setEnabled(boolean enabled) {
        super.setEnabled(enabled);
        updateIconTintForType();
    }

    public final void setIcon(MeridianIcon.Icon icon) {
        for (MeridianIcon.Icon icon2 : MeridianIcon.Icon.values()) {
            if (icon != null && icon2.getValue() == icon.getValue()) {
                this.mIcon = icon2;
                updateIconType();
                setTextLeftPadding();
                setLeftRightPadding();
                updateDimensionsForTextOrIconOrSizeChange();
                updateIconTintForType();
                requestLayout();
                invalidate();
            }
        }
        icon2 = null;
        this.mIcon = icon2;
        updateIconType();
        setTextLeftPadding();
        setLeftRightPadding();
        updateDimensionsForTextOrIconOrSizeChange();
        updateIconTintForType();
        requestLayout();
        invalidate();
    }

    public final void setSize(Size size) {
        Intrinsics.checkNotNullParameter(size, "size");
        this.mSize = size;
        setTextLeftPadding();
        updateTextViewSize();
        updateDimensionsForTextOrIconOrSizeChange();
        setLeftRightPadding();
        requestLayout();
        invalidate();
    }

    public final void setText(String text) {
        this.mText = text;
        updateText();
        setTextLeftPadding();
        setLeftRightPadding();
        updateDimensionsForTextOrIconOrSizeChange();
        requestLayout();
        invalidate();
    }

    public final void setType(Type type) {
        Intrinsics.checkNotNullParameter(type, "type");
        this.mType = type;
        updateBackgroundAndTextColorForType();
        updateIconTintForType();
        requestLayout();
        invalidate();
    }
}

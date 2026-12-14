package com.amazon.meridian.checkbox;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.text.Spannable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Checkable;
import android.widget.LinearLayout;
import androidx.databinding.BindingMethod;
import androidx.databinding.BindingMethods;
import androidx.databinding.InverseBindingMethod;
import androidx.databinding.InverseBindingMethods;
import b.N$$ExternalSyntheticLambda3;
import com.amazon.meridian.R;
import com.amazon.meridian.icon.MeridianIcon;
import com.amazon.meridian.text.MeridianText;
import com.amazon.meridian.theme.MeridianThemeKt;
import com.amazon.meridian.theme.Theme;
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

/* JADX INFO: compiled from: MeridianCheckbox.kt */
/* JADX INFO: loaded from: classes26.dex */
@InverseBindingMethods({@InverseBindingMethod(attribute = "android:checked", method = "isChecked", type = MeridianCheckbox.class)})
@Metadata(d1 = {"\u0000\u0086\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0015\n\u0000\n\u0002\u0010\u0001\n\u0000\n\u0002\u0010\r\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002:\u0002EFB\u001d\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010$\u001a\u00020%2\b\u0010&\u001a\u0004\u0018\u00010\u001cJ\u0010\u0010$\u001a\u00020%2\b\u0010&\u001a\u0004\u0018\u00010'J\u000e\u0010(\u001a\u00020%2\u0006\u0010)\u001a\u00020!J\u0010\u0010*\u001a\u00020%2\b\u0010+\u001a\u0004\u0018\u00010#J\b\u0010,\u001a\u00020%H\u0002J\b\u0010-\u001a\u00020%H\u0002J\b\u0010.\u001a\u00020\u0018H\u0002J\b\u0010/\u001a\u00020%H\u0002J\b\u00100\u001a\u00020%H\u0002J\b\u00101\u001a\u00020%H\u0002J\b\u00102\u001a\u000203H\u0002J\b\u00106\u001a\u00020\u001eH\u0016J\b\u00107\u001a\u00020%H\u0016J\u0010\u00108\u001a\u00020%2\u0006\u00109\u001a\u00020\u001eH\u0016J\u0010\u0010:\u001a\u00020\u00182\u0006\u0010;\u001a\u00020<H\u0014J\b\u0010=\u001a\u00020\u001eH\u0016J\u0010\u0010>\u001a\u00020%2\u0006\u0010?\u001a\u00020@H\u0016J\u0010\u0010A\u001a\u00020%2\u0006\u0010?\u001a\u00020@H\u0016J\u0010\u0010B\u001a\u00020%2\u0006\u0010C\u001a\u00020DH\u0016R\u000e\u0010\t\u001a\u00020\nX\u0082D¢\u0006\u0002\n\u0000R#\u0010\u000b\u001a\n \r*\u0004\u0018\u00010\f0\f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u000e\u0010\u000fR#\u0010\u0012\u001a\n \r*\u0004\u0018\u00010\u00130\u00138BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0016\u0010\u0011\u001a\u0004\b\u0014\u0010\u0015R\u000e\u0010\u0017\u001a\u00020\u0018X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0019\u001a\u0004\u0018\u00010\u001aX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u001b\u001a\u0004\u0018\u00010\u001cX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u001eX\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020\u001eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020!X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\"\u001a\u0004\u0018\u00010#X\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u0010)\u001a\u00020!8F¢\u0006\u0006\u001a\u0004\b4\u00105¨\u0006G"}, d2 = {"Lcom/amazon/meridian/checkbox/MeridianCheckbox;", "Landroid/widget/LinearLayout;", "Landroid/widget/Checkable;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "mAccessibilityClassName", "", "mTextView", "Lcom/amazon/meridian/text/MeridianText;", "kotlin.jvm.PlatformType", "getMTextView", "()Lcom/amazon/meridian/text/MeridianText;", "mTextView$delegate", "Lkotlin/Lazy;", "mIconView", "Lcom/amazon/meridian/icon/MeridianIcon;", "getMIconView", "()Lcom/amazon/meridian/icon/MeridianIcon;", "mIconView$delegate", "mCheckedStateList", "", "mDefaultText", "", "mText", "", "mCheckedDefault", "", "mChecked", "mIcon", "Lcom/amazon/meridian/checkbox/MeridianCheckbox$Icon;", "mCheckedListener", "Lcom/amazon/meridian/checkbox/MeridianCheckbox$OnCheckedChangeListener;", "setText", "", "text", "Landroid/text/Spannable;", "setIcon", ExtendedNewsfeedRow.ICON, "setOnCheckedChangeListener", "listener", "updateBackground", "updateForText", "getCheckboxState", "updateIcon", "updateIconColor", "updateTextColor", "iconColorStateList", "Landroid/content/res/ColorStateList;", "getIcon", "()Lcom/amazon/meridian/checkbox/MeridianCheckbox$Icon;", "isChecked", "toggle", "setChecked", "p0", "onCreateDrawableState", "extraSpace", "", "performClick", "onPopulateAccessibilityEvent", "event", "Landroid/view/accessibility/AccessibilityEvent;", "onInitializeAccessibilityEvent", "onInitializeAccessibilityNodeInfo", "info", "Landroid/view/accessibility/AccessibilityNodeInfo;", "Icon", "OnCheckedChangeListener", "RDSMeridianAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
@BindingMethods({@BindingMethod(attribute = "meridianIcon", method = "setIcon", type = MeridianCheckbox.class), @BindingMethod(attribute = "android:text", method = "setText", type = MeridianCheckbox.class), @BindingMethod(attribute = "android:checked", method = "setChecked", type = MeridianCheckbox.class)})
public final class MeridianCheckbox extends LinearLayout implements Checkable {
    private final String mAccessibilityClassName;
    private boolean mChecked;
    private final boolean mCheckedDefault;
    private OnCheckedChangeListener mCheckedListener;
    private final int[] mCheckedStateList;
    private final Void mDefaultText;
    private Icon mIcon;

    /* JADX INFO: renamed from: mIconView$delegate, reason: from kotlin metadata */
    private final Lazy mIconView;
    private CharSequence mText;

    /* JADX INFO: renamed from: mTextView$delegate, reason: from kotlin metadata */
    private final Lazy mTextView;

    /* JADX INFO: compiled from: MeridianCheckbox.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\n\u001a\u00020\u000bH\u0000¢\u0006\u0002\b\fR\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\t¨\u0006\r"}, d2 = {"Lcom/amazon/meridian/checkbox/MeridianCheckbox$Icon;", "", "value", "", "<init>", "(Ljava/lang/String;II)V", "getValue$RDSMeridianAndroid_release", "()I", "CHECK", "MINUS", "getMeridianIcon", "Lcom/amazon/meridian/icon/MeridianIcon$Icon;", "getMeridianIcon$RDSMeridianAndroid_release", "RDSMeridianAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public enum Icon {
        CHECK(0),
        MINUS(1);

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
        private final int value;

        /* JADX INFO: compiled from: MeridianCheckbox.kt */
        @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
        public static final /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[Icon.values().length];
                try {
                    iArr[Icon.CHECK.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[Icon.MINUS.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        Icon(int i2) {
            this.value = i2;
        }

        public static EnumEntries<Icon> getEntries() {
            return $ENTRIES;
        }

        public final MeridianIcon.Icon getMeridianIcon$RDSMeridianAndroid_release() {
            int i2 = WhenMappings.$EnumSwitchMapping$0[ordinal()];
            if (i2 == 1) {
                return MeridianIcon.Icon.CHECK_LARGE;
            }
            if (i2 == 2) {
                return MeridianIcon.Icon.MINUS;
            }
            throw new NoWhenBranchMatchedException();
        }

        /* JADX INFO: renamed from: getValue$RDSMeridianAndroid_release, reason: from getter */
        public final int getValue() {
            return this.value;
        }
    }

    /* JADX INFO: compiled from: MeridianCheckbox.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&¨\u0006\bÀ\u0006\u0003"}, d2 = {"Lcom/amazon/meridian/checkbox/MeridianCheckbox$OnCheckedChangeListener;", "", "onCheckedChanged", "", "view", "Lcom/amazon/meridian/checkbox/MeridianCheckbox;", "isChecked", "", "RDSMeridianAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public interface OnCheckedChangeListener {
        void onCheckedChanged(MeridianCheckbox view, boolean isChecked);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public MeridianCheckbox(Context context) {
        this(context, null, 2, 0 == true ? 1 : 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MeridianCheckbox(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, R.attr.meridianCheckboxStyle);
        Intrinsics.checkNotNullParameter(context, "context");
        this.mAccessibilityClassName = "Checkbox";
        this.mTextView = LazyKt.lazy(new MeridianCheckbox$$ExternalSyntheticLambda0(this, 0));
        this.mIconView = LazyKt.lazy(new N$$ExternalSyntheticLambda3(this, 4));
        this.mCheckedStateList = new int[]{android.R.attr.state_checked};
        this.mText = (CharSequence) this.mDefaultText;
        this.mChecked = this.mCheckedDefault;
        this.mIcon = Icon.CHECK;
        LayoutInflater.from(context).inflate(R.layout.meridian_checkbox, (ViewGroup) this, true);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.MeridianCheckbox);
        this.mText = typedArrayObtainStyledAttributes.getText(R.styleable.MeridianCheckbox_android_text);
        this.mChecked = typedArrayObtainStyledAttributes.getBoolean(R.styleable.MeridianCheckbox_android_checked, this.mCheckedDefault);
        for (Icon icon : Icon.values()) {
            if (icon.getValue() == typedArrayObtainStyledAttributes.getInt(R.styleable.MeridianCheckbox_meridianIcon, Icon.CHECK.getValue())) {
                this.mIcon = icon;
                typedArrayObtainStyledAttributes.recycle();
                updateIcon();
                updateForText();
                updateIconColor();
                updateTextColor();
                updateBackground();
                return;
            }
        }
        throw new NoSuchElementException("Array contains no element matching the predicate.");
    }

    public /* synthetic */ MeridianCheckbox(Context context, AttributeSet attributeSet, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet);
    }

    private final int[] getCheckboxState() {
        if (isChecked() || isPressed()) {
            return isEnabled() ? new int[]{android.R.attr.state_enabled} : new int[]{-16842910};
        }
        return new int[]{-16842912, -16842919};
    }

    private final MeridianIcon getMIconView() {
        return (MeridianIcon) this.mIconView.getValue();
    }

    private final MeridianText getMTextView() {
        return (MeridianText) this.mTextView.getValue();
    }

    private final ColorStateList iconColorStateList() {
        int[][] iArr = {new int[]{android.R.attr.state_pressed}, new int[]{android.R.attr.state_checked}};
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        int iThemeColor = MeridianThemeKt.themeColor(context, R.attr.meridianCheckboxIndicatorUnselectedPressed);
        Context context2 = getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        return new ColorStateList(iArr, new int[]{iThemeColor, MeridianThemeKt.themeColor(context2, R.attr.meridianCheckboxIndicatorSelectedDefault)});
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MeridianIcon mIconView_delegate$lambda$0(MeridianCheckbox meridianCheckbox) {
        return (MeridianIcon) meridianCheckbox.findViewById(R.id.meridian_check_box_icon);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MeridianText mTextView_delegate$lambda$0(MeridianCheckbox meridianCheckbox) {
        return (MeridianText) meridianCheckbox.findViewById(R.id.meridian_check_box_text);
    }

    private final void updateBackground() {
        MeridianIcon mIconView = getMIconView();
        MeridianCheckboxShape.Companion companion = MeridianCheckboxShape.INSTANCE;
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        mIconView.setBackground(companion.backgroundDrawable(context));
    }

    private final void updateForText() {
        CharSequence charSequence = this.mText;
        if (charSequence == null || StringsKt__StringsKt.isBlank(charSequence)) {
            getMTextView().setVisibility(8);
        } else {
            getMTextView().setVisibility(0);
            getMTextView().setText(this.mText);
        }
    }

    private final void updateIcon() {
        getMIconView().setIcon(this.mIcon.getMeridianIcon$RDSMeridianAndroid_release());
    }

    private final void updateIconColor() {
        getMIconView().setTintStateList(iconColorStateList(), getCheckboxState());
    }

    private final void updateTextColor() {
        MeridianText mTextView = getMTextView();
        Theme.Companion companion = Theme.INSTANCE;
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        mTextView.setTextColor(companion.textColorStateList(context));
    }

    /* JADX INFO: renamed from: getIcon, reason: from getter */
    public final Icon getMIcon() {
        return this.mIcon;
    }

    @Override // android.widget.Checkable
    public boolean isChecked() {
        return this.mChecked;
    }

    @Override // android.view.ViewGroup, android.view.View
    public int[] onCreateDrawableState(int extraSpace) {
        int[] iArrOnCreateDrawableState = super.onCreateDrawableState(extraSpace + 1);
        if (isChecked()) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, this.mCheckedStateList);
        }
        Intrinsics.checkNotNull(iArrOnCreateDrawableState);
        return iArrOnCreateDrawableState;
    }

    @Override // android.view.View
    public void onInitializeAccessibilityEvent(AccessibilityEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        super.onInitializeAccessibilityEvent(event);
        event.setChecked(this.mChecked);
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo info) {
        Intrinsics.checkNotNullParameter(info, "info");
        super.onInitializeAccessibilityNodeInfo(info);
        info.setCheckable(true);
        info.setChecked(this.mChecked);
        info.setText(this.mAccessibilityClassName);
    }

    @Override // android.view.View
    public void onPopulateAccessibilityEvent(AccessibilityEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        super.onPopulateAccessibilityEvent(event);
        event.getText().add(this.mAccessibilityClassName);
    }

    @Override // android.view.View
    public boolean performClick() {
        toggle();
        return super.performClick();
    }

    @Override // android.widget.Checkable
    public void setChecked(boolean p0) {
        this.mChecked = p0;
        refreshDrawableState();
    }

    public final void setIcon(Icon icon) {
        Intrinsics.checkNotNullParameter(icon, "icon");
        this.mIcon = icon;
        updateIcon();
        updateIconColor();
        refreshDrawableState();
    }

    public final void setOnCheckedChangeListener(OnCheckedChangeListener listener) {
        this.mCheckedListener = listener;
    }

    public final void setText(Spannable text) {
        this.mText = text;
        updateForText();
        requestLayout();
        invalidate();
    }

    public final void setText(CharSequence text) {
        this.mText = text;
        updateForText();
        requestLayout();
        invalidate();
    }

    @Override // android.widget.Checkable
    public void toggle() {
        boolean z2 = !this.mChecked;
        this.mChecked = z2;
        OnCheckedChangeListener onCheckedChangeListener = this.mCheckedListener;
        if (onCheckedChangeListener != null) {
            onCheckedChangeListener.onCheckedChanged(this, z2);
        }
        refreshDrawableState();
    }
}

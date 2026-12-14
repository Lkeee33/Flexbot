package com.amazon.rds.toolbar;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.appcompat.widget.Toolbar;
import com.amazon.meridian.icon.MeridianIconButton;
import com.amazon.meridian.text.MeridianText;
import com.amazon.rds.R;
import g.b0$$ExternalSyntheticLambda8;
import java.util.NoSuchElementException;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import o.o$$ExternalSyntheticLambda0;

/* JADX INFO: compiled from: RDSToolbar.kt */
/* JADX INFO: loaded from: classes18.dex */
@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\r\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001:\u000256B\u001b\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\b\u0010\u001d\u001a\u00020\u001eH\u0002J\u000e\u0010\u001f\u001a\u00020\u001e2\u0006\u0010 \u001a\u00020\u001aJ\b\u0010!\u001a\u00020\u001eH\u0002J\u000e\u0010\"\u001a\u00020\u001e2\u0006\u0010#\u001a\u00020$J\u000e\u0010%\u001a\u00020\u001e2\u0006\u0010&\u001a\u00020\u001cJ\b\u0010'\u001a\u00020\u001eH\u0002J\n\u0010(\u001a\u0004\u0018\u00010)H\u0016J\u0010\u0010*\u001a\u00020\u001e2\u0006\u0010+\u001a\u00020,H\u0016J\u0012\u0010*\u001a\u00020\u001e2\b\u0010-\u001a\u0004\u0018\u00010)H\u0016J\u000e\u0010.\u001a\u00020\u001e2\u0006\u0010/\u001a\u000200J\u001a\u0010.\u001a\u00020\u001e2\u0012\u0010/\u001a\u000e\u0012\u0004\u0012\u000202\u0012\u0004\u0012\u00020\u001e01J\u000e\u00103\u001a\u00020\u001e2\u0006\u00104\u001a\u00020,R#\u0010\b\u001a\n \n*\u0004\u0018\u00010\t0\t8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000b\u0010\fR#\u0010\u000f\u001a\n \n*\u0004\u0018\u00010\u00100\u00108BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0013\u0010\u000e\u001a\u0004\b\u0011\u0010\u0012R#\u0010\u0014\u001a\n \n*\u0004\u0018\u00010\u00150\u00158BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0018\u0010\u000e\u001a\u0004\b\u0016\u0010\u0017R\u000e\u0010\u0019\u001a\u00020\u001aX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u001cX\u0082\u000e¢\u0006\u0002\n\u0000¨\u00067"}, d2 = {"Lcom/amazon/rds/toolbar/RDSToolbar;", "Landroidx/appcompat/widget/Toolbar;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "titleText", "Lcom/amazon/meridian/text/MeridianText;", "kotlin.jvm.PlatformType", "getTitleText", "()Lcom/amazon/meridian/text/MeridianText;", "titleText$delegate", "Lkotlin/Lazy;", "closeIcon", "Lcom/amazon/meridian/icon/MeridianIconButton;", "getCloseIcon", "()Lcom/amazon/meridian/icon/MeridianIconButton;", "closeIcon$delegate", "titleImage", "Landroid/widget/ImageView;", "getTitleImage", "()Landroid/widget/ImageView;", "titleImage$delegate", "titleLayout", "Lcom/amazon/rds/toolbar/RDSToolbar$TitleLayout;", "colorStyle", "Lcom/amazon/rds/toolbar/RDSToolbar$ColorStyle;", "updateAllLayouts", "", "setTitleLayout", "newLayout", "updateTitleLayout", "setCloseIconVisible", "isVisible", "", "setColorStyle", "newColorStyle", "updateColorStyle", "getTitle", "", "setTitle", "resId", "", "title", "setCloseListener", "listener", "Landroid/view/View$OnClickListener;", "Lkotlin/Function1;", "Landroid/view/View;", "setColorRes", "colorResourceValue", "TitleLayout", "ColorStyle", "RDSCustomComponentsAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class RDSToolbar extends Toolbar {

    /* JADX INFO: renamed from: closeIcon$delegate, reason: from kotlin metadata */
    private final Lazy closeIcon;
    private ColorStyle colorStyle;

    /* JADX INFO: renamed from: titleImage$delegate, reason: from kotlin metadata */
    private final Lazy titleImage;
    private TitleLayout titleLayout;

    /* JADX INFO: renamed from: titleText$delegate, reason: from kotlin metadata */
    private final Lazy titleText;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: RDSToolbar.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\u000b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\r\u001a\u00020\u0003H&R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\u000e"}, d2 = {"Lcom/amazon/rds/toolbar/RDSToolbar$ColorStyle;", "", "value", "", "<init>", "(Ljava/lang/String;II)V", "getValue", "()I", "STANDARD", "SUCCESS", "FAILURE", "TRAINING", "TRANSPARENT", "getColorRes", "RDSCustomComponentsAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static abstract class ColorStyle {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ ColorStyle[] $VALUES;
        private final int value;
        public static final ColorStyle STANDARD = new STANDARD("STANDARD", 0);
        public static final ColorStyle SUCCESS = new SUCCESS("SUCCESS", 1);
        public static final ColorStyle FAILURE = new FAILURE("FAILURE", 2);
        public static final ColorStyle TRAINING = new TRAINING("TRAINING", 3);
        public static final ColorStyle TRANSPARENT = new TRANSPARENT("TRANSPARENT", 4);

        /* JADX INFO: compiled from: RDSToolbar.kt */
        @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000*\u0001\u0000\bÊ\u0001\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016¨\u0006\u0004"}, d2 = {"com/amazon/rds/toolbar/RDSToolbar.ColorStyle.FAILURE", "Lcom/amazon/rds/toolbar/RDSToolbar$ColorStyle;", "getColorRes", "", "RDSCustomComponentsAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public static final class FAILURE extends ColorStyle {
            public FAILURE(String str, int i2) {
                super(str, i2, 2, null);
            }

            @Override // com.amazon.rds.toolbar.RDSToolbar.ColorStyle
            public int getColorRes() {
                return R.color.toolbar_background_failure;
            }
        }

        /* JADX INFO: compiled from: RDSToolbar.kt */
        @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000*\u0001\u0000\bÊ\u0001\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016¨\u0006\u0004"}, d2 = {"com/amazon/rds/toolbar/RDSToolbar.ColorStyle.STANDARD", "Lcom/amazon/rds/toolbar/RDSToolbar$ColorStyle;", "getColorRes", "", "RDSCustomComponentsAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public static final class STANDARD extends ColorStyle {
            public STANDARD(String str, int i2) {
                super(str, i2, 0, null);
            }

            @Override // com.amazon.rds.toolbar.RDSToolbar.ColorStyle
            public int getColorRes() {
                return R.color.meridianGray700;
            }
        }

        /* JADX INFO: compiled from: RDSToolbar.kt */
        @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000*\u0001\u0000\bÊ\u0001\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016¨\u0006\u0004"}, d2 = {"com/amazon/rds/toolbar/RDSToolbar.ColorStyle.SUCCESS", "Lcom/amazon/rds/toolbar/RDSToolbar$ColorStyle;", "getColorRes", "", "RDSCustomComponentsAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public static final class SUCCESS extends ColorStyle {
            public SUCCESS(String str, int i2) {
                super(str, i2, 1, null);
            }

            @Override // com.amazon.rds.toolbar.RDSToolbar.ColorStyle
            public int getColorRes() {
                return R.color.toolbar_background_success;
            }
        }

        /* JADX INFO: compiled from: RDSToolbar.kt */
        @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000*\u0001\u0000\bÊ\u0001\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016¨\u0006\u0004"}, d2 = {"com/amazon/rds/toolbar/RDSToolbar.ColorStyle.TRAINING", "Lcom/amazon/rds/toolbar/RDSToolbar$ColorStyle;", "getColorRes", "", "RDSCustomComponentsAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public static final class TRAINING extends ColorStyle {
            public TRAINING(String str, int i2) {
                super(str, i2, 3, null);
            }

            @Override // com.amazon.rds.toolbar.RDSToolbar.ColorStyle
            public int getColorRes() {
                return R.color.toolbar_background_training;
            }
        }

        /* JADX INFO: compiled from: RDSToolbar.kt */
        @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000*\u0001\u0000\bÊ\u0001\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016¨\u0006\u0004"}, d2 = {"com/amazon/rds/toolbar/RDSToolbar.ColorStyle.TRANSPARENT", "Lcom/amazon/rds/toolbar/RDSToolbar$ColorStyle;", "getColorRes", "", "RDSCustomComponentsAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public static final class TRANSPARENT extends ColorStyle {
            public TRANSPARENT(String str, int i2) {
                super(str, i2, 4, null);
            }

            @Override // com.amazon.rds.toolbar.RDSToolbar.ColorStyle
            public int getColorRes() {
                return R.color.toolbar_background_transparent;
            }
        }

        private static final /* synthetic */ ColorStyle[] $values() {
            return new ColorStyle[]{STANDARD, SUCCESS, FAILURE, TRAINING, TRANSPARENT};
        }

        static {
            ColorStyle[] colorStyleArr$values = $values();
            $VALUES = colorStyleArr$values;
            $ENTRIES = EnumEntriesKt.enumEntries(colorStyleArr$values);
        }

        private ColorStyle(String str, int i2, int i3) {
            super(str, i2);
            this.value = i3;
        }

        public /* synthetic */ ColorStyle(String str, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, i2, i3);
        }

        public static EnumEntries<ColorStyle> getEntries() {
            return $ENTRIES;
        }

        public static ColorStyle valueOf(String str) {
            return (ColorStyle) Enum.valueOf(ColorStyle.class, str);
        }

        public static ColorStyle[] values() {
            return (ColorStyle[]) $VALUES.clone();
        }

        public abstract int getColorRes();

        public final int getValue() {
            return this.value;
        }
    }

    /* JADX INFO: compiled from: RDSToolbar.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, d2 = {"Lcom/amazon/rds/toolbar/RDSToolbar$TitleLayout;", "", "value", "", "<init>", "(Ljava/lang/String;II)V", "getValue", "()I", "TOOLBAR_WITH_TITLE", "TOOLBAR_WITH_IMAGE", "RDSCustomComponentsAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public enum TitleLayout {
        TOOLBAR_WITH_TITLE(0),
        TOOLBAR_WITH_IMAGE(1);

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
        private final int value;

        TitleLayout(int i2) {
            this.value = i2;
        }

        public static EnumEntries<TitleLayout> getEntries() {
            return $ENTRIES;
        }

        public final int getValue() {
            return this.value;
        }
    }

    /* JADX INFO: compiled from: RDSToolbar.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[TitleLayout.values().length];
            try {
                iArr[TitleLayout.TOOLBAR_WITH_TITLE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[TitleLayout.TOOLBAR_WITH_IMAGE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RDSToolbar(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.titleText = LazyKt.lazy(new b0$$ExternalSyntheticLambda8(this, 12));
        this.closeIcon = LazyKt.lazy(new RDSToolbar$$ExternalSyntheticLambda2(this, 0));
        this.titleImage = LazyKt.lazy(new o$$ExternalSyntheticLambda0(this, 12));
        TitleLayout titleLayout = TitleLayout.TOOLBAR_WITH_TITLE;
        this.titleLayout = titleLayout;
        ColorStyle colorStyle = ColorStyle.STANDARD;
        this.colorStyle = colorStyle;
        LayoutInflater.from(context).inflate(R.layout.rds_toolbar_view, (ViewGroup) this, true);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.RDSToolbar);
        for (TitleLayout titleLayout2 : TitleLayout.values()) {
            if (titleLayout2.getValue() == typedArrayObtainStyledAttributes.getInt(R.styleable.RDSToolbar_toolbarTitleLayout, titleLayout.getValue())) {
                this.titleLayout = titleLayout2;
                setCloseIconVisible(typedArrayObtainStyledAttributes.getBoolean(R.styleable.RDSToolbar_withClose, false));
                for (ColorStyle colorStyle2 : ColorStyle.values()) {
                    if (colorStyle2.getValue() == typedArrayObtainStyledAttributes.getInt(R.styleable.RDSToolbar_toolbarColorStyle, colorStyle.getValue())) {
                        this.colorStyle = colorStyle2;
                        typedArrayObtainStyledAttributes.recycle();
                        updateAllLayouts();
                        return;
                    }
                }
                throw new NoSuchElementException("Array contains no element matching the predicate.");
            }
        }
        throw new NoSuchElementException("Array contains no element matching the predicate.");
    }

    public /* synthetic */ RDSToolbar(Context context, AttributeSet attributeSet, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MeridianIconButton closeIcon_delegate$lambda$0(RDSToolbar rDSToolbar) {
        return (MeridianIconButton) rDSToolbar.findViewById(R.id.toolbar_close_button);
    }

    private final MeridianIconButton getCloseIcon() {
        return (MeridianIconButton) this.closeIcon.getValue();
    }

    private final ImageView getTitleImage() {
        return (ImageView) this.titleImage.getValue();
    }

    private final MeridianText getTitleText() {
        return (MeridianText) this.titleText.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ImageView titleImage_delegate$lambda$0(RDSToolbar rDSToolbar) {
        return (ImageView) rDSToolbar.findViewById(R.id.toolbar_title_image);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MeridianText titleText_delegate$lambda$0(RDSToolbar rDSToolbar) {
        return (MeridianText) rDSToolbar.findViewById(R.id.toolbar_title);
    }

    private final void updateAllLayouts() {
        updateTitleLayout();
        updateColorStyle();
    }

    private final void updateColorStyle() {
        setBackgroundColor(getResources().getColor(this.colorStyle.getColorRes()));
    }

    private final void updateTitleLayout() {
        int i2 = WhenMappings.$EnumSwitchMapping$0[this.titleLayout.ordinal()];
        if (i2 == 1) {
            getTitleText().setVisibility(0);
            getTitleImage().setVisibility(8);
        } else {
            if (i2 != 2) {
                throw new NoWhenBranchMatchedException();
            }
            getTitleText().setVisibility(8);
            getTitleImage().setVisibility(0);
        }
    }

    @Override // androidx.appcompat.widget.Toolbar
    public CharSequence getTitle() {
        if (Intrinsics.areEqual(getTitleText().getText(), "")) {
            return null;
        }
        return getTitleText().getText();
    }

    public final void setCloseIconVisible(boolean isVisible) {
        if (isVisible) {
            getCloseIcon().setVisibility(0);
        } else {
            getCloseIcon().setVisibility(8);
        }
    }

    public final void setCloseListener(View.OnClickListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        getCloseIcon().setOnClickListener(listener);
    }

    public final void setCloseListener(Function1<? super View, Unit> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        getCloseIcon().setOnClickListener(new RDSToolbar$$ExternalSyntheticLambda0(listener, 0));
    }

    public final void setColorRes(int colorResourceValue) {
        setBackgroundColor(colorResourceValue);
        requestLayout();
        invalidate();
    }

    public final void setColorStyle(ColorStyle newColorStyle) {
        Intrinsics.checkNotNullParameter(newColorStyle, "newColorStyle");
        this.colorStyle = newColorStyle;
        updateColorStyle();
        requestLayout();
        invalidate();
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void setTitle(int resId) {
        setTitle(getResources().getString(resId));
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void setTitle(CharSequence title) {
        getTitleText().setText(title);
    }

    public final void setTitleLayout(TitleLayout newLayout) {
        Intrinsics.checkNotNullParameter(newLayout, "newLayout");
        this.titleLayout = newLayout;
        updateTitleLayout();
        requestLayout();
        invalidate();
    }
}

package com.amazon.meridian.modal;

import android.app.Dialog;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.FrameLayout;
import androidx.annotation.LayoutRes;
import androidx.annotation.StyleRes;
import coil3.ComponentRegistry$Builder$$ExternalSyntheticLambda1;
import coil3.ComponentRegistry$Builder$$ExternalSyntheticLambda2;
import coil3.ImageLoader$Builder$$ExternalSyntheticLambda0;
import com.amazon.meridian.R;
import com.amazon.meridian.icon.MeridianIconButton;
import com.amazon.meridian.text.MeridianText;
import com.amazon.meridian.theme.MeridianThemeKt;
import com.amazon.rabbit.platform.tasks.aspects.AspectExecutorInteractor;
import g.u0$$ExternalSyntheticLambda1;
import g.u0$$ExternalSyntheticLambda2;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* JADX INFO: compiled from: MeridianModal.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0001NBq\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t\u0012\n\b\u0003\u0010\n\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\t\u0012\n\b\u0003\u0010\f\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0010\u0012\u0006\u0010\u0011\u001a\u00020\u0007¢\u0006\u0004\b\u0012\u0010\u0013B_\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\t\u0012\n\b\u0003\u0010\u0015\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\t\u0012\n\b\u0003\u0010\u0017\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u000e\u0012\u0006\u0010\u0019\u001a\u00020\u0010\u0012\b\b\u0002\u0010\u001a\u001a\u00020\u0007¢\u0006\u0004\b\u0012\u0010\u001bBI\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\t\u0012\n\b\u0003\u0010\u0015\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\t\u0012\n\b\u0003\u0010\u0017\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\u0019\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u001cJ\b\u0010@\u001a\u00020AH\u0002J\b\u0010B\u001a\u00020AH\u0002J\b\u0010C\u001a\u00020AH\u0002J\b\u0010D\u001a\u00020AH\u0002J\b\u0010E\u001a\u00020AH\u0002J\b\u0010F\u001a\u00020AH\u0002J\b\u0010G\u001a\u00020AH\u0002J\b\u0010H\u001a\u00020AH\u0002J\b\u0010I\u001a\u00020AH\u0002J\b\u0010J\u001a\u00020KH\u0002J\b\u0010L\u001a\u00020AH\u0002J\b\u0010M\u001a\u00020AH\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0012\u0010\n\u001a\u0004\u0018\u00010\u0007X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u001dR\u0010\u0010\u000b\u001a\u0004\u0018\u00010\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0012\u0010\f\u001a\u0004\u0018\u00010\u0007X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u001dR\u0010\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R#\u0010\u001e\u001a\n \u001f*\u0004\u0018\u00010\t0\t8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b \u0010!R#\u0010$\u001a\n \u001f*\u0004\u0018\u00010\t0\t8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b&\u0010#\u001a\u0004\b%\u0010!R#\u0010'\u001a\n \u001f*\u0004\u0018\u00010(0(8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b+\u0010#\u001a\u0004\b)\u0010*R#\u0010,\u001a\n \u001f*\u0004\u0018\u00010\t0\t8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b.\u0010#\u001a\u0004\b-\u0010!R#\u0010/\u001a\n \u001f*\u0004\u0018\u00010(0(8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b1\u0010#\u001a\u0004\b0\u0010*R#\u00102\u001a\n \u001f*\u0004\u0018\u000103038BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b6\u0010#\u001a\u0004\b4\u00105R#\u00107\u001a\n \u001f*\u0004\u0018\u000103038BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b9\u0010#\u001a\u0004\b8\u00105R#\u0010:\u001a\n \u001f*\u0004\u0018\u00010;0;8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b>\u0010#\u001a\u0004\b<\u0010=R\u000e\u0010?\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006O"}, d2 = {"Lcom/amazon/meridian/modal/MeridianModal;", "Landroid/app/Dialog;", "context", "Landroid/content/Context;", "mType", "Lcom/amazon/meridian/modal/MeridianModal$Type;", AspectExecutorInteractor.RUNTIME_RESOURCE, "", "mContentAreaView", "Landroid/view/View;", "mContentAreaViewRef", "mBaseFooterAreaView", "mBaseFooterAreaViewRef", "mTitle", "", "mShowCloseButton", "", "mInsetDimen", "<init>", "(Landroid/content/Context;Lcom/amazon/meridian/modal/MeridianModal$Type;ILandroid/view/View;Ljava/lang/Integer;Landroid/view/View;Ljava/lang/Integer;Ljava/lang/String;ZI)V", "contentAreaView", "contentAreaViewRef", "footerAreaView", "footerAreaViewRef", "title", "showCloseButton", "insetDimen", "(Landroid/content/Context;Landroid/view/View;Ljava/lang/Integer;Landroid/view/View;Ljava/lang/Integer;Ljava/lang/String;ZI)V", "(Landroid/content/Context;Landroid/view/View;Ljava/lang/Integer;Landroid/view/View;Ljava/lang/Integer;Z)V", "Ljava/lang/Integer;", "mBaseHeaderArea", "kotlin.jvm.PlatformType", "getMBaseHeaderArea", "()Landroid/view/View;", "mBaseHeaderArea$delegate", "Lkotlin/Lazy;", "mBackgroundArea", "getMBackgroundArea", "mBackgroundArea$delegate", "mContentArea", "Landroid/widget/FrameLayout;", "getMContentArea", "()Landroid/widget/FrameLayout;", "mContentArea$delegate", "mBaseFooterArea", "getMBaseFooterArea", "mBaseFooterArea$delegate", "mBaseCustomFooterArea", "getMBaseCustomFooterArea", "mBaseCustomFooterArea$delegate", "mHeaderCloseButton", "Lcom/amazon/meridian/icon/MeridianIconButton;", "getMHeaderCloseButton", "()Lcom/amazon/meridian/icon/MeridianIconButton;", "mHeaderCloseButton$delegate", "mCloseButton", "getMCloseButton", "mCloseButton$delegate", "mBaseHeaderText", "Lcom/amazon/meridian/text/MeridianText;", "getMBaseHeaderText", "()Lcom/amazon/meridian/text/MeridianText;", "mBaseHeaderText$delegate", "mBaseVerticalInset", "setTitleBackground", "", "setCloseButtonClickListener", "inflateBaseFooterArea", "inflateContentArea", "setHeaderCloseButtonClickListener", "setVisibilityStatesForFullScreenType", "adjustHeaderForTitlePresence", "conditionallyHideCloseButtons", "setUpBaseType", "baseModalInset", "Landroid/graphics/drawable/InsetDrawable;", "setUpFullScreenType", "onAttachedToWindow", "Type", "RDSMeridianAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class MeridianModal extends Dialog {

    /* JADX INFO: renamed from: mBackgroundArea$delegate, reason: from kotlin metadata */
    private final Lazy mBackgroundArea;

    /* JADX INFO: renamed from: mBaseCustomFooterArea$delegate, reason: from kotlin metadata */
    private final Lazy mBaseCustomFooterArea;

    /* JADX INFO: renamed from: mBaseFooterArea$delegate, reason: from kotlin metadata */
    private final Lazy mBaseFooterArea;
    private final View mBaseFooterAreaView;
    private final Integer mBaseFooterAreaViewRef;

    /* JADX INFO: renamed from: mBaseHeaderArea$delegate, reason: from kotlin metadata */
    private final Lazy mBaseHeaderArea;

    /* JADX INFO: renamed from: mBaseHeaderText$delegate, reason: from kotlin metadata */
    private final Lazy mBaseHeaderText;
    private final int mBaseVerticalInset;

    /* JADX INFO: renamed from: mCloseButton$delegate, reason: from kotlin metadata */
    private final Lazy mCloseButton;

    /* JADX INFO: renamed from: mContentArea$delegate, reason: from kotlin metadata */
    private final Lazy mContentArea;
    private final View mContentAreaView;
    private final Integer mContentAreaViewRef;

    /* JADX INFO: renamed from: mHeaderCloseButton$delegate, reason: from kotlin metadata */
    private final Lazy mHeaderCloseButton;
    private int mInsetDimen;
    private boolean mShowCloseButton;
    private String mTitle;
    private Type mType;

    /* JADX INFO: compiled from: MeridianModal.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, d2 = {"Lcom/amazon/meridian/modal/MeridianModal$Type;", "", "value", "", "<init>", "(Ljava/lang/String;II)V", "getValue", "()I", "BASE", "FULL_SCREEN", "RDSMeridianAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public enum Type {
        BASE(0),
        FULL_SCREEN(1);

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

    /* JADX INFO: compiled from: MeridianModal.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[Type.values().length];
            try {
                iArr[Type.BASE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Type.FULL_SCREEN.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MeridianModal(Context context, View view, @LayoutRes Integer num, View view2, @LayoutRes Integer num2, String str, boolean z2, int i2) {
        this(context, Type.BASE, R.style.MeridianBaseModal, view, num, view2, num2, str, z2, i2);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public /* synthetic */ MeridianModal(Context context, View view, Integer num, View view2, Integer num2, String str, boolean z2, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i3 & 2) != 0 ? null : view, (i3 & 4) != 0 ? null : num, (i3 & 8) != 0 ? null : view2, (i3 & 16) != 0 ? null : num2, (i3 & 32) != 0 ? null : str, z2, (i3 & 128) != 0 ? context.getResources().getDimensionPixelSize(R.dimen.meridianSpacingMedium) : i2);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MeridianModal(Context context, View view, @LayoutRes Integer num, View view2, @LayoutRes Integer num2, boolean z2) {
        this(context, Type.FULL_SCREEN, R.style.MeridianFullScreenModal, view, num, view2, num2, null, z2, 0, 128, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public /* synthetic */ MeridianModal(Context context, View view, Integer num, View view2, Integer num2, boolean z2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : view, (i2 & 4) != 0 ? null : num, (i2 & 8) != 0 ? null : view2, (i2 & 16) != 0 ? null : num2, z2);
    }

    private MeridianModal(Context context, Type type, @StyleRes int i2, View view, @LayoutRes Integer num, View view2, @LayoutRes Integer num2, String str, boolean z2, int i3) {
        super(context, i2);
        this.mType = type;
        this.mContentAreaView = view;
        this.mContentAreaViewRef = num;
        this.mBaseFooterAreaView = view2;
        this.mBaseFooterAreaViewRef = num2;
        this.mTitle = str;
        this.mShowCloseButton = z2;
        this.mInsetDimen = i3;
        this.mBaseHeaderArea = LazyKt.lazy(new ComponentRegistry$Builder$$ExternalSyntheticLambda1(this, 3));
        this.mBackgroundArea = LazyKt.lazy(new ComponentRegistry$Builder$$ExternalSyntheticLambda2(this, 7));
        this.mContentArea = LazyKt.lazy(new MeridianModal$$ExternalSyntheticLambda3(this, 0));
        this.mBaseFooterArea = LazyKt.lazy(new u0$$ExternalSyntheticLambda1(this, 5));
        this.mBaseCustomFooterArea = LazyKt.lazy(new u0$$ExternalSyntheticLambda2(this, 3));
        this.mHeaderCloseButton = LazyKt.lazy(new ImageLoader$Builder$$ExternalSyntheticLambda0(this, 5));
        int i4 = 0;
        this.mCloseButton = LazyKt.lazy(new MeridianModal$$ExternalSyntheticLambda7(this, i4));
        this.mBaseHeaderText = LazyKt.lazy(new MeridianModal$$ExternalSyntheticLambda8(this, i4));
        this.mBaseVerticalInset = context.getResources().getDimensionPixelSize(R.dimen.meridianSpacingMedium);
        setContentView(R.layout.meridian_modal);
        int i5 = WhenMappings.$EnumSwitchMapping$0[this.mType.ordinal()];
        if (i5 == 1) {
            setUpBaseType();
        } else {
            if (i5 != 2) {
                throw new NoWhenBranchMatchedException();
            }
            setUpFullScreenType();
        }
        setTitleBackground();
    }

    public /* synthetic */ MeridianModal(Context context, Type type, int i2, View view, Integer num, View view2, Integer num2, String str, boolean z2, int i3, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, type, i2, (i4 & 8) != 0 ? null : view, (i4 & 16) != 0 ? null : num, (i4 & 32) != 0 ? null : view2, (i4 & 64) != 0 ? null : num2, (i4 & 128) != 0 ? null : str, (i4 & 256) != 0 ? true : z2, i3);
    }

    private final void adjustHeaderForTitlePresence() {
        String str = this.mTitle;
        if (str == null || StringsKt__StringsKt.isBlank(str)) {
            getMCloseButton().setVisibility(0);
            getMBaseHeaderArea().setVisibility(8);
            getMHeaderCloseButton().setVisibility(8);
        } else {
            getMBaseHeaderArea().setVisibility(0);
            getMHeaderCloseButton().setVisibility(0);
            getMCloseButton().setVisibility(8);
            getMBaseHeaderText().setText(this.mTitle);
        }
    }

    private final InsetDrawable baseModalInset() {
        MeridianModalShape.Companion companion = MeridianModalShape.INSTANCE;
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        Drawable drawableBackgroundDrawable = companion.backgroundDrawable(context);
        int i2 = this.mInsetDimen;
        int i3 = this.mBaseVerticalInset;
        return new InsetDrawable(drawableBackgroundDrawable, i2, i3, i2, i3);
    }

    private final void conditionallyHideCloseButtons() {
        if (this.mShowCloseButton) {
            return;
        }
        getMHeaderCloseButton().setVisibility(8);
        getMCloseButton().setVisibility(8);
    }

    private final View getMBackgroundArea() {
        return (View) this.mBackgroundArea.getValue();
    }

    private final FrameLayout getMBaseCustomFooterArea() {
        return (FrameLayout) this.mBaseCustomFooterArea.getValue();
    }

    private final View getMBaseFooterArea() {
        return (View) this.mBaseFooterArea.getValue();
    }

    private final View getMBaseHeaderArea() {
        return (View) this.mBaseHeaderArea.getValue();
    }

    private final MeridianText getMBaseHeaderText() {
        return (MeridianText) this.mBaseHeaderText.getValue();
    }

    private final MeridianIconButton getMCloseButton() {
        return (MeridianIconButton) this.mCloseButton.getValue();
    }

    private final FrameLayout getMContentArea() {
        return (FrameLayout) this.mContentArea.getValue();
    }

    private final MeridianIconButton getMHeaderCloseButton() {
        return (MeridianIconButton) this.mHeaderCloseButton.getValue();
    }

    private final void inflateBaseFooterArea() {
        View view = this.mBaseFooterAreaView;
        if (view == null && this.mBaseFooterAreaViewRef == null) {
            getMBaseFooterArea().setVisibility(8);
        } else if (view != null) {
            getMBaseCustomFooterArea().addView(this.mBaseFooterAreaView);
        } else if (this.mBaseFooterAreaViewRef != null) {
            getMBaseCustomFooterArea().addView(LayoutInflater.from(getContext()).inflate(this.mBaseFooterAreaViewRef.intValue(), (ViewGroup) getMBaseCustomFooterArea(), false));
        }
    }

    private final void inflateContentArea() {
        View view = this.mContentAreaView;
        if (view == null && this.mContentAreaViewRef == null) {
            getMContentArea().setVisibility(8);
        } else if (view != null) {
            getMContentArea().addView(this.mContentAreaView);
        } else if (this.mContentAreaViewRef != null) {
            getMContentArea().addView(LayoutInflater.from(getContext()).inflate(this.mContentAreaViewRef.intValue(), (ViewGroup) getMContentArea(), false));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final View mBackgroundArea_delegate$lambda$0(MeridianModal meridianModal) {
        return meridianModal.findViewById(R.id.meridian_modal_background);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final FrameLayout mBaseCustomFooterArea_delegate$lambda$0(MeridianModal meridianModal) {
        return (FrameLayout) meridianModal.findViewById(R.id.meridian_custom_footer_area);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final View mBaseFooterArea_delegate$lambda$0(MeridianModal meridianModal) {
        return meridianModal.findViewById(R.id.meridian_footer_area);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final View mBaseHeaderArea_delegate$lambda$0(MeridianModal meridianModal) {
        return meridianModal.findViewById(R.id.meridian_header_area);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MeridianText mBaseHeaderText_delegate$lambda$0(MeridianModal meridianModal) {
        return (MeridianText) meridianModal.findViewById(R.id.meridian_base_header_text);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MeridianIconButton mCloseButton_delegate$lambda$0(MeridianModal meridianModal) {
        return (MeridianIconButton) meridianModal.findViewById(R.id.meridian_close_button);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final FrameLayout mContentArea_delegate$lambda$0(MeridianModal meridianModal) {
        return (FrameLayout) meridianModal.findViewById(R.id.meridian_content_area);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MeridianIconButton mHeaderCloseButton_delegate$lambda$0(MeridianModal meridianModal) {
        return (MeridianIconButton) meridianModal.findViewById(R.id.meridian_header_close_button);
    }

    private final void setCloseButtonClickListener() {
        getMCloseButton().setOnClickListener(new MeridianModal$$ExternalSyntheticLambda0(this, 0));
    }

    private final void setHeaderCloseButtonClickListener() {
        getMHeaderCloseButton().setOnClickListener(new MeridianModal$$ExternalSyntheticLambda9(this, 0));
    }

    private final void setTitleBackground() {
        View mBaseHeaderArea = getMBaseHeaderArea();
        MeridianModalShape.Companion companion = MeridianModalShape.INSTANCE;
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        mBaseHeaderArea.setBackground(companion.titleBackgroundDrawable(context));
    }

    private final void setUpBaseType() {
        setHeaderCloseButtonClickListener();
        adjustHeaderForTitlePresence();
        inflateBaseFooterArea();
        inflateContentArea();
        setCloseButtonClickListener();
        conditionallyHideCloseButtons();
        getMBackgroundArea().setBackground(baseModalInset());
    }

    private final void setUpFullScreenType() {
        setVisibilityStatesForFullScreenType();
        inflateBaseFooterArea();
        inflateContentArea();
        setCloseButtonClickListener();
        conditionallyHideCloseButtons();
        View mBackgroundArea = getMBackgroundArea();
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        mBackgroundArea.setBackgroundColor(MeridianThemeKt.themeColor(context, R.attr.meridianModalBodyBackground));
    }

    private final void setVisibilityStatesForFullScreenType() {
        getMBaseHeaderArea().setVisibility(8);
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public void onAttachedToWindow() {
        WindowManager.LayoutParams attributes;
        super.onAttachedToWindow();
        Window window = getWindow();
        if (window != null) {
            Window window2 = getWindow();
            if (window2 == null || (attributes = window2.getAttributes()) == null) {
                attributes = null;
            } else {
                int i2 = -1;
                attributes.width = -1;
                int i3 = WhenMappings.$EnumSwitchMapping$0[this.mType.ordinal()];
                if (i3 == 1) {
                    i2 = -2;
                } else if (i3 != 2) {
                    throw new NoWhenBranchMatchedException();
                }
                attributes.height = i2;
            }
            window.setAttributes(attributes);
        }
    }
}

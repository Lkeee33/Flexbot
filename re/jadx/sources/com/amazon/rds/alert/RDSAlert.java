package com.amazon.rds.alert;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.BindingMethod;
import androidx.databinding.BindingMethods;
import com.amazon.meridian.button.MeridianButton;
import com.amazon.meridian.icon.MeridianIcon;
import com.amazon.meridian.text.MeridianText;
import com.amazon.meridian.thumbnail.MeridianThumbnail;
import com.amazon.rds.R;
import com.amazon.rds.RDSExtensionsKt;
import e.C3319k0$$ExternalSyntheticLambda0;
import e.l0$$ExternalSyntheticLambda2;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* JADX INFO: compiled from: RDSAlert.kt */
/* JADX INFO: loaded from: classes22.dex */
@BindingMethods({@BindingMethod(attribute = "rdsAlertCloseButton", method = "setClose", type = RDSAlert.class), @BindingMethod(attribute = "rdsAlertTitle", method = "setTitle", type = RDSAlert.class), @BindingMethod(attribute = "rdsAlertMessage", method = "setMessage", type = RDSAlert.class), @BindingMethod(attribute = "rdsAlertCta", method = "setCta", type = RDSAlert.class), @BindingMethod(attribute = "rdsAlertThumbnail", method = "setThumbnail", type = RDSAlert.class)})
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0010\b\u0007\u0018\u00002\u00020\u0001:\u0001;B\u001d\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010+\u001a\u00020,2\b\u0010-\u001a\u0004\u0018\u00010*J\u000e\u0010.\u001a\u00020,2\u0006\u0010%\u001a\u00020&J\u0010\u0010/\u001a\u00020,2\b\u0010!\u001a\u0004\u0018\u00010\"J\u0010\u00100\u001a\u00020,2\b\u0010#\u001a\u0004\u0018\u00010\"J\u0010\u00101\u001a\u00020,2\b\u0010$\u001a\u0004\u0018\u00010\"J\u0010\u00102\u001a\u00020,2\b\u00103\u001a\u0004\u0018\u00010(J\u0006\u00104\u001a\u00020&J\b\u00105\u001a\u00020,H\u0002J\b\u00106\u001a\u00020,H\u0002J\b\u00107\u001a\u00020,H\u0002J\b\u00108\u001a\u00020,H\u0002J\b\u00109\u001a\u00020,H\u0002J\u0010\u0010:\u001a\u00020(2\u0006\u0010\u0002\u001a\u00020\u0003H\u0002R#\u0010\b\u001a\n \n*\u0004\u0018\u00010\t0\t8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000b\u0010\fR#\u0010\u000f\u001a\n \n*\u0004\u0018\u00010\u00100\u00108BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0013\u0010\u000e\u001a\u0004\b\u0011\u0010\u0012R#\u0010\u0014\u001a\n \n*\u0004\u0018\u00010\u00100\u00108BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0016\u0010\u000e\u001a\u0004\b\u0015\u0010\u0012R#\u0010\u0017\u001a\n \n*\u0004\u0018\u00010\u00180\u00188BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001b\u0010\u000e\u001a\u0004\b\u0019\u0010\u001aR#\u0010\u001c\u001a\n \n*\u0004\u0018\u00010\u001d0\u001d8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b \u0010\u000e\u001a\u0004\b\u001e\u0010\u001fR\u0010\u0010!\u001a\u0004\u0018\u00010\"X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010#\u001a\u0004\u0018\u00010\"X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010$\u001a\u0004\u0018\u00010\"X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010%\u001a\u00020&X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010'\u001a\u0004\u0018\u00010(X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010)\u001a\u0004\u0018\u00010*X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006<"}, d2 = {"Lcom/amazon/rds/alert/RDSAlert;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "closeIconView", "Lcom/amazon/meridian/icon/MeridianIcon;", "kotlin.jvm.PlatformType", "getCloseIconView", "()Lcom/amazon/meridian/icon/MeridianIcon;", "closeIconView$delegate", "Lkotlin/Lazy;", "titleView", "Lcom/amazon/meridian/text/MeridianText;", "getTitleView", "()Lcom/amazon/meridian/text/MeridianText;", "titleView$delegate", "messageView", "getMessageView", "messageView$delegate", "thumbnailView", "Lcom/amazon/meridian/thumbnail/MeridianThumbnail;", "getThumbnailView", "()Lcom/amazon/meridian/thumbnail/MeridianThumbnail;", "thumbnailView$delegate", "ctaView", "Lcom/amazon/meridian/button/MeridianButton;", "getCtaView", "()Lcom/amazon/meridian/button/MeridianButton;", "ctaView$delegate", "title", "", "message", "cta", "close", "", "thumbnailDrawable", "Landroid/graphics/drawable/Drawable;", "onAlertClickListener", "Lcom/amazon/rds/alert/RDSAlert$OnAlertClickListener;", "setOnAlertClickListener", "", "listener", "setClose", "setTitle", "setMessage", "setCta", "setThumbnail", "thumbnail", "isDismissible", "updateThumbnail", "updateClose", "updateMessage", "updateTitle", "updateCta", "backgroundDrawable", "OnAlertClickListener", "RDSCustomComponentsAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class RDSAlert extends ConstraintLayout {
    private boolean close;

    /* JADX INFO: renamed from: closeIconView$delegate, reason: from kotlin metadata */
    private final Lazy closeIconView;
    private String cta;

    /* JADX INFO: renamed from: ctaView$delegate, reason: from kotlin metadata */
    private final Lazy ctaView;
    private String message;

    /* JADX INFO: renamed from: messageView$delegate, reason: from kotlin metadata */
    private final Lazy messageView;
    private OnAlertClickListener onAlertClickListener;
    private Drawable thumbnailDrawable;

    /* JADX INFO: renamed from: thumbnailView$delegate, reason: from kotlin metadata */
    private final Lazy thumbnailView;
    private String title;

    /* JADX INFO: renamed from: titleView$delegate, reason: from kotlin metadata */
    private final Lazy titleView;

    /* JADX INFO: compiled from: RDSAlert.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0003H&¨\u0006\u0005À\u0006\u0003"}, d2 = {"Lcom/amazon/rds/alert/RDSAlert$OnAlertClickListener;", "", "onCloseClicked", "", "onCtaClicked", "RDSCustomComponentsAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public interface OnAlertClickListener {
        void onCloseClicked();

        void onCtaClicked();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public RDSAlert(Context context) {
        this(context, null, 2, 0 == true ? 1 : 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RDSAlert(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, R.attr.rdsAlertStyle);
        Intrinsics.checkNotNullParameter(context, "context");
        this.closeIconView = LazyKt.lazy(new C3319k0$$ExternalSyntheticLambda0(this, 16));
        int i2 = 0;
        this.titleView = LazyKt.lazy(new RDSAlert$$ExternalSyntheticLambda2(this, i2));
        this.messageView = LazyKt.lazy(new RDSAlert$$ExternalSyntheticLambda3(this, i2));
        this.thumbnailView = LazyKt.lazy(new RDSAlert$$ExternalSyntheticLambda4(this, i2));
        this.ctaView = LazyKt.lazy(new l0$$ExternalSyntheticLambda2(this, 17));
        LayoutInflater.from(context).inflate(R.layout.view_rds_alert, (ViewGroup) this, true);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.RDSAlert);
        this.title = typedArrayObtainStyledAttributes.getString(R.styleable.RDSAlert_rdsAlertTitle);
        this.cta = typedArrayObtainStyledAttributes.getString(R.styleable.RDSAlert_rdsAlertCta);
        this.message = typedArrayObtainStyledAttributes.getString(R.styleable.RDSAlert_rdsAlertMessage);
        this.close = typedArrayObtainStyledAttributes.getBoolean(R.styleable.RDSAlert_rdsAlertCloseButton, false);
        this.thumbnailDrawable = typedArrayObtainStyledAttributes.getDrawable(R.styleable.RDSAlert_rdsAlertThumbnail);
        typedArrayObtainStyledAttributes.recycle();
        setBackground(backgroundDrawable(context));
        updateTitle();
        updateCta();
        updateMessage();
        updateClose();
    }

    public /* synthetic */ RDSAlert(Context context, AttributeSet attributeSet, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet);
    }

    private final Drawable backgroundDrawable(Context context) {
        GradientDrawable gradientDrawable = new GradientDrawable();
        int dimensionPixelSize = context.getResources().getDimensionPixelSize(com.amazon.meridian.R.dimen.meridianAlertBorderWidthLarge);
        float dimensionPixelSize2 = context.getResources().getDimensionPixelSize(com.amazon.meridian.R.dimen.meridianAlertBorderRadius);
        gradientDrawable.setCornerRadii(new float[]{dimensionPixelSize2, dimensionPixelSize2, dimensionPixelSize2, dimensionPixelSize2, dimensionPixelSize2, dimensionPixelSize2, dimensionPixelSize2, dimensionPixelSize2});
        gradientDrawable.setColor(RDSExtensionsKt.themeColor(context, com.amazon.meridian.R.attr.meridianAlertBackgroundLargeInformational));
        gradientDrawable.setStroke(dimensionPixelSize, RDSExtensionsKt.themeColor(context, com.amazon.meridian.R.attr.meridianAlertBorderInformational));
        return gradientDrawable;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MeridianIcon closeIconView_delegate$lambda$0(RDSAlert rDSAlert) {
        return (MeridianIcon) rDSAlert.findViewById(R.id.rds_close_button);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MeridianButton ctaView_delegate$lambda$0(RDSAlert rDSAlert) {
        return (MeridianButton) rDSAlert.findViewById(R.id.rds_cta_button);
    }

    private final MeridianIcon getCloseIconView() {
        return (MeridianIcon) this.closeIconView.getValue();
    }

    private final MeridianButton getCtaView() {
        return (MeridianButton) this.ctaView.getValue();
    }

    private final MeridianText getMessageView() {
        return (MeridianText) this.messageView.getValue();
    }

    private final MeridianThumbnail getThumbnailView() {
        return (MeridianThumbnail) this.thumbnailView.getValue();
    }

    private final MeridianText getTitleView() {
        return (MeridianText) this.titleView.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MeridianText messageView_delegate$lambda$0(RDSAlert rDSAlert) {
        return (MeridianText) rDSAlert.findViewById(R.id.rds_alert_message);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MeridianThumbnail thumbnailView_delegate$lambda$0(RDSAlert rDSAlert) {
        return (MeridianThumbnail) rDSAlert.findViewById(R.id.rds_alert_thumbnail);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MeridianText titleView_delegate$lambda$0(RDSAlert rDSAlert) {
        return (MeridianText) rDSAlert.findViewById(R.id.rds_alert_title);
    }

    private final void updateClose() {
        if (this.close) {
            getCloseIconView().setVisibility(0);
        } else {
            getCloseIconView().setVisibility(4);
        }
        getCloseIconView().setOnClickListener(new RDSAlert$$ExternalSyntheticLambda0(this, 0));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void updateClose$lambda$0(RDSAlert rDSAlert, View view) {
        OnAlertClickListener onAlertClickListener = rDSAlert.onAlertClickListener;
        if (onAlertClickListener != null) {
            onAlertClickListener.onCloseClicked();
        }
    }

    private final void updateCta() {
        String str = this.cta;
        if (str == null || StringsKt__StringsKt.isBlank(str)) {
            getCtaView().setVisibility(8);
            return;
        }
        getCtaView().setVisibility(0);
        getCtaView().setText(this.cta);
        getCtaView().setOnClickListener(new RDSAlert$$ExternalSyntheticLambda6(this, 0));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void updateCta$lambda$0(RDSAlert rDSAlert, View view) {
        OnAlertClickListener onAlertClickListener = rDSAlert.onAlertClickListener;
        if (onAlertClickListener != null) {
            onAlertClickListener.onCtaClicked();
        }
    }

    private final void updateMessage() {
        String str = this.message;
        if (str == null || StringsKt__StringsKt.isBlank(str)) {
            getMessageView().setVisibility(8);
        } else {
            getMessageView().setVisibility(0);
            getMessageView().setText(this.message);
        }
    }

    private final void updateThumbnail() {
        if (this.thumbnailDrawable == null) {
            getThumbnailView().setVisibility(8);
        } else {
            getThumbnailView().setVisibility(0);
            getThumbnailView().setImageDrawable(this.thumbnailDrawable);
        }
    }

    private final void updateTitle() {
        String str = this.title;
        if (str == null || StringsKt__StringsKt.isBlank(str)) {
            getTitleView().setVisibility(8);
        } else {
            getTitleView().setVisibility(0);
            getTitleView().setText(this.title);
        }
    }

    /* JADX INFO: renamed from: isDismissible, reason: from getter */
    public final boolean getClose() {
        return this.close;
    }

    public final void setClose(boolean close) {
        this.close = close;
        updateClose();
        requestLayout();
        invalidate();
    }

    public final void setCta(String cta) {
        this.cta = cta;
        updateCta();
        requestLayout();
        invalidate();
    }

    public final void setMessage(String message) {
        this.message = message;
        updateMessage();
        requestLayout();
        invalidate();
    }

    public final void setOnAlertClickListener(OnAlertClickListener listener) {
        this.onAlertClickListener = listener;
    }

    public final void setThumbnail(Drawable thumbnail) {
        this.thumbnailDrawable = thumbnail;
        updateThumbnail();
        requestLayout();
        invalidate();
    }

    public final void setTitle(String title) {
        this.title = title;
        updateTitle();
        requestLayout();
        invalidate();
    }
}

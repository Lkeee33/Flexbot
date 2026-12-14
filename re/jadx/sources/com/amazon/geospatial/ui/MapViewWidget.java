package com.amazon.geospatial.ui;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.ViewOutlineProvider;
import android.widget.ImageView;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.appcompat.widget.AppCompatImageButton;
import com.amazon.majixplatform.settings.MapsThemeProvider;
import com.amazon.rabbit.android.guidance.carousel.bric.views.ViewGuidanceCarouselImageHelperKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MapViewWidget.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\b\b\u0016\u0018\u0000 !2\u00020\u0001:\u0001!B'\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\b\u0010\u000f\u001a\u00020\u0010H\u0002J\b\u0010\u0011\u001a\u00020\u0010H\u0002J\u0010\u0010\u0012\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\fH\u0016J\u0010\u0010\u0014\u001a\u00020\u00102\u0006\u0010\u0015\u001a\u00020\fH\u0016J\b\u0010\u0016\u001a\u00020\u0010H\u0002J\u000e\u0010\u0017\u001a\u00020\u00102\u0006\u0010\u0018\u001a\u00020\u0007J\u0010\u0010\u0017\u001a\u00020\u00102\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aJ\u0010\u0010\u001b\u001a\u00020\u00102\u0006\u0010\u0018\u001a\u00020\u0007H\u0002J\u0006\u0010\u001c\u001a\u00020\u0010J\u0010\u0010\u001d\u001a\u00020\u00102\u0006\u0010\u001e\u001a\u00020\u0007H\u0016J\u0010\u0010\u001f\u001a\u00020\u00072\u0006\u0010 \u001a\u00020\u0007H\u0002R\u000e\u0010\n\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\""}, d2 = {"Lcom/amazon/geospatial/ui/MapViewWidget;", "Landroidx/appcompat/widget/AppCompatImageButton;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "baseContext", "isDark", "", "highlightEnabled", "lastIconRes", "setupButton", "", "applyThemeColors", "setDark", "dark", "setSelected", "selected", "applyHighlightState", "setIcon", "iconRes", ViewGuidanceCarouselImageHelperKt.RESOURCE_DEF_TYPE_DRAWABLE, "Landroid/graphics/drawable/Drawable;", "setIconFromRes", "enableHighlight", "setBackgroundColor", "color", "getThemeColor", "attr", "Companion", "GeospatialAndroidUIComponents_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public class MapViewWidget extends AppCompatImageButton {
    private static final float DEFAULT_ELEVATION_DP = 20.0f;
    private static final float DEFAULT_SIZE_DP = 48.0f;
    private static final float DEFAULT_STOKE_WIDTH_DP = 0.5f;
    private final Context baseContext;
    private boolean highlightEnabled;
    private boolean isDark;
    private int lastIconRes;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MapViewWidget(Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MapViewWidget(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public MapViewWidget(Context context, AttributeSet attributeSet, int i2) {
        Intrinsics.checkNotNullParameter(context, "context");
        MapsThemeProvider mapsThemeProvider = MapsThemeProvider.INSTANCE;
        super(mapsThemeProvider.getThemedWrappedContextWithIndigoSupport(context), attributeSet, i2);
        this.baseContext = context;
        this.isDark = mapsThemeProvider.isDarkTheme(context);
        setupButton();
    }

    public /* synthetic */ MapViewWidget(Context context, AttributeSet attributeSet, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i3 & 2) != 0 ? null : attributeSet, (i3 & 4) != 0 ? 0 : i2);
    }

    private final void applyHighlightState() {
        if (this.highlightEnabled) {
            int themeColor = isSelected() ? getThemeColor(com.amazon.majixplatform.R.attr.maps_foreground_accent_primary) : getThemeColor(com.amazon.majixplatform.R.attr.maps_background_primary);
            Drawable background = getBackground();
            GradientDrawable gradientDrawable = background instanceof GradientDrawable ? (GradientDrawable) background : null;
            if (gradientDrawable != null) {
                gradientDrawable.setColor(themeColor);
            }
        }
    }

    private final void applyThemeColors() {
        int themeColor = getThemeColor(com.amazon.majixplatform.R.attr.maps_background_primary);
        int themeColor2 = getThemeColor(com.amazon.majixplatform.R.attr.maps_white);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(1);
        gradientDrawable.setColor(themeColor);
        gradientDrawable.setStroke((int) TypedValue.applyDimension(1, 0.5f, getContext().getResources().getDisplayMetrics()), themeColor2);
        setBackground(gradientDrawable);
    }

    private final int getThemeColor(int attr) {
        TypedValue typedValue = new TypedValue();
        if (MapsThemeProvider.INSTANCE.getThemedWrappedContextForMode(this.baseContext, this.isDark).getTheme().resolveAttribute(attr, typedValue, true)) {
            return typedValue.data;
        }
        return -1;
    }

    private final void setIconFromRes(int iconRes) {
        setImageDrawable(AppCompatResources.getDrawable(MapsThemeProvider.INSTANCE.getThemedWrappedContextForMode(this.baseContext, this.isDark), iconRes));
    }

    private final void setupButton() {
        int iApplyDimension = (int) TypedValue.applyDimension(1, DEFAULT_SIZE_DP, getContext().getResources().getDisplayMetrics());
        setMinimumWidth(iApplyDimension);
        setMinimumHeight(iApplyDimension);
        setMaxWidth(iApplyDimension);
        setMaxHeight(iApplyDimension);
        applyThemeColors();
        setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        setElevation(TypedValue.applyDimension(1, 20.0f, getContext().getResources().getDisplayMetrics()));
        setOutlineProvider(ViewOutlineProvider.BACKGROUND);
    }

    public final void enableHighlight() {
        this.highlightEnabled = true;
    }

    @Override // android.view.View
    public void setBackgroundColor(int color) {
        Drawable background = getBackground();
        GradientDrawable gradientDrawable = background instanceof GradientDrawable ? (GradientDrawable) background : null;
        if (gradientDrawable != null) {
            gradientDrawable.setColor(color);
        }
    }

    public void setDark(boolean dark) {
        this.isDark = dark;
        applyThemeColors();
        applyHighlightState();
        int i2 = this.lastIconRes;
        if (i2 != 0) {
            setIconFromRes(i2);
        }
    }

    public final void setIcon(int iconRes) {
        this.lastIconRes = iconRes;
        setIconFromRes(iconRes);
    }

    public final void setIcon(Drawable drawable) {
        this.lastIconRes = 0;
        setImageDrawable(drawable);
    }

    @Override // android.widget.ImageView, android.view.View
    public void setSelected(boolean selected) {
        super.setSelected(selected);
        applyHighlightState();
    }
}

package com.amazon.maps.visual.model;

import androidx.annotation.ColorInt;
import com.amazon.maps.visual.BitmapDescriptor;
import com.amazon.rabbit.communication.homescreen.data.ExtendedNewsfeedRow;
import com.reactcommunity.rndatetimepicker.Common;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SymbolOptions.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0005\u0018\u0000 \u00172\u00020\u0001:\u0001\u0017B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\b\u001a\u00020\u00002\u0006\u0010\b\u001a\u00020\u0007J\u0010\u0010\u000e\u001a\u00020\u00002\b\b\u0001\u0010\u000e\u001a\u00020\rJ\u000e\u0010\u000b\u001a\u00020\u00002\u0006\u0010\u000b\u001a\u00020\u0007J\u000e\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0003J\u0010\u0010\u0014\u001a\u00020\u00002\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013R\u001e\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0007@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u001e\u0010\u000b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0007@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u001e\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0006\u001a\u00020\r@BX\u0087\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u001e\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0003@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\"\u0010\u0014\u001a\u0004\u0018\u00010\u00132\b\u0010\u0006\u001a\u0004\u0018\u00010\u0013@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0018"}, d2 = {"Lcom/amazon/maps/visual/model/SymbolOptions;", "", ExtendedNewsfeedRow.ICON, "Lcom/amazon/maps/visual/BitmapDescriptor;", "<init>", "(Lcom/amazon/maps/visual/BitmapDescriptor;)V", "value", "", "textSize", "getTextSize", "()F", "iconScale", "getIconScale", "", Common.TEXT_COLOR, "getTextColor", "()I", "getIcon", "()Lcom/amazon/maps/visual/BitmapDescriptor;", "", "label", "getLabel", "()Ljava/lang/String;", "Companion", "VisualMapsAndroidModel_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class SymbolOptions {
    public static final String POINT_COUNT = "{point_count}";
    private BitmapDescriptor icon;
    private float iconScale;
    private String label;

    @ColorInt
    private int textColor;
    private float textSize;

    public SymbolOptions(BitmapDescriptor icon) {
        Intrinsics.checkNotNullParameter(icon, "icon");
        this.textSize = 17.0f;
        this.iconScale = 1.0f;
        this.textColor = -1;
        this.icon = icon;
    }

    public final BitmapDescriptor getIcon() {
        return this.icon;
    }

    public final float getIconScale() {
        return this.iconScale;
    }

    public final String getLabel() {
        return this.label;
    }

    @ColorInt
    public final int getTextColor() {
        return this.textColor;
    }

    public final float getTextSize() {
        return this.textSize;
    }

    public final SymbolOptions icon(BitmapDescriptor icon) {
        Intrinsics.checkNotNullParameter(icon, "icon");
        this.icon = icon;
        return this;
    }

    public final SymbolOptions iconScale(float iconScale) {
        this.iconScale = iconScale;
        return this;
    }

    public final SymbolOptions label(String label) {
        this.label = label;
        return this;
    }

    public final SymbolOptions textColor(@ColorInt int textColor) {
        this.textColor = textColor;
        return this;
    }

    public final SymbolOptions textSize(float textSize) {
        this.textSize = textSize;
        return this;
    }
}

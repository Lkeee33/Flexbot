package com.amazon.geo.mapsv2.internal.mapbox;

import a.F$$ExternalSyntheticOutline0;
import a.G$$ExternalSyntheticOutline0;
import androidx.annotation.ColorInt;
import com.amazon.maps.visual.model.SymbolOptions;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.communication.homescreen.data.ExtendedNewsfeedRow;
import com.reactcommunity.rndatetimepicker.Common;
import defpackage.MetricSchema$$ExternalSyntheticOutline1;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.maplibre.android.annotations.Icon;

/* JADX INFO: compiled from: ClusterConfig.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0080\b\u0018\u0000 !2\u00020\u0001:\u0001!B9\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0003\u0010\u0007\u001a\u00020\b\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0019\u001a\u00020\bHÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\nHÆ\u0003J=\u0010\u001b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0003\u0010\u0007\u001a\u00020\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\nHÆ\u0001J\u0014\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001f\u001a\u00020\bHÖ\u0081\u0004J\n\u0010 \u001a\u00020\nHÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0013\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015¨\u0006\""}, d2 = {"Lcom/amazon/geo/mapsv2/internal/mapbox/ClusterSymbol;", "", ExtendedNewsfeedRow.ICON, "Lorg/maplibre/android/annotations/Icon;", "iconScale", "", "textSize", Common.TEXT_COLOR, "", "label", "", "<init>", "(Lorg/maplibre/android/annotations/Icon;FFILjava/lang/String;)V", "getIcon", "()Lorg/maplibre/android/annotations/Icon;", "getIconScale", "()F", "getTextSize", "getTextColor", "()I", "getLabel", "()Ljava/lang/String;", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "toString", "Companion", "Astrogator_ProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class ClusterSymbol {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final Icon icon;
    private final float iconScale;
    private final String label;
    private final int textColor;
    private final float textSize;

    /* JADX INFO: compiled from: ClusterConfig.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, d2 = {"Lcom/amazon/geo/mapsv2/internal/mapbox/ClusterSymbol$Companion;", "", "<init>", "()V", "from", "Lcom/amazon/geo/mapsv2/internal/mapbox/ClusterSymbol;", "symbolOptions", "Lcom/amazon/maps/visual/model/SymbolOptions;", "Astrogator_ProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final ClusterSymbol from(SymbolOptions symbolOptions) {
            Intrinsics.checkNotNullParameter(symbolOptions, "symbolOptions");
            Object data = symbolOptions.getIcon().getData();
            Intrinsics.checkNotNull(data, "null cannot be cast to non-null type org.maplibre.android.annotations.Icon");
            return new ClusterSymbol((Icon) data, symbolOptions.getIconScale(), symbolOptions.getTextSize(), symbolOptions.getTextColor(), symbolOptions.getLabel());
        }
    }

    public ClusterSymbol(Icon icon, float f2, float f3, @ColorInt int i2, String str) {
        Intrinsics.checkNotNullParameter(icon, "icon");
        this.icon = icon;
        this.iconScale = f2;
        this.textSize = f3;
        this.textColor = i2;
        this.label = str;
    }

    public /* synthetic */ ClusterSymbol(Icon icon, float f2, float f3, int i2, String str, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(icon, (i3 & 2) != 0 ? 1.0f : f2, (i3 & 4) != 0 ? 16.0f : f3, (i3 & 8) != 0 ? -16777216 : i2, (i3 & 16) != 0 ? null : str);
    }

    public static /* synthetic */ ClusterSymbol copy$default(ClusterSymbol clusterSymbol, Icon icon, float f2, float f3, int i2, String str, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            icon = clusterSymbol.icon;
        }
        if ((i3 & 2) != 0) {
            f2 = clusterSymbol.iconScale;
        }
        if ((i3 & 4) != 0) {
            f3 = clusterSymbol.textSize;
        }
        if ((i3 & 8) != 0) {
            i2 = clusterSymbol.textColor;
        }
        if ((i3 & 16) != 0) {
            str = clusterSymbol.label;
        }
        String str2 = str;
        float f4 = f3;
        return clusterSymbol.copy(icon, f2, f4, i2, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Icon getIcon() {
        return this.icon;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final float getIconScale() {
        return this.iconScale;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final float getTextSize() {
        return this.textSize;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getTextColor() {
        return this.textColor;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getLabel() {
        return this.label;
    }

    public final ClusterSymbol copy(Icon icon, float iconScale, float textSize, @ColorInt int textColor, String label) {
        Intrinsics.checkNotNullParameter(icon, "icon");
        return new ClusterSymbol(icon, iconScale, textSize, textColor, label);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ClusterSymbol)) {
            return false;
        }
        ClusterSymbol clusterSymbol = (ClusterSymbol) other;
        return Intrinsics.areEqual(this.icon, clusterSymbol.icon) && Float.compare(this.iconScale, clusterSymbol.iconScale) == 0 && Float.compare(this.textSize, clusterSymbol.textSize) == 0 && this.textColor == clusterSymbol.textColor && Intrinsics.areEqual(this.label, clusterSymbol.label);
    }

    public final Icon getIcon() {
        return this.icon;
    }

    public final float getIconScale() {
        return this.iconScale;
    }

    public final String getLabel() {
        return this.label;
    }

    public final int getTextColor() {
        return this.textColor;
    }

    public final float getTextSize() {
        return this.textSize;
    }

    public int hashCode() {
        int iM = F$$ExternalSyntheticOutline0.m(this.textColor, MetricSchema$$ExternalSyntheticOutline1.m(this.textSize, MetricSchema$$ExternalSyntheticOutline1.m(this.iconScale, this.icon.hashCode() * 31, 31), 31), 31);
        String str = this.label;
        return iM + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        Icon icon = this.icon;
        float f2 = this.iconScale;
        float f3 = this.textSize;
        int i2 = this.textColor;
        String str = this.label;
        StringBuilder sb = new StringBuilder("ClusterSymbol(icon=");
        sb.append(icon);
        sb.append(", iconScale=");
        sb.append(f2);
        sb.append(", textSize=");
        sb.append(f3);
        sb.append(", textColor=");
        sb.append(i2);
        sb.append(", label=");
        return G$$ExternalSyntheticOutline0.m(sb, str, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}

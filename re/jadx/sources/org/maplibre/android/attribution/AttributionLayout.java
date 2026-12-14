package org.maplibre.android.attribution;

import android.graphics.Bitmap;
import android.graphics.PointF;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* JADX INFO: loaded from: classes21.dex */
public final class AttributionLayout {

    @Nullable
    public final PointF anchorPoint;

    @Nullable
    public final Bitmap logo;
    public final boolean shortText;

    public AttributionLayout(@Nullable Bitmap bitmap, @Nullable PointF pointF, boolean z2) {
        this.logo = bitmap;
        this.anchorPoint = pointF;
        this.shortText = z2;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && AttributionLayout.class == obj.getClass()) {
            AttributionLayout attributionLayout = (AttributionLayout) obj;
            PointF pointF = attributionLayout.anchorPoint;
            Bitmap bitmap = attributionLayout.logo;
            Bitmap bitmap2 = this.logo;
            if (bitmap2 == null ? bitmap != null : !bitmap2.equals(bitmap)) {
                return false;
            }
            PointF pointF2 = this.anchorPoint;
            if (pointF2 != null) {
                return pointF2.equals(pointF);
            }
            if (pointF == null) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        Bitmap bitmap = this.logo;
        int iHashCode = (bitmap != null ? bitmap.hashCode() : 0) * 31;
        PointF pointF = this.anchorPoint;
        return iHashCode + (pointF != null ? pointF.hashCode() : 0);
    }

    @NonNull
    public final String toString() {
        return "AttributionLayout{logo=" + this.logo + ", anchorPoint=" + this.anchorPoint + AbstractJsonLexerKt.END_OBJ;
    }
}

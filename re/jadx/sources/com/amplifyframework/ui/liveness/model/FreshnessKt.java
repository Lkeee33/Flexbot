package com.amplifyframework.ui.liveness.model;

import androidx.compose.ui.graphics.ColorKt;
import com.amplifyframework.predictions.aws.models.RgbColor;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Freshness.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\u001a\u0019\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0004H\u0000¢\u0006\u0002\u0010\u0005¨\u0006\u0006"}, d2 = {"toComposeColor", "Landroidx/compose/ui/graphics/Color;", "Lcom/amplifyframework/predictions/aws/models/RgbColor;", "alpha", "", "(Lcom/amplifyframework/predictions/aws/models/RgbColor;I)J", "liveness_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class FreshnessKt {
    public static final long toComposeColor(RgbColor rgbColor, int i2) {
        Intrinsics.checkNotNullParameter(rgbColor, "<this>");
        return ColorKt.Color(rgbColor.getRed(), rgbColor.getGreen(), rgbColor.getBlue(), i2);
    }
}

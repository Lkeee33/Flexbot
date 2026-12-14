package com.amazon.rabbit.androidPokedexLibrary.statemachine.learningPortalArticleDisplay.articleDisplaySpotlight;

import android.graphics.PointF;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.honeywell.aidc.BarcodeReader;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ArticleDisplaySpotlightInteractor.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0012\u001a\u00020\u0013HÖ\u0081\u0004J\n\u0010\u0014\u001a\u00020\u0015HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/amazon/rabbit/androidPokedexLibrary/statemachine/learningPortalArticleDisplay/articleDisplaySpotlight/SpotlightGeometry;", "", BarcodeReader.IMAGER_SAMPLE_METHOD_CENTER, "Landroid/graphics/PointF;", "radius", "", "<init>", "(Landroid/graphics/PointF;F)V", "getCenter", "()Landroid/graphics/PointF;", "getRadius", "()F", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "AndroidPokedexLibrary_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class SpotlightGeometry {
    private final PointF center;
    private final float radius;

    public SpotlightGeometry(PointF center, float f2) {
        Intrinsics.checkNotNullParameter(center, "center");
        this.center = center;
        this.radius = f2;
    }

    public static /* synthetic */ SpotlightGeometry copy$default(SpotlightGeometry spotlightGeometry, PointF pointF, float f2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            pointF = spotlightGeometry.center;
        }
        if ((i2 & 2) != 0) {
            f2 = spotlightGeometry.radius;
        }
        return spotlightGeometry.copy(pointF, f2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final PointF getCenter() {
        return this.center;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final float getRadius() {
        return this.radius;
    }

    public final SpotlightGeometry copy(PointF center, float radius) {
        Intrinsics.checkNotNullParameter(center, "center");
        return new SpotlightGeometry(center, radius);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SpotlightGeometry)) {
            return false;
        }
        SpotlightGeometry spotlightGeometry = (SpotlightGeometry) other;
        return Intrinsics.areEqual(this.center, spotlightGeometry.center) && Float.compare(this.radius, spotlightGeometry.radius) == 0;
    }

    public final PointF getCenter() {
        return this.center;
    }

    public final float getRadius() {
        return this.radius;
    }

    public int hashCode() {
        return Float.hashCode(this.radius) + (this.center.hashCode() * 31);
    }

    public String toString() {
        return "SpotlightGeometry(center=" + this.center + ", radius=" + this.radius + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}

package com.amazon.rabbit.android.guidance.spotlight.bric;

import a.c$$ExternalSyntheticOutline0;
import androidx.camera.core.impl.AutoValue_SurfaceSizeDefinition$$ExternalSyntheticOutline0;
import com.amazon.accesspointdx.common.constants.MetricsConstants;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.caverock.androidsvg.SVGParser$$ExternalSyntheticOutline0;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ShowSpotlightContract.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010$\n\u0000\n\u0002\u0010\u0004\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BO\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0016\b\u0002\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0007\u0012\u0016\b\u0002\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\t\u0018\u00010\u0007¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\u0017\u0010\u0016\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0007HÆ\u0003J\u0017\u0010\u0017\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\t\u0018\u00010\u0007HÆ\u0003JW\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\u0016\b\u0002\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00072\u0016\b\u0002\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\t\u0018\u00010\u0007HÆ\u0001J\u0014\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001c\u001a\u00020\u001dHÖ\u0081\u0004J\n\u0010\u001e\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\rR\u001f\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u001f\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\t\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011¨\u0006\u001f"}, d2 = {"Lcom/amazon/rabbit/android/guidance/spotlight/bric/Spotlight;", "", "feature", "", "buttonText", MetricsConstants.DESCRIPTION, "standardEventAttributes", "", "standardEventMetrics", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Ljava/util/Map;)V", "getFeature", "()Ljava/lang/String;", "getButtonText", "getDescription", "getStandardEventAttributes", "()Ljava/util/Map;", "getStandardEventMetrics", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "RabbitAndroidGuidance_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class Spotlight {
    private final String buttonText;
    private final String description;
    private final String feature;
    private final Map<String, String> standardEventAttributes;
    private final Map<String, Number> standardEventMetrics;

    /* JADX WARN: Multi-variable type inference failed */
    public Spotlight(String feature, String buttonText, String description, Map<String, String> map, Map<String, ? extends Number> map2) {
        Intrinsics.checkNotNullParameter(feature, "feature");
        Intrinsics.checkNotNullParameter(buttonText, "buttonText");
        Intrinsics.checkNotNullParameter(description, "description");
        this.feature = feature;
        this.buttonText = buttonText;
        this.description = description;
        this.standardEventAttributes = map;
        this.standardEventMetrics = map2;
    }

    public /* synthetic */ Spotlight(String str, String str2, String str3, Map map, Map map2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, (i2 & 8) != 0 ? new HashMap() : map, (i2 & 16) != 0 ? new HashMap() : map2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Spotlight copy$default(Spotlight spotlight, String str, String str2, String str3, Map map, Map map2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = spotlight.feature;
        }
        if ((i2 & 2) != 0) {
            str2 = spotlight.buttonText;
        }
        if ((i2 & 4) != 0) {
            str3 = spotlight.description;
        }
        if ((i2 & 8) != 0) {
            map = spotlight.standardEventAttributes;
        }
        if ((i2 & 16) != 0) {
            map2 = spotlight.standardEventMetrics;
        }
        Map map3 = map2;
        String str4 = str3;
        return spotlight.copy(str, str2, str4, map, map3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getFeature() {
        return this.feature;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getButtonText() {
        return this.buttonText;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getDescription() {
        return this.description;
    }

    public final Map<String, String> component4() {
        return this.standardEventAttributes;
    }

    public final Map<String, Number> component5() {
        return this.standardEventMetrics;
    }

    public final Spotlight copy(String feature, String buttonText, String description, Map<String, String> standardEventAttributes, Map<String, ? extends Number> standardEventMetrics) {
        Intrinsics.checkNotNullParameter(feature, "feature");
        Intrinsics.checkNotNullParameter(buttonText, "buttonText");
        Intrinsics.checkNotNullParameter(description, "description");
        return new Spotlight(feature, buttonText, description, standardEventAttributes, standardEventMetrics);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Spotlight)) {
            return false;
        }
        Spotlight spotlight = (Spotlight) other;
        return Intrinsics.areEqual(this.feature, spotlight.feature) && Intrinsics.areEqual(this.buttonText, spotlight.buttonText) && Intrinsics.areEqual(this.description, spotlight.description) && Intrinsics.areEqual(this.standardEventAttributes, spotlight.standardEventAttributes) && Intrinsics.areEqual(this.standardEventMetrics, spotlight.standardEventMetrics);
    }

    public final String getButtonText() {
        return this.buttonText;
    }

    public final String getDescription() {
        return this.description;
    }

    public final String getFeature() {
        return this.feature;
    }

    public final Map<String, String> getStandardEventAttributes() {
        return this.standardEventAttributes;
    }

    public final Map<String, Number> getStandardEventMetrics() {
        return this.standardEventMetrics;
    }

    public int hashCode() {
        int iM = c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(this.feature.hashCode() * 31, 31, this.buttonText), 31, this.description);
        Map<String, String> map = this.standardEventAttributes;
        int iHashCode = (iM + (map == null ? 0 : map.hashCode())) * 31;
        Map<String, Number> map2 = this.standardEventMetrics;
        return iHashCode + (map2 != null ? map2.hashCode() : 0);
    }

    public String toString() {
        String str = this.feature;
        String str2 = this.buttonText;
        String str3 = this.description;
        Map<String, String> map = this.standardEventAttributes;
        Map<String, Number> map2 = this.standardEventMetrics;
        StringBuilder sbM = MetricSchema$$ExternalSyntheticOutline2.m("Spotlight(feature=", str, ", buttonText=", str2, ", description=");
        SVGParser$$ExternalSyntheticOutline0.m(sbM, str3, ", standardEventAttributes=", map, ", standardEventMetrics=");
        return AutoValue_SurfaceSizeDefinition$$ExternalSyntheticOutline0.m(CrashDetailKeys.CLOSED_PARENTHESIS, map2, sbM);
    }
}

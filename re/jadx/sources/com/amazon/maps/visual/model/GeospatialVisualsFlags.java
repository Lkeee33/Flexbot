package com.amazon.maps.visual.model;

import a.J$$ExternalSyntheticOutline0;
import androidx.appcompat.app.AppCompatDelegateImpl$$ExternalSyntheticOutline0;
import androidx.savedstate.SavedStateReader$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: GeospatialVisualsFlags.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J'\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u0010\u001a\u00020\u00032\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0012\u001a\u00020\u0013HÖ\u0081\u0004J\n\u0010\u0014\u001a\u00020\u0015HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0016"}, d2 = {"Lcom/amazon/maps/visual/model/GeospatialVisualsFlags;", "", "showBuildingEntrances", "", "showParcelAccesses", "showAlternativeParkingGuidance", "<init>", "(ZZZ)V", "getShowBuildingEntrances", "()Z", "getShowParcelAccesses", "getShowAlternativeParkingGuidance", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "", "toString", "", "VisualMapsAndroidModel_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class GeospatialVisualsFlags {
    private final boolean showAlternativeParkingGuidance;
    private final boolean showBuildingEntrances;
    private final boolean showParcelAccesses;

    public GeospatialVisualsFlags(boolean z2, boolean z3, boolean z4) {
        this.showBuildingEntrances = z2;
        this.showParcelAccesses = z3;
        this.showAlternativeParkingGuidance = z4;
    }

    public /* synthetic */ GeospatialVisualsFlags(boolean z2, boolean z3, boolean z4, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(z2, z3, (i2 & 4) != 0 ? false : z4);
    }

    public static /* synthetic */ GeospatialVisualsFlags copy$default(GeospatialVisualsFlags geospatialVisualsFlags, boolean z2, boolean z3, boolean z4, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            z2 = geospatialVisualsFlags.showBuildingEntrances;
        }
        if ((i2 & 2) != 0) {
            z3 = geospatialVisualsFlags.showParcelAccesses;
        }
        if ((i2 & 4) != 0) {
            z4 = geospatialVisualsFlags.showAlternativeParkingGuidance;
        }
        return geospatialVisualsFlags.copy(z2, z3, z4);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getShowBuildingEntrances() {
        return this.showBuildingEntrances;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getShowParcelAccesses() {
        return this.showParcelAccesses;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getShowAlternativeParkingGuidance() {
        return this.showAlternativeParkingGuidance;
    }

    public final GeospatialVisualsFlags copy(boolean showBuildingEntrances, boolean showParcelAccesses, boolean showAlternativeParkingGuidance) {
        return new GeospatialVisualsFlags(showBuildingEntrances, showParcelAccesses, showAlternativeParkingGuidance);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GeospatialVisualsFlags)) {
            return false;
        }
        GeospatialVisualsFlags geospatialVisualsFlags = (GeospatialVisualsFlags) other;
        return this.showBuildingEntrances == geospatialVisualsFlags.showBuildingEntrances && this.showParcelAccesses == geospatialVisualsFlags.showParcelAccesses && this.showAlternativeParkingGuidance == geospatialVisualsFlags.showAlternativeParkingGuidance;
    }

    public final boolean getShowAlternativeParkingGuidance() {
        return this.showAlternativeParkingGuidance;
    }

    public final boolean getShowBuildingEntrances() {
        return this.showBuildingEntrances;
    }

    public final boolean getShowParcelAccesses() {
        return this.showParcelAccesses;
    }

    public int hashCode() {
        return Boolean.hashCode(this.showAlternativeParkingGuidance) + J$$ExternalSyntheticOutline0.m(Boolean.hashCode(this.showBuildingEntrances) * 31, 31, this.showParcelAccesses);
    }

    public String toString() {
        boolean z2 = this.showBuildingEntrances;
        boolean z3 = this.showParcelAccesses;
        return AppCompatDelegateImpl$$ExternalSyntheticOutline0.m(SavedStateReader$$ExternalSyntheticOutline0.m("GeospatialVisualsFlags(showBuildingEntrances=", ", showParcelAccesses=", ", showAlternativeParkingGuidance=", z2, z3), this.showAlternativeParkingGuidance, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}

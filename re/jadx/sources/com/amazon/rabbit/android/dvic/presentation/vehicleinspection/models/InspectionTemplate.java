package com.amazon.rabbit.android.dvic.presentation.vehicleinspection.models;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.fragment.app.FragmentTransaction$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: InspectionTemplate.kt */
/* JADX INFO: loaded from: classes4.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0014\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u000e\u001a\u00020\u000fJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J#\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0001J\u0014\u0010\u0013\u001a\u00020\u000f2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0015\u001a\u00020\u0016HÖ\u0081\u0004J\n\u0010\u0017\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0018"}, d2 = {"Lcom/amazon/rabbit/android/dvic/presentation/vehicleinspection/models/InspectionTemplate;", "", "templateId", "", "locations", "", "Lcom/amazon/rabbit/android/dvic/presentation/vehicleinspection/models/Location;", "<init>", "(Ljava/lang/String;Ljava/util/List;)V", "getTemplateId", "()Ljava/lang/String;", "getLocations", "()Ljava/util/List;", "locationsNotCheckedByAVI", "isAVIEnableAndScanPresent", "", "component1", "component2", "copy", "equals", "other", "hashCode", "", "toString", "RabbitDriverToVehicle-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class InspectionTemplate {
    public static final int $stable = 8;
    private final List<Location> locations;
    private final String templateId;

    public InspectionTemplate(String templateId, List<Location> locations) {
        Intrinsics.checkNotNullParameter(templateId, "templateId");
        Intrinsics.checkNotNullParameter(locations, "locations");
        this.templateId = templateId;
        this.locations = locations;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ InspectionTemplate copy$default(InspectionTemplate inspectionTemplate, String str, List list, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = inspectionTemplate.templateId;
        }
        if ((i2 & 2) != 0) {
            list = inspectionTemplate.locations;
        }
        return inspectionTemplate.copy(str, list);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getTemplateId() {
        return this.templateId;
    }

    public final List<Location> component2() {
        return this.locations;
    }

    public final InspectionTemplate copy(String templateId, List<Location> locations) {
        Intrinsics.checkNotNullParameter(templateId, "templateId");
        Intrinsics.checkNotNullParameter(locations, "locations");
        return new InspectionTemplate(templateId, locations);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof InspectionTemplate)) {
            return false;
        }
        InspectionTemplate inspectionTemplate = (InspectionTemplate) other;
        return Intrinsics.areEqual(this.templateId, inspectionTemplate.templateId) && Intrinsics.areEqual(this.locations, inspectionTemplate.locations);
    }

    public final List<Location> getLocations() {
        return this.locations;
    }

    public final String getTemplateId() {
        return this.templateId;
    }

    public int hashCode() {
        return this.locations.hashCode() + (this.templateId.hashCode() * 31);
    }

    public final List<Location> locationsNotCheckedByAVI(boolean isAVIEnableAndScanPresent) {
        List<Location> list = this.locations;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (!((Location) obj).categoriesNotCheckedByAVI(isAVIEnableAndScanPresent).isEmpty()) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public String toString() {
        return FragmentTransaction$$ExternalSyntheticOutline0.m("InspectionTemplate(templateId=", this.templateId, ", locations=", CrashDetailKeys.CLOSED_PARENTHESIS, this.locations);
    }
}

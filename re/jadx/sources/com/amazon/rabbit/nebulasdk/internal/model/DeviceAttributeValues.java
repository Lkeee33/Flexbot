package com.amazon.rabbit.nebulasdk.internal.model;

import a.G$$ExternalSyntheticOutline0;
import a.c$$ExternalSyntheticOutline0;
import app.cash.sqldelight.ColumnAdapter;
import com.amazon.rabbit.android.keyforbusiness.lockbox.common.HandleDeliveryExceptionTask;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.nebulasdk.dao.model.NebulaLocationType;
import defpackage.MetricSchema$$ExternalSyntheticOutline3;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DeviceAttributeValues.kt */
/* JADX INFO: loaded from: classes16.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u001eB/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J;\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001b\u001a\u00020\u001cHÖ\u0081\u0004J\n\u0010\u001d\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\fR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\fR\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\f¨\u0006\u001f"}, d2 = {"Lcom/amazon/rabbit/nebulasdk/internal/model/DeviceAttributeValues;", "", "locationId", "", "locationType", "Lcom/amazon/rabbit/nebulasdk/dao/model/NebulaLocationType;", HandleDeliveryExceptionTask.KEY_ACCESS_POINT_ID, "attributeName", "attributeValue", "<init>", "(Ljava/lang/String;Lcom/amazon/rabbit/nebulasdk/dao/model/NebulaLocationType;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getLocationId", "()Ljava/lang/String;", "getLocationType", "()Lcom/amazon/rabbit/nebulasdk/dao/model/NebulaLocationType;", "getAccessPointId", "getAttributeName", "getAttributeValue", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "Adapter", "nebula-data-layer-internal.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class DeviceAttributeValues {
    private final String accessPointId;
    private final String attributeName;
    private final String attributeValue;
    private final String locationId;
    private final NebulaLocationType locationType;

    /* JADX INFO: compiled from: DeviceAttributeValues.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u001b\u0012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0004\b\u0006\u0010\u0007R\u001d\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/amazon/rabbit/nebulasdk/internal/model/DeviceAttributeValues$Adapter;", "", "locationTypeAdapter", "Lapp/cash/sqldelight/ColumnAdapter;", "Lcom/amazon/rabbit/nebulasdk/dao/model/NebulaLocationType;", "", "<init>", "(Lapp/cash/sqldelight/ColumnAdapter;)V", "getLocationTypeAdapter", "()Lapp/cash/sqldelight/ColumnAdapter;", "nebula-data-layer-internal.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Adapter {
        private final ColumnAdapter<NebulaLocationType, String> locationTypeAdapter;

        public Adapter(ColumnAdapter<NebulaLocationType, String> locationTypeAdapter) {
            Intrinsics.checkNotNullParameter(locationTypeAdapter, "locationTypeAdapter");
            this.locationTypeAdapter = locationTypeAdapter;
        }

        public final ColumnAdapter<NebulaLocationType, String> getLocationTypeAdapter() {
            return this.locationTypeAdapter;
        }
    }

    public DeviceAttributeValues(String locationId, NebulaLocationType locationType, String accessPointId, String attributeName, String attributeValue) {
        Intrinsics.checkNotNullParameter(locationId, "locationId");
        Intrinsics.checkNotNullParameter(locationType, "locationType");
        Intrinsics.checkNotNullParameter(accessPointId, "accessPointId");
        Intrinsics.checkNotNullParameter(attributeName, "attributeName");
        Intrinsics.checkNotNullParameter(attributeValue, "attributeValue");
        this.locationId = locationId;
        this.locationType = locationType;
        this.accessPointId = accessPointId;
        this.attributeName = attributeName;
        this.attributeValue = attributeValue;
    }

    public static /* synthetic */ DeviceAttributeValues copy$default(DeviceAttributeValues deviceAttributeValues, String str, NebulaLocationType nebulaLocationType, String str2, String str3, String str4, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = deviceAttributeValues.locationId;
        }
        if ((i2 & 2) != 0) {
            nebulaLocationType = deviceAttributeValues.locationType;
        }
        if ((i2 & 4) != 0) {
            str2 = deviceAttributeValues.accessPointId;
        }
        if ((i2 & 8) != 0) {
            str3 = deviceAttributeValues.attributeName;
        }
        if ((i2 & 16) != 0) {
            str4 = deviceAttributeValues.attributeValue;
        }
        String str5 = str4;
        String str6 = str2;
        return deviceAttributeValues.copy(str, nebulaLocationType, str6, str3, str5);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getLocationId() {
        return this.locationId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final NebulaLocationType getLocationType() {
        return this.locationType;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getAccessPointId() {
        return this.accessPointId;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getAttributeName() {
        return this.attributeName;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getAttributeValue() {
        return this.attributeValue;
    }

    public final DeviceAttributeValues copy(String locationId, NebulaLocationType locationType, String accessPointId, String attributeName, String attributeValue) {
        Intrinsics.checkNotNullParameter(locationId, "locationId");
        Intrinsics.checkNotNullParameter(locationType, "locationType");
        Intrinsics.checkNotNullParameter(accessPointId, "accessPointId");
        Intrinsics.checkNotNullParameter(attributeName, "attributeName");
        Intrinsics.checkNotNullParameter(attributeValue, "attributeValue");
        return new DeviceAttributeValues(locationId, locationType, accessPointId, attributeName, attributeValue);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DeviceAttributeValues)) {
            return false;
        }
        DeviceAttributeValues deviceAttributeValues = (DeviceAttributeValues) other;
        return Intrinsics.areEqual(this.locationId, deviceAttributeValues.locationId) && this.locationType == deviceAttributeValues.locationType && Intrinsics.areEqual(this.accessPointId, deviceAttributeValues.accessPointId) && Intrinsics.areEqual(this.attributeName, deviceAttributeValues.attributeName) && Intrinsics.areEqual(this.attributeValue, deviceAttributeValues.attributeValue);
    }

    public final String getAccessPointId() {
        return this.accessPointId;
    }

    public final String getAttributeName() {
        return this.attributeName;
    }

    public final String getAttributeValue() {
        return this.attributeValue;
    }

    public final String getLocationId() {
        return this.locationId;
    }

    public final NebulaLocationType getLocationType() {
        return this.locationType;
    }

    public int hashCode() {
        return this.attributeValue.hashCode() + c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m((this.locationType.hashCode() + (this.locationId.hashCode() * 31)) * 31, 31, this.accessPointId), 31, this.attributeName);
    }

    public String toString() {
        String str = this.locationId;
        NebulaLocationType nebulaLocationType = this.locationType;
        String str2 = this.accessPointId;
        String str3 = this.attributeName;
        String str4 = this.attributeValue;
        StringBuilder sb = new StringBuilder("DeviceAttributeValues(locationId=");
        sb.append(str);
        sb.append(", locationType=");
        sb.append(nebulaLocationType);
        sb.append(", accessPointId=");
        MetricSchema$$ExternalSyntheticOutline3.m(sb, str2, ", attributeName=", str3, ", attributeValue=");
        return G$$ExternalSyntheticOutline0.m(sb, str4, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}

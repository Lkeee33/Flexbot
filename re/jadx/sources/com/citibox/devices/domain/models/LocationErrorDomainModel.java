package com.citibox.devices.domain.models;

import a.G$$ExternalSyntheticOutline0;
import a.c$$ExternalSyntheticOutline0;
import androidx.core.app.NotificationCompat;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LocationErrorDomainModel.kt */
/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004¢\u0006\u0002\u0010\u0007J\u0014\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003¢\u0006\u0002\u0010\tJ\t\u0010\u000f\u001a\u00020\u0004HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0004HÆ\u0003J2\u0010\u0011\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u0004HÆ\u0001¢\u0006\u0002\u0010\u0012J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010\u0016\u001a\u00020\u0017H\u0016J\t\u0010\u0018\u001a\u00020\u0004HÖ\u0001R\u0019\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\n\n\u0002\u0010\n\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\f¨\u0006\u0019"}, d2 = {"Lcom/citibox/devices/domain/models/LocationErrorDomainModel;", "", "loc", "", "", NotificationCompat.CATEGORY_MESSAGE, "type", "([Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getLoc", "()[Ljava/lang/String;", "[Ljava/lang/String;", "getMsg", "()Ljava/lang/String;", "getType", "component1", "component2", "component3", "copy", "([Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/citibox/devices/domain/models/LocationErrorDomainModel;", "equals", "", "other", "hashCode", "", "toString", "android-lib-devices-domain"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final /* data */ class LocationErrorDomainModel {
    public final String[] loc;
    public final String msg;
    public final String type;

    public LocationErrorDomainModel(String[] loc, String msg, String type) {
        Intrinsics.checkNotNullParameter(loc, "loc");
        Intrinsics.checkNotNullParameter(msg, "msg");
        Intrinsics.checkNotNullParameter(type, "type");
        this.loc = loc;
        this.msg = msg;
        this.type = type;
    }

    public static /* synthetic */ LocationErrorDomainModel copy$default(LocationErrorDomainModel locationErrorDomainModel, String[] strArr, String str, String str2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            strArr = locationErrorDomainModel.loc;
        }
        if ((i2 & 2) != 0) {
            str = locationErrorDomainModel.msg;
        }
        if ((i2 & 4) != 0) {
            str2 = locationErrorDomainModel.type;
        }
        return locationErrorDomainModel.copy(strArr, str, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String[] getLoc() {
        return this.loc;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getMsg() {
        return this.msg;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getType() {
        return this.type;
    }

    public final LocationErrorDomainModel copy(String[] loc, String msg, String type) {
        Intrinsics.checkNotNullParameter(loc, "loc");
        Intrinsics.checkNotNullParameter(msg, "msg");
        Intrinsics.checkNotNullParameter(type, "type");
        return new LocationErrorDomainModel(loc, msg, type);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!Intrinsics.areEqual(LocationErrorDomainModel.class, other != null ? other.getClass() : null)) {
            return false;
        }
        Intrinsics.checkNotNull(other, "null cannot be cast to non-null type com.citibox.devices.domain.models.LocationErrorDomainModel");
        LocationErrorDomainModel locationErrorDomainModel = (LocationErrorDomainModel) other;
        return Arrays.equals(this.loc, locationErrorDomainModel.loc) && Intrinsics.areEqual(this.msg, locationErrorDomainModel.msg) && Intrinsics.areEqual(this.type, locationErrorDomainModel.type);
    }

    public final String[] getLoc() {
        return this.loc;
    }

    public final String getMsg() {
        return this.msg;
    }

    public final String getType() {
        return this.type;
    }

    public int hashCode() {
        return this.type.hashCode() + c$$ExternalSyntheticOutline0.m(Arrays.hashCode(this.loc) * 31, 31, this.msg);
    }

    public String toString() {
        return G$$ExternalSyntheticOutline0.m(MetricSchema$$ExternalSyntheticOutline2.m("LocationErrorDomainModel(loc=", Arrays.toString(this.loc), ", msg=", this.msg, ", type="), this.type, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}

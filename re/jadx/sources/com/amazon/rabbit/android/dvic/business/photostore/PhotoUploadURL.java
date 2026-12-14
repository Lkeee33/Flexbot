package com.amazon.rabbit.android.dvic.business.photostore;

import a.C0742g$$ExternalSyntheticOutline0;
import a.c$$ExternalSyntheticOutline0;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazonaws.services.s3.internal.Constants;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PhotoNetworking.kt */
/* JADX INFO: loaded from: classes4.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J1\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0016\u001a\u00020\u0017HÖ\u0081\u0004J\n\u0010\u0018\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006\u0019"}, d2 = {"Lcom/amazon/rabbit/android/dvic/business/photostore/PhotoUploadURL;", "", "locationId", "", "categoryId", "checklistItemId", Constants.URL_ENCODING, "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getLocationId", "()Ljava/lang/String;", "getCategoryId", "getChecklistItemId", "getUrl", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "RabbitDriverToVehicle-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class PhotoUploadURL {
    public static final int $stable = 0;
    private final String categoryId;
    private final String checklistItemId;
    private final String locationId;
    private final String url;

    public PhotoUploadURL(String locationId, String categoryId, String checklistItemId, String url) {
        Intrinsics.checkNotNullParameter(locationId, "locationId");
        Intrinsics.checkNotNullParameter(categoryId, "categoryId");
        Intrinsics.checkNotNullParameter(checklistItemId, "checklistItemId");
        Intrinsics.checkNotNullParameter(url, "url");
        this.locationId = locationId;
        this.categoryId = categoryId;
        this.checklistItemId = checklistItemId;
        this.url = url;
    }

    public static /* synthetic */ PhotoUploadURL copy$default(PhotoUploadURL photoUploadURL, String str, String str2, String str3, String str4, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = photoUploadURL.locationId;
        }
        if ((i2 & 2) != 0) {
            str2 = photoUploadURL.categoryId;
        }
        if ((i2 & 4) != 0) {
            str3 = photoUploadURL.checklistItemId;
        }
        if ((i2 & 8) != 0) {
            str4 = photoUploadURL.url;
        }
        return photoUploadURL.copy(str, str2, str3, str4);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getLocationId() {
        return this.locationId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getCategoryId() {
        return this.categoryId;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getChecklistItemId() {
        return this.checklistItemId;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getUrl() {
        return this.url;
    }

    public final PhotoUploadURL copy(String locationId, String categoryId, String checklistItemId, String url) {
        Intrinsics.checkNotNullParameter(locationId, "locationId");
        Intrinsics.checkNotNullParameter(categoryId, "categoryId");
        Intrinsics.checkNotNullParameter(checklistItemId, "checklistItemId");
        Intrinsics.checkNotNullParameter(url, "url");
        return new PhotoUploadURL(locationId, categoryId, checklistItemId, url);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PhotoUploadURL)) {
            return false;
        }
        PhotoUploadURL photoUploadURL = (PhotoUploadURL) other;
        return Intrinsics.areEqual(this.locationId, photoUploadURL.locationId) && Intrinsics.areEqual(this.categoryId, photoUploadURL.categoryId) && Intrinsics.areEqual(this.checklistItemId, photoUploadURL.checklistItemId) && Intrinsics.areEqual(this.url, photoUploadURL.url);
    }

    public final String getCategoryId() {
        return this.categoryId;
    }

    public final String getChecklistItemId() {
        return this.checklistItemId;
    }

    public final String getLocationId() {
        return this.locationId;
    }

    public final String getUrl() {
        return this.url;
    }

    public int hashCode() {
        return this.url.hashCode() + c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(this.locationId.hashCode() * 31, 31, this.categoryId), 31, this.checklistItemId);
    }

    public String toString() {
        String str = this.locationId;
        String str2 = this.categoryId;
        return C0742g$$ExternalSyntheticOutline0.m(MetricSchema$$ExternalSyntheticOutline2.m("PhotoUploadURL(locationId=", str, ", categoryId=", str2, ", checklistItemId="), this.checklistItemId, ", url=", this.url, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}

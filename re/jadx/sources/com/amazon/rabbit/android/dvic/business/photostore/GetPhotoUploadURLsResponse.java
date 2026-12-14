package com.amazon.rabbit.android.dvic.business.photostore;

import a.B$$ExternalSyntheticOutline0;
import a.D$$ExternalSyntheticOutline0;
import a.V$$ExternalSyntheticOutline0;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PhotoNetworking.kt */
/* JADX INFO: loaded from: classes4.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B1\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0005¢\u0006\u0004\b\t\u0010\nJ\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J\u0011\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0005HÆ\u0003J7\u0010\u0013\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0005HÆ\u0001J\u0014\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0017\u001a\u00020\u0018HÖ\u0081\u0004J\n\u0010\u0019\u001a\u00020\u0003HÖ\u0081\u0004R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0019\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000e¨\u0006\u001a"}, d2 = {"Lcom/amazon/rabbit/android/dvic/business/photostore/GetPhotoUploadURLsResponse;", "", "expiration", "", "photoUploadURLs", "", "Lcom/amazon/rabbit/android/dvic/business/photostore/PhotoUploadURL;", "protocolPhotoUploadURLs", "Lcom/amazon/rabbit/android/dvic/business/photostore/ProtocolPhotoUploadURL;", "<init>", "(Ljava/lang/String;Ljava/util/List;Ljava/util/List;)V", "getExpiration", "()Ljava/lang/String;", "getPhotoUploadURLs", "()Ljava/util/List;", "getProtocolPhotoUploadURLs", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "RabbitDriverToVehicle-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class GetPhotoUploadURLsResponse {
    public static final int $stable = 8;
    private final String expiration;
    private final List<PhotoUploadURL> photoUploadURLs;
    private final List<ProtocolPhotoUploadURL> protocolPhotoUploadURLs;

    public GetPhotoUploadURLsResponse(String str, List<PhotoUploadURL> photoUploadURLs, List<ProtocolPhotoUploadURL> list) {
        Intrinsics.checkNotNullParameter(photoUploadURLs, "photoUploadURLs");
        this.expiration = str;
        this.photoUploadURLs = photoUploadURLs;
        this.protocolPhotoUploadURLs = list;
    }

    public /* synthetic */ GetPhotoUploadURLsResponse(String str, List list, List list2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, list, (i2 & 4) != 0 ? null : list2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ GetPhotoUploadURLsResponse copy$default(GetPhotoUploadURLsResponse getPhotoUploadURLsResponse, String str, List list, List list2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = getPhotoUploadURLsResponse.expiration;
        }
        if ((i2 & 2) != 0) {
            list = getPhotoUploadURLsResponse.photoUploadURLs;
        }
        if ((i2 & 4) != 0) {
            list2 = getPhotoUploadURLsResponse.protocolPhotoUploadURLs;
        }
        return getPhotoUploadURLsResponse.copy(str, list, list2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getExpiration() {
        return this.expiration;
    }

    public final List<PhotoUploadURL> component2() {
        return this.photoUploadURLs;
    }

    public final List<ProtocolPhotoUploadURL> component3() {
        return this.protocolPhotoUploadURLs;
    }

    public final GetPhotoUploadURLsResponse copy(String expiration, List<PhotoUploadURL> photoUploadURLs, List<ProtocolPhotoUploadURL> protocolPhotoUploadURLs) {
        Intrinsics.checkNotNullParameter(photoUploadURLs, "photoUploadURLs");
        return new GetPhotoUploadURLsResponse(expiration, photoUploadURLs, protocolPhotoUploadURLs);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GetPhotoUploadURLsResponse)) {
            return false;
        }
        GetPhotoUploadURLsResponse getPhotoUploadURLsResponse = (GetPhotoUploadURLsResponse) other;
        return Intrinsics.areEqual(this.expiration, getPhotoUploadURLsResponse.expiration) && Intrinsics.areEqual(this.photoUploadURLs, getPhotoUploadURLsResponse.photoUploadURLs) && Intrinsics.areEqual(this.protocolPhotoUploadURLs, getPhotoUploadURLsResponse.protocolPhotoUploadURLs);
    }

    public final String getExpiration() {
        return this.expiration;
    }

    public final List<PhotoUploadURL> getPhotoUploadURLs() {
        return this.photoUploadURLs;
    }

    public final List<ProtocolPhotoUploadURL> getProtocolPhotoUploadURLs() {
        return this.protocolPhotoUploadURLs;
    }

    public int hashCode() {
        String str = this.expiration;
        int iM = B$$ExternalSyntheticOutline0.m((str == null ? 0 : str.hashCode()) * 31, 31, this.photoUploadURLs);
        List<ProtocolPhotoUploadURL> list = this.protocolPhotoUploadURLs;
        return iM + (list != null ? list.hashCode() : 0);
    }

    public String toString() {
        String str = this.expiration;
        List<PhotoUploadURL> list = this.photoUploadURLs;
        return D$$ExternalSyntheticOutline0.m(V$$ExternalSyntheticOutline0.m("GetPhotoUploadURLsResponse(expiration=", str, ", photoUploadURLs=", ", protocolPhotoUploadURLs=", list), this.protocolPhotoUploadURLs, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}

package com.amazon.geospatial.offline.discovery;

import a.D$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazonaws.services.s3.internal.Constants;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DiscoveryManagerDataClasses.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B+\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0006HÆ\u0003J3\u0010\u0011\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0006HÆ\u0001J\u0014\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0015\u001a\u00020\u0016HÖ\u0081\u0004J\n\u0010\u0017\u001a\u00020\u0003HÖ\u0081\u0004R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0019\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0018"}, d2 = {"Lcom/amazon/geospatial/offline/discovery/NavpackCells;", "", Constants.URL_ENCODING, "", "httpMethod", "requiredHeaders", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "getUrl", "()Ljava/lang/String;", "getHttpMethod", "getRequiredHeaders", "()Ljava/util/List;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "GeospatialAndroidSDK_ProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class NavpackCells {
    private final String httpMethod;
    private final List<String> requiredHeaders;
    private final String url;

    public NavpackCells(String str, String str2, List<String> list) {
        this.url = str;
        this.httpMethod = str2;
        this.requiredHeaders = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ NavpackCells copy$default(NavpackCells navpackCells, String str, String str2, List list, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = navpackCells.url;
        }
        if ((i2 & 2) != 0) {
            str2 = navpackCells.httpMethod;
        }
        if ((i2 & 4) != 0) {
            list = navpackCells.requiredHeaders;
        }
        return navpackCells.copy(str, str2, list);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getUrl() {
        return this.url;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getHttpMethod() {
        return this.httpMethod;
    }

    public final List<String> component3() {
        return this.requiredHeaders;
    }

    public final NavpackCells copy(String url, String httpMethod, List<String> requiredHeaders) {
        return new NavpackCells(url, httpMethod, requiredHeaders);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof NavpackCells)) {
            return false;
        }
        NavpackCells navpackCells = (NavpackCells) other;
        return Intrinsics.areEqual(this.url, navpackCells.url) && Intrinsics.areEqual(this.httpMethod, navpackCells.httpMethod) && Intrinsics.areEqual(this.requiredHeaders, navpackCells.requiredHeaders);
    }

    public final String getHttpMethod() {
        return this.httpMethod;
    }

    public final List<String> getRequiredHeaders() {
        return this.requiredHeaders;
    }

    public final String getUrl() {
        return this.url;
    }

    public int hashCode() {
        String str = this.url;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.httpMethod;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        List<String> list = this.requiredHeaders;
        return iHashCode2 + (list != null ? list.hashCode() : 0);
    }

    public String toString() {
        String str = this.url;
        String str2 = this.httpMethod;
        return D$$ExternalSyntheticOutline0.m(MetricSchema$$ExternalSyntheticOutline2.m("NavpackCells(url=", str, ", httpMethod=", str2, ", requiredHeaders="), this.requiredHeaders, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}

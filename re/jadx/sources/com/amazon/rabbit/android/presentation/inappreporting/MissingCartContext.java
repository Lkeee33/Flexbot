package com.amazon.rabbit.android.presentation.inappreporting;

import a.D$$ExternalSyntheticOutline0;
import a.c$$ExternalSyntheticOutline0;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MissingCartContext.kt */
/* JADX INFO: loaded from: classes9.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u0006¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00030\u0006HÆ\u0003J-\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u0006HÆ\u0001J\u0014\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0015\u001a\u00020\u0016HÖ\u0081\u0004J\n\u0010\u0017\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0018"}, d2 = {"Lcom/amazon/rabbit/android/presentation/inappreporting/MissingCartContext;", "", "routeId", "", "stagingArea", "cartCodes", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "getRouteId", "()Ljava/lang/String;", "getStagingArea", "getCartCodes", "()Ljava/util/List;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class MissingCartContext {
    public static final int $stable = 8;
    private final List<String> cartCodes;
    private final String routeId;
    private final String stagingArea;

    public MissingCartContext(String routeId, String stagingArea, List<String> cartCodes) {
        Intrinsics.checkNotNullParameter(routeId, "routeId");
        Intrinsics.checkNotNullParameter(stagingArea, "stagingArea");
        Intrinsics.checkNotNullParameter(cartCodes, "cartCodes");
        this.routeId = routeId;
        this.stagingArea = stagingArea;
        this.cartCodes = cartCodes;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ MissingCartContext copy$default(MissingCartContext missingCartContext, String str, String str2, List list, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = missingCartContext.routeId;
        }
        if ((i2 & 2) != 0) {
            str2 = missingCartContext.stagingArea;
        }
        if ((i2 & 4) != 0) {
            list = missingCartContext.cartCodes;
        }
        return missingCartContext.copy(str, str2, list);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getRouteId() {
        return this.routeId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getStagingArea() {
        return this.stagingArea;
    }

    public final List<String> component3() {
        return this.cartCodes;
    }

    public final MissingCartContext copy(String routeId, String stagingArea, List<String> cartCodes) {
        Intrinsics.checkNotNullParameter(routeId, "routeId");
        Intrinsics.checkNotNullParameter(stagingArea, "stagingArea");
        Intrinsics.checkNotNullParameter(cartCodes, "cartCodes");
        return new MissingCartContext(routeId, stagingArea, cartCodes);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MissingCartContext)) {
            return false;
        }
        MissingCartContext missingCartContext = (MissingCartContext) other;
        return Intrinsics.areEqual(this.routeId, missingCartContext.routeId) && Intrinsics.areEqual(this.stagingArea, missingCartContext.stagingArea) && Intrinsics.areEqual(this.cartCodes, missingCartContext.cartCodes);
    }

    public final List<String> getCartCodes() {
        return this.cartCodes;
    }

    public final String getRouteId() {
        return this.routeId;
    }

    public final String getStagingArea() {
        return this.stagingArea;
    }

    public int hashCode() {
        return this.cartCodes.hashCode() + c$$ExternalSyntheticOutline0.m(this.routeId.hashCode() * 31, 31, this.stagingArea);
    }

    public String toString() {
        String str = this.routeId;
        String str2 = this.stagingArea;
        return D$$ExternalSyntheticOutline0.m(MetricSchema$$ExternalSyntheticOutline2.m("MissingCartContext(routeId=", str, ", stagingArea=", str2, ", cartCodes="), this.cartCodes, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}

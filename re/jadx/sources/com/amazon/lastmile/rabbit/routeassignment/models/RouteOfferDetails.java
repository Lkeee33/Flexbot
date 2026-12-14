package com.amazon.lastmile.rabbit.routeassignment.models;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.JsonObject;

/* JADX INFO: compiled from: RouteOffer.kt */
/* JADX INFO: loaded from: classes25.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/amazon/lastmile/rabbit/routeassignment/models/RouteOfferDetails;", "Lcom/amazon/lastmile/rabbit/routeassignment/models/BaseProviderModel;", "jsonObject", "Lkotlinx/serialization/json/JsonObject;", "<init>", "(Lkotlinx/serialization/json/JsonObject;)V", "getJsonObject", "()Lkotlinx/serialization/json/JsonObject;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "route-assignment-public.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class RouteOfferDetails implements BaseProviderModel {
    public static final int $stable = 8;
    private final JsonObject jsonObject;

    public RouteOfferDetails(JsonObject jsonObject) {
        Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
        this.jsonObject = jsonObject;
    }

    public static /* synthetic */ RouteOfferDetails copy$default(RouteOfferDetails routeOfferDetails, JsonObject jsonObject, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            jsonObject = routeOfferDetails.jsonObject;
        }
        return routeOfferDetails.copy(jsonObject);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final JsonObject getJsonObject() {
        return this.jsonObject;
    }

    public final RouteOfferDetails copy(JsonObject jsonObject) {
        Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
        return new RouteOfferDetails(jsonObject);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof RouteOfferDetails) && Intrinsics.areEqual(this.jsonObject, ((RouteOfferDetails) other).jsonObject);
    }

    public final JsonObject getJsonObject() {
        return this.jsonObject;
    }

    public int hashCode() {
        return this.jsonObject.hashCode();
    }

    public String toString() {
        return "RouteOfferDetails(jsonObject=" + this.jsonObject + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}

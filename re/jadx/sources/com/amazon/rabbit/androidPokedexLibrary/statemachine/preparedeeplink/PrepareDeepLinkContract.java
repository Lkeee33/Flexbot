package com.amazon.rabbit.androidPokedexLibrary.statemachine.preparedeeplink;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.android.startup.base.StartupStateMachineLaunchActivity;
import com.amazon.rabbit.androidPokedexLibrary.statemachine.fetchandshow.FetchAndShowContract;
import com.google.gson.JsonObject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PrepareDeepLinkContract.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0012\u001a\u00020\u0013HÖ\u0081\u0004J\n\u0010\u0014\u001a\u00020\u0015HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/amazon/rabbit/androidPokedexLibrary/statemachine/preparedeeplink/PrepareDeepLinkContract;", "", StartupStateMachineLaunchActivity.DEEP_LINK, "Lcom/google/gson/JsonObject;", "fetchAndShowContract", "Lcom/amazon/rabbit/androidPokedexLibrary/statemachine/fetchandshow/FetchAndShowContract;", "<init>", "(Lcom/google/gson/JsonObject;Lcom/amazon/rabbit/androidPokedexLibrary/statemachine/fetchandshow/FetchAndShowContract;)V", "getDeepLink", "()Lcom/google/gson/JsonObject;", "getFetchAndShowContract", "()Lcom/amazon/rabbit/androidPokedexLibrary/statemachine/fetchandshow/FetchAndShowContract;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "AndroidPokedexLibrary_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class PrepareDeepLinkContract {
    private final JsonObject deepLink;
    private final FetchAndShowContract fetchAndShowContract;

    public PrepareDeepLinkContract(JsonObject deepLink, FetchAndShowContract fetchAndShowContract) {
        Intrinsics.checkNotNullParameter(deepLink, "deepLink");
        Intrinsics.checkNotNullParameter(fetchAndShowContract, "fetchAndShowContract");
        this.deepLink = deepLink;
        this.fetchAndShowContract = fetchAndShowContract;
    }

    public static /* synthetic */ PrepareDeepLinkContract copy$default(PrepareDeepLinkContract prepareDeepLinkContract, JsonObject jsonObject, FetchAndShowContract fetchAndShowContract, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            jsonObject = prepareDeepLinkContract.deepLink;
        }
        if ((i2 & 2) != 0) {
            fetchAndShowContract = prepareDeepLinkContract.fetchAndShowContract;
        }
        return prepareDeepLinkContract.copy(jsonObject, fetchAndShowContract);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final JsonObject getDeepLink() {
        return this.deepLink;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final FetchAndShowContract getFetchAndShowContract() {
        return this.fetchAndShowContract;
    }

    public final PrepareDeepLinkContract copy(JsonObject deepLink, FetchAndShowContract fetchAndShowContract) {
        Intrinsics.checkNotNullParameter(deepLink, "deepLink");
        Intrinsics.checkNotNullParameter(fetchAndShowContract, "fetchAndShowContract");
        return new PrepareDeepLinkContract(deepLink, fetchAndShowContract);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PrepareDeepLinkContract)) {
            return false;
        }
        PrepareDeepLinkContract prepareDeepLinkContract = (PrepareDeepLinkContract) other;
        return Intrinsics.areEqual(this.deepLink, prepareDeepLinkContract.deepLink) && Intrinsics.areEqual(this.fetchAndShowContract, prepareDeepLinkContract.fetchAndShowContract);
    }

    public final JsonObject getDeepLink() {
        return this.deepLink;
    }

    public final FetchAndShowContract getFetchAndShowContract() {
        return this.fetchAndShowContract;
    }

    public int hashCode() {
        return this.fetchAndShowContract.hashCode() + (this.deepLink.hashCode() * 31);
    }

    public String toString() {
        return "PrepareDeepLinkContract(deepLink=" + this.deepLink + ", fetchAndShowContract=" + this.fetchAndShowContract + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}

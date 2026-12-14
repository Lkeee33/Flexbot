package com.amazon.rabbit.android.guidance.spotlight.bric;

import com.amazon.identity.auth.device.token.j$a$$ExternalSyntheticOutline1;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ShowSpotlightContract.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B!\u0012\u0018\u0010\u0002\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00040\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u001b\u0010\u000b\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00040\u0003HÆ\u0003J%\u0010\f\u001a\u00020\u00002\u001a\b\u0002\u0010\u0002\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00040\u0003HÆ\u0001J\u0014\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004J\n\u0010\u0012\u001a\u00020\u0005HÖ\u0081\u0004R#\u0010\u0002\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0013"}, d2 = {"Lcom/amazon/rabbit/android/guidance/spotlight/bric/ShowSpotlightContract;", "", "spotlights", "", "Lkotlin/Pair;", "", "Lcom/amazon/rabbit/android/guidance/spotlight/bric/Spotlight;", "<init>", "(Ljava/util/List;)V", "getSpotlights", "()Ljava/util/List;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "RabbitAndroidGuidance_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class ShowSpotlightContract {
    private final List<Pair<String, Spotlight>> spotlights;

    public ShowSpotlightContract(List<Pair<String, Spotlight>> spotlights) {
        Intrinsics.checkNotNullParameter(spotlights, "spotlights");
        this.spotlights = spotlights;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ShowSpotlightContract copy$default(ShowSpotlightContract showSpotlightContract, List list, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            list = showSpotlightContract.spotlights;
        }
        return showSpotlightContract.copy(list);
    }

    public final List<Pair<String, Spotlight>> component1() {
        return this.spotlights;
    }

    public final ShowSpotlightContract copy(List<Pair<String, Spotlight>> spotlights) {
        Intrinsics.checkNotNullParameter(spotlights, "spotlights");
        return new ShowSpotlightContract(spotlights);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof ShowSpotlightContract) && Intrinsics.areEqual(this.spotlights, ((ShowSpotlightContract) other).spotlights);
    }

    public final List<Pair<String, Spotlight>> getSpotlights() {
        return this.spotlights;
    }

    public int hashCode() {
        return this.spotlights.hashCode();
    }

    public String toString() {
        return j$a$$ExternalSyntheticOutline1.m("ShowSpotlightContract(spotlights=", CrashDetailKeys.CLOSED_PARENTHESIS, this.spotlights);
    }
}

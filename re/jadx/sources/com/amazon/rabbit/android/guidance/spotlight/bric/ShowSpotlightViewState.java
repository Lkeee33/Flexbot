package com.amazon.rabbit.android.guidance.spotlight.bric;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ShowSpotlightInteractor.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B)\u0012\u0018\u0010\u0002\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00040\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\u001b\u0010\u000f\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00040\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\bHÆ\u0003J/\u0010\u0011\u001a\u00020\u00002\u001a\b\u0002\u0010\u0002\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00040\u00032\b\b\u0002\u0010\u0007\u001a\u00020\bHÆ\u0001J\u0014\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0015\u001a\u00020\bHÖ\u0081\u0004J\n\u0010\u0016\u001a\u00020\u0005HÖ\u0081\u0004R#\u0010\u0002\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u0017"}, d2 = {"Lcom/amazon/rabbit/android/guidance/spotlight/bric/ShowSpotlightViewState;", "", "spotlightList", "", "Lkotlin/Pair;", "", "Lcom/amazon/rabbit/android/guidance/spotlight/bric/Spotlight;", "activeSpotlightIndex", "", "<init>", "(Ljava/util/List;I)V", "getSpotlightList", "()Ljava/util/List;", "getActiveSpotlightIndex", "()I", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "RabbitAndroidGuidance_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class ShowSpotlightViewState {
    private final int activeSpotlightIndex;
    private final List<Pair<String, Spotlight>> spotlightList;

    public ShowSpotlightViewState(List<Pair<String, Spotlight>> spotlightList, int i2) {
        Intrinsics.checkNotNullParameter(spotlightList, "spotlightList");
        this.spotlightList = spotlightList;
        this.activeSpotlightIndex = i2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ShowSpotlightViewState copy$default(ShowSpotlightViewState showSpotlightViewState, List list, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            list = showSpotlightViewState.spotlightList;
        }
        if ((i3 & 2) != 0) {
            i2 = showSpotlightViewState.activeSpotlightIndex;
        }
        return showSpotlightViewState.copy(list, i2);
    }

    public final List<Pair<String, Spotlight>> component1() {
        return this.spotlightList;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getActiveSpotlightIndex() {
        return this.activeSpotlightIndex;
    }

    public final ShowSpotlightViewState copy(List<Pair<String, Spotlight>> spotlightList, int activeSpotlightIndex) {
        Intrinsics.checkNotNullParameter(spotlightList, "spotlightList");
        return new ShowSpotlightViewState(spotlightList, activeSpotlightIndex);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ShowSpotlightViewState)) {
            return false;
        }
        ShowSpotlightViewState showSpotlightViewState = (ShowSpotlightViewState) other;
        return Intrinsics.areEqual(this.spotlightList, showSpotlightViewState.spotlightList) && this.activeSpotlightIndex == showSpotlightViewState.activeSpotlightIndex;
    }

    public final int getActiveSpotlightIndex() {
        return this.activeSpotlightIndex;
    }

    public final List<Pair<String, Spotlight>> getSpotlightList() {
        return this.spotlightList;
    }

    public int hashCode() {
        return Integer.hashCode(this.activeSpotlightIndex) + (this.spotlightList.hashCode() * 31);
    }

    public String toString() {
        return "ShowSpotlightViewState(spotlightList=" + this.spotlightList + ", activeSpotlightIndex=" + this.activeSpotlightIndex + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}

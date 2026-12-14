package com.amazon.rabbit.android.network;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.facebook.react.ReactNativeHost$$ExternalSyntheticLambda0;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RecordItineraryActionsSnapshot.kt */
/* JADX INFO: loaded from: classes28.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0012\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010\u0013\u001a\u00020\u0005HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0014"}, d2 = {"Lcom/amazon/rabbit/android/network/ItineraryPosition;", "", "index", "", "id", "", "<init>", "(ILjava/lang/String;)V", "getIndex", "()I", "getId", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "RabbitAndroidFramework_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class ItineraryPosition {
    public static final int $stable = 0;
    private final String id;
    private final int index;

    public ItineraryPosition(int i2, String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        this.index = i2;
        this.id = id;
    }

    public static /* synthetic */ ItineraryPosition copy$default(ItineraryPosition itineraryPosition, int i2, String str, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i2 = itineraryPosition.index;
        }
        if ((i3 & 2) != 0) {
            str = itineraryPosition.id;
        }
        return itineraryPosition.copy(i2, str);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getIndex() {
        return this.index;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getId() {
        return this.id;
    }

    public final ItineraryPosition copy(int index, String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        return new ItineraryPosition(index, id);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ItineraryPosition)) {
            return false;
        }
        ItineraryPosition itineraryPosition = (ItineraryPosition) other;
        return this.index == itineraryPosition.index && Intrinsics.areEqual(this.id, itineraryPosition.id);
    }

    public final String getId() {
        return this.id;
    }

    public final int getIndex() {
        return this.index;
    }

    public int hashCode() {
        return this.id.hashCode() + (Integer.hashCode(this.index) * 31);
    }

    public String toString() {
        return ReactNativeHost$$ExternalSyntheticLambda0.m(this.index, "ItineraryPosition(index=", ", id=", this.id, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}

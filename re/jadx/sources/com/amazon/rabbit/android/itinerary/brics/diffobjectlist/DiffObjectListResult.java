package com.amazon.rabbit.android.itinerary.brics.diffobjectlist;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.google.gson.JsonObject;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DiffObjectListContract.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J)\u0010\r\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0014\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0011\u001a\u00020\u0012HÖ\u0081\u0004J\n\u0010\u0013\u001a\u00020\u0014HÖ\u0081\u0004R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\t¨\u0006\u0015"}, d2 = {"Lcom/amazon/rabbit/android/itinerary/brics/diffobjectlist/DiffObjectListResult;", "", "objectsChanged", "", "Lcom/google/gson/JsonObject;", "objectsRemoved", "<init>", "(Ljava/util/Set;Ljava/util/Set;)V", "getObjectsChanged", "()Ljava/util/Set;", "getObjectsRemoved", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "RabbitAndroidItinerary_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class DiffObjectListResult {
    private final Set<JsonObject> objectsChanged;
    private final Set<JsonObject> objectsRemoved;

    public DiffObjectListResult(Set<JsonObject> objectsChanged, Set<JsonObject> objectsRemoved) {
        Intrinsics.checkNotNullParameter(objectsChanged, "objectsChanged");
        Intrinsics.checkNotNullParameter(objectsRemoved, "objectsRemoved");
        this.objectsChanged = objectsChanged;
        this.objectsRemoved = objectsRemoved;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ DiffObjectListResult copy$default(DiffObjectListResult diffObjectListResult, Set set, Set set2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            set = diffObjectListResult.objectsChanged;
        }
        if ((i2 & 2) != 0) {
            set2 = diffObjectListResult.objectsRemoved;
        }
        return diffObjectListResult.copy(set, set2);
    }

    public final Set<JsonObject> component1() {
        return this.objectsChanged;
    }

    public final Set<JsonObject> component2() {
        return this.objectsRemoved;
    }

    public final DiffObjectListResult copy(Set<JsonObject> objectsChanged, Set<JsonObject> objectsRemoved) {
        Intrinsics.checkNotNullParameter(objectsChanged, "objectsChanged");
        Intrinsics.checkNotNullParameter(objectsRemoved, "objectsRemoved");
        return new DiffObjectListResult(objectsChanged, objectsRemoved);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DiffObjectListResult)) {
            return false;
        }
        DiffObjectListResult diffObjectListResult = (DiffObjectListResult) other;
        return Intrinsics.areEqual(this.objectsChanged, diffObjectListResult.objectsChanged) && Intrinsics.areEqual(this.objectsRemoved, diffObjectListResult.objectsRemoved);
    }

    public final Set<JsonObject> getObjectsChanged() {
        return this.objectsChanged;
    }

    public final Set<JsonObject> getObjectsRemoved() {
        return this.objectsRemoved;
    }

    public int hashCode() {
        return this.objectsRemoved.hashCode() + (this.objectsChanged.hashCode() * 31);
    }

    public String toString() {
        return "DiffObjectListResult(objectsChanged=" + this.objectsChanged + ", objectsRemoved=" + this.objectsRemoved + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}

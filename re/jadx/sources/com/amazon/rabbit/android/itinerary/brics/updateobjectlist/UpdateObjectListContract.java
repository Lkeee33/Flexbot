package com.amazon.rabbit.android.itinerary.brics.updateobjectlist;

import androidx.room.util.FtsTableInfo$$ExternalSyntheticOutline0;
import androidx.room.util.FtsTableInfo$$ExternalSyntheticOutline1;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.google.gson.JsonObject;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: UpdateObjectListTask.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J\u000f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J3\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0001J\u0014\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0016\u001a\u00020\u0017HÖ\u0081\u0004J\n\u0010\u0018\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\r¨\u0006\u0019"}, d2 = {"Lcom/amazon/rabbit/android/itinerary/brics/updateobjectlist/UpdateObjectListContract;", "", "objectKey", "", "objectListCurrent", "", "Lcom/google/gson/JsonObject;", "objectListUpdated", "<init>", "(Ljava/lang/String;Ljava/util/Set;Ljava/util/Set;)V", "getObjectKey", "()Ljava/lang/String;", "getObjectListCurrent", "()Ljava/util/Set;", "getObjectListUpdated", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "RabbitAndroidItinerary_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class UpdateObjectListContract {
    private final String objectKey;
    private final Set<JsonObject> objectListCurrent;
    private final Set<JsonObject> objectListUpdated;

    public UpdateObjectListContract(String objectKey, Set<JsonObject> objectListCurrent, Set<JsonObject> objectListUpdated) {
        Intrinsics.checkNotNullParameter(objectKey, "objectKey");
        Intrinsics.checkNotNullParameter(objectListCurrent, "objectListCurrent");
        Intrinsics.checkNotNullParameter(objectListUpdated, "objectListUpdated");
        this.objectKey = objectKey;
        this.objectListCurrent = objectListCurrent;
        this.objectListUpdated = objectListUpdated;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ UpdateObjectListContract copy$default(UpdateObjectListContract updateObjectListContract, String str, Set set, Set set2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = updateObjectListContract.objectKey;
        }
        if ((i2 & 2) != 0) {
            set = updateObjectListContract.objectListCurrent;
        }
        if ((i2 & 4) != 0) {
            set2 = updateObjectListContract.objectListUpdated;
        }
        return updateObjectListContract.copy(str, set, set2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getObjectKey() {
        return this.objectKey;
    }

    public final Set<JsonObject> component2() {
        return this.objectListCurrent;
    }

    public final Set<JsonObject> component3() {
        return this.objectListUpdated;
    }

    public final UpdateObjectListContract copy(String objectKey, Set<JsonObject> objectListCurrent, Set<JsonObject> objectListUpdated) {
        Intrinsics.checkNotNullParameter(objectKey, "objectKey");
        Intrinsics.checkNotNullParameter(objectListCurrent, "objectListCurrent");
        Intrinsics.checkNotNullParameter(objectListUpdated, "objectListUpdated");
        return new UpdateObjectListContract(objectKey, objectListCurrent, objectListUpdated);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UpdateObjectListContract)) {
            return false;
        }
        UpdateObjectListContract updateObjectListContract = (UpdateObjectListContract) other;
        return Intrinsics.areEqual(this.objectKey, updateObjectListContract.objectKey) && Intrinsics.areEqual(this.objectListCurrent, updateObjectListContract.objectListCurrent) && Intrinsics.areEqual(this.objectListUpdated, updateObjectListContract.objectListUpdated);
    }

    public final String getObjectKey() {
        return this.objectKey;
    }

    public final Set<JsonObject> getObjectListCurrent() {
        return this.objectListCurrent;
    }

    public final Set<JsonObject> getObjectListUpdated() {
        return this.objectListUpdated;
    }

    public int hashCode() {
        return this.objectListUpdated.hashCode() + FtsTableInfo$$ExternalSyntheticOutline0.m(this.objectListCurrent, this.objectKey.hashCode() * 31, 31);
    }

    public String toString() {
        String str = this.objectKey;
        Set<JsonObject> set = this.objectListCurrent;
        Set<JsonObject> set2 = this.objectListUpdated;
        StringBuilder sb = new StringBuilder("UpdateObjectListContract(objectKey=");
        sb.append(str);
        sb.append(", objectListCurrent=");
        sb.append(set);
        sb.append(", objectListUpdated=");
        return FtsTableInfo$$ExternalSyntheticOutline1.m(sb, set2, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}

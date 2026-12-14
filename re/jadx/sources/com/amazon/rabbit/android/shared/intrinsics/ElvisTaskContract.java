package com.amazon.rabbit.android.shared.intrinsics;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.google.gson.JsonElement;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ElvisOperationTask.kt */
/* JADX INFO: loaded from: classes11.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000b\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001f\u0010\f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004J\n\u0010\u0012\u001a\u00020\u0013HÖ\u0081\u0004R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0014"}, d2 = {"Lcom/amazon/rabbit/android/shared/intrinsics/ElvisTaskContract;", "", "firstObject", "Lcom/google/gson/JsonElement;", "secondObject", "<init>", "(Lcom/google/gson/JsonElement;Lcom/google/gson/JsonElement;)V", "getFirstObject", "()Lcom/google/gson/JsonElement;", "getSecondObject", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "RabbitAndroidCommon_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class ElvisTaskContract {
    public static final int $stable = 8;
    private final JsonElement firstObject;
    private final JsonElement secondObject;

    public ElvisTaskContract(JsonElement jsonElement, JsonElement secondObject) {
        Intrinsics.checkNotNullParameter(secondObject, "secondObject");
        this.firstObject = jsonElement;
        this.secondObject = secondObject;
    }

    public static /* synthetic */ ElvisTaskContract copy$default(ElvisTaskContract elvisTaskContract, JsonElement jsonElement, JsonElement jsonElement2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            jsonElement = elvisTaskContract.firstObject;
        }
        if ((i2 & 2) != 0) {
            jsonElement2 = elvisTaskContract.secondObject;
        }
        return elvisTaskContract.copy(jsonElement, jsonElement2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final JsonElement getFirstObject() {
        return this.firstObject;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final JsonElement getSecondObject() {
        return this.secondObject;
    }

    public final ElvisTaskContract copy(JsonElement firstObject, JsonElement secondObject) {
        Intrinsics.checkNotNullParameter(secondObject, "secondObject");
        return new ElvisTaskContract(firstObject, secondObject);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ElvisTaskContract)) {
            return false;
        }
        ElvisTaskContract elvisTaskContract = (ElvisTaskContract) other;
        return Intrinsics.areEqual(this.firstObject, elvisTaskContract.firstObject) && Intrinsics.areEqual(this.secondObject, elvisTaskContract.secondObject);
    }

    public final JsonElement getFirstObject() {
        return this.firstObject;
    }

    public final JsonElement getSecondObject() {
        return this.secondObject;
    }

    public int hashCode() {
        JsonElement jsonElement = this.firstObject;
        return this.secondObject.hashCode() + ((jsonElement == null ? 0 : jsonElement.hashCode()) * 31);
    }

    public String toString() {
        return "ElvisTaskContract(firstObject=" + this.firstObject + ", secondObject=" + this.secondObject + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}

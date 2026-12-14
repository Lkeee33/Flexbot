package com.amazon.rabbit.android.dvic.business.servicerequesttaskhandler;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.constraintlayout.core.state.Transition$$ExternalSyntheticLambda2;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.google.gson.JsonObject;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DVICServiceRequestModel.kt */
/* JADX INFO: loaded from: classes4.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0005HÆ\u0003J\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\u000fJ.\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001¢\u0006\u0002\u0010\u0015J\u0014\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0019\u001a\u00020\u0007HÖ\u0081\u0004J\n\u0010\u001a\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\n\n\u0002\u0010\u0010\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001b"}, d2 = {"Lcom/amazon/rabbit/android/dvic/business/servicerequesttaskhandler/DVICServiceRequestInput;", "", "topic", "", "requestBody", "Lcom/google/gson/JsonObject;", "maxRetries", "", "<init>", "(Ljava/lang/String;Lcom/google/gson/JsonObject;Ljava/lang/Integer;)V", "getTopic", "()Ljava/lang/String;", "getRequestBody", "()Lcom/google/gson/JsonObject;", "getMaxRetries", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "component1", "component2", "component3", "copy", "(Ljava/lang/String;Lcom/google/gson/JsonObject;Ljava/lang/Integer;)Lcom/amazon/rabbit/android/dvic/business/servicerequesttaskhandler/DVICServiceRequestInput;", "equals", "", "other", "hashCode", "toString", "RabbitDriverToVehicle-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class DVICServiceRequestInput {
    public static final int $stable = 8;
    private final Integer maxRetries;
    private final JsonObject requestBody;
    private final String topic;

    public DVICServiceRequestInput(String topic, JsonObject requestBody, Integer num) {
        Intrinsics.checkNotNullParameter(topic, "topic");
        Intrinsics.checkNotNullParameter(requestBody, "requestBody");
        this.topic = topic;
        this.requestBody = requestBody;
        this.maxRetries = num;
    }

    public /* synthetic */ DVICServiceRequestInput(String str, JsonObject jsonObject, Integer num, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, jsonObject, (i2 & 4) != 0 ? null : num);
    }

    public static /* synthetic */ DVICServiceRequestInput copy$default(DVICServiceRequestInput dVICServiceRequestInput, String str, JsonObject jsonObject, Integer num, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = dVICServiceRequestInput.topic;
        }
        if ((i2 & 2) != 0) {
            jsonObject = dVICServiceRequestInput.requestBody;
        }
        if ((i2 & 4) != 0) {
            num = dVICServiceRequestInput.maxRetries;
        }
        return dVICServiceRequestInput.copy(str, jsonObject, num);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getTopic() {
        return this.topic;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final JsonObject getRequestBody() {
        return this.requestBody;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Integer getMaxRetries() {
        return this.maxRetries;
    }

    public final DVICServiceRequestInput copy(String topic, JsonObject requestBody, Integer maxRetries) {
        Intrinsics.checkNotNullParameter(topic, "topic");
        Intrinsics.checkNotNullParameter(requestBody, "requestBody");
        return new DVICServiceRequestInput(topic, requestBody, maxRetries);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DVICServiceRequestInput)) {
            return false;
        }
        DVICServiceRequestInput dVICServiceRequestInput = (DVICServiceRequestInput) other;
        return Intrinsics.areEqual(this.topic, dVICServiceRequestInput.topic) && Intrinsics.areEqual(this.requestBody, dVICServiceRequestInput.requestBody) && Intrinsics.areEqual(this.maxRetries, dVICServiceRequestInput.maxRetries);
    }

    public final Integer getMaxRetries() {
        return this.maxRetries;
    }

    public final JsonObject getRequestBody() {
        return this.requestBody;
    }

    public final String getTopic() {
        return this.topic;
    }

    public int hashCode() {
        int iHashCode = (this.requestBody.hashCode() + (this.topic.hashCode() * 31)) * 31;
        Integer num = this.maxRetries;
        return iHashCode + (num == null ? 0 : num.hashCode());
    }

    public String toString() {
        String str = this.topic;
        JsonObject jsonObject = this.requestBody;
        Integer num = this.maxRetries;
        StringBuilder sb = new StringBuilder("DVICServiceRequestInput(topic=");
        sb.append(str);
        sb.append(", requestBody=");
        sb.append(jsonObject);
        sb.append(", maxRetries=");
        return Transition$$ExternalSyntheticLambda2.m(sb, num, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}

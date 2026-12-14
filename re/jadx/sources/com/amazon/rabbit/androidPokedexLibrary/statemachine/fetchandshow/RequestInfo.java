package com.amazon.rabbit.androidPokedexLibrary.statemachine.fetchandshow;

import a.C0742g$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.google.gson.JsonElement;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FetchAndShowContract.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J5\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0014\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0018\u001a\u00020\u0019HÖ\u0081\u0004J\n\u0010\u001a\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000bR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000b¨\u0006\u001b"}, d2 = {"Lcom/amazon/rabbit/androidPokedexLibrary/statemachine/fetchandshow/RequestInfo;", "", "topic", "", "messageContent", "Lcom/google/gson/JsonElement;", "recommendationId", "categoryName", "<init>", "(Ljava/lang/String;Lcom/google/gson/JsonElement;Ljava/lang/String;Ljava/lang/String;)V", "getTopic", "()Ljava/lang/String;", "getMessageContent", "()Lcom/google/gson/JsonElement;", "getRecommendationId", "getCategoryName", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "AndroidPokedexLibrary_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class RequestInfo {
    private final String categoryName;
    private final JsonElement messageContent;
    private final String recommendationId;
    private final String topic;

    public RequestInfo(String topic, JsonElement messageContent, String str, String str2) {
        Intrinsics.checkNotNullParameter(topic, "topic");
        Intrinsics.checkNotNullParameter(messageContent, "messageContent");
        this.topic = topic;
        this.messageContent = messageContent;
        this.recommendationId = str;
        this.categoryName = str2;
    }

    public /* synthetic */ RequestInfo(String str, JsonElement jsonElement, String str2, String str3, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, jsonElement, (i2 & 4) != 0 ? null : str2, (i2 & 8) != 0 ? null : str3);
    }

    public static /* synthetic */ RequestInfo copy$default(RequestInfo requestInfo, String str, JsonElement jsonElement, String str2, String str3, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = requestInfo.topic;
        }
        if ((i2 & 2) != 0) {
            jsonElement = requestInfo.messageContent;
        }
        if ((i2 & 4) != 0) {
            str2 = requestInfo.recommendationId;
        }
        if ((i2 & 8) != 0) {
            str3 = requestInfo.categoryName;
        }
        return requestInfo.copy(str, jsonElement, str2, str3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getTopic() {
        return this.topic;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final JsonElement getMessageContent() {
        return this.messageContent;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getRecommendationId() {
        return this.recommendationId;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getCategoryName() {
        return this.categoryName;
    }

    public final RequestInfo copy(String topic, JsonElement messageContent, String recommendationId, String categoryName) {
        Intrinsics.checkNotNullParameter(topic, "topic");
        Intrinsics.checkNotNullParameter(messageContent, "messageContent");
        return new RequestInfo(topic, messageContent, recommendationId, categoryName);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RequestInfo)) {
            return false;
        }
        RequestInfo requestInfo = (RequestInfo) other;
        return Intrinsics.areEqual(this.topic, requestInfo.topic) && Intrinsics.areEqual(this.messageContent, requestInfo.messageContent) && Intrinsics.areEqual(this.recommendationId, requestInfo.recommendationId) && Intrinsics.areEqual(this.categoryName, requestInfo.categoryName);
    }

    public final String getCategoryName() {
        return this.categoryName;
    }

    public final JsonElement getMessageContent() {
        return this.messageContent;
    }

    public final String getRecommendationId() {
        return this.recommendationId;
    }

    public final String getTopic() {
        return this.topic;
    }

    public int hashCode() {
        int iHashCode = (this.messageContent.hashCode() + (this.topic.hashCode() * 31)) * 31;
        String str = this.recommendationId;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.categoryName;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        String str = this.topic;
        JsonElement jsonElement = this.messageContent;
        String str2 = this.recommendationId;
        String str3 = this.categoryName;
        StringBuilder sb = new StringBuilder("RequestInfo(topic=");
        sb.append(str);
        sb.append(", messageContent=");
        sb.append(jsonElement);
        sb.append(", recommendationId=");
        return C0742g$$ExternalSyntheticOutline0.m(sb, str2, ", categoryName=", str3, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}

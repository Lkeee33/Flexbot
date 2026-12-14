package com.amazon.rabbit.platform.demo.models;

import a.c$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.geostudio.models.RabbitGeoStudioLaunchContext;
import com.google.gson.JsonObject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Payload.kt */
/* JADX INFO: loaded from: classes16.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0080\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0015\u001a\u00020\bHÆ\u0003J1\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\bHÆ\u0001J\u0014\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001a\u001a\u00020\u001bHÖ\u0081\u0004J\n\u0010\u001c\u001a\u00020\u0005HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u001d"}, d2 = {"Lcom/amazon/rabbit/platform/demo/models/Payload;", "", "operation", "Lcom/amazon/rabbit/platform/demo/models/RemoteOperation;", RabbitGeoStudioLaunchContext.PARAM_PATH, "", "name", "content", "Lcom/google/gson/JsonObject;", "<init>", "(Lcom/amazon/rabbit/platform/demo/models/RemoteOperation;Ljava/lang/String;Ljava/lang/String;Lcom/google/gson/JsonObject;)V", "getOperation", "()Lcom/amazon/rabbit/platform/demo/models/RemoteOperation;", "getPath", "()Ljava/lang/String;", "getName", "getContent", "()Lcom/google/gson/JsonObject;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "RabbitPlatformDemoLib-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class Payload {
    private final JsonObject content;
    private final String name;
    private final RemoteOperation operation;
    private final String path;

    public Payload(RemoteOperation operation, String path, String name, JsonObject content) {
        Intrinsics.checkNotNullParameter(operation, "operation");
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(content, "content");
        this.operation = operation;
        this.path = path;
        this.name = name;
        this.content = content;
    }

    public static /* synthetic */ Payload copy$default(Payload payload, RemoteOperation remoteOperation, String str, String str2, JsonObject jsonObject, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            remoteOperation = payload.operation;
        }
        if ((i2 & 2) != 0) {
            str = payload.path;
        }
        if ((i2 & 4) != 0) {
            str2 = payload.name;
        }
        if ((i2 & 8) != 0) {
            jsonObject = payload.content;
        }
        return payload.copy(remoteOperation, str, str2, jsonObject);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final RemoteOperation getOperation() {
        return this.operation;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getPath() {
        return this.path;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final JsonObject getContent() {
        return this.content;
    }

    public final Payload copy(RemoteOperation operation, String path, String name, JsonObject content) {
        Intrinsics.checkNotNullParameter(operation, "operation");
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(content, "content");
        return new Payload(operation, path, name, content);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Payload)) {
            return false;
        }
        Payload payload = (Payload) other;
        return this.operation == payload.operation && Intrinsics.areEqual(this.path, payload.path) && Intrinsics.areEqual(this.name, payload.name) && Intrinsics.areEqual(this.content, payload.content);
    }

    public final JsonObject getContent() {
        return this.content;
    }

    public final String getName() {
        return this.name;
    }

    public final RemoteOperation getOperation() {
        return this.operation;
    }

    public final String getPath() {
        return this.path;
    }

    public int hashCode() {
        return this.content.hashCode() + c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(this.operation.hashCode() * 31, 31, this.path), 31, this.name);
    }

    public String toString() {
        return "Payload(operation=" + this.operation + ", path=" + this.path + ", name=" + this.name + ", content=" + this.content + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}

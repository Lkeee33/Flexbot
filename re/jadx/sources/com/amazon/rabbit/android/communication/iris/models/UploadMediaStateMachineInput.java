package com.amazon.rabbit.android.communication.iris.models;

import a.D$$ExternalSyntheticOutline0;
import a.c$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FeedbackMediaModels.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u0006¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00030\u0006HÆ\u0003J-\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u0006HÆ\u0001J\u0014\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0015\u001a\u00020\u0016HÖ\u0081\u0004J\n\u0010\u0017\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0018"}, d2 = {"Lcom/amazon/rabbit/android/communication/iris/models/UploadMediaStateMachineInput;", "", "topic", "", "provider", "mediaMetadataIds", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "getTopic", "()Ljava/lang/String;", "getProvider", "getMediaMetadataIds", "()Ljava/util/List;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "RabbitFeedback-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class UploadMediaStateMachineInput {
    private final List<String> mediaMetadataIds;
    private final String provider;
    private final String topic;

    public UploadMediaStateMachineInput(String topic, String provider, List<String> mediaMetadataIds) {
        Intrinsics.checkNotNullParameter(topic, "topic");
        Intrinsics.checkNotNullParameter(provider, "provider");
        Intrinsics.checkNotNullParameter(mediaMetadataIds, "mediaMetadataIds");
        this.topic = topic;
        this.provider = provider;
        this.mediaMetadataIds = mediaMetadataIds;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ UploadMediaStateMachineInput copy$default(UploadMediaStateMachineInput uploadMediaStateMachineInput, String str, String str2, List list, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = uploadMediaStateMachineInput.topic;
        }
        if ((i2 & 2) != 0) {
            str2 = uploadMediaStateMachineInput.provider;
        }
        if ((i2 & 4) != 0) {
            list = uploadMediaStateMachineInput.mediaMetadataIds;
        }
        return uploadMediaStateMachineInput.copy(str, str2, list);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getTopic() {
        return this.topic;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getProvider() {
        return this.provider;
    }

    public final List<String> component3() {
        return this.mediaMetadataIds;
    }

    public final UploadMediaStateMachineInput copy(String topic, String provider, List<String> mediaMetadataIds) {
        Intrinsics.checkNotNullParameter(topic, "topic");
        Intrinsics.checkNotNullParameter(provider, "provider");
        Intrinsics.checkNotNullParameter(mediaMetadataIds, "mediaMetadataIds");
        return new UploadMediaStateMachineInput(topic, provider, mediaMetadataIds);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UploadMediaStateMachineInput)) {
            return false;
        }
        UploadMediaStateMachineInput uploadMediaStateMachineInput = (UploadMediaStateMachineInput) other;
        return Intrinsics.areEqual(this.topic, uploadMediaStateMachineInput.topic) && Intrinsics.areEqual(this.provider, uploadMediaStateMachineInput.provider) && Intrinsics.areEqual(this.mediaMetadataIds, uploadMediaStateMachineInput.mediaMetadataIds);
    }

    public final List<String> getMediaMetadataIds() {
        return this.mediaMetadataIds;
    }

    public final String getProvider() {
        return this.provider;
    }

    public final String getTopic() {
        return this.topic;
    }

    public int hashCode() {
        return this.mediaMetadataIds.hashCode() + c$$ExternalSyntheticOutline0.m(this.topic.hashCode() * 31, 31, this.provider);
    }

    public String toString() {
        String str = this.topic;
        String str2 = this.provider;
        return D$$ExternalSyntheticOutline0.m(MetricSchema$$ExternalSyntheticOutline2.m("UploadMediaStateMachineInput(topic=", str, ", provider=", str2, ", mediaMetadataIds="), this.mediaMetadataIds, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}

package com.amazon.rabbit.android.communication.iris.media.uploadmedia;

import a.c$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.communication.iris.models.MediaMetadata;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: UploadMediaContract.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0080\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0006HÆ\u0003J'\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0014\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0015\u001a\u00020\u0016HÖ\u0081\u0004J\n\u0010\u0017\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0018"}, d2 = {"Lcom/amazon/rabbit/android/communication/iris/media/uploadmedia/UploadMediaMessage;", "", "topic", "", "payload", "metadata", "Lcom/amazon/rabbit/android/communication/iris/models/MediaMetadata;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/amazon/rabbit/android/communication/iris/models/MediaMetadata;)V", "getTopic", "()Ljava/lang/String;", "getPayload", "getMetadata", "()Lcom/amazon/rabbit/android/communication/iris/models/MediaMetadata;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "RabbitFeedback-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class UploadMediaMessage {
    private final MediaMetadata metadata;
    private final String payload;
    private final String topic;

    public UploadMediaMessage(String topic, String payload, MediaMetadata metadata) {
        Intrinsics.checkNotNullParameter(topic, "topic");
        Intrinsics.checkNotNullParameter(payload, "payload");
        Intrinsics.checkNotNullParameter(metadata, "metadata");
        this.topic = topic;
        this.payload = payload;
        this.metadata = metadata;
    }

    public static /* synthetic */ UploadMediaMessage copy$default(UploadMediaMessage uploadMediaMessage, String str, String str2, MediaMetadata mediaMetadata, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = uploadMediaMessage.topic;
        }
        if ((i2 & 2) != 0) {
            str2 = uploadMediaMessage.payload;
        }
        if ((i2 & 4) != 0) {
            mediaMetadata = uploadMediaMessage.metadata;
        }
        return uploadMediaMessage.copy(str, str2, mediaMetadata);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getTopic() {
        return this.topic;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getPayload() {
        return this.payload;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final MediaMetadata getMetadata() {
        return this.metadata;
    }

    public final UploadMediaMessage copy(String topic, String payload, MediaMetadata metadata) {
        Intrinsics.checkNotNullParameter(topic, "topic");
        Intrinsics.checkNotNullParameter(payload, "payload");
        Intrinsics.checkNotNullParameter(metadata, "metadata");
        return new UploadMediaMessage(topic, payload, metadata);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UploadMediaMessage)) {
            return false;
        }
        UploadMediaMessage uploadMediaMessage = (UploadMediaMessage) other;
        return Intrinsics.areEqual(this.topic, uploadMediaMessage.topic) && Intrinsics.areEqual(this.payload, uploadMediaMessage.payload) && Intrinsics.areEqual(this.metadata, uploadMediaMessage.metadata);
    }

    public final MediaMetadata getMetadata() {
        return this.metadata;
    }

    public final String getPayload() {
        return this.payload;
    }

    public final String getTopic() {
        return this.topic;
    }

    public int hashCode() {
        return this.metadata.hashCode() + c$$ExternalSyntheticOutline0.m(this.topic.hashCode() * 31, 31, this.payload);
    }

    public String toString() {
        String str = this.topic;
        String str2 = this.payload;
        MediaMetadata mediaMetadata = this.metadata;
        StringBuilder sbM = MetricSchema$$ExternalSyntheticOutline2.m("UploadMediaMessage(topic=", str, ", payload=", str2, ", metadata=");
        sbM.append(mediaMetadata);
        sbM.append(CrashDetailKeys.CLOSED_PARENTHESIS);
        return sbM.toString();
    }
}

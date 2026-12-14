package com.amazon.rabbit.android.communication.iris.models;

import a.F$$ExternalSyntheticOutline1;
import a.J$$ExternalSyntheticOutline0;
import a.c$$ExternalSyntheticOutline0;
import androidx.constraintlayout.core.parser.CLElement$$ExternalSyntheticOutline0;
import androidx.media3.muxer.ByteBufferAllocator$$ExternalSyntheticLambda0;
import androidx.room.util.FtsTableInfo$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.communication.iris.media.capturemedia.CaptureMediaActivity;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FeedbackMediaModels.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b#\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BU\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\n\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0003\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000f\u001a\u00020\r¢\u0006\u0004\b\u0010\u0010\u0011J\t\u0010$\u001a\u00020\u0003HÆ\u0003J\t\u0010%\u001a\u00020\u0005HÆ\u0003J\t\u0010&\u001a\u00020\u0007HÆ\u0003J\t\u0010'\u001a\u00020\u0007HÆ\u0003J\t\u0010(\u001a\u00020\nHÆ\u0003J\t\u0010)\u001a\u00020\u0003HÆ\u0003J\t\u0010*\u001a\u00020\rHÆ\u0003J\t\u0010+\u001a\u00020\u0003HÆ\u0003J\t\u0010,\u001a\u00020\rHÆ\u0003Jc\u0010-\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\u00032\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\u00032\b\b\u0002\u0010\u000f\u001a\u00020\rHÆ\u0001J\u0014\u0010.\u001a\u00020\r2\b\u0010/\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u00100\u001a\u000201HÖ\u0081\u0004J\n\u00102\u001a\u00020\u0003HÖ\u0081\u0004R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0016\u0010\u0006\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0016\u0010\b\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0017R\u0016\u0010\t\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u001e\u0010\u000b\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u0013\"\u0004\b\u001c\u0010\u001dR\u0016\u0010\f\u001a\u00020\r8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0016\u0010\u000e\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u0013R\u001e\u0010\u000f\u001a\u00020\r8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\u001f\"\u0004\b\"\u0010#¨\u00063"}, d2 = {"Lcom/amazon/rabbit/android/communication/iris/models/MediaMetadata;", "", "mediaId", "", "mediaType", "Lcom/amazon/rabbit/android/communication/iris/models/MediaType;", "latitude", "", "longitude", "timeSinceEpochInSeconds", "", "provider", "extractExifLocationErrored", "", "mediaReferenceId", "mediaAnnotationsAdded", "<init>", "(Ljava/lang/String;Lcom/amazon/rabbit/android/communication/iris/models/MediaType;DDJLjava/lang/String;ZLjava/lang/String;Z)V", "getMediaId", "()Ljava/lang/String;", "getMediaType", "()Lcom/amazon/rabbit/android/communication/iris/models/MediaType;", "getLatitude", "()D", "getLongitude", "getTimeSinceEpochInSeconds", "()J", "getProvider", "setProvider", "(Ljava/lang/String;)V", "getExtractExifLocationErrored", "()Z", "getMediaReferenceId", "getMediaAnnotationsAdded", "setMediaAnnotationsAdded", "(Z)V", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "other", "hashCode", "", "toString", "RabbitFeedback-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class MediaMetadata {

    @SerializedName(alternate = {"extractExifLocationErrored"}, value = "ExtractExifLocationErrored")
    private final boolean extractExifLocationErrored;

    @SerializedName(alternate = {"latitude"}, value = "Latitude")
    private final double latitude;

    @SerializedName(alternate = {"longitude"}, value = "Longitude")
    private final double longitude;

    @SerializedName(alternate = {"mediaAnnotationsAdded"}, value = "MediaAnnotationsAdded")
    private boolean mediaAnnotationsAdded;

    @SerializedName(alternate = {"mediaId"}, value = "ImageId")
    private final String mediaId;

    @SerializedName(alternate = {"mediaReferenceId"}, value = CaptureMediaActivity.MEDIA_REFERENCE_ID)
    private final String mediaReferenceId;
    private final MediaType mediaType;

    @SerializedName(alternate = {"provider"}, value = "Provider")
    private String provider;

    @SerializedName(alternate = {"timeSinceEpochInSeconds"}, value = "ImageCapturedTimeInEpochSeconds")
    private final long timeSinceEpochInSeconds;

    public MediaMetadata(String mediaId, MediaType mediaType, double d2, double d3, long j2, String provider, boolean z2, String mediaReferenceId, boolean z3) {
        Intrinsics.checkNotNullParameter(mediaId, "mediaId");
        Intrinsics.checkNotNullParameter(mediaType, "mediaType");
        Intrinsics.checkNotNullParameter(provider, "provider");
        Intrinsics.checkNotNullParameter(mediaReferenceId, "mediaReferenceId");
        this.mediaId = mediaId;
        this.mediaType = mediaType;
        this.latitude = d2;
        this.longitude = d3;
        this.timeSinceEpochInSeconds = j2;
        this.provider = provider;
        this.extractExifLocationErrored = z2;
        this.mediaReferenceId = mediaReferenceId;
        this.mediaAnnotationsAdded = z3;
    }

    public /* synthetic */ MediaMetadata(String str, MediaType mediaType, double d2, double d3, long j2, String str2, boolean z2, String str3, boolean z3, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i2 & 2) != 0 ? MediaType.UNKNOWN : mediaType, d2, d3, j2, (i2 & 32) != 0 ? "" : str2, z2, str3, (i2 & 256) != 0 ? false : z3);
    }

    public static /* synthetic */ MediaMetadata copy$default(MediaMetadata mediaMetadata, String str, MediaType mediaType, double d2, double d3, long j2, String str2, boolean z2, String str3, boolean z3, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = mediaMetadata.mediaId;
        }
        if ((i2 & 2) != 0) {
            mediaType = mediaMetadata.mediaType;
        }
        if ((i2 & 4) != 0) {
            d2 = mediaMetadata.latitude;
        }
        if ((i2 & 8) != 0) {
            d3 = mediaMetadata.longitude;
        }
        if ((i2 & 16) != 0) {
            j2 = mediaMetadata.timeSinceEpochInSeconds;
        }
        if ((i2 & 32) != 0) {
            str2 = mediaMetadata.provider;
        }
        if ((i2 & 64) != 0) {
            z2 = mediaMetadata.extractExifLocationErrored;
        }
        if ((i2 & 128) != 0) {
            str3 = mediaMetadata.mediaReferenceId;
        }
        if ((i2 & 256) != 0) {
            z3 = mediaMetadata.mediaAnnotationsAdded;
        }
        long j3 = j2;
        double d4 = d3;
        double d5 = d2;
        return mediaMetadata.copy(str, mediaType, d5, d4, j3, str2, z2, str3, z3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getMediaId() {
        return this.mediaId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final MediaType getMediaType() {
        return this.mediaType;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final double getLatitude() {
        return this.latitude;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final double getLongitude() {
        return this.longitude;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final long getTimeSinceEpochInSeconds() {
        return this.timeSinceEpochInSeconds;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getProvider() {
        return this.provider;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final boolean getExtractExifLocationErrored() {
        return this.extractExifLocationErrored;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getMediaReferenceId() {
        return this.mediaReferenceId;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final boolean getMediaAnnotationsAdded() {
        return this.mediaAnnotationsAdded;
    }

    public final MediaMetadata copy(String mediaId, MediaType mediaType, double latitude, double longitude, long timeSinceEpochInSeconds, String provider, boolean extractExifLocationErrored, String mediaReferenceId, boolean mediaAnnotationsAdded) {
        Intrinsics.checkNotNullParameter(mediaId, "mediaId");
        Intrinsics.checkNotNullParameter(mediaType, "mediaType");
        Intrinsics.checkNotNullParameter(provider, "provider");
        Intrinsics.checkNotNullParameter(mediaReferenceId, "mediaReferenceId");
        return new MediaMetadata(mediaId, mediaType, latitude, longitude, timeSinceEpochInSeconds, provider, extractExifLocationErrored, mediaReferenceId, mediaAnnotationsAdded);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MediaMetadata)) {
            return false;
        }
        MediaMetadata mediaMetadata = (MediaMetadata) other;
        return Intrinsics.areEqual(this.mediaId, mediaMetadata.mediaId) && this.mediaType == mediaMetadata.mediaType && Double.compare(this.latitude, mediaMetadata.latitude) == 0 && Double.compare(this.longitude, mediaMetadata.longitude) == 0 && this.timeSinceEpochInSeconds == mediaMetadata.timeSinceEpochInSeconds && Intrinsics.areEqual(this.provider, mediaMetadata.provider) && this.extractExifLocationErrored == mediaMetadata.extractExifLocationErrored && Intrinsics.areEqual(this.mediaReferenceId, mediaMetadata.mediaReferenceId) && this.mediaAnnotationsAdded == mediaMetadata.mediaAnnotationsAdded;
    }

    public final boolean getExtractExifLocationErrored() {
        return this.extractExifLocationErrored;
    }

    public final double getLatitude() {
        return this.latitude;
    }

    public final double getLongitude() {
        return this.longitude;
    }

    public final boolean getMediaAnnotationsAdded() {
        return this.mediaAnnotationsAdded;
    }

    public final String getMediaId() {
        return this.mediaId;
    }

    public final String getMediaReferenceId() {
        return this.mediaReferenceId;
    }

    public final MediaType getMediaType() {
        return this.mediaType;
    }

    public final String getProvider() {
        return this.provider;
    }

    public final long getTimeSinceEpochInSeconds() {
        return this.timeSinceEpochInSeconds;
    }

    public int hashCode() {
        return Boolean.hashCode(this.mediaAnnotationsAdded) + c$$ExternalSyntheticOutline0.m(J$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(F$$ExternalSyntheticOutline1.m(ByteBufferAllocator$$ExternalSyntheticLambda0.m(this.longitude, ByteBufferAllocator$$ExternalSyntheticLambda0.m(this.latitude, (this.mediaType.hashCode() + (this.mediaId.hashCode() * 31)) * 31, 31), 31), 31, this.timeSinceEpochInSeconds), 31, this.provider), 31, this.extractExifLocationErrored), 31, this.mediaReferenceId);
    }

    public final void setMediaAnnotationsAdded(boolean z2) {
        this.mediaAnnotationsAdded = z2;
    }

    public final void setProvider(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.provider = str;
    }

    public String toString() {
        String str = this.mediaId;
        MediaType mediaType = this.mediaType;
        double d2 = this.latitude;
        double d3 = this.longitude;
        long j2 = this.timeSinceEpochInSeconds;
        String str2 = this.provider;
        boolean z2 = this.extractExifLocationErrored;
        String str3 = this.mediaReferenceId;
        boolean z3 = this.mediaAnnotationsAdded;
        StringBuilder sb = new StringBuilder("MediaMetadata(mediaId=");
        sb.append(str);
        sb.append(", mediaType=");
        sb.append(mediaType);
        sb.append(", latitude=");
        sb.append(d2);
        FtsTableInfo$$ExternalSyntheticOutline0.m(d3, ", longitude=", ", timeSinceEpochInSeconds=", sb);
        CLElement$$ExternalSyntheticOutline0.m(j2, ", provider=", str2, sb);
        sb.append(", extractExifLocationErrored=");
        sb.append(z2);
        sb.append(", mediaReferenceId=");
        sb.append(str3);
        sb.append(", mediaAnnotationsAdded=");
        sb.append(z3);
        sb.append(CrashDetailKeys.CLOSED_PARENTHESIS);
        return sb.toString();
    }
}

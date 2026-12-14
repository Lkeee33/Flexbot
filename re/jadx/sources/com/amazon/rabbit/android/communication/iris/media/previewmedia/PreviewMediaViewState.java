package com.amazon.rabbit.android.communication.iris.media.previewmedia;

import com.amazon.rabbit.android.communication.iris.models.MediaMetadata;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PreviewMediaInteractor.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B7\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\t\u0010\nJ\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\bHÆ\u0003J9\u0010\u0016\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\bHÆ\u0001J\u0014\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001a\u001a\u00020\u001bHÖ\u0081\u0004J\n\u0010\u001c\u001a\u00020\u0003HÖ\u0081\u0004R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u001d"}, d2 = {"Lcom/amazon/rabbit/android/communication/iris/media/previewmedia/PreviewMediaViewState;", "", "title", "", "subtitle", "mediaBytes", "", "mediaMetadata", "Lcom/amazon/rabbit/android/communication/iris/models/MediaMetadata;", "<init>", "(Ljava/lang/String;Ljava/lang/String;[BLcom/amazon/rabbit/android/communication/iris/models/MediaMetadata;)V", "getTitle", "()Ljava/lang/String;", "getSubtitle", "getMediaBytes", "()[B", "getMediaMetadata", "()Lcom/amazon/rabbit/android/communication/iris/models/MediaMetadata;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "RabbitFeedback-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class PreviewMediaViewState {
    private final byte[] mediaBytes;
    private final MediaMetadata mediaMetadata;
    private final String subtitle;
    private final String title;

    public PreviewMediaViewState() {
        this(null, null, null, null, 15, null);
    }

    public PreviewMediaViewState(String str, String str2, byte[] bArr, MediaMetadata mediaMetadata) {
        this.title = str;
        this.subtitle = str2;
        this.mediaBytes = bArr;
        this.mediaMetadata = mediaMetadata;
    }

    public /* synthetic */ PreviewMediaViewState(String str, String str2, byte[] bArr, MediaMetadata mediaMetadata, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : str, (i2 & 2) != 0 ? null : str2, (i2 & 4) != 0 ? null : bArr, (i2 & 8) != 0 ? null : mediaMetadata);
    }

    public static /* synthetic */ PreviewMediaViewState copy$default(PreviewMediaViewState previewMediaViewState, String str, String str2, byte[] bArr, MediaMetadata mediaMetadata, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = previewMediaViewState.title;
        }
        if ((i2 & 2) != 0) {
            str2 = previewMediaViewState.subtitle;
        }
        if ((i2 & 4) != 0) {
            bArr = previewMediaViewState.mediaBytes;
        }
        if ((i2 & 8) != 0) {
            mediaMetadata = previewMediaViewState.mediaMetadata;
        }
        return previewMediaViewState.copy(str, str2, bArr, mediaMetadata);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getSubtitle() {
        return this.subtitle;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final byte[] getMediaBytes() {
        return this.mediaBytes;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final MediaMetadata getMediaMetadata() {
        return this.mediaMetadata;
    }

    public final PreviewMediaViewState copy(String title, String subtitle, byte[] mediaBytes, MediaMetadata mediaMetadata) {
        return new PreviewMediaViewState(title, subtitle, mediaBytes, mediaMetadata);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PreviewMediaViewState)) {
            return false;
        }
        PreviewMediaViewState previewMediaViewState = (PreviewMediaViewState) other;
        return Intrinsics.areEqual(this.title, previewMediaViewState.title) && Intrinsics.areEqual(this.subtitle, previewMediaViewState.subtitle) && Intrinsics.areEqual(this.mediaBytes, previewMediaViewState.mediaBytes) && Intrinsics.areEqual(this.mediaMetadata, previewMediaViewState.mediaMetadata);
    }

    public final byte[] getMediaBytes() {
        return this.mediaBytes;
    }

    public final MediaMetadata getMediaMetadata() {
        return this.mediaMetadata;
    }

    public final String getSubtitle() {
        return this.subtitle;
    }

    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        String str = this.title;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.subtitle;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        byte[] bArr = this.mediaBytes;
        int iHashCode3 = (iHashCode2 + (bArr == null ? 0 : Arrays.hashCode(bArr))) * 31;
        MediaMetadata mediaMetadata = this.mediaMetadata;
        return iHashCode3 + (mediaMetadata != null ? mediaMetadata.hashCode() : 0);
    }

    public String toString() {
        String str = this.title;
        String str2 = this.subtitle;
        String string = Arrays.toString(this.mediaBytes);
        MediaMetadata mediaMetadata = this.mediaMetadata;
        StringBuilder sbM = MetricSchema$$ExternalSyntheticOutline2.m("PreviewMediaViewState(title=", str, ", subtitle=", str2, ", mediaBytes=");
        sbM.append(string);
        sbM.append(", mediaMetadata=");
        sbM.append(mediaMetadata);
        sbM.append(CrashDetailKeys.CLOSED_PARENTHESIS);
        return sbM.toString();
    }
}

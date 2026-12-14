package com.amazon.rabbit.android.communication.iris.media.capturemedia;

import a.G$$ExternalSyntheticOutline0;
import a.c$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TakePhotoTaskContract.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0080\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u000e\u0010\f\u001a\u00020\u0003HÀ\u0003¢\u0006\u0002\b\rJ\u000e\u0010\u000e\u001a\u00020\u0003HÀ\u0003¢\u0006\u0002\b\u000fJ\u000e\u0010\u0010\u001a\u00020\u0003HÀ\u0003¢\u0006\u0002\b\u0011J'\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0016\u001a\u00020\u0017HÖ\u0081\u0004J\n\u0010\u0018\u001a\u00020\u0003HÖ\u0081\u0004R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0014\u0010\u0004\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0014\u0010\u0005\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0019"}, d2 = {"Lcom/amazon/rabbit/android/communication/iris/media/capturemedia/TakePhotoTaskContract;", "", "title", "", "subtitle", "mediaReferenceId", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getTitle$RabbitFeedback_Android_release", "()Ljava/lang/String;", "getSubtitle$RabbitFeedback_Android_release", "getMediaReferenceId$RabbitFeedback_Android_release", "component1", "component1$RabbitFeedback_Android_release", "component2", "component2$RabbitFeedback_Android_release", "component3", "component3$RabbitFeedback_Android_release", "copy", "equals", "", "other", "hashCode", "", "toString", "RabbitFeedback-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class TakePhotoTaskContract {
    private final String mediaReferenceId;
    private final String subtitle;
    private final String title;

    public TakePhotoTaskContract(String title, String subtitle, String mediaReferenceId) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(subtitle, "subtitle");
        Intrinsics.checkNotNullParameter(mediaReferenceId, "mediaReferenceId");
        this.title = title;
        this.subtitle = subtitle;
        this.mediaReferenceId = mediaReferenceId;
    }

    public static /* synthetic */ TakePhotoTaskContract copy$default(TakePhotoTaskContract takePhotoTaskContract, String str, String str2, String str3, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = takePhotoTaskContract.title;
        }
        if ((i2 & 2) != 0) {
            str2 = takePhotoTaskContract.subtitle;
        }
        if ((i2 & 4) != 0) {
            str3 = takePhotoTaskContract.mediaReferenceId;
        }
        return takePhotoTaskContract.copy(str, str2, str3);
    }

    /* JADX INFO: renamed from: component1$RabbitFeedback_Android_release, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: component2$RabbitFeedback_Android_release, reason: from getter */
    public final String getSubtitle() {
        return this.subtitle;
    }

    /* JADX INFO: renamed from: component3$RabbitFeedback_Android_release, reason: from getter */
    public final String getMediaReferenceId() {
        return this.mediaReferenceId;
    }

    public final TakePhotoTaskContract copy(String title, String subtitle, String mediaReferenceId) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(subtitle, "subtitle");
        Intrinsics.checkNotNullParameter(mediaReferenceId, "mediaReferenceId");
        return new TakePhotoTaskContract(title, subtitle, mediaReferenceId);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TakePhotoTaskContract)) {
            return false;
        }
        TakePhotoTaskContract takePhotoTaskContract = (TakePhotoTaskContract) other;
        return Intrinsics.areEqual(this.title, takePhotoTaskContract.title) && Intrinsics.areEqual(this.subtitle, takePhotoTaskContract.subtitle) && Intrinsics.areEqual(this.mediaReferenceId, takePhotoTaskContract.mediaReferenceId);
    }

    public final String getMediaReferenceId$RabbitFeedback_Android_release() {
        return this.mediaReferenceId;
    }

    public final String getSubtitle$RabbitFeedback_Android_release() {
        return this.subtitle;
    }

    public final String getTitle$RabbitFeedback_Android_release() {
        return this.title;
    }

    public int hashCode() {
        return this.mediaReferenceId.hashCode() + c$$ExternalSyntheticOutline0.m(this.title.hashCode() * 31, 31, this.subtitle);
    }

    public String toString() {
        String str = this.title;
        String str2 = this.subtitle;
        return G$$ExternalSyntheticOutline0.m(MetricSchema$$ExternalSyntheticOutline2.m("TakePhotoTaskContract(title=", str, ", subtitle=", str2, ", mediaReferenceId="), this.mediaReferenceId, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}

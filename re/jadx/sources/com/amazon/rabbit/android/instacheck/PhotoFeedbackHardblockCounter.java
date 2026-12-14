package com.amazon.rabbit.android.instacheck;

import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PhotoFeedbackHardblockCounter.kt */
/* JADX INFO: loaded from: classes6.dex */
@Singleton
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0005J\u000e\u0010\n\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0005R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/amazon/rabbit/android/instacheck/PhotoFeedbackHardblockCounter;", "", "<init>", "()V", "currentPhotoId", "", "count", "", "getCount", "uniquePhotoId", "incrementCount", "RabbitAndroidInstaCheck_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class PhotoFeedbackHardblockCounter {
    private int count;
    private String currentPhotoId;

    @Inject
    public PhotoFeedbackHardblockCounter() {
    }

    public final synchronized int getCount(String uniquePhotoId) {
        try {
            Intrinsics.checkNotNullParameter(uniquePhotoId, "uniquePhotoId");
            if (!Intrinsics.areEqual(uniquePhotoId, this.currentPhotoId)) {
                this.currentPhotoId = uniquePhotoId;
                this.count = 0;
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.count;
    }

    public final synchronized int incrementCount(String uniquePhotoId) {
        int count;
        Intrinsics.checkNotNullParameter(uniquePhotoId, "uniquePhotoId");
        count = getCount(uniquePhotoId) + 1;
        this.count = count;
        return count;
    }
}

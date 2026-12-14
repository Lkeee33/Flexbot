package com.amazon.rabbit.android.motivation.download.imagecaching;

import com.amazon.rabbit.android.guidance.GuidanceActions;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: ImageCachingInteractor.kt */
/* JADX INFO: loaded from: classes28.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0001\u0004B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0001\u0005¨\u0006\u0006"}, d2 = {"Lcom/amazon/rabbit/android/motivation/download/imagecaching/ImageCachingCommand;", "", "<init>", "()V", GuidanceActions.COMPLETED, "Lcom/amazon/rabbit/android/motivation/download/imagecaching/ImageCachingCommand$Completed;", "RabbitTransporterMotivation-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class ImageCachingCommand {

    /* JADX INFO: compiled from: ImageCachingInteractor.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, d2 = {"Lcom/amazon/rabbit/android/motivation/download/imagecaching/ImageCachingCommand$Completed;", "Lcom/amazon/rabbit/android/motivation/download/imagecaching/ImageCachingCommand;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitTransporterMotivation-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Completed extends ImageCachingCommand {
        public static final Completed INSTANCE = new Completed();

        private Completed() {
            super(null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof Completed);
        }

        public int hashCode() {
            return -408415074;
        }

        public String toString() {
            return GuidanceActions.COMPLETED;
        }
    }

    private ImageCachingCommand() {
    }

    public /* synthetic */ ImageCachingCommand(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}

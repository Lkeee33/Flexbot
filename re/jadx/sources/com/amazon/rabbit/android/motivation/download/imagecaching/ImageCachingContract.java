package com.amazon.rabbit.android.motivation.download.imagecaching;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.android.motivation.data.model.MotivationalScreenType;
import com.amazon.rabbit.android.motivation.data.model.ScreenElement;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ImageCachingContract.kt */
/* JADX INFO: loaded from: classes28.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\u000e\u0010\u0002\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u0011\u0010\r\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0003HÆ\u0003J\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0006HÆ\u0003J'\u0010\u000f\u001a\u00020\u00002\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006HÆ\u0001J\u0014\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0013\u001a\u00020\u0014HÖ\u0081\u0004J\n\u0010\u0015\u001a\u00020\u0016HÖ\u0081\u0004R\u0019\u0010\u0002\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0017"}, d2 = {"Lcom/amazon/rabbit/android/motivation/download/imagecaching/ImageCachingContract;", "", "screenElements", "", "Lcom/amazon/rabbit/android/motivation/data/model/ScreenElement;", "screenType", "Lcom/amazon/rabbit/android/motivation/data/model/MotivationalScreenType;", "<init>", "(Ljava/util/List;Lcom/amazon/rabbit/android/motivation/data/model/MotivationalScreenType;)V", "getScreenElements", "()Ljava/util/List;", "getScreenType", "()Lcom/amazon/rabbit/android/motivation/data/model/MotivationalScreenType;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "RabbitTransporterMotivation-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class ImageCachingContract {
    private final List<ScreenElement> screenElements;
    private final MotivationalScreenType screenType;

    public ImageCachingContract(List<ScreenElement> screenElements, MotivationalScreenType motivationalScreenType) {
        Intrinsics.checkNotNullParameter(screenElements, "screenElements");
        this.screenElements = screenElements;
        this.screenType = motivationalScreenType;
    }

    public /* synthetic */ ImageCachingContract(List list, MotivationalScreenType motivationalScreenType, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(list, (i2 & 2) != 0 ? null : motivationalScreenType);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ImageCachingContract copy$default(ImageCachingContract imageCachingContract, List list, MotivationalScreenType motivationalScreenType, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            list = imageCachingContract.screenElements;
        }
        if ((i2 & 2) != 0) {
            motivationalScreenType = imageCachingContract.screenType;
        }
        return imageCachingContract.copy(list, motivationalScreenType);
    }

    public final List<ScreenElement> component1() {
        return this.screenElements;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final MotivationalScreenType getScreenType() {
        return this.screenType;
    }

    public final ImageCachingContract copy(List<ScreenElement> screenElements, MotivationalScreenType screenType) {
        Intrinsics.checkNotNullParameter(screenElements, "screenElements");
        return new ImageCachingContract(screenElements, screenType);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ImageCachingContract)) {
            return false;
        }
        ImageCachingContract imageCachingContract = (ImageCachingContract) other;
        return Intrinsics.areEqual(this.screenElements, imageCachingContract.screenElements) && this.screenType == imageCachingContract.screenType;
    }

    public final List<ScreenElement> getScreenElements() {
        return this.screenElements;
    }

    public final MotivationalScreenType getScreenType() {
        return this.screenType;
    }

    public int hashCode() {
        int iHashCode = this.screenElements.hashCode() * 31;
        MotivationalScreenType motivationalScreenType = this.screenType;
        return iHashCode + (motivationalScreenType == null ? 0 : motivationalScreenType.hashCode());
    }

    public String toString() {
        return "ImageCachingContract(screenElements=" + this.screenElements + ", screenType=" + this.screenType + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}

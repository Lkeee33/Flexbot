package com.amazon.rabbit.android.amxl.onroad.unifieddeliveryservices.wasteservices.scancontainerwithcamera;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ScanContainerWithCameraInteractor.kt */
/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b0\u0018\u00002\u00020\u0001:\u0002\b\tB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003R\u0012\u0010\u0004\u001a\u00020\u0005X \u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007\u0082\u0001\u0002\n\u000b¨\u0006\f"}, d2 = {"Lcom/amazon/rabbit/android/amxl/onroad/unifieddeliveryservices/wasteservices/scancontainerwithcamera/ScanContainerWithCameraViewState;", "", "<init>", "()V", "title", "", "getTitle$RabbitAMXLOnroad_Kotlin_release", "()Ljava/lang/String;", "ScanMode", "WaitForResponse", "Lcom/amazon/rabbit/android/amxl/onroad/unifieddeliveryservices/wasteservices/scancontainerwithcamera/ScanContainerWithCameraViewState$ScanMode;", "Lcom/amazon/rabbit/android/amxl/onroad/unifieddeliveryservices/wasteservices/scancontainerwithcamera/ScanContainerWithCameraViewState$WaitForResponse;", "RabbitAMXLOnroad-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class ScanContainerWithCameraViewState {

    /* JADX INFO: compiled from: ScanContainerWithCameraInteractor.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\b\u001a\u00020\u0003HÀ\u0003¢\u0006\u0002\b\tJ\u0013\u0010\n\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eHÖ\u0083\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004J\n\u0010\u0011\u001a\u00020\u0003HÖ\u0081\u0004R\u0014\u0010\u0002\u001a\u00020\u0003X\u0090\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/amazon/rabbit/android/amxl/onroad/unifieddeliveryservices/wasteservices/scancontainerwithcamera/ScanContainerWithCameraViewState$ScanMode;", "Lcom/amazon/rabbit/android/amxl/onroad/unifieddeliveryservices/wasteservices/scancontainerwithcamera/ScanContainerWithCameraViewState;", "title", "", "<init>", "(Ljava/lang/String;)V", "getTitle$RabbitAMXLOnroad_Kotlin_release", "()Ljava/lang/String;", "component1", "component1$RabbitAMXLOnroad_Kotlin_release", "copy", "equals", "", "other", "", "hashCode", "", "toString", "RabbitAMXLOnroad-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class ScanMode extends ScanContainerWithCameraViewState {
        private final String title;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ScanMode(String title) {
            super(null);
            Intrinsics.checkNotNullParameter(title, "title");
            this.title = title;
        }

        public static /* synthetic */ ScanMode copy$default(ScanMode scanMode, String str, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = scanMode.title;
            }
            return scanMode.copy(str);
        }

        /* JADX INFO: renamed from: component1$RabbitAMXLOnroad_Kotlin_release, reason: from getter */
        public final String getTitle() {
            return this.title;
        }

        public final ScanMode copy(String title) {
            Intrinsics.checkNotNullParameter(title, "title");
            return new ScanMode(title);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ScanMode) && Intrinsics.areEqual(this.title, ((ScanMode) other).title);
        }

        @Override // com.amazon.rabbit.android.amxl.onroad.unifieddeliveryservices.wasteservices.scancontainerwithcamera.ScanContainerWithCameraViewState
        public String getTitle$RabbitAMXLOnroad_Kotlin_release() {
            return this.title;
        }

        public int hashCode() {
            return this.title.hashCode();
        }

        public String toString() {
            return GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0.m("ScanMode(title=", this.title, CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    /* JADX INFO: compiled from: ScanContainerWithCameraInteractor.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\b\u001a\u00020\u0003HÀ\u0003¢\u0006\u0002\b\tJ\u0013\u0010\n\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eHÖ\u0083\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004J\n\u0010\u0011\u001a\u00020\u0003HÖ\u0081\u0004R\u0014\u0010\u0002\u001a\u00020\u0003X\u0090\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/amazon/rabbit/android/amxl/onroad/unifieddeliveryservices/wasteservices/scancontainerwithcamera/ScanContainerWithCameraViewState$WaitForResponse;", "Lcom/amazon/rabbit/android/amxl/onroad/unifieddeliveryservices/wasteservices/scancontainerwithcamera/ScanContainerWithCameraViewState;", "title", "", "<init>", "(Ljava/lang/String;)V", "getTitle$RabbitAMXLOnroad_Kotlin_release", "()Ljava/lang/String;", "component1", "component1$RabbitAMXLOnroad_Kotlin_release", "copy", "equals", "", "other", "", "hashCode", "", "toString", "RabbitAMXLOnroad-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class WaitForResponse extends ScanContainerWithCameraViewState {
        private final String title;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public WaitForResponse(String title) {
            super(null);
            Intrinsics.checkNotNullParameter(title, "title");
            this.title = title;
        }

        public static /* synthetic */ WaitForResponse copy$default(WaitForResponse waitForResponse, String str, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = waitForResponse.title;
            }
            return waitForResponse.copy(str);
        }

        /* JADX INFO: renamed from: component1$RabbitAMXLOnroad_Kotlin_release, reason: from getter */
        public final String getTitle() {
            return this.title;
        }

        public final WaitForResponse copy(String title) {
            Intrinsics.checkNotNullParameter(title, "title");
            return new WaitForResponse(title);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof WaitForResponse) && Intrinsics.areEqual(this.title, ((WaitForResponse) other).title);
        }

        @Override // com.amazon.rabbit.android.amxl.onroad.unifieddeliveryservices.wasteservices.scancontainerwithcamera.ScanContainerWithCameraViewState
        public String getTitle$RabbitAMXLOnroad_Kotlin_release() {
            return this.title;
        }

        public int hashCode() {
            return this.title.hashCode();
        }

        public String toString() {
            return GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0.m("WaitForResponse(title=", this.title, CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    private ScanContainerWithCameraViewState() {
    }

    public /* synthetic */ ScanContainerWithCameraViewState(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public abstract String getTitle$RabbitAMXLOnroad_Kotlin_release();
}

package com.amazon.rabbit.android.onroad.presentation.displayqrcode;

import android.graphics.Bitmap;
import com.amazon.identity.auth.device.token.j$a$$ExternalSyntheticOutline1;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DisplayQRCodeInteractor.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\t\u0004\u0005\u0006\u0007\b\t\n\u000b\fB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\t\r\u000e\u000f\u0010\u0011\u0012\u0013\u0014\u0015¨\u0006\u0016"}, d2 = {"Lcom/amazon/rabbit/android/onroad/presentation/displayqrcode/DisplayQRCodeEvent;", "", "<init>", "()V", "CreateBitmaps", "BitmapsCreated", "BitmapCreationFailed", "PrimaryButtonClicked", "SecondaryButtonClicked", "OnViewPaused", "OnViewResumed", "ShowQRCodeContent", "DismissQRCodeContent", "Lcom/amazon/rabbit/android/onroad/presentation/displayqrcode/DisplayQRCodeEvent$BitmapCreationFailed;", "Lcom/amazon/rabbit/android/onroad/presentation/displayqrcode/DisplayQRCodeEvent$BitmapsCreated;", "Lcom/amazon/rabbit/android/onroad/presentation/displayqrcode/DisplayQRCodeEvent$CreateBitmaps;", "Lcom/amazon/rabbit/android/onroad/presentation/displayqrcode/DisplayQRCodeEvent$DismissQRCodeContent;", "Lcom/amazon/rabbit/android/onroad/presentation/displayqrcode/DisplayQRCodeEvent$OnViewPaused;", "Lcom/amazon/rabbit/android/onroad/presentation/displayqrcode/DisplayQRCodeEvent$OnViewResumed;", "Lcom/amazon/rabbit/android/onroad/presentation/displayqrcode/DisplayQRCodeEvent$PrimaryButtonClicked;", "Lcom/amazon/rabbit/android/onroad/presentation/displayqrcode/DisplayQRCodeEvent$SecondaryButtonClicked;", "Lcom/amazon/rabbit/android/onroad/presentation/displayqrcode/DisplayQRCodeEvent$ShowQRCodeContent;", "RabbitAndroidOnRoad_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class DisplayQRCodeEvent {

    /* JADX INFO: compiled from: DisplayQRCodeInteractor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/onroad/presentation/displayqrcode/DisplayQRCodeEvent$BitmapCreationFailed;", "Lcom/amazon/rabbit/android/onroad/presentation/displayqrcode/DisplayQRCodeEvent;", "<init>", "()V", "RabbitAndroidOnRoad_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class BitmapCreationFailed extends DisplayQRCodeEvent {
        public static final BitmapCreationFailed INSTANCE = new BitmapCreationFailed();

        private BitmapCreationFailed() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: DisplayQRCodeInteractor.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0014\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÀ\u0003¢\u0006\u0002\b\nJ\u0019\u0010\u000b\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0014\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fHÖ\u0083\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004J\n\u0010\u0012\u001a\u00020\u0013HÖ\u0081\u0004R\u001a\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0014"}, d2 = {"Lcom/amazon/rabbit/android/onroad/presentation/displayqrcode/DisplayQRCodeEvent$BitmapsCreated;", "Lcom/amazon/rabbit/android/onroad/presentation/displayqrcode/DisplayQRCodeEvent;", "bitmaps", "", "Landroid/graphics/Bitmap;", "<init>", "(Ljava/util/List;)V", "getBitmaps$RabbitAndroidOnRoad_release", "()Ljava/util/List;", "component1", "component1$RabbitAndroidOnRoad_release", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitAndroidOnRoad_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class BitmapsCreated extends DisplayQRCodeEvent {
        private final List<Bitmap> bitmaps;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public BitmapsCreated(List<Bitmap> bitmaps) {
            super(null);
            Intrinsics.checkNotNullParameter(bitmaps, "bitmaps");
            this.bitmaps = bitmaps;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ BitmapsCreated copy$default(BitmapsCreated bitmapsCreated, List list, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                list = bitmapsCreated.bitmaps;
            }
            return bitmapsCreated.copy(list);
        }

        public final List<Bitmap> component1$RabbitAndroidOnRoad_release() {
            return this.bitmaps;
        }

        public final BitmapsCreated copy(List<Bitmap> bitmaps) {
            Intrinsics.checkNotNullParameter(bitmaps, "bitmaps");
            return new BitmapsCreated(bitmaps);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof BitmapsCreated) && Intrinsics.areEqual(this.bitmaps, ((BitmapsCreated) other).bitmaps);
        }

        public final List<Bitmap> getBitmaps$RabbitAndroidOnRoad_release() {
            return this.bitmaps;
        }

        public int hashCode() {
            return this.bitmaps.hashCode();
        }

        public String toString() {
            return j$a$$ExternalSyntheticOutline1.m("BitmapsCreated(bitmaps=", CrashDetailKeys.CLOSED_PARENTHESIS, this.bitmaps);
        }
    }

    /* JADX INFO: compiled from: DisplayQRCodeInteractor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/onroad/presentation/displayqrcode/DisplayQRCodeEvent$CreateBitmaps;", "Lcom/amazon/rabbit/android/onroad/presentation/displayqrcode/DisplayQRCodeEvent;", "<init>", "()V", "RabbitAndroidOnRoad_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class CreateBitmaps extends DisplayQRCodeEvent {
        public static final CreateBitmaps INSTANCE = new CreateBitmaps();

        private CreateBitmaps() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: DisplayQRCodeInteractor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/onroad/presentation/displayqrcode/DisplayQRCodeEvent$DismissQRCodeContent;", "Lcom/amazon/rabbit/android/onroad/presentation/displayqrcode/DisplayQRCodeEvent;", "<init>", "()V", "RabbitAndroidOnRoad_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class DismissQRCodeContent extends DisplayQRCodeEvent {
        public static final DismissQRCodeContent INSTANCE = new DismissQRCodeContent();

        private DismissQRCodeContent() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: DisplayQRCodeInteractor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/onroad/presentation/displayqrcode/DisplayQRCodeEvent$OnViewPaused;", "Lcom/amazon/rabbit/android/onroad/presentation/displayqrcode/DisplayQRCodeEvent;", "<init>", "()V", "RabbitAndroidOnRoad_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class OnViewPaused extends DisplayQRCodeEvent {
        public static final OnViewPaused INSTANCE = new OnViewPaused();

        private OnViewPaused() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: DisplayQRCodeInteractor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/onroad/presentation/displayqrcode/DisplayQRCodeEvent$OnViewResumed;", "Lcom/amazon/rabbit/android/onroad/presentation/displayqrcode/DisplayQRCodeEvent;", "<init>", "()V", "RabbitAndroidOnRoad_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class OnViewResumed extends DisplayQRCodeEvent {
        public static final OnViewResumed INSTANCE = new OnViewResumed();

        private OnViewResumed() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: DisplayQRCodeInteractor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/onroad/presentation/displayqrcode/DisplayQRCodeEvent$PrimaryButtonClicked;", "Lcom/amazon/rabbit/android/onroad/presentation/displayqrcode/DisplayQRCodeEvent;", "<init>", "()V", "RabbitAndroidOnRoad_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class PrimaryButtonClicked extends DisplayQRCodeEvent {
        public static final PrimaryButtonClicked INSTANCE = new PrimaryButtonClicked();

        private PrimaryButtonClicked() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: DisplayQRCodeInteractor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/onroad/presentation/displayqrcode/DisplayQRCodeEvent$SecondaryButtonClicked;", "Lcom/amazon/rabbit/android/onroad/presentation/displayqrcode/DisplayQRCodeEvent;", "<init>", "()V", "RabbitAndroidOnRoad_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class SecondaryButtonClicked extends DisplayQRCodeEvent {
        public static final SecondaryButtonClicked INSTANCE = new SecondaryButtonClicked();

        private SecondaryButtonClicked() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: DisplayQRCodeInteractor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/onroad/presentation/displayqrcode/DisplayQRCodeEvent$ShowQRCodeContent;", "Lcom/amazon/rabbit/android/onroad/presentation/displayqrcode/DisplayQRCodeEvent;", "<init>", "()V", "RabbitAndroidOnRoad_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class ShowQRCodeContent extends DisplayQRCodeEvent {
        public static final ShowQRCodeContent INSTANCE = new ShowQRCodeContent();

        private ShowQRCodeContent() {
            super(null);
        }
    }

    private DisplayQRCodeEvent() {
    }

    public /* synthetic */ DisplayQRCodeEvent(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}

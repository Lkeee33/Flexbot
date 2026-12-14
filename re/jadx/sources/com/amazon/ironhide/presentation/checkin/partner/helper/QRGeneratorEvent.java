package com.amazon.ironhide.presentation.checkin.partner.helper;

import android.graphics.Bitmap;
import com.amazon.ironhide.presentation.util.ErrorAlertContext;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: QRGeneratorInteractor.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b0\u0018\u00002\u00020\u0001:\u0007\u0004\u0005\u0006\u0007\b\t\nB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0007\u000b\f\r\u000e\u000f\u0010\u0011¨\u0006\u0012"}, d2 = {"Lcom/amazon/ironhide/presentation/checkin/partner/helper/QRGeneratorEvent;", "", "<init>", "()V", "CreateBitmap", "CallToActionButtonClicked", "PostPairingDocumentValidated", "SyncPairedProviderDetailsDocument", "PauseSyncPairedProviderDetailsDocument", "DisplayErrorAlert", "BitmapCreated", "Lcom/amazon/ironhide/presentation/checkin/partner/helper/QRGeneratorEvent$BitmapCreated;", "Lcom/amazon/ironhide/presentation/checkin/partner/helper/QRGeneratorEvent$CallToActionButtonClicked;", "Lcom/amazon/ironhide/presentation/checkin/partner/helper/QRGeneratorEvent$CreateBitmap;", "Lcom/amazon/ironhide/presentation/checkin/partner/helper/QRGeneratorEvent$DisplayErrorAlert;", "Lcom/amazon/ironhide/presentation/checkin/partner/helper/QRGeneratorEvent$PauseSyncPairedProviderDetailsDocument;", "Lcom/amazon/ironhide/presentation/checkin/partner/helper/QRGeneratorEvent$PostPairingDocumentValidated;", "Lcom/amazon/ironhide/presentation/checkin/partner/helper/QRGeneratorEvent$SyncPairedProviderDetailsDocument;", "RabbitIronhideHelper-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class QRGeneratorEvent {

    /* JADX INFO: compiled from: QRGeneratorInteractor.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0005HÆ\u0003J!\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0083\u0004J\n\u0010\u0013\u001a\u00020\u0014HÖ\u0081\u0004J\n\u0010\u0015\u001a\u00020\u0016HÖ\u0081\u0004R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0017"}, d2 = {"Lcom/amazon/ironhide/presentation/checkin/partner/helper/QRGeneratorEvent$BitmapCreated;", "Lcom/amazon/ironhide/presentation/checkin/partner/helper/QRGeneratorEvent;", "bitmap", "Landroid/graphics/Bitmap;", "errorAlertContext", "Lcom/amazon/ironhide/presentation/util/ErrorAlertContext;", "<init>", "(Landroid/graphics/Bitmap;Lcom/amazon/ironhide/presentation/util/ErrorAlertContext;)V", "getBitmap", "()Landroid/graphics/Bitmap;", "getErrorAlertContext", "()Lcom/amazon/ironhide/presentation/util/ErrorAlertContext;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitIronhideHelper-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class BitmapCreated extends QRGeneratorEvent {
        private final Bitmap bitmap;
        private final ErrorAlertContext errorAlertContext;

        public BitmapCreated(Bitmap bitmap, ErrorAlertContext errorAlertContext) {
            super(null);
            this.bitmap = bitmap;
            this.errorAlertContext = errorAlertContext;
        }

        public /* synthetic */ BitmapCreated(Bitmap bitmap, ErrorAlertContext errorAlertContext, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(bitmap, (i2 & 2) != 0 ? null : errorAlertContext);
        }

        public static /* synthetic */ BitmapCreated copy$default(BitmapCreated bitmapCreated, Bitmap bitmap, ErrorAlertContext errorAlertContext, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                bitmap = bitmapCreated.bitmap;
            }
            if ((i2 & 2) != 0) {
                errorAlertContext = bitmapCreated.errorAlertContext;
            }
            return bitmapCreated.copy(bitmap, errorAlertContext);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final Bitmap getBitmap() {
            return this.bitmap;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final ErrorAlertContext getErrorAlertContext() {
            return this.errorAlertContext;
        }

        public final BitmapCreated copy(Bitmap bitmap, ErrorAlertContext errorAlertContext) {
            return new BitmapCreated(bitmap, errorAlertContext);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof BitmapCreated)) {
                return false;
            }
            BitmapCreated bitmapCreated = (BitmapCreated) other;
            return Intrinsics.areEqual(this.bitmap, bitmapCreated.bitmap) && Intrinsics.areEqual(this.errorAlertContext, bitmapCreated.errorAlertContext);
        }

        public final Bitmap getBitmap() {
            return this.bitmap;
        }

        public final ErrorAlertContext getErrorAlertContext() {
            return this.errorAlertContext;
        }

        public int hashCode() {
            Bitmap bitmap = this.bitmap;
            int iHashCode = (bitmap == null ? 0 : bitmap.hashCode()) * 31;
            ErrorAlertContext errorAlertContext = this.errorAlertContext;
            return iHashCode + (errorAlertContext != null ? errorAlertContext.hashCode() : 0);
        }

        public String toString() {
            return "BitmapCreated(bitmap=" + this.bitmap + ", errorAlertContext=" + this.errorAlertContext + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: QRGeneratorInteractor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/ironhide/presentation/checkin/partner/helper/QRGeneratorEvent$CallToActionButtonClicked;", "Lcom/amazon/ironhide/presentation/checkin/partner/helper/QRGeneratorEvent;", "<init>", "()V", "RabbitIronhideHelper-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class CallToActionButtonClicked extends QRGeneratorEvent {
        public static final CallToActionButtonClicked INSTANCE = new CallToActionButtonClicked();

        private CallToActionButtonClicked() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: QRGeneratorInteractor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/ironhide/presentation/checkin/partner/helper/QRGeneratorEvent$CreateBitmap;", "Lcom/amazon/ironhide/presentation/checkin/partner/helper/QRGeneratorEvent;", "<init>", "()V", "RabbitIronhideHelper-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class CreateBitmap extends QRGeneratorEvent {
        public static final CreateBitmap INSTANCE = new CreateBitmap();

        private CreateBitmap() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: QRGeneratorInteractor.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/amazon/ironhide/presentation/checkin/partner/helper/QRGeneratorEvent$DisplayErrorAlert;", "Lcom/amazon/ironhide/presentation/checkin/partner/helper/QRGeneratorEvent;", "errorAlertContext", "Lcom/amazon/ironhide/presentation/util/ErrorAlertContext;", "<init>", "(Lcom/amazon/ironhide/presentation/util/ErrorAlertContext;)V", "getErrorAlertContext", "()Lcom/amazon/ironhide/presentation/util/ErrorAlertContext;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitIronhideHelper-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class DisplayErrorAlert extends QRGeneratorEvent {
        private final ErrorAlertContext errorAlertContext;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public DisplayErrorAlert(ErrorAlertContext errorAlertContext) {
            super(null);
            Intrinsics.checkNotNullParameter(errorAlertContext, "errorAlertContext");
            this.errorAlertContext = errorAlertContext;
        }

        public static /* synthetic */ DisplayErrorAlert copy$default(DisplayErrorAlert displayErrorAlert, ErrorAlertContext errorAlertContext, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                errorAlertContext = displayErrorAlert.errorAlertContext;
            }
            return displayErrorAlert.copy(errorAlertContext);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final ErrorAlertContext getErrorAlertContext() {
            return this.errorAlertContext;
        }

        public final DisplayErrorAlert copy(ErrorAlertContext errorAlertContext) {
            Intrinsics.checkNotNullParameter(errorAlertContext, "errorAlertContext");
            return new DisplayErrorAlert(errorAlertContext);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof DisplayErrorAlert) && Intrinsics.areEqual(this.errorAlertContext, ((DisplayErrorAlert) other).errorAlertContext);
        }

        public final ErrorAlertContext getErrorAlertContext() {
            return this.errorAlertContext;
        }

        public int hashCode() {
            return this.errorAlertContext.hashCode();
        }

        public String toString() {
            return "DisplayErrorAlert(errorAlertContext=" + this.errorAlertContext + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: QRGeneratorInteractor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/ironhide/presentation/checkin/partner/helper/QRGeneratorEvent$PauseSyncPairedProviderDetailsDocument;", "Lcom/amazon/ironhide/presentation/checkin/partner/helper/QRGeneratorEvent;", "<init>", "()V", "RabbitIronhideHelper-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class PauseSyncPairedProviderDetailsDocument extends QRGeneratorEvent {
        public static final PauseSyncPairedProviderDetailsDocument INSTANCE = new PauseSyncPairedProviderDetailsDocument();

        private PauseSyncPairedProviderDetailsDocument() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: QRGeneratorInteractor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/ironhide/presentation/checkin/partner/helper/QRGeneratorEvent$PostPairingDocumentValidated;", "Lcom/amazon/ironhide/presentation/checkin/partner/helper/QRGeneratorEvent;", "<init>", "()V", "RabbitIronhideHelper-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class PostPairingDocumentValidated extends QRGeneratorEvent {
        public static final PostPairingDocumentValidated INSTANCE = new PostPairingDocumentValidated();

        private PostPairingDocumentValidated() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: QRGeneratorInteractor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/ironhide/presentation/checkin/partner/helper/QRGeneratorEvent$SyncPairedProviderDetailsDocument;", "Lcom/amazon/ironhide/presentation/checkin/partner/helper/QRGeneratorEvent;", "<init>", "()V", "RabbitIronhideHelper-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class SyncPairedProviderDetailsDocument extends QRGeneratorEvent {
        public static final SyncPairedProviderDetailsDocument INSTANCE = new SyncPairedProviderDetailsDocument();

        private SyncPairedProviderDetailsDocument() {
            super(null);
        }
    }

    private QRGeneratorEvent() {
    }

    public /* synthetic */ QRGeneratorEvent(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}

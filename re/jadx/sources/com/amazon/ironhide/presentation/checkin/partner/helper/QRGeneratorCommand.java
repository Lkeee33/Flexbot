package com.amazon.ironhide.presentation.checkin.partner.helper;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.google.crypto.tink.mac.AesCmacKeyManager$$ExternalSyntheticLambda0;
import defpackage.GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: QRGeneratorInteractor.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b0\u0018\u00002\u00020\u0001:\u0005\u0004\u0005\u0006\u0007\bB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0005\t\n\u000b\f\r¨\u0006\u000e"}, d2 = {"Lcom/amazon/ironhide/presentation/checkin/partner/helper/QRGeneratorCommand;", "", "<init>", "()V", "DelegateCallToActionButtonClickToParent", "CreateBitmap", "SyncPairedProviderDetailsDocument", "PauseSyncPairedProviderDetailsDocument", "Complete", "Lcom/amazon/ironhide/presentation/checkin/partner/helper/QRGeneratorCommand$Complete;", "Lcom/amazon/ironhide/presentation/checkin/partner/helper/QRGeneratorCommand$CreateBitmap;", "Lcom/amazon/ironhide/presentation/checkin/partner/helper/QRGeneratorCommand$DelegateCallToActionButtonClickToParent;", "Lcom/amazon/ironhide/presentation/checkin/partner/helper/QRGeneratorCommand$PauseSyncPairedProviderDetailsDocument;", "Lcom/amazon/ironhide/presentation/checkin/partner/helper/QRGeneratorCommand$SyncPairedProviderDetailsDocument;", "RabbitIronhideHelper-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class QRGeneratorCommand {

    /* JADX INFO: compiled from: QRGeneratorInteractor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/ironhide/presentation/checkin/partner/helper/QRGeneratorCommand$Complete;", "Lcom/amazon/ironhide/presentation/checkin/partner/helper/QRGeneratorCommand;", "<init>", "()V", "RabbitIronhideHelper-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Complete extends QRGeneratorCommand {
        public static final Complete INSTANCE = new Complete();

        private Complete() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: QRGeneratorInteractor.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/amazon/ironhide/presentation/checkin/partner/helper/QRGeneratorCommand$CreateBitmap;", "Lcom/amazon/ironhide/presentation/checkin/partner/helper/QRGeneratorCommand;", "qrCodeString", "", "<init>", "(Ljava/lang/String;)V", "getQrCodeString", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "RabbitIronhideHelper-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class CreateBitmap extends QRGeneratorCommand {
        private final String qrCodeString;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public CreateBitmap(String qrCodeString) {
            super(null);
            Intrinsics.checkNotNullParameter(qrCodeString, "qrCodeString");
            this.qrCodeString = qrCodeString;
        }

        public static /* synthetic */ CreateBitmap copy$default(CreateBitmap createBitmap, String str, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = createBitmap.qrCodeString;
            }
            return createBitmap.copy(str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getQrCodeString() {
            return this.qrCodeString;
        }

        public final CreateBitmap copy(String qrCodeString) {
            Intrinsics.checkNotNullParameter(qrCodeString, "qrCodeString");
            return new CreateBitmap(qrCodeString);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof CreateBitmap) && Intrinsics.areEqual(this.qrCodeString, ((CreateBitmap) other).qrCodeString);
        }

        public final String getQrCodeString() {
            return this.qrCodeString;
        }

        public int hashCode() {
            return this.qrCodeString.hashCode();
        }

        public String toString() {
            return GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0.m("CreateBitmap(qrCodeString=", this.qrCodeString, CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    /* JADX INFO: compiled from: QRGeneratorInteractor.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0003HÖ\u0083\u0004J\n\u0010\r\u001a\u00020\u000eHÖ\u0081\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/amazon/ironhide/presentation/checkin/partner/helper/QRGeneratorCommand$DelegateCallToActionButtonClickToParent;", "Lcom/amazon/ironhide/presentation/checkin/partner/helper/QRGeneratorCommand;", "ctaButtonClickCallbackMetadata", "", "<init>", "(Ljava/lang/Object;)V", "getCtaButtonClickCallbackMetadata", "()Ljava/lang/Object;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "", "RabbitIronhideHelper-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class DelegateCallToActionButtonClickToParent extends QRGeneratorCommand {
        private final Object ctaButtonClickCallbackMetadata;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public DelegateCallToActionButtonClickToParent(Object ctaButtonClickCallbackMetadata) {
            super(null);
            Intrinsics.checkNotNullParameter(ctaButtonClickCallbackMetadata, "ctaButtonClickCallbackMetadata");
            this.ctaButtonClickCallbackMetadata = ctaButtonClickCallbackMetadata;
        }

        public static /* synthetic */ DelegateCallToActionButtonClickToParent copy$default(DelegateCallToActionButtonClickToParent delegateCallToActionButtonClickToParent, Object obj, int i2, Object obj2) {
            if ((i2 & 1) != 0) {
                obj = delegateCallToActionButtonClickToParent.ctaButtonClickCallbackMetadata;
            }
            return delegateCallToActionButtonClickToParent.copy(obj);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final Object getCtaButtonClickCallbackMetadata() {
            return this.ctaButtonClickCallbackMetadata;
        }

        public final DelegateCallToActionButtonClickToParent copy(Object ctaButtonClickCallbackMetadata) {
            Intrinsics.checkNotNullParameter(ctaButtonClickCallbackMetadata, "ctaButtonClickCallbackMetadata");
            return new DelegateCallToActionButtonClickToParent(ctaButtonClickCallbackMetadata);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof DelegateCallToActionButtonClickToParent) && Intrinsics.areEqual(this.ctaButtonClickCallbackMetadata, ((DelegateCallToActionButtonClickToParent) other).ctaButtonClickCallbackMetadata);
        }

        public final Object getCtaButtonClickCallbackMetadata() {
            return this.ctaButtonClickCallbackMetadata;
        }

        public int hashCode() {
            return this.ctaButtonClickCallbackMetadata.hashCode();
        }

        public String toString() {
            return AesCmacKeyManager$$ExternalSyntheticLambda0.m(this.ctaButtonClickCallbackMetadata, "DelegateCallToActionButtonClickToParent(ctaButtonClickCallbackMetadata=", CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    /* JADX INFO: compiled from: QRGeneratorInteractor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/ironhide/presentation/checkin/partner/helper/QRGeneratorCommand$PauseSyncPairedProviderDetailsDocument;", "Lcom/amazon/ironhide/presentation/checkin/partner/helper/QRGeneratorCommand;", "<init>", "()V", "RabbitIronhideHelper-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class PauseSyncPairedProviderDetailsDocument extends QRGeneratorCommand {
        public static final PauseSyncPairedProviderDetailsDocument INSTANCE = new PauseSyncPairedProviderDetailsDocument();

        private PauseSyncPairedProviderDetailsDocument() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: QRGeneratorInteractor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/ironhide/presentation/checkin/partner/helper/QRGeneratorCommand$SyncPairedProviderDetailsDocument;", "Lcom/amazon/ironhide/presentation/checkin/partner/helper/QRGeneratorCommand;", "<init>", "()V", "RabbitIronhideHelper-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class SyncPairedProviderDetailsDocument extends QRGeneratorCommand {
        public static final SyncPairedProviderDetailsDocument INSTANCE = new SyncPairedProviderDetailsDocument();

        private SyncPairedProviderDetailsDocument() {
            super(null);
        }
    }

    private QRGeneratorCommand() {
    }

    public /* synthetic */ QRGeneratorCommand(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}

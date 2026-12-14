package com.amazon.rabbit.android.presentation.capturesignature;

import a.G$$ExternalSyntheticOutline0;
import android.graphics.Bitmap;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CaptureSignatureInteractor.kt */
/* JADX INFO: loaded from: classes9.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t¨\u0006\n"}, d2 = {"Lcom/amazon/rabbit/android/presentation/capturesignature/CaptureSignatureCommand;", "", "<init>", "()V", "Complete", "CleanupSignatureImage", "SaveSignatureAsset", "Lcom/amazon/rabbit/android/presentation/capturesignature/CaptureSignatureCommand$CleanupSignatureImage;", "Lcom/amazon/rabbit/android/presentation/capturesignature/CaptureSignatureCommand$Complete;", "Lcom/amazon/rabbit/android/presentation/capturesignature/CaptureSignatureCommand$SaveSignatureAsset;", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class CaptureSignatureCommand {
    public static final int $stable = 0;

    /* JADX INFO: compiled from: CaptureSignatureInteractor.kt */
    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\b\u001a\u00020\u0003HÀ\u0003¢\u0006\u0002\b\tJ\u0013\u0010\n\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eHÖ\u0083\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004J\n\u0010\u0011\u001a\u00020\u0012HÖ\u0081\u0004R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0013"}, d2 = {"Lcom/amazon/rabbit/android/presentation/capturesignature/CaptureSignatureCommand$CleanupSignatureImage;", "Lcom/amazon/rabbit/android/presentation/capturesignature/CaptureSignatureCommand;", "signatureBitmap", "Landroid/graphics/Bitmap;", "<init>", "(Landroid/graphics/Bitmap;)V", "getSignatureBitmap$app_StandaloneDefaultPermProdRelease", "()Landroid/graphics/Bitmap;", "component1", "component1$app_StandaloneDefaultPermProdRelease", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class CleanupSignatureImage extends CaptureSignatureCommand {
        public static final int $stable = 8;
        private final Bitmap signatureBitmap;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public CleanupSignatureImage(Bitmap signatureBitmap) {
            super(null);
            Intrinsics.checkNotNullParameter(signatureBitmap, "signatureBitmap");
            this.signatureBitmap = signatureBitmap;
        }

        public static /* synthetic */ CleanupSignatureImage copy$default(CleanupSignatureImage cleanupSignatureImage, Bitmap bitmap, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                bitmap = cleanupSignatureImage.signatureBitmap;
            }
            return cleanupSignatureImage.copy(bitmap);
        }

        /* JADX INFO: renamed from: component1$app_StandaloneDefaultPermProdRelease, reason: from getter */
        public final Bitmap getSignatureBitmap() {
            return this.signatureBitmap;
        }

        public final CleanupSignatureImage copy(Bitmap signatureBitmap) {
            Intrinsics.checkNotNullParameter(signatureBitmap, "signatureBitmap");
            return new CleanupSignatureImage(signatureBitmap);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof CleanupSignatureImage) && Intrinsics.areEqual(this.signatureBitmap, ((CleanupSignatureImage) other).signatureBitmap);
        }

        public final Bitmap getSignatureBitmap$app_StandaloneDefaultPermProdRelease() {
            return this.signatureBitmap;
        }

        public int hashCode() {
            return this.signatureBitmap.hashCode();
        }

        public String toString() {
            return "CleanupSignatureImage(signatureBitmap=" + this.signatureBitmap + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: CaptureSignatureInteractor.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000e\u0010\u000e\u001a\u00020\u0003HÀ\u0003¢\u0006\u0002\b\u000fJ\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0005HÀ\u0003¢\u0006\u0002\b\u0011J\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0005HÀ\u0003¢\u0006\u0002\b\u0013J+\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0014\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018HÖ\u0083\u0004J\n\u0010\u0019\u001a\u00020\u001aHÖ\u0081\u0004J\n\u0010\u001b\u001a\u00020\u0005HÖ\u0081\u0004R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0016\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0016\u0010\u0006\u001a\u0004\u0018\u00010\u0005X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\f¨\u0006\u001c"}, d2 = {"Lcom/amazon/rabbit/android/presentation/capturesignature/CaptureSignatureCommand$Complete;", "Lcom/amazon/rabbit/android/presentation/capturesignature/CaptureSignatureCommand;", "action", "Lcom/amazon/rabbit/android/presentation/capturesignature/CaptureSignatureAction;", "signatureKey", "", "signatureMetadataKey", "<init>", "(Lcom/amazon/rabbit/android/presentation/capturesignature/CaptureSignatureAction;Ljava/lang/String;Ljava/lang/String;)V", "getAction$app_StandaloneDefaultPermProdRelease", "()Lcom/amazon/rabbit/android/presentation/capturesignature/CaptureSignatureAction;", "getSignatureKey$app_StandaloneDefaultPermProdRelease", "()Ljava/lang/String;", "getSignatureMetadataKey$app_StandaloneDefaultPermProdRelease", "component1", "component1$app_StandaloneDefaultPermProdRelease", "component2", "component2$app_StandaloneDefaultPermProdRelease", "component3", "component3$app_StandaloneDefaultPermProdRelease", "copy", "equals", "", "other", "", "hashCode", "", "toString", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Complete extends CaptureSignatureCommand {
        public static final int $stable = 0;
        private final CaptureSignatureAction action;
        private final String signatureKey;
        private final String signatureMetadataKey;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Complete(CaptureSignatureAction action, String str, String str2) {
            super(null);
            Intrinsics.checkNotNullParameter(action, "action");
            this.action = action;
            this.signatureKey = str;
            this.signatureMetadataKey = str2;
        }

        public /* synthetic */ Complete(CaptureSignatureAction captureSignatureAction, String str, String str2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(captureSignatureAction, (i2 & 2) != 0 ? null : str, (i2 & 4) != 0 ? null : str2);
        }

        public static /* synthetic */ Complete copy$default(Complete complete, CaptureSignatureAction captureSignatureAction, String str, String str2, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                captureSignatureAction = complete.action;
            }
            if ((i2 & 2) != 0) {
                str = complete.signatureKey;
            }
            if ((i2 & 4) != 0) {
                str2 = complete.signatureMetadataKey;
            }
            return complete.copy(captureSignatureAction, str, str2);
        }

        /* JADX INFO: renamed from: component1$app_StandaloneDefaultPermProdRelease, reason: from getter */
        public final CaptureSignatureAction getAction() {
            return this.action;
        }

        /* JADX INFO: renamed from: component2$app_StandaloneDefaultPermProdRelease, reason: from getter */
        public final String getSignatureKey() {
            return this.signatureKey;
        }

        /* JADX INFO: renamed from: component3$app_StandaloneDefaultPermProdRelease, reason: from getter */
        public final String getSignatureMetadataKey() {
            return this.signatureMetadataKey;
        }

        public final Complete copy(CaptureSignatureAction action, String signatureKey, String signatureMetadataKey) {
            Intrinsics.checkNotNullParameter(action, "action");
            return new Complete(action, signatureKey, signatureMetadataKey);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Complete)) {
                return false;
            }
            Complete complete = (Complete) other;
            return this.action == complete.action && Intrinsics.areEqual(this.signatureKey, complete.signatureKey) && Intrinsics.areEqual(this.signatureMetadataKey, complete.signatureMetadataKey);
        }

        public final CaptureSignatureAction getAction$app_StandaloneDefaultPermProdRelease() {
            return this.action;
        }

        public final String getSignatureKey$app_StandaloneDefaultPermProdRelease() {
            return this.signatureKey;
        }

        public final String getSignatureMetadataKey$app_StandaloneDefaultPermProdRelease() {
            return this.signatureMetadataKey;
        }

        public int hashCode() {
            int iHashCode = this.action.hashCode() * 31;
            String str = this.signatureKey;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.signatureMetadataKey;
            return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
        }

        public String toString() {
            CaptureSignatureAction captureSignatureAction = this.action;
            String str = this.signatureKey;
            String str2 = this.signatureMetadataKey;
            StringBuilder sb = new StringBuilder("Complete(action=");
            sb.append(captureSignatureAction);
            sb.append(", signatureKey=");
            sb.append(str);
            sb.append(", signatureMetadataKey=");
            return G$$ExternalSyntheticOutline0.m(sb, str2, CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    /* JADX INFO: compiled from: CaptureSignatureInteractor.kt */
    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/amazon/rabbit/android/presentation/capturesignature/CaptureSignatureCommand$SaveSignatureAsset;", "Lcom/amazon/rabbit/android/presentation/capturesignature/CaptureSignatureCommand;", "bitmap", "Landroid/graphics/Bitmap;", "<init>", "(Landroid/graphics/Bitmap;)V", "getBitmap", "()Landroid/graphics/Bitmap;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class SaveSignatureAsset extends CaptureSignatureCommand {
        public static final int $stable = 8;
        private final Bitmap bitmap;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SaveSignatureAsset(Bitmap bitmap) {
            super(null);
            Intrinsics.checkNotNullParameter(bitmap, "bitmap");
            this.bitmap = bitmap;
        }

        public static /* synthetic */ SaveSignatureAsset copy$default(SaveSignatureAsset saveSignatureAsset, Bitmap bitmap, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                bitmap = saveSignatureAsset.bitmap;
            }
            return saveSignatureAsset.copy(bitmap);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final Bitmap getBitmap() {
            return this.bitmap;
        }

        public final SaveSignatureAsset copy(Bitmap bitmap) {
            Intrinsics.checkNotNullParameter(bitmap, "bitmap");
            return new SaveSignatureAsset(bitmap);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof SaveSignatureAsset) && Intrinsics.areEqual(this.bitmap, ((SaveSignatureAsset) other).bitmap);
        }

        public final Bitmap getBitmap() {
            return this.bitmap;
        }

        public int hashCode() {
            return this.bitmap.hashCode();
        }

        public String toString() {
            return "SaveSignatureAsset(bitmap=" + this.bitmap + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    private CaptureSignatureCommand() {
    }

    public /* synthetic */ CaptureSignatureCommand(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}

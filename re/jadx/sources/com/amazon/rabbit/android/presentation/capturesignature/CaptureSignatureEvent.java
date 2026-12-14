package com.amazon.rabbit.android.presentation.capturesignature;

import a.G$$ExternalSyntheticOutline0;
import a.c$$ExternalSyntheticOutline0;
import android.graphics.Bitmap;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CaptureSignatureInteractor.kt */
/* JADX INFO: loaded from: classes9.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b1\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t¨\u0006\n"}, d2 = {"Lcom/amazon/rabbit/android/presentation/capturesignature/CaptureSignatureEvent;", "", "<init>", "()V", "SignatureCaptured", "SignatureSaveSucceeded", "SignatureSaveFailed", "Lcom/amazon/rabbit/android/presentation/capturesignature/CaptureSignatureEvent$SignatureCaptured;", "Lcom/amazon/rabbit/android/presentation/capturesignature/CaptureSignatureEvent$SignatureSaveFailed;", "Lcom/amazon/rabbit/android/presentation/capturesignature/CaptureSignatureEvent$SignatureSaveSucceeded;", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class CaptureSignatureEvent {
    public static final int $stable = 0;

    /* JADX INFO: compiled from: CaptureSignatureInteractor.kt */
    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\b\u001a\u00020\u0003HÀ\u0003¢\u0006\u0002\b\tJ\u0013\u0010\n\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eHÖ\u0083\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004J\n\u0010\u0011\u001a\u00020\u0012HÖ\u0081\u0004R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0013"}, d2 = {"Lcom/amazon/rabbit/android/presentation/capturesignature/CaptureSignatureEvent$SignatureCaptured;", "Lcom/amazon/rabbit/android/presentation/capturesignature/CaptureSignatureEvent;", "signatureBitmap", "Landroid/graphics/Bitmap;", "<init>", "(Landroid/graphics/Bitmap;)V", "getSignatureBitmap$app_StandaloneDefaultPermProdRelease", "()Landroid/graphics/Bitmap;", "component1", "component1$app_StandaloneDefaultPermProdRelease", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class SignatureCaptured extends CaptureSignatureEvent {
        public static final int $stable = 8;
        private final Bitmap signatureBitmap;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SignatureCaptured(Bitmap signatureBitmap) {
            super(null);
            Intrinsics.checkNotNullParameter(signatureBitmap, "signatureBitmap");
            this.signatureBitmap = signatureBitmap;
        }

        public static /* synthetic */ SignatureCaptured copy$default(SignatureCaptured signatureCaptured, Bitmap bitmap, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                bitmap = signatureCaptured.signatureBitmap;
            }
            return signatureCaptured.copy(bitmap);
        }

        /* JADX INFO: renamed from: component1$app_StandaloneDefaultPermProdRelease, reason: from getter */
        public final Bitmap getSignatureBitmap() {
            return this.signatureBitmap;
        }

        public final SignatureCaptured copy(Bitmap signatureBitmap) {
            Intrinsics.checkNotNullParameter(signatureBitmap, "signatureBitmap");
            return new SignatureCaptured(signatureBitmap);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof SignatureCaptured) && Intrinsics.areEqual(this.signatureBitmap, ((SignatureCaptured) other).signatureBitmap);
        }

        public final Bitmap getSignatureBitmap$app_StandaloneDefaultPermProdRelease() {
            return this.signatureBitmap;
        }

        public int hashCode() {
            return this.signatureBitmap.hashCode();
        }

        public String toString() {
            return "SignatureCaptured(signatureBitmap=" + this.signatureBitmap + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: CaptureSignatureInteractor.kt */
    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/amazon/rabbit/android/presentation/capturesignature/CaptureSignatureEvent$SignatureSaveFailed;", "Lcom/amazon/rabbit/android/presentation/capturesignature/CaptureSignatureEvent;", "signatureBitmap", "Landroid/graphics/Bitmap;", "<init>", "(Landroid/graphics/Bitmap;)V", "getSignatureBitmap", "()Landroid/graphics/Bitmap;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class SignatureSaveFailed extends CaptureSignatureEvent {
        public static final int $stable = 8;
        private final Bitmap signatureBitmap;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SignatureSaveFailed(Bitmap signatureBitmap) {
            super(null);
            Intrinsics.checkNotNullParameter(signatureBitmap, "signatureBitmap");
            this.signatureBitmap = signatureBitmap;
        }

        public static /* synthetic */ SignatureSaveFailed copy$default(SignatureSaveFailed signatureSaveFailed, Bitmap bitmap, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                bitmap = signatureSaveFailed.signatureBitmap;
            }
            return signatureSaveFailed.copy(bitmap);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final Bitmap getSignatureBitmap() {
            return this.signatureBitmap;
        }

        public final SignatureSaveFailed copy(Bitmap signatureBitmap) {
            Intrinsics.checkNotNullParameter(signatureBitmap, "signatureBitmap");
            return new SignatureSaveFailed(signatureBitmap);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof SignatureSaveFailed) && Intrinsics.areEqual(this.signatureBitmap, ((SignatureSaveFailed) other).signatureBitmap);
        }

        public final Bitmap getSignatureBitmap() {
            return this.signatureBitmap;
        }

        public int hashCode() {
            return this.signatureBitmap.hashCode();
        }

        public String toString() {
            return "SignatureSaveFailed(signatureBitmap=" + this.signatureBitmap + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: CaptureSignatureInteractor.kt */
    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000e\u0010\u000e\u001a\u00020\u0003HÀ\u0003¢\u0006\u0002\b\u000fJ\u000e\u0010\u0010\u001a\u00020\u0005HÀ\u0003¢\u0006\u0002\b\u0011J\u000e\u0010\u0012\u001a\u00020\u0005HÀ\u0003¢\u0006\u0002\b\u0013J'\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018HÖ\u0083\u0004J\n\u0010\u0019\u001a\u00020\u001aHÖ\u0081\u0004J\n\u0010\u001b\u001a\u00020\u0005HÖ\u0081\u0004R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0014\u0010\u0004\u001a\u00020\u0005X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0014\u0010\u0006\u001a\u00020\u0005X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\f¨\u0006\u001c"}, d2 = {"Lcom/amazon/rabbit/android/presentation/capturesignature/CaptureSignatureEvent$SignatureSaveSucceeded;", "Lcom/amazon/rabbit/android/presentation/capturesignature/CaptureSignatureEvent;", "signatureBitmap", "Landroid/graphics/Bitmap;", "signatureKey", "", "signatureMetadataKey", "<init>", "(Landroid/graphics/Bitmap;Ljava/lang/String;Ljava/lang/String;)V", "getSignatureBitmap$app_StandaloneDefaultPermProdRelease", "()Landroid/graphics/Bitmap;", "getSignatureKey$app_StandaloneDefaultPermProdRelease", "()Ljava/lang/String;", "getSignatureMetadataKey$app_StandaloneDefaultPermProdRelease", "component1", "component1$app_StandaloneDefaultPermProdRelease", "component2", "component2$app_StandaloneDefaultPermProdRelease", "component3", "component3$app_StandaloneDefaultPermProdRelease", "copy", "equals", "", "other", "", "hashCode", "", "toString", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class SignatureSaveSucceeded extends CaptureSignatureEvent {
        public static final int $stable = 8;
        private final Bitmap signatureBitmap;
        private final String signatureKey;
        private final String signatureMetadataKey;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SignatureSaveSucceeded(Bitmap signatureBitmap, String signatureKey, String signatureMetadataKey) {
            super(null);
            Intrinsics.checkNotNullParameter(signatureBitmap, "signatureBitmap");
            Intrinsics.checkNotNullParameter(signatureKey, "signatureKey");
            Intrinsics.checkNotNullParameter(signatureMetadataKey, "signatureMetadataKey");
            this.signatureBitmap = signatureBitmap;
            this.signatureKey = signatureKey;
            this.signatureMetadataKey = signatureMetadataKey;
        }

        public static /* synthetic */ SignatureSaveSucceeded copy$default(SignatureSaveSucceeded signatureSaveSucceeded, Bitmap bitmap, String str, String str2, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                bitmap = signatureSaveSucceeded.signatureBitmap;
            }
            if ((i2 & 2) != 0) {
                str = signatureSaveSucceeded.signatureKey;
            }
            if ((i2 & 4) != 0) {
                str2 = signatureSaveSucceeded.signatureMetadataKey;
            }
            return signatureSaveSucceeded.copy(bitmap, str, str2);
        }

        /* JADX INFO: renamed from: component1$app_StandaloneDefaultPermProdRelease, reason: from getter */
        public final Bitmap getSignatureBitmap() {
            return this.signatureBitmap;
        }

        /* JADX INFO: renamed from: component2$app_StandaloneDefaultPermProdRelease, reason: from getter */
        public final String getSignatureKey() {
            return this.signatureKey;
        }

        /* JADX INFO: renamed from: component3$app_StandaloneDefaultPermProdRelease, reason: from getter */
        public final String getSignatureMetadataKey() {
            return this.signatureMetadataKey;
        }

        public final SignatureSaveSucceeded copy(Bitmap signatureBitmap, String signatureKey, String signatureMetadataKey) {
            Intrinsics.checkNotNullParameter(signatureBitmap, "signatureBitmap");
            Intrinsics.checkNotNullParameter(signatureKey, "signatureKey");
            Intrinsics.checkNotNullParameter(signatureMetadataKey, "signatureMetadataKey");
            return new SignatureSaveSucceeded(signatureBitmap, signatureKey, signatureMetadataKey);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof SignatureSaveSucceeded)) {
                return false;
            }
            SignatureSaveSucceeded signatureSaveSucceeded = (SignatureSaveSucceeded) other;
            return Intrinsics.areEqual(this.signatureBitmap, signatureSaveSucceeded.signatureBitmap) && Intrinsics.areEqual(this.signatureKey, signatureSaveSucceeded.signatureKey) && Intrinsics.areEqual(this.signatureMetadataKey, signatureSaveSucceeded.signatureMetadataKey);
        }

        public final Bitmap getSignatureBitmap$app_StandaloneDefaultPermProdRelease() {
            return this.signatureBitmap;
        }

        public final String getSignatureKey$app_StandaloneDefaultPermProdRelease() {
            return this.signatureKey;
        }

        public final String getSignatureMetadataKey$app_StandaloneDefaultPermProdRelease() {
            return this.signatureMetadataKey;
        }

        public int hashCode() {
            return this.signatureMetadataKey.hashCode() + c$$ExternalSyntheticOutline0.m(this.signatureBitmap.hashCode() * 31, 31, this.signatureKey);
        }

        public String toString() {
            Bitmap bitmap = this.signatureBitmap;
            String str = this.signatureKey;
            String str2 = this.signatureMetadataKey;
            StringBuilder sb = new StringBuilder("SignatureSaveSucceeded(signatureBitmap=");
            sb.append(bitmap);
            sb.append(", signatureKey=");
            sb.append(str);
            sb.append(", signatureMetadataKey=");
            return G$$ExternalSyntheticOutline0.m(sb, str2, CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    private CaptureSignatureEvent() {
    }

    public /* synthetic */ CaptureSignatureEvent(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}

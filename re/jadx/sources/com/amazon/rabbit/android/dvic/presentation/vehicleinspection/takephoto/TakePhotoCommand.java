package com.amazon.rabbit.android.dvic.presentation.vehicleinspection.takephoto;

import android.graphics.Bitmap;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.driversafety.enforcement.models.EnforcementMetadata$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.dvic.models.PhotoError;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TakePhotoContract.kt */
/* JADX INFO: loaded from: classes4.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0007\u0004\u0005\u0006\u0007\b\t\nB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0007\u000b\f\r\u000e\u000f\u0010\u0011¨\u0006\u0012"}, d2 = {"Lcom/amazon/rabbit/android/dvic/presentation/vehicleinspection/takephoto/TakePhotoCommand;", "", "<init>", "()V", "UserBackPressed", "ResumeCamera", "PauseCamera", "UserSkipPressed", "LaunchPhotoPreview", "UsePhotoButtonClicked", "Error", "Lcom/amazon/rabbit/android/dvic/presentation/vehicleinspection/takephoto/TakePhotoCommand$Error;", "Lcom/amazon/rabbit/android/dvic/presentation/vehicleinspection/takephoto/TakePhotoCommand$LaunchPhotoPreview;", "Lcom/amazon/rabbit/android/dvic/presentation/vehicleinspection/takephoto/TakePhotoCommand$PauseCamera;", "Lcom/amazon/rabbit/android/dvic/presentation/vehicleinspection/takephoto/TakePhotoCommand$ResumeCamera;", "Lcom/amazon/rabbit/android/dvic/presentation/vehicleinspection/takephoto/TakePhotoCommand$UsePhotoButtonClicked;", "Lcom/amazon/rabbit/android/dvic/presentation/vehicleinspection/takephoto/TakePhotoCommand$UserBackPressed;", "Lcom/amazon/rabbit/android/dvic/presentation/vehicleinspection/takephoto/TakePhotoCommand$UserSkipPressed;", "RabbitDriverToVehicle-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class TakePhotoCommand {
    public static final int $stable = 0;

    /* JADX INFO: compiled from: TakePhotoContract.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00052\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011HÖ\u0083\u0004J\n\u0010\u0012\u001a\u00020\u0013HÖ\u0081\u0004J\n\u0010\u0014\u001a\u00020\u0015HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/amazon/rabbit/android/dvic/presentation/vehicleinspection/takephoto/TakePhotoCommand$Error;", "Lcom/amazon/rabbit/android/dvic/presentation/vehicleinspection/takephoto/TakePhotoCommand;", "error", "Lcom/amazon/rabbit/android/dvic/models/PhotoError;", "skipPhoto", "", "<init>", "(Lcom/amazon/rabbit/android/dvic/models/PhotoError;Z)V", "getError", "()Lcom/amazon/rabbit/android/dvic/models/PhotoError;", "getSkipPhoto", "()Z", "component1", "component2", "copy", "equals", "other", "", "hashCode", "", "toString", "", "RabbitDriverToVehicle-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Error extends TakePhotoCommand {
        public static final int $stable = 0;
        private final PhotoError error;
        private final boolean skipPhoto;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Error(PhotoError error, boolean z2) {
            super(null);
            Intrinsics.checkNotNullParameter(error, "error");
            this.error = error;
            this.skipPhoto = z2;
        }

        public /* synthetic */ Error(PhotoError photoError, boolean z2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(photoError, (i2 & 2) != 0 ? false : z2);
        }

        public static /* synthetic */ Error copy$default(Error error, PhotoError photoError, boolean z2, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                photoError = error.error;
            }
            if ((i2 & 2) != 0) {
                z2 = error.skipPhoto;
            }
            return error.copy(photoError, z2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final PhotoError getError() {
            return this.error;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final boolean getSkipPhoto() {
            return this.skipPhoto;
        }

        public final Error copy(PhotoError error, boolean skipPhoto) {
            Intrinsics.checkNotNullParameter(error, "error");
            return new Error(error, skipPhoto);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Error)) {
                return false;
            }
            Error error = (Error) other;
            return this.error == error.error && this.skipPhoto == error.skipPhoto;
        }

        public final PhotoError getError() {
            return this.error;
        }

        public final boolean getSkipPhoto() {
            return this.skipPhoto;
        }

        public int hashCode() {
            return Boolean.hashCode(this.skipPhoto) + (this.error.hashCode() * 31);
        }

        public String toString() {
            return "Error(error=" + this.error + ", skipPhoto=" + this.skipPhoto + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: TakePhotoContract.kt */
    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/amazon/rabbit/android/dvic/presentation/vehicleinspection/takephoto/TakePhotoCommand$LaunchPhotoPreview;", "Lcom/amazon/rabbit/android/dvic/presentation/vehicleinspection/takephoto/TakePhotoCommand;", "bitmap", "Landroid/graphics/Bitmap;", "<init>", "(Landroid/graphics/Bitmap;)V", "getBitmap", "()Landroid/graphics/Bitmap;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitDriverToVehicle-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class LaunchPhotoPreview extends TakePhotoCommand {
        public static final int $stable = 8;
        private final Bitmap bitmap;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public LaunchPhotoPreview(Bitmap bitmap) {
            super(null);
            Intrinsics.checkNotNullParameter(bitmap, "bitmap");
            this.bitmap = bitmap;
        }

        public static /* synthetic */ LaunchPhotoPreview copy$default(LaunchPhotoPreview launchPhotoPreview, Bitmap bitmap, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                bitmap = launchPhotoPreview.bitmap;
            }
            return launchPhotoPreview.copy(bitmap);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final Bitmap getBitmap() {
            return this.bitmap;
        }

        public final LaunchPhotoPreview copy(Bitmap bitmap) {
            Intrinsics.checkNotNullParameter(bitmap, "bitmap");
            return new LaunchPhotoPreview(bitmap);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof LaunchPhotoPreview) && Intrinsics.areEqual(this.bitmap, ((LaunchPhotoPreview) other).bitmap);
        }

        public final Bitmap getBitmap() {
            return this.bitmap;
        }

        public int hashCode() {
            return this.bitmap.hashCode();
        }

        public String toString() {
            return "LaunchPhotoPreview(bitmap=" + this.bitmap + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: TakePhotoContract.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, d2 = {"Lcom/amazon/rabbit/android/dvic/presentation/vehicleinspection/takephoto/TakePhotoCommand$PauseCamera;", "Lcom/amazon/rabbit/android/dvic/presentation/vehicleinspection/takephoto/TakePhotoCommand;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitDriverToVehicle-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class PauseCamera extends TakePhotoCommand {
        public static final int $stable = 0;
        public static final PauseCamera INSTANCE = new PauseCamera();

        private PauseCamera() {
            super(null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof PauseCamera);
        }

        public int hashCode() {
            return 660739942;
        }

        public String toString() {
            return "PauseCamera";
        }
    }

    /* JADX INFO: compiled from: TakePhotoContract.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, d2 = {"Lcom/amazon/rabbit/android/dvic/presentation/vehicleinspection/takephoto/TakePhotoCommand$ResumeCamera;", "Lcom/amazon/rabbit/android/dvic/presentation/vehicleinspection/takephoto/TakePhotoCommand;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitDriverToVehicle-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class ResumeCamera extends TakePhotoCommand {
        public static final int $stable = 0;
        public static final ResumeCamera INSTANCE = new ResumeCamera();

        private ResumeCamera() {
            super(null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof ResumeCamera);
        }

        public int hashCode() {
            return 2039686247;
        }

        public String toString() {
            return "ResumeCamera";
        }
    }

    /* JADX INFO: compiled from: TakePhotoContract.kt */
    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0013\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000b\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\t\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/amazon/rabbit/android/dvic/presentation/vehicleinspection/takephoto/TakePhotoCommand$UsePhotoButtonClicked;", "Lcom/amazon/rabbit/android/dvic/presentation/vehicleinspection/takephoto/TakePhotoCommand;", "photoId", "Ljava/util/UUID;", "<init>", "(Ljava/util/UUID;)V", "getPhotoId", "()Ljava/util/UUID;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitDriverToVehicle-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class UsePhotoButtonClicked extends TakePhotoCommand {
        public static final int $stable = 8;
        private final UUID photoId;

        /* JADX WARN: Multi-variable type inference failed */
        public UsePhotoButtonClicked() {
            this(null, 1, 0 == true ? 1 : 0);
        }

        public UsePhotoButtonClicked(UUID uuid) {
            super(null);
            this.photoId = uuid;
        }

        public /* synthetic */ UsePhotoButtonClicked(UUID uuid, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this((i2 & 1) != 0 ? null : uuid);
        }

        public static /* synthetic */ UsePhotoButtonClicked copy$default(UsePhotoButtonClicked usePhotoButtonClicked, UUID uuid, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                uuid = usePhotoButtonClicked.photoId;
            }
            return usePhotoButtonClicked.copy(uuid);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final UUID getPhotoId() {
            return this.photoId;
        }

        public final UsePhotoButtonClicked copy(UUID photoId) {
            return new UsePhotoButtonClicked(photoId);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof UsePhotoButtonClicked) && Intrinsics.areEqual(this.photoId, ((UsePhotoButtonClicked) other).photoId);
        }

        public final UUID getPhotoId() {
            return this.photoId;
        }

        public int hashCode() {
            UUID uuid = this.photoId;
            if (uuid == null) {
                return 0;
            }
            return uuid.hashCode();
        }

        public String toString() {
            return EnforcementMetadata$$ExternalSyntheticOutline0.m("UsePhotoButtonClicked(photoId=", CrashDetailKeys.CLOSED_PARENTHESIS, this.photoId);
        }
    }

    /* JADX INFO: compiled from: TakePhotoContract.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, d2 = {"Lcom/amazon/rabbit/android/dvic/presentation/vehicleinspection/takephoto/TakePhotoCommand$UserBackPressed;", "Lcom/amazon/rabbit/android/dvic/presentation/vehicleinspection/takephoto/TakePhotoCommand;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitDriverToVehicle-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class UserBackPressed extends TakePhotoCommand {
        public static final int $stable = 0;
        public static final UserBackPressed INSTANCE = new UserBackPressed();

        private UserBackPressed() {
            super(null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof UserBackPressed);
        }

        public int hashCode() {
            return -356253285;
        }

        public String toString() {
            return "UserBackPressed";
        }
    }

    /* JADX INFO: compiled from: TakePhotoContract.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, d2 = {"Lcom/amazon/rabbit/android/dvic/presentation/vehicleinspection/takephoto/TakePhotoCommand$UserSkipPressed;", "Lcom/amazon/rabbit/android/dvic/presentation/vehicleinspection/takephoto/TakePhotoCommand;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitDriverToVehicle-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class UserSkipPressed extends TakePhotoCommand {
        public static final int $stable = 0;
        public static final UserSkipPressed INSTANCE = new UserSkipPressed();

        private UserSkipPressed() {
            super(null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof UserSkipPressed);
        }

        public int hashCode() {
            return -640498173;
        }

        public String toString() {
            return "UserSkipPressed";
        }
    }

    private TakePhotoCommand() {
    }

    public /* synthetic */ TakePhotoCommand(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}

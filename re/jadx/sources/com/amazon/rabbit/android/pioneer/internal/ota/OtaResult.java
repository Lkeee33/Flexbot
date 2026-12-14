package com.amazon.rabbit.android.pioneer.internal.ota;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import java.io.File;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: OtaResult.kt */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0003\u0002\u0003\u0004\u0082\u0001\u0003\u0005\u0006\u0007¨\u0006\bÀ\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/android/pioneer/internal/ota/OtaResult;", "", "Updated", "Unchanged", "Failed", "Lcom/amazon/rabbit/android/pioneer/internal/ota/OtaResult$Failed;", "Lcom/amazon/rabbit/android/pioneer/internal/ota/OtaResult$Unchanged;", "Lcom/amazon/rabbit/android/pioneer/internal/ota/OtaResult$Updated;", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface OtaResult {

    /* JADX INFO: compiled from: OtaResult.kt */
    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\u0012\n\u0010\u0002\u001a\u00060\u0003j\u0002`\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\f\u001a\u00060\u0003j\u0002`\u0004HÆ\u0003J\t\u0010\r\u001a\u00020\u0006HÆ\u0003J!\u0010\u000e\u001a\u00020\u00002\f\b\u0002\u0010\u0002\u001a\u00060\u0003j\u0002`\u00042\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00062\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011HÖ\u0083\u0004J\n\u0010\u0012\u001a\u00020\u0013HÖ\u0081\u0004J\n\u0010\u0014\u001a\u00020\u0015HÖ\u0081\u0004R\u0015\u0010\u0002\u001a\u00060\u0003j\u0002`\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/amazon/rabbit/android/pioneer/internal/ota/OtaResult$Failed;", "Lcom/amazon/rabbit/android/pioneer/internal/ota/OtaResult;", "cause", "Ljava/lang/Exception;", "Lkotlin/Exception;", "isHardFailure", "", "<init>", "(Ljava/lang/Exception;Z)V", "getCause", "()Ljava/lang/Exception;", "()Z", "component1", "component2", "copy", "equals", "other", "", "hashCode", "", "toString", "", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Failed implements OtaResult {
        public static final int $stable = 8;
        private final Exception cause;
        private final boolean isHardFailure;

        public Failed(Exception cause, boolean z2) {
            Intrinsics.checkNotNullParameter(cause, "cause");
            this.cause = cause;
            this.isHardFailure = z2;
        }

        public static /* synthetic */ Failed copy$default(Failed failed, Exception exc, boolean z2, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                exc = failed.cause;
            }
            if ((i2 & 2) != 0) {
                z2 = failed.isHardFailure;
            }
            return failed.copy(exc, z2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final Exception getCause() {
            return this.cause;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final boolean getIsHardFailure() {
            return this.isHardFailure;
        }

        public final Failed copy(Exception cause, boolean isHardFailure) {
            Intrinsics.checkNotNullParameter(cause, "cause");
            return new Failed(cause, isHardFailure);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Failed)) {
                return false;
            }
            Failed failed = (Failed) other;
            return Intrinsics.areEqual(this.cause, failed.cause) && this.isHardFailure == failed.isHardFailure;
        }

        public final Exception getCause() {
            return this.cause;
        }

        public int hashCode() {
            return Boolean.hashCode(this.isHardFailure) + (this.cause.hashCode() * 31);
        }

        public final boolean isHardFailure() {
            return this.isHardFailure;
        }

        public String toString() {
            return "Failed(cause=" + this.cause + ", isHardFailure=" + this.isHardFailure + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: OtaResult.kt */
    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000b\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\t\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/amazon/rabbit/android/pioneer/internal/ota/OtaResult$Unchanged;", "Lcom/amazon/rabbit/android/pioneer/internal/ota/OtaResult;", "file", "Ljava/io/File;", "<init>", "(Ljava/io/File;)V", "getFile", "()Ljava/io/File;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Unchanged implements OtaResult {
        public static final int $stable = 8;
        private final File file;

        public Unchanged(File file) {
            this.file = file;
        }

        public static /* synthetic */ Unchanged copy$default(Unchanged unchanged, File file, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                file = unchanged.file;
            }
            return unchanged.copy(file);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final File getFile() {
            return this.file;
        }

        public final Unchanged copy(File file) {
            return new Unchanged(file);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Unchanged) && Intrinsics.areEqual(this.file, ((Unchanged) other).file);
        }

        public final File getFile() {
            return this.file;
        }

        public int hashCode() {
            File file = this.file;
            if (file == null) {
                return 0;
            }
            return file.hashCode();
        }

        public String toString() {
            return "Unchanged(file=" + this.file + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: OtaResult.kt */
    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/amazon/rabbit/android/pioneer/internal/ota/OtaResult$Updated;", "Lcom/amazon/rabbit/android/pioneer/internal/ota/OtaResult;", "bundle", "Lcom/amazon/rabbit/android/pioneer/internal/ota/DownloadedBundle;", "<init>", "(Lcom/amazon/rabbit/android/pioneer/internal/ota/DownloadedBundle;)V", "getBundle", "()Lcom/amazon/rabbit/android/pioneer/internal/ota/DownloadedBundle;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Updated implements OtaResult {
        public static final int $stable = 8;
        private final DownloadedBundle bundle;

        public Updated(DownloadedBundle bundle) {
            Intrinsics.checkNotNullParameter(bundle, "bundle");
            this.bundle = bundle;
        }

        public static /* synthetic */ Updated copy$default(Updated updated, DownloadedBundle downloadedBundle, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                downloadedBundle = updated.bundle;
            }
            return updated.copy(downloadedBundle);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final DownloadedBundle getBundle() {
            return this.bundle;
        }

        public final Updated copy(DownloadedBundle bundle) {
            Intrinsics.checkNotNullParameter(bundle, "bundle");
            return new Updated(bundle);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Updated) && Intrinsics.areEqual(this.bundle, ((Updated) other).bundle);
        }

        public final DownloadedBundle getBundle() {
            return this.bundle;
        }

        public int hashCode() {
            return this.bundle.hashCode();
        }

        public String toString() {
            return "Updated(bundle=" + this.bundle + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }
}

package com.amazon.rabbit.android.presentation.reactnative.host;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0;
import java.io.File;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RnHostState.kt */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0005\u0002\u0003\u0004\u0005\u0006\u0082\u0001\u0005\u0007\b\t\n\u000b¨\u0006\fÀ\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/android/presentation/reactnative/host/RnHostState;", "", "NotNeeded", "Initializing", "UseAssetBundle", "Ready", "Failed", "Lcom/amazon/rabbit/android/presentation/reactnative/host/RnHostState$Failed;", "Lcom/amazon/rabbit/android/presentation/reactnative/host/RnHostState$Initializing;", "Lcom/amazon/rabbit/android/presentation/reactnative/host/RnHostState$NotNeeded;", "Lcom/amazon/rabbit/android/presentation/reactnative/host/RnHostState$Ready;", "Lcom/amazon/rabbit/android/presentation/reactnative/host/RnHostState$UseAssetBundle;", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface RnHostState {

    /* JADX INFO: compiled from: RnHostState.kt */
    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u001f\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0083\u0004J\n\u0010\u0013\u001a\u00020\u0014HÖ\u0081\u0004J\n\u0010\u0015\u001a\u00020\u0016HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0017"}, d2 = {"Lcom/amazon/rabbit/android/presentation/reactnative/host/RnHostState$Failed;", "Lcom/amazon/rabbit/android/presentation/reactnative/host/RnHostState;", "cause", "", "cachedFile", "Ljava/io/File;", "<init>", "(Ljava/lang/Throwable;Ljava/io/File;)V", "getCause", "()Ljava/lang/Throwable;", "getCachedFile", "()Ljava/io/File;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Failed implements RnHostState {
        public static final int $stable = 8;
        private final File cachedFile;
        private final Throwable cause;

        public Failed(Throwable cause, File file) {
            Intrinsics.checkNotNullParameter(cause, "cause");
            this.cause = cause;
            this.cachedFile = file;
        }

        public static /* synthetic */ Failed copy$default(Failed failed, Throwable th, File file, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                th = failed.cause;
            }
            if ((i2 & 2) != 0) {
                file = failed.cachedFile;
            }
            return failed.copy(th, file);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final Throwable getCause() {
            return this.cause;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final File getCachedFile() {
            return this.cachedFile;
        }

        public final Failed copy(Throwable cause, File cachedFile) {
            Intrinsics.checkNotNullParameter(cause, "cause");
            return new Failed(cause, cachedFile);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Failed)) {
                return false;
            }
            Failed failed = (Failed) other;
            return Intrinsics.areEqual(this.cause, failed.cause) && Intrinsics.areEqual(this.cachedFile, failed.cachedFile);
        }

        public final File getCachedFile() {
            return this.cachedFile;
        }

        public final Throwable getCause() {
            return this.cause;
        }

        public int hashCode() {
            int iHashCode = this.cause.hashCode() * 31;
            File file = this.cachedFile;
            return iHashCode + (file == null ? 0 : file.hashCode());
        }

        public String toString() {
            return "Failed(cause=" + this.cause + ", cachedFile=" + this.cachedFile + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: RnHostState.kt */
    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000b\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\t\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/amazon/rabbit/android/presentation/reactnative/host/RnHostState$Initializing;", "Lcom/amazon/rabbit/android/presentation/reactnative/host/RnHostState;", "cachedFile", "Ljava/io/File;", "<init>", "(Ljava/io/File;)V", "getCachedFile", "()Ljava/io/File;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Initializing implements RnHostState {
        public static final int $stable = 8;
        private final File cachedFile;

        public Initializing(File file) {
            this.cachedFile = file;
        }

        public static /* synthetic */ Initializing copy$default(Initializing initializing, File file, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                file = initializing.cachedFile;
            }
            return initializing.copy(file);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final File getCachedFile() {
            return this.cachedFile;
        }

        public final Initializing copy(File cachedFile) {
            return new Initializing(cachedFile);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Initializing) && Intrinsics.areEqual(this.cachedFile, ((Initializing) other).cachedFile);
        }

        public final File getCachedFile() {
            return this.cachedFile;
        }

        public int hashCode() {
            File file = this.cachedFile;
            if (file == null) {
                return 0;
            }
            return file.hashCode();
        }

        public String toString() {
            return "Initializing(cachedFile=" + this.cachedFile + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: RnHostState.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, d2 = {"Lcom/amazon/rabbit/android/presentation/reactnative/host/RnHostState$NotNeeded;", "Lcom/amazon/rabbit/android/presentation/reactnative/host/RnHostState;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class NotNeeded implements RnHostState {
        public static final int $stable = 0;
        public static final NotNeeded INSTANCE = new NotNeeded();

        private NotNeeded() {
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof NotNeeded);
        }

        public int hashCode() {
            return -1686382921;
        }

        public String toString() {
            return "NotNeeded";
        }
    }

    /* JADX INFO: compiled from: RnHostState.kt */
    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/amazon/rabbit/android/presentation/reactnative/host/RnHostState$Ready;", "Lcom/amazon/rabbit/android/presentation/reactnative/host/RnHostState;", "bundleFile", "Ljava/io/File;", "<init>", "(Ljava/io/File;)V", "getBundleFile", "()Ljava/io/File;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Ready implements RnHostState {
        public static final int $stable = 8;
        private final File bundleFile;

        public Ready(File bundleFile) {
            Intrinsics.checkNotNullParameter(bundleFile, "bundleFile");
            this.bundleFile = bundleFile;
        }

        public static /* synthetic */ Ready copy$default(Ready ready, File file, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                file = ready.bundleFile;
            }
            return ready.copy(file);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final File getBundleFile() {
            return this.bundleFile;
        }

        public final Ready copy(File bundleFile) {
            Intrinsics.checkNotNullParameter(bundleFile, "bundleFile");
            return new Ready(bundleFile);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Ready) && Intrinsics.areEqual(this.bundleFile, ((Ready) other).bundleFile);
        }

        public final File getBundleFile() {
            return this.bundleFile;
        }

        public int hashCode() {
            return this.bundleFile.hashCode();
        }

        public String toString() {
            return "Ready(bundleFile=" + this.bundleFile + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: RnHostState.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/amazon/rabbit/android/presentation/reactnative/host/RnHostState$UseAssetBundle;", "Lcom/amazon/rabbit/android/presentation/reactnative/host/RnHostState;", "assetName", "", "<init>", "(Ljava/lang/String;)V", "getAssetName", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class UseAssetBundle implements RnHostState {
        public static final int $stable = 0;
        private final String assetName;

        public UseAssetBundle(String assetName) {
            Intrinsics.checkNotNullParameter(assetName, "assetName");
            this.assetName = assetName;
        }

        public static /* synthetic */ UseAssetBundle copy$default(UseAssetBundle useAssetBundle, String str, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = useAssetBundle.assetName;
            }
            return useAssetBundle.copy(str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getAssetName() {
            return this.assetName;
        }

        public final UseAssetBundle copy(String assetName) {
            Intrinsics.checkNotNullParameter(assetName, "assetName");
            return new UseAssetBundle(assetName);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof UseAssetBundle) && Intrinsics.areEqual(this.assetName, ((UseAssetBundle) other).assetName);
        }

        public final String getAssetName() {
            return this.assetName;
        }

        public int hashCode() {
            return this.assetName.hashCode();
        }

        public String toString() {
            return GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0.m("UseAssetBundle(assetName=", this.assetName, CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }
}

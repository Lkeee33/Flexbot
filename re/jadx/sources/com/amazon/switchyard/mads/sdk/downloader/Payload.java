package com.amazon.switchyard.mads.sdk.downloader;

import a.G$$ExternalSyntheticOutline0;
import android.util.Log;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.switchyard.logging.javax.inject.Inject;
import java.io.File;
import java.util.Objects;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes18.dex */
class Payload {

    public static class FailureException extends Exception {
        private final Details details;

        public static class Details {
            final String message;
            final String reason;
            final Step step;

            public static class DetailsBuilder {
                private String message;
                private String reason;
                private Step step;

                public Details build() {
                    return new Details(this.step, this.reason, this.message);
                }

                public DetailsBuilder message(String str) {
                    this.message = str;
                    return this;
                }

                public DetailsBuilder reason(String str) {
                    this.reason = str;
                    return this;
                }

                public DetailsBuilder step(Step step) {
                    this.step = step;
                    return this;
                }

                public String toString() {
                    StringBuilder sb = new StringBuilder("Payload.FailureException.Details.DetailsBuilder(step=");
                    sb.append(this.step);
                    sb.append(", reason=");
                    sb.append(this.reason);
                    sb.append(", message=");
                    return G$$ExternalSyntheticOutline0.m(sb, this.message, CrashDetailKeys.CLOSED_PARENTHESIS);
                }
            }

            public Details(Step step, String str, String str2) {
                this.step = step;
                this.reason = str;
                this.message = str2;
            }

            public static DetailsBuilder builder() {
                return new DetailsBuilder();
            }

            public boolean canEqual(Object obj) {
                return obj instanceof Details;
            }

            public boolean equals(Object obj) {
                if (obj == this) {
                    return true;
                }
                if (!(obj instanceof Details)) {
                    return false;
                }
                Details details = (Details) obj;
                if (!details.canEqual(this)) {
                    return false;
                }
                Step step = this.step;
                Step step2 = details.step;
                if (step != null ? !step.equals(step2) : step2 != null) {
                    return false;
                }
                String str = this.reason;
                String str2 = details.reason;
                if (str != null ? !str.equals(str2) : str2 != null) {
                    return false;
                }
                String str3 = this.message;
                String str4 = details.message;
                return str3 != null ? str3.equals(str4) : str4 == null;
            }

            public int hashCode() {
                Step step = this.step;
                int iHashCode = step == null ? 43 : step.hashCode();
                String str = this.reason;
                int i2 = (iHashCode + 59) * 59;
                int iHashCode2 = str == null ? 43 : str.hashCode();
                String str2 = this.message;
                return ((i2 + iHashCode2) * 59) + (str2 != null ? str2.hashCode() : 43);
            }

            public String toString() {
                return this.step + ":" + this.reason + ":" + this.message;
            }
        }

        public interface Reason {
            String name();
        }

        public enum Step {
            DOWNLOAD,
            PATCH,
            VERIFY,
            FAIL
        }

        public FailureException(Step step, Reason reason, String str) {
            super(step + ":" + reason.name() + ":" + str);
            this.details = Details.builder().step(step).reason(reason.name()).message(str).build();
        }

        public FailureException(Step step, Reason reason, Throwable th) {
            super(step + ":" + reason.name() + ":" + th.getMessage(), th);
            this.details = Details.builder().step(step).reason(reason.name()).message(th.getMessage()).build();
        }

        public FailureException(Step step, Throwable th) {
            super(step.name(), th);
            this.details = Details.builder().step(step).reason(th.getClass().getName()).message(th.getMessage()).build();
        }

        public Details getDetails() {
            return this.details;
        }
    }

    public interface LongReceivable {
        void receive(long j2);
    }

    public static class Processor {
        static final String TAG = ApkDownloader.getTag(Processor.class);
        private final ApkFilePatcher mApkFilePatcher;
        private final DownloadStrategy.Resolver mDownloadStrategyResolver;
        private final DownloadManagerDownloader mDownloader;
        private final PayloadEventEmitter mPayloadEventEmitter;
        private final SharedPreferencesPayloadState mState;
        private final Verifier mVerifier;

        @Inject
        public Processor(SharedPreferencesPayloadState sharedPreferencesPayloadState, DownloadStrategy.Resolver resolver, DownloadManagerDownloader downloadManagerDownloader, ApkFilePatcher apkFilePatcher, Verifier verifier, PayloadEventEmitter payloadEventEmitter) {
            this.mState = sharedPreferencesPayloadState;
            this.mDownloadStrategyResolver = resolver;
            this.mDownloader = downloadManagerDownloader;
            this.mApkFilePatcher = apkFilePatcher;
            this.mVerifier = verifier;
            this.mPayloadEventEmitter = payloadEventEmitter;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ File lambda$step$0(File file) throws Exception {
            return this.mApkFilePatcher.patchApk(file);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$step$1(File file) throws Exception {
            this.mVerifier.verifyPayload(file);
        }

        public void recordAndEmitFailure(FailureException failureException) {
            FailureException.Details details = failureException.getDetails();
            this.mState.setFailure(details);
            if ((details == null || details.step != FailureException.Step.VERIFY) && details.step != FailureException.Step.PATCH) {
                this.mPayloadEventEmitter.onDownloadFailed(details);
            } else {
                this.mPayloadEventEmitter.onPatchFailed(details);
            }
            Log.e(TAG, "Error acquiring payload: " + details.toString(), failureException);
        }

        public boolean shouldUseContentUri() {
            return true;
        }

        public void step() {
            final File file;
            try {
                if (this.mState.getFailure() != null) {
                    return;
                }
                if (this.mState.getDownloadStrategy() == null) {
                    this.mState.setDownloadStrategy(this.mDownloadStrategyResolver.resolve());
                }
                DownloadType downloadType = this.mState.getDownloadStrategy().getDownloadType();
                DownloadType downloadType2 = DownloadType.PATCH;
                if (downloadType == downloadType2 && !this.mState.isSourceApkVerifiedForPatch()) {
                    Log.i(TAG, "Verifying original APK before downloading patch.");
                    final Verifier verifier = this.mVerifier;
                    Objects.requireNonNull(verifier);
                    ThrowingRunnable throwingRunnable = new ThrowingRunnable() { // from class: com.amazon.switchyard.mads.sdk.downloader.Payload$Processor$$ExternalSyntheticLambda0
                        @Override // com.amazon.switchyard.mads.sdk.downloader.Payload.ThrowingRunnable
                        public final void call() throws Verifier.VerificationException {
                            verifier.assertApkHashIsExpected();
                        }
                    };
                    final SharedPreferencesPayloadState sharedPreferencesPayloadState = this.mState;
                    Objects.requireNonNull(sharedPreferencesPayloadState);
                    Payload.measureDuration(throwingRunnable, new LongReceivable() { // from class: com.amazon.switchyard.mads.sdk.downloader.Payload$Processor$$ExternalSyntheticLambda1
                        @Override // com.amazon.switchyard.mads.sdk.downloader.Payload.LongReceivable
                        public final void receive(long j2) {
                            sharedPreferencesPayloadState.setPatchPreVerifyDurationMillis(j2);
                        }
                    });
                    this.mState.setSourceApkVerifiedForPatch(true);
                }
                if (this.mState.getDownload() == null) {
                    SharedPreferencesPayloadState sharedPreferencesPayloadState2 = this.mState;
                    sharedPreferencesPayloadState2.setDownload(this.mDownloader.start(sharedPreferencesPayloadState2.getDownloadStrategy()));
                    this.mState.setDownloadStartTimeMillis(System.currentTimeMillis());
                    Log.i(TAG, "Download started.");
                }
                DownloadManagerDownloader.Download refreshed = this.mDownloader.getRefreshed(this.mState.getDownload());
                if (!this.mState.getDownload().isComplete() && refreshed.isComplete()) {
                    this.mPayloadEventEmitter.onDownloadSuccess();
                }
                this.mState.setDownload(refreshed);
                String str = TAG;
                Log.i(str, "Download mState: " + this.mState.getDownload().toString());
                if (this.mState.getDownload().isComplete()) {
                    Log.i(str, "Download is complete.");
                    if (this.mState.getDownloadStrategy().getDownloadType() == downloadType2 && this.mState.getPatchedFile() == null) {
                        if (shouldUseContentUri()) {
                            Log.i(str, "Copying patch file from DownloadManager to app owned storage.");
                            file = this.mDownloader.copyToAppStorageDirectory(this.mState.getDownload(), this.mState.getDownloadStrategy());
                        } else {
                            Log.i(str, "Using patch file directly from DownloadManager.");
                            file = new File(this.mState.getDownload().getFileName());
                        }
                        Log.i(str, "Applying patch.");
                        Callable callable = new Callable() { // from class: com.amazon.switchyard.mads.sdk.downloader.Payload$Processor$$ExternalSyntheticLambda2
                            @Override // java.util.concurrent.Callable
                            public final Object call() {
                                return this.f$0.lambda$step$0(file);
                            }
                        };
                        final SharedPreferencesPayloadState sharedPreferencesPayloadState3 = this.mState;
                        Objects.requireNonNull(sharedPreferencesPayloadState3);
                        final File file2 = (File) Payload.measureDuration(callable, new LongReceivable() { // from class: com.amazon.switchyard.mads.sdk.downloader.Payload$Processor$$ExternalSyntheticLambda3
                            @Override // com.amazon.switchyard.mads.sdk.downloader.Payload.LongReceivable
                            public final void receive(long j2) {
                                sharedPreferencesPayloadState3.setPatchDurationMillis(j2);
                            }
                        });
                        Log.i(str, "Verifying patched file.");
                        ThrowingRunnable throwingRunnable2 = new ThrowingRunnable() { // from class: com.amazon.switchyard.mads.sdk.downloader.Payload$Processor$$ExternalSyntheticLambda4
                            @Override // com.amazon.switchyard.mads.sdk.downloader.Payload.ThrowingRunnable
                            public final void call() throws Exception {
                                this.f$0.lambda$step$1(file2);
                            }
                        };
                        final SharedPreferencesPayloadState sharedPreferencesPayloadState4 = this.mState;
                        Objects.requireNonNull(sharedPreferencesPayloadState4);
                        Payload.measureDuration(throwingRunnable2, new LongReceivable() { // from class: com.amazon.switchyard.mads.sdk.downloader.Payload$Processor$$ExternalSyntheticLambda5
                            @Override // com.amazon.switchyard.mads.sdk.downloader.Payload.LongReceivable
                            public final void receive(long j2) {
                                sharedPreferencesPayloadState4.setPatchPostVerifyDurationMillis(j2);
                            }
                        });
                        Log.i(str, "Patched file verified and ready for installation.");
                        this.mPayloadEventEmitter.onPatchSuccess();
                        this.mState.setPatchedFile(file2);
                    }
                }
            } catch (FailureException e2) {
                recordAndEmitFailure(e2);
            } catch (Exception e3) {
                recordAndEmitFailure(new FailureException(FailureException.Step.FAIL, e3));
            }
        }
    }

    public static class Props {
        private String appBundleName;
        private String appName;
        private String displayName;
        private String newVersion;
        private String packageName;

        public static class PropsBuilder {
            private String appBundleName;
            private String appName;
            private String displayName;
            private String newVersion;
            private String packageName;

            public PropsBuilder appBundleName(String str) {
                this.appBundleName = str;
                return this;
            }

            public PropsBuilder appName(String str) {
                this.appName = str;
                return this;
            }

            public Props build() {
                return new Props(this.appBundleName, this.appName, this.packageName, this.displayName, this.newVersion);
            }

            public PropsBuilder displayName(String str) {
                this.displayName = str;
                return this;
            }

            public PropsBuilder newVersion(String str) {
                this.newVersion = str;
                return this;
            }

            public PropsBuilder packageName(String str) {
                this.packageName = str;
                return this;
            }

            public String toString() {
                StringBuilder sb = new StringBuilder("Payload.Props.PropsBuilder(appBundleName=");
                sb.append(this.appBundleName);
                sb.append(", appName=");
                sb.append(this.appName);
                sb.append(", packageName=");
                sb.append(this.packageName);
                sb.append(", displayName=");
                sb.append(this.displayName);
                sb.append(", newVersion=");
                return G$$ExternalSyntheticOutline0.m(sb, this.newVersion, CrashDetailKeys.CLOSED_PARENTHESIS);
            }
        }

        public Props(String str, String str2, String str3, String str4, String str5) {
            this.appBundleName = str;
            this.appName = str2;
            this.packageName = str3;
            this.displayName = str4;
            this.newVersion = str5;
        }

        public static PropsBuilder builder() {
            return new PropsBuilder();
        }

        public String getAppBundleName() {
            return this.appBundleName;
        }

        public String getAppName() {
            return this.appName;
        }

        public String getDisplayName() {
            return this.displayName;
        }

        public String getNewVersion() {
            return this.newVersion;
        }

        public String getPackageName() {
            return this.packageName;
        }

        public void setAppBundleName(String str) {
            this.appBundleName = str;
        }

        public void setAppName(String str) {
            this.appName = str;
        }

        public void setDisplayName(String str) {
            this.displayName = str;
        }

        public void setNewVersion(String str) {
            this.newVersion = str;
        }

        public void setPackageName(String str) {
            this.packageName = str;
        }
    }

    public interface ThrowingRunnable {
        void call() throws Exception;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Object lambda$measureDuration$0(ThrowingRunnable throwingRunnable) throws Exception {
        throwingRunnable.call();
        return null;
    }

    public static <T> T measureDuration(Callable<T> callable, LongReceivable longReceivable) throws Exception {
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            return callable.call();
        } finally {
            longReceivable.receive(System.currentTimeMillis() - jCurrentTimeMillis);
        }
    }

    public static void measureDuration(final ThrowingRunnable throwingRunnable, LongReceivable longReceivable) throws Exception {
        measureDuration(new Callable() { // from class: com.amazon.switchyard.mads.sdk.downloader.Payload$$ExternalSyntheticLambda0
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return Payload.lambda$measureDuration$0(throwingRunnable);
            }
        }, longReceivable);
    }
}

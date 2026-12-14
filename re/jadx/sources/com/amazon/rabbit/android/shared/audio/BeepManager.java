package com.amazon.rabbit.android.shared.audio;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.media.AudioManager;
import android.media.MediaPlayer;
import android.os.VibrationEffect;
import android.os.Vibrator;
import androidx.annotation.UiThread;
import com.amazon.rabbit.android.log.RLog;
import com.amazon.rabbit.android.shared.R;
import java.io.Closeable;
import java.util.HashMap;

/* JADX INFO: loaded from: classes11.dex */
public final class BeepManager implements Closeable {
    private static final String TAG = "BeepManager";
    private Activity mActivity;
    private BeepManagerStrategy mStrategy;

    /* JADX INFO: renamed from: com.amazon.rabbit.android.shared.audio.BeepManager$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$amazon$rabbit$android$shared$audio$BeepManager$ReleaseState;

        static {
            int[] iArr = new int[ReleaseState.values().length];
            $SwitchMap$com$amazon$rabbit$android$shared$audio$BeepManager$ReleaseState = iArr;
            try {
                iArr[ReleaseState.UNRELEASABLE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$amazon$rabbit$android$shared$audio$BeepManager$ReleaseState[ReleaseState.RELEASEABLE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public abstract class BaseBeepManager implements BeepManagerStrategy {
        private BaseBeepManager() {
        }

        public /* synthetic */ BaseBeepManager(BeepManager beepManager, int i2) {
            this();
        }

        private boolean shouldBeep(Context context) {
            return ((AudioManager) context.getSystemService("audio")).getRingerMode() != 2;
        }

        @Override // com.amazon.rabbit.android.shared.audio.BeepManager.BeepManagerStrategy
        public void initialize() {
            if (shouldBeep(BeepManager.this.mActivity)) {
                BeepManager.this.mActivity.setVolumeControlStream(3);
            }
        }
    }

    public interface BeepManagerStrategy {
        void close();

        void initialize();

        void playBeepSoundAndVibrate(BeepProfile beepProfile);
    }

    public enum BeepProfile {
        SUCCESS(200, 0.1f, R.raw.beep),
        ERROR(400, 0.2f, R.raw.beep_error);

        private int beepResource;
        private float beepVolume;
        private long vibrateDuration;

        BeepProfile(long j2, float f2, int i2) {
            this.vibrateDuration = j2;
            this.beepVolume = f2;
            this.beepResource = i2;
        }
    }

    public class BeepProfilePlayer implements MediaPlayer.OnPreparedListener, MediaPlayer.OnErrorListener {
        private final BeepProfile mBeepProfile;
        private MediaPlayer mMediaPlayer;
        private VibrationEffect mVibrationEffect;
        private Vibrator mVibrator;
        private final Object mReleaseStateLock = new Object();
        private ReleaseState mReleaseState = ReleaseState.RELEASEABLE;

        @UiThread
        public BeepProfilePlayer(BeepProfile beepProfile, boolean z2, boolean z3) {
            this.mBeepProfile = beepProfile;
            if (z2) {
                initializeVibrator();
            }
            if (z3) {
                initializeMediaPlayer();
            }
        }

        @UiThread
        private void initializeMediaPlayer() {
            try {
                AssetFileDescriptor assetFileDescriptorOpenRawResourceFd = BeepManager.this.mActivity.getResources().openRawResourceFd(this.mBeepProfile.beepResource);
                if (assetFileDescriptorOpenRawResourceFd != null) {
                    try {
                        MediaPlayer mediaPlayer = new MediaPlayer();
                        mediaPlayer.setAudioStreamType(3);
                        mediaPlayer.setDataSource(assetFileDescriptorOpenRawResourceFd.getFileDescriptor(), assetFileDescriptorOpenRawResourceFd.getStartOffset(), assetFileDescriptorOpenRawResourceFd.getLength());
                        mediaPlayer.setVolume(this.mBeepProfile.beepVolume, this.mBeepProfile.beepVolume);
                        mediaPlayer.setOnPreparedListener(this);
                        mediaPlayer.setOnErrorListener(this);
                        synchronized (this.mReleaseStateLock) {
                            this.mReleaseState = ReleaseState.UNRELEASABLE;
                        }
                        mediaPlayer.prepareAsync();
                        assetFileDescriptorOpenRawResourceFd.close();
                    } catch (Throwable th) {
                        assetFileDescriptorOpenRawResourceFd.close();
                        throw th;
                    }
                }
            } catch (Exception e2) {
                RLog.e(BeepManager.TAG, "Media Player initialization error", e2);
            }
        }

        @UiThread
        private void initializeVibrator() {
            try {
                Vibrator vibrator = (Vibrator) BeepManager.this.mActivity.getSystemService("vibrator");
                this.mVibrator = vibrator;
                if (vibrator != null) {
                    this.mVibrationEffect = VibrationEffect.createOneShot(this.mBeepProfile.vibrateDuration, -1);
                } else {
                    this.mVibrationEffect = null;
                    RLog.w(BeepManager.TAG, "Unable to retrieve Vibrator service.");
                }
            } catch (Exception e2) {
                this.mVibrator = null;
                RLog.e(BeepManager.TAG, "Vibrator initialization error", e2);
            }
        }

        private void safeRelease(MediaPlayer mediaPlayer) {
            synchronized (this.mReleaseStateLock) {
                try {
                    int i2 = AnonymousClass1.$SwitchMap$com$amazon$rabbit$android$shared$audio$BeepManager$ReleaseState[this.mReleaseState.ordinal()];
                    if (i2 == 1) {
                        this.mReleaseState = ReleaseState.DELAYED_RELEASE;
                    } else if (i2 == 2) {
                        this.mReleaseState = ReleaseState.UNRELEASABLE;
                        mediaPlayer.release();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @UiThread
        public void close() {
            MediaPlayer mediaPlayer = this.mMediaPlayer;
            if (mediaPlayer != null) {
                try {
                    safeRelease(mediaPlayer);
                } catch (Exception e2) {
                    RLog.e(BeepManager.TAG, "Error releasing media player", e2);
                }
                this.mMediaPlayer = null;
            }
        }

        @Override // android.media.MediaPlayer.OnErrorListener
        @UiThread
        public boolean onError(MediaPlayer mediaPlayer, int i2, int i3) {
            try {
                safeRelease(mediaPlayer);
            } catch (Exception e2) {
                RLog.e(BeepManager.TAG, "Error releasing media player", e2);
            }
            this.mMediaPlayer = null;
            if (i2 == 100) {
                RLog.wtf(BeepManager.TAG, "Media Player error");
                return true;
            }
            initializeMediaPlayer();
            return true;
        }

        @Override // android.media.MediaPlayer.OnPreparedListener
        @UiThread
        public void onPrepared(MediaPlayer mediaPlayer) {
            try {
                synchronized (this.mReleaseStateLock) {
                    try {
                        ReleaseState releaseState = this.mReleaseState;
                        this.mReleaseState = ReleaseState.RELEASEABLE;
                        if (releaseState == ReleaseState.DELAYED_RELEASE) {
                            safeRelease(mediaPlayer);
                        } else {
                            this.mMediaPlayer = mediaPlayer;
                            mediaPlayer.start();
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            } catch (Exception e2) {
                RLog.e(BeepManager.TAG, "Error trying to play", e2);
            }
        }

        @SuppressLint({"NewApi"})
        @UiThread
        public void play() {
            try {
                MediaPlayer mediaPlayer = this.mMediaPlayer;
                if (mediaPlayer != null) {
                    mediaPlayer.start();
                }
                Vibrator vibrator = this.mVibrator;
                if (vibrator != null) {
                    VibrationEffect vibrationEffect = this.mVibrationEffect;
                    if (vibrationEffect != null) {
                        vibrator.vibrate(vibrationEffect);
                    } else {
                        vibrator.vibrate(this.mBeepProfile.vibrateDuration);
                    }
                }
            } catch (Exception e2) {
                RLog.e(BeepManager.TAG, "Error trying to play", e2);
            }
        }
    }

    public final class CachingAsyncBeepManager extends BaseBeepManager {
        private final HashMap<BeepProfile, BeepProfilePlayer> mCache;
        private final boolean mEnableSound;
        private final boolean mEnableVibration;

        public /* synthetic */ CachingAsyncBeepManager(BeepManager beepManager) {
            this(true, true);
        }

        private CachingAsyncBeepManager(boolean z2, boolean z3) {
            super(BeepManager.this, 0);
            this.mCache = new HashMap<>();
            this.mEnableVibration = z2;
            this.mEnableSound = z3;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$close$1() {
            for (BeepProfilePlayer beepProfilePlayer : this.mCache.values()) {
                if (beepProfilePlayer != null) {
                    beepProfilePlayer.close();
                }
            }
            this.mCache.clear();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$playBeepSoundAndVibrate$0(BeepProfile beepProfile) {
            BeepProfilePlayer beepProfilePlayer = this.mCache.get(beepProfile);
            if (beepProfilePlayer == null) {
                beepProfilePlayer = BeepManager.this.new BeepProfilePlayer(beepProfile, this.mEnableVibration, this.mEnableSound);
                this.mCache.put(beepProfile, beepProfilePlayer);
            }
            beepProfilePlayer.play();
        }

        @Override // com.amazon.rabbit.android.shared.audio.BeepManager.BeepManagerStrategy
        public void close() {
            BeepManager.this.mActivity.runOnUiThread(new Runnable() { // from class: com.amazon.rabbit.android.shared.audio.BeepManager$CachingAsyncBeepManager$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.lambda$close$1();
                }
            });
        }

        @Override // com.amazon.rabbit.android.shared.audio.BeepManager.BaseBeepManager, com.amazon.rabbit.android.shared.audio.BeepManager.BeepManagerStrategy
        public void initialize() {
            super.initialize();
        }

        @Override // com.amazon.rabbit.android.shared.audio.BeepManager.BeepManagerStrategy
        public void playBeepSoundAndVibrate(final BeepProfile beepProfile) {
            BeepManager.this.mActivity.runOnUiThread(new Runnable() { // from class: com.amazon.rabbit.android.shared.audio.BeepManager$CachingAsyncBeepManager$$ExternalSyntheticLambda1
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.lambda$playBeepSoundAndVibrate$0(beepProfile);
                }
            });
        }
    }

    public enum ReleaseState {
        UNRELEASABLE,
        RELEASEABLE,
        DELAYED_RELEASE
    }

    public BeepManager(Activity activity) {
        this.mActivity = activity;
        CachingAsyncBeepManager cachingAsyncBeepManager = new CachingAsyncBeepManager(this);
        this.mStrategy = cachingAsyncBeepManager;
        cachingAsyncBeepManager.initialize();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        BeepManagerStrategy beepManagerStrategy = this.mStrategy;
        if (beepManagerStrategy != null) {
            beepManagerStrategy.close();
            this.mStrategy = null;
        }
    }

    public void playBeepSoundAndVibrate(BeepProfile beepProfile) {
        BeepManagerStrategy beepManagerStrategy = this.mStrategy;
        if (beepManagerStrategy != null) {
            beepManagerStrategy.playBeepSoundAndVibrate(beepProfile);
        }
    }
}

package com.amazon.rabbit.android.util;

import android.app.NotificationManager;
import android.content.Context;
import android.media.AudioManager;
import android.media.MediaPlayer;
import android.net.Uri;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.log.RLog;
import com.amazon.rabbit.platform.properties.RabbitBuildProperties;
import java.io.IOException;
import java.util.LinkedHashSet;
import java.util.Set;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SoundUtils.kt */
/* JADX INFO: loaded from: classes12.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010#\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 \u00172\u00020\u0001:\u0001\u0017B!\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u000e\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013J\b\u0010\u0014\u001a\u00020\u0011H\u0002J\b\u0010\u0015\u001a\u00020\u0011H\u0002J\b\u0010\u0016\u001a\u00020\u0011H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0018"}, d2 = {"Lcom/amazon/rabbit/android/util/SoundUtils;", "", "context", "Landroid/content/Context;", "audioManager", "Landroid/media/AudioManager;", "rabbitBuildProperties", "Lcom/amazon/rabbit/platform/properties/RabbitBuildProperties;", "<init>", "(Landroid/content/Context;Landroid/media/AudioManager;Lcom/amazon/rabbit/platform/properties/RabbitBuildProperties;)V", "volume", "", "ringerMode", "activeMediaPlayers", "", "Landroid/media/MediaPlayer;", "playSoundIgnoringSystemVolume", "", "soundSource", "Landroid/net/Uri;", "setVolumeMax", "saveAudioConfiguration", "restoreAudioConfiguration", "Companion", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class SoundUtils {
    private final Set<MediaPlayer> activeMediaPlayers;
    private final AudioManager audioManager;
    private final Context context;
    private final RabbitBuildProperties rabbitBuildProperties;
    private int ringerMode;
    private int volume;
    public static final int $stable = 8;
    private static final String TAG = "SoundUtils";

    @Inject
    public SoundUtils(Context context, AudioManager audioManager, RabbitBuildProperties rabbitBuildProperties) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(audioManager, "audioManager");
        Intrinsics.checkNotNullParameter(rabbitBuildProperties, "rabbitBuildProperties");
        this.context = context;
        this.audioManager = audioManager;
        this.rabbitBuildProperties = rabbitBuildProperties;
        this.activeMediaPlayers = new LinkedHashSet();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void playSoundIgnoringSystemVolume$lambda$0(SoundUtils soundUtils, MediaPlayer mediaPlayer) {
        soundUtils.activeMediaPlayers.remove(mediaPlayer);
        if (soundUtils.activeMediaPlayers.isEmpty()) {
            soundUtils.restoreAudioConfiguration();
        }
        mediaPlayer.release();
    }

    private final void restoreAudioConfiguration() {
        if (this.rabbitBuildProperties.getIgnoreMaxVolume()) {
            return;
        }
        Object systemService = this.context.getSystemService("notification");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.app.NotificationManager");
        if (!((NotificationManager) systemService).isNotificationPolicyAccessGranted()) {
            RLog.w(TAG, "Ignore audio setting without modifying notification policy!");
        } else {
            this.audioManager.setRingerMode(this.ringerMode);
            this.audioManager.setStreamVolume(this.ringerMode, this.volume, 0);
        }
    }

    private final void saveAudioConfiguration() {
        int ringerMode = this.audioManager.getRingerMode();
        this.ringerMode = ringerMode;
        this.volume = this.audioManager.getStreamVolume(ringerMode);
    }

    private final void setVolumeMax() {
        if (this.rabbitBuildProperties.getIgnoreMaxVolume()) {
            return;
        }
        Object systemService = this.context.getSystemService("notification");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.app.NotificationManager");
        if (((NotificationManager) systemService).getCurrentInterruptionFilter() != 1 || this.audioManager.getRingerMode() == 0) {
            return;
        }
        int streamMaxVolume = this.audioManager.getStreamMaxVolume(4);
        this.audioManager.setRingerMode(2);
        this.audioManager.setStreamVolume(4, streamMaxVolume, 0);
    }

    public final synchronized void playSoundIgnoringSystemVolume(Uri soundSource) {
        try {
            Intrinsics.checkNotNullParameter(soundSource, "soundSource");
            MediaPlayer mediaPlayer = new MediaPlayer();
            mediaPlayer.setAudioStreamType(4);
            try {
                try {
                    mediaPlayer.setDataSource(this.context, soundSource);
                    mediaPlayer.prepare();
                    if (this.activeMediaPlayers.isEmpty()) {
                        saveAudioConfiguration();
                    }
                    setVolumeMax();
                    this.activeMediaPlayers.add(mediaPlayer);
                    mediaPlayer.setOnCompletionListener(new MediaPlayer.OnCompletionListener() { // from class: com.amazon.rabbit.android.util.SoundUtils$$ExternalSyntheticLambda0
                        @Override // android.media.MediaPlayer.OnCompletionListener
                        public final void onCompletion(MediaPlayer mediaPlayer2) {
                            SoundUtils.playSoundIgnoringSystemVolume$lambda$0(this.f$0, mediaPlayer2);
                        }
                    });
                    mediaPlayer.start();
                } catch (SecurityException e2) {
                    RLog.w(TAG, "Failed to play sound.", e2);
                }
            } catch (IOException e3) {
                RLog.w(TAG, "Failed to play sound.", e3);
            }
        } catch (Throwable th) {
            throw th;
        }
    }
}

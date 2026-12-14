package androidx.camera.core.internal.compat;

/* JADX INFO: loaded from: classes.dex */
public final class MediaActionSoundCompat {
    private MediaActionSoundCompat() {
    }

    public static boolean mustPlayShutterSound() {
        return MediaActionSoundCompatApi33Impl.mustPlayShutterSound();
    }
}

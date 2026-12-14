package coil3.util;

/* JADX INFO: compiled from: mimeTypes.android.kt */
/* JADX INFO: loaded from: classes22.dex */
public final class MimeTypes_androidKt {
    public static final String extensionFromMimeTypeMap(String str) {
        return android.webkit.MimeTypeMap.getSingleton().getMimeTypeFromExtension(str);
    }
}

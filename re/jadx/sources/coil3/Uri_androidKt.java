package coil3;

/* JADX INFO: compiled from: Uri.android.kt */
/* JADX INFO: loaded from: classes22.dex */
public final class Uri_androidKt {
    public static final android.net.Uri toAndroidUri(Uri uri) {
        return android.net.Uri.parse(uri.data);
    }

    public static final Uri toCoilUri(android.net.Uri uri) {
        return UriKt.toUri$default(uri.toString(), null, 1, null);
    }
}

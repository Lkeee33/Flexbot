package com.amazon.geostudio.sdk.renderer;

import android.content.Intent;
import android.net.Uri;
import android.webkit.WebChromeClient;
import java.io.File;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FileChooserPlatform.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\b`\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&J \u0010\b\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u0006\u001a\u00020\u0007H&J\u0018\u0010\u000b\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u0006\u001a\u00020\u0007H&J\b\u0010\f\u001a\u00020\rH&J\u0012\u0010\u000e\u001a\u0004\u0018\u00010\n2\u0006\u0010\u000f\u001a\u00020\rH&J\b\u0010\u0010\u001a\u00020\u0003H&J\u0010\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0006\u001a\u00020\u0007H&J'\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u00142\u0006\u0010\u0015\u001a\u00020\u00072\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017H&¢\u0006\u0002\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\u00122\u0006\u0010\u000f\u001a\u00020\rH&J\u0010\u0010\u001a\u001a\u00020\u00122\u0006\u0010\u001b\u001a\u00020\u001cH\u0016¨\u0006\u001dÀ\u0006\u0003"}, d2 = {"Lcom/amazon/geostudio/sdk/renderer/FileChooserPlatform;", "", "launchPicker", "", "params", "Landroid/webkit/WebChromeClient$FileChooserParams;", "requestCode", "", "launchCameraOrPicker", "output", "Landroid/net/Uri;", "launchCapture", "newCaptureFile", "Ljava/io/File;", "captureUri", "file", "cameraPermissionSatisfied", "requestCameraPermission", "", "parsePickerResult", "", "resultCode", "data", "Landroid/content/Intent;", "(ILandroid/content/Intent;)[Landroid/net/Uri;", "deleteInBackground", "log", "message", "", "GeoStudioAndroidSDK_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface FileChooserPlatform {

    /* JADX INFO: compiled from: FileChooserPlatform.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class DefaultImpls {
        @Deprecated
        public static void log(FileChooserPlatform fileChooserPlatform, String message) {
            Intrinsics.checkNotNullParameter(message, "message");
            FileChooserPlatform.super.log(message);
        }
    }

    boolean cameraPermissionSatisfied();

    Uri captureUri(File file);

    void deleteInBackground(File file);

    boolean launchCameraOrPicker(WebChromeClient.FileChooserParams params, Uri output, int requestCode);

    boolean launchCapture(Uri output, int requestCode);

    boolean launchPicker(WebChromeClient.FileChooserParams params, int requestCode);

    default void log(String message) {
        Intrinsics.checkNotNullParameter(message, "message");
    }

    File newCaptureFile();

    Uri[] parsePickerResult(int resultCode, Intent data);

    void requestCameraPermission(int requestCode);
}

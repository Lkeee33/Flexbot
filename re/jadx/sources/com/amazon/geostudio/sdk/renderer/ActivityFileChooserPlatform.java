package com.amazon.geostudio.sdk.renderer;

import android.app.Activity;
import android.content.ClipData;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.util.Log;
import android.webkit.WebChromeClient;
import androidx.core.content.ContextCompat;
import androidx.core.content.FileProvider;
import androidx.media3.muxer.MuxerUtil$$ExternalSyntheticOutline0;
import androidx.window.core.Version$$ExternalSyntheticLambda0;
import com.amazon.rabbit.android.communication.iris.media.uploadmedia.UploadMediaInteractor;
import com.google.android.material.button.MaterialButton$$ExternalSyntheticLambda1;
import com.withpersona.sdk2.camera.camera2.Camera2UtilsKt;
import com.withpersona.sdk2.inquiry.document.DocumentWorkflow$$ExternalSyntheticLambda35;
import java.io.File;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import kotlin.Metadata;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.ArraysKt___ArraysKt$$ExternalSyntheticLambda8;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FileChooserPlatform.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u0000 &2\u00020\u0001:\u0001&B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0018\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016J \u0010\f\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\n\u001a\u00020\u000bH\u0016J\u0018\u0010\u000f\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\n\u001a\u00020\u000bH\u0016J\b\u0010\u0010\u001a\u00020\u0011H\u0016J\u0012\u0010\u0012\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u0013\u001a\u00020\u0011H\u0016J\b\u0010\u0014\u001a\u00020\u0007H\u0016J\u0010\u0010\u0015\u001a\u00020\u00162\u0006\u0010\n\u001a\u00020\u000bH\u0016J'\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u00182\u0006\u0010\u0019\u001a\u00020\u000b2\b\u0010\u001a\u001a\u0004\u0018\u00010\u001bH\u0016¢\u0006\u0002\u0010\u001cJ\u0010\u0010\u001d\u001a\u00020\u00162\u0006\u0010\u0013\u001a\u00020\u0011H\u0016J\u0010\u0010\u001e\u001a\u00020\u00162\u0006\u0010\u001f\u001a\u00020 H\u0016J&\u0010!\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\"\u001a\u00020 2\f\u0010#\u001a\b\u0012\u0004\u0012\u00020\u001b0$H\u0002J\b\u0010%\u001a\u00020\u0007H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006'"}, d2 = {"Lcom/amazon/geostudio/sdk/renderer/ActivityFileChooserPlatform;", "Lcom/amazon/geostudio/sdk/renderer/FileChooserPlatform;", "activity", "Landroid/app/Activity;", "<init>", "(Landroid/app/Activity;)V", "launchPicker", "", "params", "Landroid/webkit/WebChromeClient$FileChooserParams;", "requestCode", "", "launchCameraOrPicker", "output", "Landroid/net/Uri;", "launchCapture", "newCaptureFile", "Ljava/io/File;", "captureUri", "file", "cameraPermissionSatisfied", "requestCameraPermission", "", "parsePickerResult", "", "resultCode", "data", "Landroid/content/Intent;", "(ILandroid/content/Intent;)[Landroid/net/Uri;", "deleteInBackground", "log", "message", "", "start", "what", "buildIntent", "Lkotlin/Function0;", "declaresCameraPermission", "Companion", "GeoStudioAndroidSDK_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class ActivityFileChooserPlatform implements FileChooserPlatform {
    private static final Companion Companion = new Companion(null);
    private static final String TAG = "WebViewFileChooser";
    private static final ExecutorService cleanupExecutor;
    private final Activity activity;

    /* JADX INFO: compiled from: FileChooserPlatform.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\b"}, d2 = {"Lcom/amazon/geostudio/sdk/renderer/ActivityFileChooserPlatform$Companion;", "", "<init>", "()V", "TAG", "", "cleanupExecutor", "Ljava/util/concurrent/ExecutorService;", "GeoStudioAndroidSDK_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static {
        ExecutorService executorServiceNewSingleThreadExecutor = Executors.newSingleThreadExecutor(new ActivityFileChooserPlatform$$ExternalSyntheticLambda2());
        Intrinsics.checkNotNullExpressionValue(executorServiceNewSingleThreadExecutor, "newSingleThreadExecutor(...)");
        cleanupExecutor = executorServiceNewSingleThreadExecutor;
    }

    public ActivityFileChooserPlatform(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.activity = activity;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Thread cleanupExecutor$lambda$0(Runnable runnable) {
        Thread thread = new Thread(runnable, "geostudio-capture-cleanup");
        thread.setDaemon(true);
        return thread;
    }

    private final boolean declaresCameraPermission() {
        try {
            String[] strArr = this.activity.getPackageManager().getPackageInfo(this.activity.getPackageName(), 4096).requestedPermissions;
            return strArr != null && ArraysKt___ArraysKt.contains(strArr, "android.permission.CAMERA");
        } catch (PackageManager.NameNotFoundException e2) {
            Log.w(TAG, "Could not read declared permissions", e2);
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Intent launchCameraOrPicker$lambda$0(WebChromeClient.FileChooserParams fileChooserParams, Uri uri) {
        Intent intent = new Intent("android.media.action.IMAGE_CAPTURE");
        intent.putExtra("output", uri);
        intent.addFlags(3);
        Intent intentCreateChooser = Intent.createChooser(fileChooserParams.createIntent(), null);
        intentCreateChooser.putExtra("android.intent.extra.INITIAL_INTENTS", new Intent[]{intent});
        Intrinsics.checkNotNullExpressionValue(intentCreateChooser, "apply(...)");
        return intentCreateChooser;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Intent launchCapture$lambda$0(Uri uri) {
        Intent intent = new Intent("android.media.action.IMAGE_CAPTURE");
        intent.putExtra("output", uri);
        intent.addFlags(3);
        return intent;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Intent launchPicker$lambda$0(WebChromeClient.FileChooserParams fileChooserParams) {
        Intent intentCreateIntent = fileChooserParams.createIntent();
        Intrinsics.checkNotNullExpressionValue(intentCreateIntent, "createIntent(...)");
        return intentCreateIntent;
    }

    private final boolean start(int requestCode, String what, Function0<? extends Intent> buildIntent) {
        try {
            this.activity.startActivityForResult(buildIntent.invoke(), requestCode);
            return true;
        } catch (RuntimeException e2) {
            Log.w(TAG, "Could not open the " + what, e2);
            return false;
        }
    }

    @Override // com.amazon.geostudio.sdk.renderer.FileChooserPlatform
    public boolean cameraPermissionSatisfied() {
        return !declaresCameraPermission() || ContextCompat.checkSelfPermission(this.activity, "android.permission.CAMERA") == 0;
    }

    @Override // com.amazon.geostudio.sdk.renderer.FileChooserPlatform
    public Uri captureUri(File file) {
        Intrinsics.checkNotNullParameter(file, "file");
        try {
            Activity activity = this.activity;
            return FileProvider.getUriForFile(activity, GeoStudioCaptureFileProvider.INSTANCE.authority(activity), file);
        } catch (IllegalArgumentException e2) {
            Log.e(TAG, "Capture FileProvider is not configured for " + file.getAbsolutePath(), e2);
            return null;
        }
    }

    @Override // com.amazon.geostudio.sdk.renderer.FileChooserPlatform
    public void deleteInBackground(File file) {
        Intrinsics.checkNotNullParameter(file, "file");
        cleanupExecutor.execute(new MaterialButton$$ExternalSyntheticLambda1(file, 2));
    }

    @Override // com.amazon.geostudio.sdk.renderer.FileChooserPlatform
    public boolean launchCameraOrPicker(WebChromeClient.FileChooserParams params, Uri output, int requestCode) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(output, "output");
        return start(requestCode, "camera-or-gallery chooser", new DocumentWorkflow$$ExternalSyntheticLambda35(2, params, output));
    }

    @Override // com.amazon.geostudio.sdk.renderer.FileChooserPlatform
    public boolean launchCapture(Uri output, int requestCode) {
        Intrinsics.checkNotNullParameter(output, "output");
        return start(requestCode, Camera2UtilsKt.LOG_CATEGORY_CAMERA, new ArraysKt___ArraysKt$$ExternalSyntheticLambda8(output, 2));
    }

    @Override // com.amazon.geostudio.sdk.renderer.FileChooserPlatform
    public boolean launchPicker(WebChromeClient.FileChooserParams params, int requestCode) {
        Intrinsics.checkNotNullParameter(params, "params");
        return start(requestCode, "file picker", new Version$$ExternalSyntheticLambda0(params, 4));
    }

    @Override // com.amazon.geostudio.sdk.renderer.FileChooserPlatform
    public void log(String message) {
        Intrinsics.checkNotNullParameter(message, "message");
    }

    @Override // com.amazon.geostudio.sdk.renderer.FileChooserPlatform
    public File newCaptureFile() {
        return new File(GeoStudioCaptureFileProvider.INSTANCE.captureDir(this.activity), MuxerUtil$$ExternalSyntheticOutline0.m(System.currentTimeMillis(), "capture_", UploadMediaInteractor.IMAGE_UPLOAD_FILE_EXTENSION));
    }

    @Override // com.amazon.geostudio.sdk.renderer.FileChooserPlatform
    public Uri[] parsePickerResult(int resultCode, Intent data) {
        Uri data2;
        Uri uri;
        if (resultCode == -1 && data != null) {
            ClipData clipData = data.getClipData();
            List listCreateListBuilder = CollectionsKt__CollectionsJVMKt.createListBuilder();
            if (clipData != null) {
                int itemCount = clipData.getItemCount();
                for (int i2 = 0; i2 < itemCount; i2++) {
                    ClipData.Item itemAt = clipData.getItemAt(i2);
                    if (itemAt != null && (uri = itemAt.getUri()) != null) {
                        listCreateListBuilder.add(uri);
                    }
                }
            }
            if (listCreateListBuilder.isEmpty() && (data2 = data.getData()) != null) {
                listCreateListBuilder.add(data2);
            }
            List listBuild = CollectionsKt__CollectionsJVMKt.build(listCreateListBuilder);
            if (listBuild.isEmpty()) {
                listBuild = null;
            }
            if (listBuild != null) {
                return (Uri[]) listBuild.toArray(new Uri[0]);
            }
        }
        return null;
    }

    @Override // com.amazon.geostudio.sdk.renderer.FileChooserPlatform
    public void requestCameraPermission(int requestCode) {
        this.activity.requestPermissions(new String[]{"android.permission.CAMERA"}, requestCode);
    }
}

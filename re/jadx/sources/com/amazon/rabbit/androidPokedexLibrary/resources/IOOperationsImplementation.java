package com.amazon.rabbit.androidPokedexLibrary.resources;

import android.content.res.Resources;
import com.amazon.device.crashmanager.processor.JavaCrashArtifactProcessor$$ExternalSyntheticOutline0;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileWriter;
import java.io.IOException;
import java.io.InputStream;
import java.io.Writer;
import java.net.URL;
import java.net.URLConnection;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: IOOperationsImplementation.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\b\u0016\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\u0018\u0010\b\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0016J\u0018\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u0007H\u0002J\u0018\u0010\u0011\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u0007H\u0016J\u0018\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u0007H\u0016¨\u0006\u0014"}, d2 = {"Lcom/amazon/rabbit/androidPokedexLibrary/resources/IOOperationsImplementation;", "Lcom/amazon/rabbit/androidPokedexLibrary/resources/IOOperations;", "<init>", "()V", "getStreamFromUrl", "Ljava/io/InputStream;", "urlString", "", "getStreamFromResource", "resources", "Landroid/content/res/Resources;", "resourceId", "", "getFile", "Ljava/io/File;", "dir", "fileName", "getStreamFromFile", "getWriterFromFile", "Ljava/io/Writer;", "AndroidPokedexLibrary_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public class IOOperationsImplementation implements IOOperations {
    private final File getFile(File dir, String fileName) {
        File file = new File(dir, fileName);
        if (file.exists() && file.isDirectory()) {
            throw new RuntimeException(JavaCrashArtifactProcessor$$ExternalSyntheticOutline0.m(file.getAbsolutePath(), " is a directory"));
        }
        return file;
    }

    @Override // com.amazon.rabbit.androidPokedexLibrary.resources.IOOperations
    public InputStream getStreamFromFile(File dir, String fileName) {
        Intrinsics.checkNotNullParameter(dir, "dir");
        Intrinsics.checkNotNullParameter(fileName, "fileName");
        return new FileInputStream(getFile(dir, fileName));
    }

    @Override // com.amazon.rabbit.androidPokedexLibrary.resources.IOOperations
    public InputStream getStreamFromResource(Resources resources, int resourceId) {
        Intrinsics.checkNotNullParameter(resources, "resources");
        InputStream inputStreamOpenRawResource = resources.openRawResource(resourceId);
        Intrinsics.checkNotNullExpressionValue(inputStreamOpenRawResource, "openRawResource(...)");
        return inputStreamOpenRawResource;
    }

    @Override // com.amazon.rabbit.androidPokedexLibrary.resources.IOOperations
    public InputStream getStreamFromUrl(String urlString) throws IOException {
        Intrinsics.checkNotNullParameter(urlString, "urlString");
        URLConnection uRLConnectionOpenConnection = new URL(urlString).openConnection();
        uRLConnectionOpenConnection.setConnectTimeout(500);
        InputStream inputStream = uRLConnectionOpenConnection.getInputStream();
        Intrinsics.checkNotNullExpressionValue(inputStream, "getInputStream(...)");
        return inputStream;
    }

    @Override // com.amazon.rabbit.androidPokedexLibrary.resources.IOOperations
    public Writer getWriterFromFile(File dir, String fileName) {
        Intrinsics.checkNotNullParameter(dir, "dir");
        Intrinsics.checkNotNullParameter(fileName, "fileName");
        return new FileWriter(getFile(dir, fileName));
    }
}

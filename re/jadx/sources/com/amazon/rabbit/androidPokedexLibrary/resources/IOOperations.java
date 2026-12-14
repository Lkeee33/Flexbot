package com.amazon.rabbit.androidPokedexLibrary.resources;

import android.content.res.Resources;
import java.io.File;
import java.io.InputStream;
import java.io.Writer;
import kotlin.Metadata;

/* JADX INFO: compiled from: IOOperations.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0018\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH&J\u0018\u0010\u000b\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u0005H&J\u0018\u0010\u000f\u001a\u00020\u00102\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u0005H&¨\u0006\u0011À\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/androidPokedexLibrary/resources/IOOperations;", "", "getStreamFromUrl", "Ljava/io/InputStream;", "urlString", "", "getStreamFromResource", "resources", "Landroid/content/res/Resources;", "resourceId", "", "getStreamFromFile", "dir", "Ljava/io/File;", "fileName", "getWriterFromFile", "Ljava/io/Writer;", "AndroidPokedexLibrary_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface IOOperations {
    InputStream getStreamFromFile(File dir, String fileName);

    InputStream getStreamFromResource(Resources resources, int resourceId);

    InputStream getStreamFromUrl(String urlString);

    Writer getWriterFromFile(File dir, String fileName);
}

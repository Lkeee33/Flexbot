package com.amazon.rabbit.android.onroad.util;

import android.content.Context;
import com.amazon.statusreasonmapping.FileManager;
import java.io.IOException;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ReasonCodeMappingFileManager.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0002\b\u0016\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0016J\u0013\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u000bH\u0016¢\u0006\u0002\u0010\fR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/amazon/rabbit/android/onroad/util/ReasonCodeMappingFileManager;", "Lcom/amazon/statusreasonmapping/FileManager;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "getInputStreamReader", "Ljava/io/InputStreamReader;", "filePath", "", "getVersionFileNames", "", "()[Ljava/lang/String;", "RabbitAndroidOnRoad_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public class ReasonCodeMappingFileManager implements FileManager {
    private final Context context;

    @Inject
    public ReasonCodeMappingFileManager(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
    }

    @Override // com.amazon.statusreasonmapping.FileManager
    public InputStreamReader getInputStreamReader(String filePath) {
        Intrinsics.checkNotNullParameter(filePath, "filePath");
        return new InputStreamReader(this.context.getAssets().open("reasoncodemapping/" + filePath), StandardCharsets.UTF_8);
    }

    @Override // com.amazon.statusreasonmapping.FileManager
    public String[] getVersionFileNames() throws IOException {
        String[] list = this.context.getAssets().list("reasoncodemapping");
        Intrinsics.checkNotNull(list);
        return list;
    }
}

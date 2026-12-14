package com.amazon.statusreasonmapping;

import androidx.browser.trusted.TrustedWebActivityServiceConnection$$ExternalSyntheticOutline0;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FileManager.kt */
/* JADX INFO: loaded from: classes18.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\u0016¢\u0006\u0002\u0010\u0007J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0006H\u0016¨\u0006\u000b"}, d2 = {"Lcom/amazon/statusreasonmapping/DefaultFileManager;", "Lcom/amazon/statusreasonmapping/FileManager;", "<init>", "()V", "getVersionFileNames", "", "", "()[Ljava/lang/String;", "getInputStreamReader", "Ljava/io/InputStreamReader;", "filePath", "ReasonCodeMappingLibJava"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class DefaultFileManager implements FileManager {
    @Override // com.amazon.statusreasonmapping.FileManager
    public InputStreamReader getInputStreamReader(String filePath) {
        Intrinsics.checkNotNullParameter(filePath, "filePath");
        return new InputStreamReader(new FileInputStream(TrustedWebActivityServiceConnection$$ExternalSyntheticOutline0.m("build/configuration/", filePath)), StandardCharsets.UTF_8);
    }

    @Override // com.amazon.statusreasonmapping.FileManager
    public String[] getVersionFileNames() {
        String[] list = new File("build/configuration").list();
        Intrinsics.checkNotNull(list);
        return list;
    }
}

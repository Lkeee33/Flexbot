package com.amazonaws.mobileconnectors.amazonmobileanalytics.internal.validate;

import com.amazonaws.mobileconnectors.amazonmobileanalytics.internal.core.AnalyticsContext;
import com.amazonaws.mobileconnectors.amazonmobileanalytics.internal.core.system.FileManager;
import java.io.File;
import java.io.IOException;

/* JADX INFO: loaded from: classes18.dex */
@Deprecated
public class FileManagerValidator {
    public void validate(AnalyticsContext analyticsContext) {
        FileManager fileManager = analyticsContext.getSystem().getFileManager();
        try {
            File fileCreateFile = fileManager.createFile(new File(fileManager.getDirectory(""), "validatorFile"));
            if (fileCreateFile == null) {
                throw new RuntimeException("Encountered an error accessing the file system, could not create files");
            }
            if (!fileManager.deleteFile(fileCreateFile)) {
                throw new RuntimeException("Encountered an error accessing the file system, could not delete files");
            }
        } catch (IOException e2) {
            throw new RuntimeException("Encountered an error accessing the file system", e2);
        }
    }
}

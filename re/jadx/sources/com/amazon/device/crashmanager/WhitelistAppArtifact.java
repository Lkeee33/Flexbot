package com.amazon.device.crashmanager;

import androidx.browser.trusted.TrustedWebActivityServiceConnection$$ExternalSyntheticOutline0;
import com.amazon.device.crashmanager.source.WhitelistAppArtifactSource;
import com.amazon.dp.logger.DPLogger;
import com.amazon.switchyard.mads.sdk.MadsConstants;
import java.io.InputStream;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes23.dex */
public class WhitelistAppArtifact extends Artifact {
    private static final DPLogger log = new DPLogger("WhitelistAppArtifact");

    public WhitelistAppArtifact(String str, InputStream inputStream, long j2) {
        super(str, inputStream, j2);
    }

    @Override // com.amazon.device.crashmanager.Artifact
    public boolean shouldUploadArtifact() {
        DPLogger dPLogger = log;
        dPLogger.info("shouldUploadArtifact", "Verifying that the artifact can be uploaded", new Object[0]);
        Pattern whiteListedAppPatternsForTag = WhitelistAppArtifactSource.getWhiteListedAppPatternsForTag(getTag());
        String str = getMetadataMap().get(MadsConstants.JSON_APP_NAME);
        dPLogger.info("shouldUploadArtifact", TrustedWebActivityServiceConnection$$ExternalSyntheticOutline0.m("mAppName: ", str), new Object[0]);
        if (whiteListedAppPatternsForTag.matcher(str).matches()) {
            return true;
        }
        dPLogger.info("shouldUploadArtifact", "Artifact is not whitelisted to be uploaded", new Object[0]);
        return false;
    }
}

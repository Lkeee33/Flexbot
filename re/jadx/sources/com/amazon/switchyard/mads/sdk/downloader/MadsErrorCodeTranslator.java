package com.amazon.switchyard.mads.sdk.downloader;

import com.amazon.switchyard.logging.javax.inject.Inject;

/* JADX INFO: loaded from: classes18.dex */
class MadsErrorCodeTranslator {
    static final Payload.FailureException.Details INSUFFICIENT_MEMORY = Payload.FailureException.Details.builder().step(Payload.FailureException.Step.DOWNLOAD).reason(DownloadManagerDownloader.FailureReason.DOWNLOAD_FAILED_WITH_REASON.name()).message(String.valueOf(1006)).build();

    @Inject
    public MadsErrorCodeTranslator() {
    }

    public int translateToMadsErrorCode(Payload.FailureException.Details details) {
        return INSUFFICIENT_MEMORY.equals(details) ? 2 : 1;
    }
}

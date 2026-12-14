package com.withpersona.sdk2.inquiry.nfc.impl;

import com.withpersona.sdk2.inquiry.logger.LoggerModule;
import com.withpersona.sdk2.inquiry.shared.files.FilesModule;
import dagger.internal.DaggerGenerated;

/* JADX INFO: loaded from: classes19.dex */
@DaggerGenerated
public final class DaggerNfcComponent {

    public static final class Builder {
        public FilesModule filesModule;
        public LoggerModule loggerModule;

        private Builder() {
        }

        public /* synthetic */ Builder(int i2) {
            this();
        }
    }

    private DaggerNfcComponent() {
    }

    public static Builder builder() {
        return new Builder(0);
    }
}

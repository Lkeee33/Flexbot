package com.bugsnag.android;

import java.io.File;
import java.util.Comparator;
import java.util.UUID;

/* JADX INFO: compiled from: SessionStore.kt */
/* JADX INFO: loaded from: classes27.dex */
public final class SessionStore extends FileStore {
    public static final Companion Companion = new Companion(0);
    private static final Comparator<? super File> SESSION_COMPARATOR = new SessionStore$$ExternalSyntheticLambda0();
    public final String apiKey;

    /* JADX INFO: compiled from: SessionStore.kt */
    @kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/bugsnag/android/SessionStore$Companion;", "", "<init>", "()V", "bugsnag-android-core_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(int i2) {
            this();
        }
    }

    public SessionStore(File file, int i2, String str, Logger logger) {
        super(new File(file, "sessions"), i2, logger, null);
        this.apiKey = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int SESSION_COMPARATOR$lambda$0(File file, File file2) {
        if (file == null && file2 == null) {
            return 0;
        }
        if (file == null) {
            return 1;
        }
        if (file2 == null) {
            return -1;
        }
        return file.getName().compareTo(file2.getName());
    }

    @Override // com.bugsnag.android.FileStore
    public final String getFilename(JsonStream.Streamable streamable) {
        SessionFilenameInfo.Companion.getClass();
        String str = streamable instanceof Session ? ((Session) streamable).apiKey : this.apiKey;
        long jCurrentTimeMillis = System.currentTimeMillis();
        return str + '_' + UUID.randomUUID().toString() + jCurrentTimeMillis + "_v3.json";
    }
}

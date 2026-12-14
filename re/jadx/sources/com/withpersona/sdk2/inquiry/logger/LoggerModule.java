package com.withpersona.sdk2.inquiry.logger;

import android.content.Context;
import com.withpersona.sdk2.inquiry.nfc.impl.NfcReaderActivity;
import dagger.Module;
import dagger.Provides;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Logger.kt */
/* JADX INFO: loaded from: classes19.dex */
@Module
public final class LoggerModule {
    public final NfcReaderActivity activity;

    public LoggerModule(NfcReaderActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.activity = activity;
    }

    @Provides
    public final Context context() {
        Context applicationContext = this.activity.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        return applicationContext;
    }

    @Provides
    public final Logger logger(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new Logger(context);
    }
}

package com.amazon.rabbit.android.tedp;

import kotlin.Metadata;

/* JADX INFO: compiled from: LoggingComponent.kt */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\bg\u0018\u00002\u00020\u0001J\f\u0010\u0002\u001a\u00060\u0003j\u0002`\u0004H\u0017¨\u0006\u0005À\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/android/tedp/LoggingComponent;", "", "providesRootLoggingTag", "", "Lcom/amazon/lastmile/mobile/logging/RootLoggingTag;", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface LoggingComponent {

    /* JADX INFO: compiled from: LoggingComponent.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class DefaultImpls {
        @Deprecated
        public static String providesRootLoggingTag(LoggingComponent loggingComponent) {
            return LoggingComponent.super.providesRootLoggingTag();
        }
    }

    default String providesRootLoggingTag() {
        return "RabbitAndroidApp";
    }
}

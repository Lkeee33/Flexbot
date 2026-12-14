package com.amazon.rabbit.returns.business.revy.persistence;

import kotlin.Metadata;

/* JADX INFO: compiled from: RevyADOLPreferences.kt */
/* JADX INFO: loaded from: classes17.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\bf\u0018\u0000 \u000e2\u00020\u0001:\u0001\u000eJ\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0017\u0010\n\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0004\u001a\u00020\u0005H&¢\u0006\u0002\u0010\fJ\b\u0010\r\u001a\u00020\u0007H&¨\u0006\u000fÀ\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/returns/business/revy/persistence/RevyADOLPreferences;", "", "shouldShowFtux", "", "directedId", "", "incrementFtuxShown", "", "getFtuxShownCount", "", "getLastShownTimeMillis", "", "(Ljava/lang/String;)Ljava/lang/Long;", "clear", "Companion", "RabbitReturns-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface RevyADOLPreferences {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = Companion.$$INSTANCE;
    public static final int MAX_FTUX_SHOWN_COUNT = 3;

    /* JADX INFO: compiled from: RevyADOLPreferences.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lcom/amazon/rabbit/returns/business/revy/persistence/RevyADOLPreferences$Companion;", "", "<init>", "()V", "MAX_FTUX_SHOWN_COUNT", "", "RabbitReturns-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();
        public static final int MAX_FTUX_SHOWN_COUNT = 3;

        private Companion() {
        }
    }

    void clear();

    int getFtuxShownCount(String directedId);

    Long getLastShownTimeMillis(String directedId);

    void incrementFtuxShown(String directedId);

    boolean shouldShowFtux(String directedId);
}

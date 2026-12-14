package com.amazon.rabbit.business.safeparkcheckininstruction;

import android.content.Context;
import com.amazon.rabbit.business.util.SessionBasedTracker;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SafeParkCheckInInstructionsHelper.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u0005J\u001d\u0010\f\u001a\u00020\r2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u0005H\u0000¢\u0006\u0002\b\u000eR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/amazon/rabbit/business/safeparkcheckininstruction/SafeParkCheckInInstructionsHelper;", "", "<init>", "()V", "PREFS_NAME", "", "LAST_SHOWN_SESSION_KEY", "hasModalBeenShownForSession", "", "context", "Landroid/content/Context;", "sessionId", "markModalShownForSession", "", "markModalShownForSession$RabbitPickupPrerequisites_Kotlin_release", "RabbitPickupPrerequisites-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class SafeParkCheckInInstructionsHelper {
    public static final SafeParkCheckInInstructionsHelper INSTANCE = new SafeParkCheckInInstructionsHelper();
    private static final String LAST_SHOWN_SESSION_KEY = "last_shown_session_id";
    private static final String PREFS_NAME = "safe_park_check_in_nfc_modal_prefs";

    private SafeParkCheckInInstructionsHelper() {
    }

    public final boolean hasModalBeenShownForSession(Context context, String sessionId) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        return SessionBasedTracker.INSTANCE.hasBeenShownForSession(context, PREFS_NAME, LAST_SHOWN_SESSION_KEY, sessionId);
    }

    public final void markModalShownForSession$RabbitPickupPrerequisites_Kotlin_release(Context context, String sessionId) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        SessionBasedTracker.INSTANCE.markShownForSession(context, PREFS_NAME, LAST_SHOWN_SESSION_KEY, sessionId);
    }
}

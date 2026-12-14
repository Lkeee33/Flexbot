package com.amazon.rabbit.business.util;

import android.content.Context;
import android.content.SharedPreferences;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SessionBasedTracker.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J&\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\tJ&\u0010\f\u001a\u00020\r2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\t¨\u0006\u000e"}, d2 = {"Lcom/amazon/rabbit/business/util/SessionBasedTracker;", "", "<init>", "()V", "hasBeenShownForSession", "", "context", "Landroid/content/Context;", "prefsName", "", "key", "sessionId", "markShownForSession", "", "RabbitPickupPrerequisites-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class SessionBasedTracker {
    public static final SessionBasedTracker INSTANCE = new SessionBasedTracker();

    private SessionBasedTracker() {
    }

    public final boolean hasBeenShownForSession(Context context, String prefsName, String key, String sessionId) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(prefsName, "prefsName");
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        return Intrinsics.areEqual(context.getSharedPreferences(prefsName, 0).getString(key, null), sessionId);
    }

    public final void markShownForSession(Context context, String prefsName, String key, String sessionId) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(prefsName, "prefsName");
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        SharedPreferences sharedPreferences = context.getSharedPreferences(prefsName, 0);
        Intrinsics.checkNotNull(sharedPreferences);
        SharedPreferences.Editor editorEdit = sharedPreferences.edit();
        editorEdit.putString(key, sessionId);
        editorEdit.apply();
    }
}

package com.amazon.rabbit.android.chrome.observers;

import kotlin.Metadata;

/* JADX INFO: compiled from: ChromeIntentActions.kt */
/* JADX INFO: loaded from: classes28.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\b"}, d2 = {"Lcom/amazon/rabbit/android/chrome/observers/ChromeIntentActions;", "", "<init>", "()V", "ACTION_OPEN_CHAT", "", ChromeIntentActions.EXTRA_ENTRYPOINT_TYPE, "ENTRYPOINT_MASTHEAD", "RabbitAndroidChrome-Impl_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class ChromeIntentActions {
    public static final String ACTION_OPEN_CHAT = "com.amazon.rabbit.chrome.action.OPEN_CHAT";
    public static final String ENTRYPOINT_MASTHEAD = "MASTHEAD";
    public static final String EXTRA_ENTRYPOINT_TYPE = "EXTRA_ENTRYPOINT_TYPE";
    public static final ChromeIntentActions INSTANCE = new ChromeIntentActions();

    private ChromeIntentActions() {
    }
}

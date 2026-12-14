package com.amazon.rabbit.android.onroad.presentation.selectexceptionreason;

import android.content.Intent;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ExceptionLaunchingScreen.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\tR\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/amazon/rabbit/android/onroad/presentation/selectexceptionreason/ExceptionLaunchingScreenIntents;", "", "<init>", "()V", ExceptionLaunchingScreenIntents.LAUNCHING_SCREEN, "", "getLaunchingScreen", "Lcom/amazon/rabbit/android/onroad/presentation/selectexceptionreason/ExceptionLaunchingScreen;", "intent", "Landroid/content/Intent;", "RabbitAndroidOnRoad_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class ExceptionLaunchingScreenIntents {
    public static final ExceptionLaunchingScreenIntents INSTANCE = new ExceptionLaunchingScreenIntents();
    public static final String LAUNCHING_SCREEN = "LAUNCHING_SCREEN";

    private ExceptionLaunchingScreenIntents() {
    }

    public final ExceptionLaunchingScreen getLaunchingScreen(Intent intent) {
        Intrinsics.checkNotNullParameter(intent, "intent");
        if (intent.hasExtra(LAUNCHING_SCREEN)) {
            return (ExceptionLaunchingScreen) intent.getSerializableExtra(LAUNCHING_SCREEN, ExceptionLaunchingScreen.class);
        }
        return null;
    }
}

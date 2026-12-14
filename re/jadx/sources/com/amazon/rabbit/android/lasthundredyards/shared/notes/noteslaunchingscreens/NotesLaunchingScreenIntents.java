package com.amazon.rabbit.android.lasthundredyards.shared.notes.noteslaunchingscreens;

import android.content.Intent;
import com.amazon.rabbit.android.onroad.presentation.selectexceptionreason.ExceptionLaunchingScreenIntents;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: NotesLaunchingScreen.kt */
/* JADX INFO: loaded from: classes28.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\tJ\u0016\u0010\n\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/amazon/rabbit/android/lasthundredyards/shared/notes/noteslaunchingscreens/NotesLaunchingScreenIntents;", "", "<init>", "()V", ExceptionLaunchingScreenIntents.LAUNCHING_SCREEN, "", "getLaunchingScreen", "Lcom/amazon/rabbit/android/lasthundredyards/shared/notes/noteslaunchingscreens/NotesLaunchingScreen;", "intent", "Landroid/content/Intent;", "putLaunchingScreen", "", "screen", "LastHundredYardsAndroid-Shared_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class NotesLaunchingScreenIntents {
    public static final NotesLaunchingScreenIntents INSTANCE = new NotesLaunchingScreenIntents();
    public static final String LAUNCHING_SCREEN = "NOTES_LAUNCHING_SCREEN";

    private NotesLaunchingScreenIntents() {
    }

    public final NotesLaunchingScreen getLaunchingScreen(Intent intent) {
        Intrinsics.checkNotNullParameter(intent, "intent");
        if (intent.hasExtra(LAUNCHING_SCREEN)) {
            return (NotesLaunchingScreen) intent.getSerializableExtra(LAUNCHING_SCREEN, NotesLaunchingScreen.class);
        }
        return null;
    }

    public final void putLaunchingScreen(Intent intent, NotesLaunchingScreen screen) {
        Intrinsics.checkNotNullParameter(intent, "intent");
        Intrinsics.checkNotNullParameter(screen, "screen");
        intent.putExtra(LAUNCHING_SCREEN, screen);
    }
}

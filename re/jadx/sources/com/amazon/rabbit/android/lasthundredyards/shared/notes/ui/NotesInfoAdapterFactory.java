package com.amazon.rabbit.android.lasthundredyards.shared.notes.ui;

import android.content.Context;
import com.amazon.rabbit.android.lasthundredyards.shared.notes.noteslaunchingscreens.NotesLaunchingScreen;
import kotlin.Metadata;

/* JADX INFO: compiled from: NotesInfoAdapter.kt */
/* JADX INFO: loaded from: classes28.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J4\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u00072\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000bH&¨\u0006\fÀ\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/android/lasthundredyards/shared/notes/ui/NotesInfoAdapterFactory;", "", "createAdapter", "Lcom/amazon/rabbit/android/lasthundredyards/shared/notes/ui/NotesInfoAdapter;", "context", "Landroid/content/Context;", "isDropPointEnabled", "", "isCustomerNameVisible", "isDeliveryInstructionFeedbackVisible", "launchingScreen", "Lcom/amazon/rabbit/android/lasthundredyards/shared/notes/noteslaunchingscreens/NotesLaunchingScreen;", "LastHundredYardsAndroid-Shared_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface NotesInfoAdapterFactory {

    /* JADX INFO: compiled from: NotesInfoAdapter.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class DefaultImpls {
    }

    static /* synthetic */ NotesInfoAdapter createAdapter$default(NotesInfoAdapterFactory notesInfoAdapterFactory, Context context, boolean z2, boolean z3, boolean z4, NotesLaunchingScreen notesLaunchingScreen, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: createAdapter");
        }
        if ((i2 & 16) != 0) {
            notesLaunchingScreen = null;
        }
        return notesInfoAdapterFactory.createAdapter(context, z2, z3, z4, notesLaunchingScreen);
    }

    NotesInfoAdapter createAdapter(Context context, boolean isDropPointEnabled, boolean isCustomerNameVisible, boolean isDeliveryInstructionFeedbackVisible, NotesLaunchingScreen launchingScreen);
}

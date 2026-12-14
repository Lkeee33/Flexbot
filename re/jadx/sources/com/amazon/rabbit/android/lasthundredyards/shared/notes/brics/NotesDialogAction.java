package com.amazon.rabbit.android.lasthundredyards.shared.notes.brics;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: NotesDialogContract.kt */
/* JADX INFO: loaded from: classes28.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, d2 = {"Lcom/amazon/rabbit/android/lasthundredyards/shared/notes/brics/NotesDialogAction;", "", "<init>", "()V", "Acknowledged", "Canceled", "Lcom/amazon/rabbit/android/lasthundredyards/shared/notes/brics/NotesDialogAction$Acknowledged;", "Lcom/amazon/rabbit/android/lasthundredyards/shared/notes/brics/NotesDialogAction$Canceled;", "LastHundredYardsAndroid-Shared_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class NotesDialogAction {

    /* JADX INFO: compiled from: NotesDialogContract.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/lasthundredyards/shared/notes/brics/NotesDialogAction$Acknowledged;", "Lcom/amazon/rabbit/android/lasthundredyards/shared/notes/brics/NotesDialogAction;", "<init>", "()V", "LastHundredYardsAndroid-Shared_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Acknowledged extends NotesDialogAction {
        public static final Acknowledged INSTANCE = new Acknowledged();

        private Acknowledged() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: NotesDialogContract.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/lasthundredyards/shared/notes/brics/NotesDialogAction$Canceled;", "Lcom/amazon/rabbit/android/lasthundredyards/shared/notes/brics/NotesDialogAction;", "<init>", "()V", "LastHundredYardsAndroid-Shared_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Canceled extends NotesDialogAction {
        public static final Canceled INSTANCE = new Canceled();

        private Canceled() {
            super(null);
        }
    }

    private NotesDialogAction() {
    }

    public /* synthetic */ NotesDialogAction(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}

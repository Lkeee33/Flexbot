package com.amazon.rabbit.android.lasthundredyards.shared.notes.ui;

import androidx.recyclerview.widget.RecyclerView;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: compiled from: NotesInfoAdapter.kt */
/* JADX INFO: loaded from: classes28.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0005\b&\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004R\u001e\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006X¦\u000e¢\u0006\f\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001a\u0010\f\u001a\u0004\u0018\u00010\rX¦\u000e¢\u0006\f\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u0018\u0010\u0012\u001a\u00020\u0013X¦\u000e¢\u0006\f\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u0018\u0010\u0018\u001a\u00020\u0019X¦\u000e¢\u0006\f\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001d¨\u0006\u001e"}, d2 = {"Lcom/amazon/rabbit/android/lasthundredyards/shared/notes/ui/NotesInfoAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "<init>", "()V", "notesInfoRows", "", "Lcom/amazon/rabbit/android/lasthundredyards/shared/notes/ui/NotesInfoRow;", "getNotesInfoRows", "()Ljava/util/List;", "setNotesInfoRows", "(Ljava/util/List;)V", "dropPointHeaderRow", "Lcom/amazon/rabbit/android/lasthundredyards/shared/notes/ui/DropPointHeaderRow;", "getDropPointHeaderRow", "()Lcom/amazon/rabbit/android/lasthundredyards/shared/notes/ui/DropPointHeaderRow;", "setDropPointHeaderRow", "(Lcom/amazon/rabbit/android/lasthundredyards/shared/notes/ui/DropPointHeaderRow;)V", "hostScreenTag", "", "getHostScreenTag", "()Ljava/lang/String;", "setHostScreenTag", "(Ljava/lang/String;)V", "hasArrivedToDestination", "", "getHasArrivedToDestination", "()Z", "setHasArrivedToDestination", "(Z)V", "LastHundredYardsAndroid-Shared_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class NotesInfoAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    public abstract DropPointHeaderRow getDropPointHeaderRow();

    public abstract boolean getHasArrivedToDestination();

    public abstract String getHostScreenTag();

    public abstract List<NotesInfoRow> getNotesInfoRows();

    public abstract void setDropPointHeaderRow(DropPointHeaderRow dropPointHeaderRow);

    public abstract void setHasArrivedToDestination(boolean z2);

    public abstract void setHostScreenTag(String str);

    public abstract void setNotesInfoRows(List<NotesInfoRow> list);
}

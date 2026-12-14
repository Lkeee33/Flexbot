package com.amazon.geo.routingv2.listeners;

import com.amazon.geo.client.navigation.AnnouncementListener;
import com.amazon.geo.client.navigation.AnnouncementUpdate;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AnnouncementListenerImpl.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH\u0016J\u000e\u0010\u000f\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u0006J\u000e\u0010\u0011\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u0006R \u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\n¨\u0006\u0012"}, d2 = {"Lcom/amazon/geo/routingv2/listeners/AnnouncementListenerImpl;", "Lcom/amazon/geo/client/navigation/AnnouncementListener;", "<init>", "()V", "listeners", "", "Lcom/amazon/geo/routingv2/listeners/IAnnouncementListener;", "getListeners$GranTorino_ProdRelease", "()Ljava/util/List;", "setListeners$GranTorino_ProdRelease", "(Ljava/util/List;)V", "onAnnouncementUpdate", "", "announcementUpdate", "Lcom/amazon/geo/client/navigation/AnnouncementUpdate;", "addAnnouncementListener", "listener", "removeAnnouncementListener", "GranTorino_ProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class AnnouncementListenerImpl extends AnnouncementListener {
    private List<IAnnouncementListener> listeners = new ArrayList();

    public final void addAnnouncementListener(IAnnouncementListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.listeners.add(listener);
    }

    public final List<IAnnouncementListener> getListeners$GranTorino_ProdRelease() {
        return this.listeners;
    }

    @Override // com.amazon.geo.client.navigation.AnnouncementListener
    public void onAnnouncementUpdate(AnnouncementUpdate announcementUpdate) {
        Intrinsics.checkNotNullParameter(announcementUpdate, "announcementUpdate");
        Iterator<IAnnouncementListener> it = this.listeners.iterator();
        while (it.hasNext()) {
            it.next().onAnnouncementUpdate(announcementUpdate);
        }
    }

    public final void removeAnnouncementListener(IAnnouncementListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.listeners.remove(listener);
    }

    public final void setListeners$GranTorino_ProdRelease(List<IAnnouncementListener> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.listeners = list;
    }
}

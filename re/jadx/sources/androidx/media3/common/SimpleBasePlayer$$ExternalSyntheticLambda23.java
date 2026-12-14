package androidx.media3.common;

import android.view.ViewConfiguration;
import androidx.core.util.Supplier;
import androidx.media3.common.util.ListenerSet;
import com.amazon.rabbit.android.presentation.itinerary.row.StopRow;
import com.amazon.rabbit.android.shared.view.ItinerarySDPTag;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes22.dex */
public final /* synthetic */ class SimpleBasePlayer$$ExternalSyntheticLambda23 implements Supplier, ListenerSet.Event, ItinerarySDPTag.OnClickListener {
    public final /* synthetic */ Object f$0;

    public /* synthetic */ SimpleBasePlayer$$ExternalSyntheticLambda23(Object obj) {
        this.f$0 = obj;
    }

    @Override // androidx.core.util.Supplier
    public Object get() {
        return Integer.valueOf(((ViewConfiguration) this.f$0).getScaledMinimumFlingVelocity());
    }

    @Override // androidx.media3.common.util.ListenerSet.Event
    public void invoke(Object obj) {
        SimpleBasePlayer.lambda$updateStateAndInformListeners$60((SimpleBasePlayer.State) this.f$0, (Player.Listener) obj);
    }

    @Override // com.amazon.rabbit.android.shared.view.ItinerarySDPTag.OnClickListener
    public void onSDPTagClicked() {
        StopRow.lambda$bindData$0((StopRow.ViewHolder) this.f$0);
    }
}

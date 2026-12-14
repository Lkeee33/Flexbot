package androidx.compose.material3;

import android.view.View;
import androidx.compose.ui.semantics.SemanticsPropertyReceiver;
import com.amazon.rabbit.activityhub.rewards.details.RewardsDetailsCardListAdapter;
import com.amazon.rabbit.activityhub.rewards.details.TierViewState;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes13.dex */
public final /* synthetic */ class SearchBarDefaults$$ExternalSyntheticLambda1 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;
    public final /* synthetic */ boolean f$1;
    public final /* synthetic */ Object f$2;

    public /* synthetic */ SearchBarDefaults$$ExternalSyntheticLambda1(int i2, Object obj, boolean z2, Object obj2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
        this.f$1 = z2;
        this.f$2 = obj2;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                return SearchBarDefaults.InputField$lambda$40$lambda$39((String) this.f$0, this.f$1, (String) this.f$2, (SemanticsPropertyReceiver) obj);
            default:
                return RewardsDetailsCardListAdapter.renderCard$lambda$0((RewardsDetailsCardListAdapter) this.f$0, this.f$1, (TierViewState) this.f$2, (View) obj);
        }
    }
}

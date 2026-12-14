package com.amazon.rabbit.android.stopdetail;

import com.amazon.rabbit.android.presentation.itinerary.injection.SlideRuleCardStore;
import com.amazon.treeadapter.TreeNodeValue;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes11.dex */
public final /* synthetic */ class PresentStopDetailView$$ExternalSyntheticLambda11 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ String f$0;

    public /* synthetic */ PresentStopDetailView$$ExternalSyntheticLambda11(String str, int i2) {
        this.$r8$classId = i2;
        this.f$0 = str;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        boolean zScrollToExpandedPackage$lambda$0;
        int i2 = this.$r8$classId;
        String str = this.f$0;
        switch (i2) {
            case 0:
                zScrollToExpandedPackage$lambda$0 = PresentStopDetailView.scrollToExpandedPackage$lambda$0(str, (TreeNodeValue) obj);
                break;
            default:
                zScrollToExpandedPackage$lambda$0 = SlideRuleCardStore.pruneKeysForOtherRoutes$lambda$0(str, (String) obj);
                break;
        }
        return Boolean.valueOf(zScrollToExpandedPackage$lambda$0);
    }
}

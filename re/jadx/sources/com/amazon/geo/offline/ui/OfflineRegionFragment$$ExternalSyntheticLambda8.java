package com.amazon.geo.offline.ui;

import com.amazon.geospatial.offline.ui.OfflineRegionListItemAction;
import com.amazon.rabbit.brics.dependency.DependencyContext;
import com.amazon.rabbit.brics.dependency.Parameters;
import com.amazon.rabbit.platform.tasks.aspects.commandhandlers.HelpMenuCommandHandler;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes24.dex */
public final /* synthetic */ class OfflineRegionFragment$$ExternalSyntheticLambda8 implements Function2 {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;

    public /* synthetic */ OfflineRegionFragment$$ExternalSyntheticLambda8(Object obj, int i2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i2 = this.$r8$classId;
        Object obj3 = this.f$0;
        switch (i2) {
            case 0:
                return OfflineRegionFragment.onCreateView$lambda$2((OfflineRegionFragment) obj3, (String) obj, (OfflineRegionListItemAction) obj2);
            default:
                return HelpMenuCommandHandler._init_$lambda$1((HelpMenuCommandHandler) obj3, (DependencyContext) obj, (Parameters) obj2);
        }
    }
}

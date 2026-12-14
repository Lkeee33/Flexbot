package com.amazon.rabbit.android.stopdetail.handler;

import com.amazon.eva.core.internal.config.ConfigurationConstants;
import com.amazon.rabbit.android.data.stops.MagicStopsDaoConstants;
import com.amazon.rabbit.android.stopdetail.PresentStopDetailMode;
import com.amazon.rabbit.lasthundredyards.models.Substop;
import com.amazon.rabbit.lasthundredyards.models.SubstopExtensionsKt;
import java.util.ArrayList;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.SetsKt__SetsJVMKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SubstopSelectionsHelper.kt */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0010\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001e\u0010\u0004\u001a\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\t\u001a\u00020\nH\u0016¨\u0006\u000b"}, d2 = {"Lcom/amazon/rabbit/android/stopdetail/handler/SubstopSelectionsHelper;", "", "<init>", "()V", "determineInitialSubstopSelections", "Lcom/amazon/rabbit/android/stopdetail/handler/SubstopSelections;", MagicStopsDaoConstants.TABLE_SUBSTOPS, "", "Lcom/amazon/rabbit/lasthundredyards/models/Substop;", ConfigurationConstants.AttrKeys.mode, "Lcom/amazon/rabbit/android/stopdetail/PresentStopDetailMode;", "LastHundredYardsStopDetailAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public class SubstopSelectionsHelper {
    @Inject
    public SubstopSelectionsHelper() {
    }

    public SubstopSelections determineInitialSubstopSelections(List<? extends Substop> substops, PresentStopDetailMode mode) {
        Intrinsics.checkNotNullParameter(substops, "substops");
        Intrinsics.checkNotNullParameter(mode, "mode");
        if (!Intrinsics.areEqual(mode, PresentStopDetailMode.SubstopSelection.INSTANCE)) {
            return new SubstopSelections(SetsKt__SetsKt.emptySet(), false, 2, null);
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : substops) {
            if (SubstopExtensionsKt.isActionable((Substop) obj)) {
                arrayList.add(obj);
            }
        }
        return arrayList.size() == 1 ? new SubstopSelections(SetsKt__SetsJVMKt.setOf(((Substop) CollectionsKt___CollectionsKt.single((List) arrayList)).getId()), true) : new SubstopSelections(SetsKt__SetsKt.emptySet(), false, 2, null);
    }
}

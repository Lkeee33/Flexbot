package com.amazon.majixplatform.metrics;

import com.amazon.rabbit.android.lasthundredyards.notes.brics.dialog.NotesInfoAdapterImpl;
import com.amazon.rabbit.android.lasthundredyards.shared.notes.ui.NotesInfoRow;
import com.amazon.rabbit.android.onroad.core.notes.IconTextView;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes22.dex */
public final /* synthetic */ class MetricRecorder$$ExternalSyntheticLambda7 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;
    public final /* synthetic */ Object f$1;
    public final /* synthetic */ Object f$2;

    public /* synthetic */ MetricRecorder$$ExternalSyntheticLambda7(Object obj, Object obj2, int i2, Object obj3) {
        this.$r8$classId = i2;
        this.f$0 = obj;
        this.f$1 = obj2;
        this.f$2 = obj3;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case 0:
                return MetricRecorder.recordPoiSyncEvent$lambda$0((String) this.f$0, (String) this.f$1, (String) this.f$2);
            default:
                return NotesInfoAdapterImpl.SDPSubstopViewHolder.renderNotesAndAccessCodes$lambda$0$3((NotesInfoAdapterImpl.SDPSubstopViewHolder) this.f$0, (IconTextView) this.f$1, (NotesInfoRow) this.f$2);
        }
    }
}

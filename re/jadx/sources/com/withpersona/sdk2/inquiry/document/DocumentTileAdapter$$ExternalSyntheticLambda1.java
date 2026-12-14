package com.withpersona.sdk2.inquiry.document;

import android.view.View;
import com.amazon.flex.scheduling.offers.filterdetails.presentation.ServiceAreasFilterView;
import com.amazon.meridian.checkbox.MeridianCheckbox;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes19.dex */
public final /* synthetic */ class DocumentTileAdapter$$ExternalSyntheticLambda1 implements View.OnClickListener {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;
    public final /* synthetic */ Object f$1;

    public /* synthetic */ DocumentTileAdapter$$ExternalSyntheticLambda1(int i2, Object obj, Object obj2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
        this.f$1 = obj2;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.$r8$classId) {
            case 0:
                DocumentTileAdapter.onBindViewHolder$lambda$5((DocumentTileAdapter) this.f$0, (DocumentTileAdapter.Item.DocumentItem) this.f$1, view);
                break;
            default:
                ServiceAreasFilterView.addPooledServiceAreas$lambda$0$1((MeridianCheckbox) this.f$0, (ServiceAreasFilterView) this.f$1, view);
                break;
        }
    }
}

package com.amazon.rabbit.android.gallery.album.adapter;

import android.view.View;
import com.amazon.rabbit.android.onroad.core.scanevidence.ScanEvidenceRestorationModal;
import com.amazon.rabbit.android.presentation.dialog.EmergencySupportModalIncidentFooterView;
import com.amazon.rabbit.android.shared.dangeralert.DangerAlertHandler;
import com.amazon.rds.modal.RDSModal;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class ImageGalleryAlbumAdapterV2$$ExternalSyntheticLambda0 implements View.OnClickListener {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;
    public final /* synthetic */ Object f$1;

    public /* synthetic */ ImageGalleryAlbumAdapterV2$$ExternalSyntheticLambda0(int i2, Object obj, Object obj2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
        this.f$1 = obj2;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.$r8$classId) {
            case 0:
                ImageGalleryAlbumAdapterV2.onBindViewHolder$lambda$0((ImageGalleryAlbumAdapterV2) this.f$0, (ImageGalleryAlbumAdapterV2.GalleryAlbumImageHolder) this.f$1, view);
                break;
            case 1:
                ScanEvidenceRestorationModal.show$lambda$2$1((RDSModal) this.f$0, (Function0) this.f$1, view);
                break;
            default:
                EmergencySupportModalIncidentFooterView.lambda$1$1((Function0) this.f$0, (DangerAlertHandler) this.f$1, view);
                break;
        }
    }
}

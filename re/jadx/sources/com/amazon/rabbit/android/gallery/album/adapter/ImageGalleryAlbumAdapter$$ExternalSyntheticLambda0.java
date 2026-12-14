package com.amazon.rabbit.android.gallery.album.adapter;

import android.view.View;
import com.amazon.rabbit.android.onroad.core.scanevidence.ScanEvidenceRestorationModal;
import com.amazon.rds.modal.RDSModal;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class ImageGalleryAlbumAdapter$$ExternalSyntheticLambda0 implements View.OnClickListener {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;
    public final /* synthetic */ Object f$1;

    public /* synthetic */ ImageGalleryAlbumAdapter$$ExternalSyntheticLambda0(int i2, Object obj, Object obj2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
        this.f$1 = obj2;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.$r8$classId) {
            case 0:
                ImageGalleryAlbumAdapter.onBindViewHolder$lambda$0((ImageGalleryAlbumAdapter) this.f$0, (ImageGalleryAlbumAdapter.GalleryAlbumImageHolder) this.f$1, view);
                break;
            default:
                ScanEvidenceRestorationModal.show$lambda$2$0((RDSModal) this.f$0, (Function0) this.f$1, view);
                break;
        }
    }
}

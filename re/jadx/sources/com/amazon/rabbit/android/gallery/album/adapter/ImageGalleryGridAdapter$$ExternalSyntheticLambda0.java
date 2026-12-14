package com.amazon.rabbit.android.gallery.album.adapter;

import android.view.View;
import com.amazon.rabbit.android.presentation.settings.PhoneNumberVerificationActivity;
import com.amazon.rds.modal.RDSModal;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class ImageGalleryGridAdapter$$ExternalSyntheticLambda0 implements View.OnClickListener {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;
    public final /* synthetic */ Object f$1;

    public /* synthetic */ ImageGalleryGridAdapter$$ExternalSyntheticLambda0(int i2, Object obj, Object obj2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
        this.f$1 = obj2;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.$r8$classId) {
            case 0:
                ImageGalleryGridAdapter.onBindViewHolder$lambda$0((ImageGalleryGridAdapter) this.f$0, (ImageGalleryGridAdapter.GalleryAlbumImageHolder) this.f$1, view);
                break;
            default:
                ((PhoneNumberVerificationActivity) this.f$0).lambda$showExitToPhoneNumberVerificationDialog$0((RDSModal) this.f$1, view);
                break;
        }
    }
}

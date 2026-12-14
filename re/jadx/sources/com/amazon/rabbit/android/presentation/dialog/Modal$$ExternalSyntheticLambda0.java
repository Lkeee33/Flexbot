package com.amazon.rabbit.android.presentation.dialog;

import android.view.View;
import com.amazon.rabbit.android.gallery.main.HorizontalImageGalleryBric.HorizontalImageGalleryAlbumAdapter;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes9.dex */
public final /* synthetic */ class Modal$$ExternalSyntheticLambda0 implements View.OnClickListener {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;
    public final /* synthetic */ Object f$1;

    public /* synthetic */ Modal$$ExternalSyntheticLambda0(int i2, Object obj, Object obj2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
        this.f$1 = obj2;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.$r8$classId) {
            case 0:
                Modal.onViewCreated$lambda$0((ModalCallbacks) this.f$0, (Modal) this.f$1, view);
                break;
            default:
                HorizontalImageGalleryAlbumAdapter.onCreateViewHolder$lambda$0((HorizontalImageGalleryAlbumAdapter) this.f$0, (HorizontalImageGalleryAlbumAdapter.GalleryAlbumImageHolder) this.f$1, view);
                break;
        }
    }
}

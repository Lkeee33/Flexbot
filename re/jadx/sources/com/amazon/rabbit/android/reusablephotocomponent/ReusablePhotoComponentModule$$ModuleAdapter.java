package com.amazon.rabbit.android.reusablephotocomponent;

import dagger.internal.ModuleAdapter;

/* JADX INFO: loaded from: classes10.dex */
public final class ReusablePhotoComponentModule$$ModuleAdapter extends ModuleAdapter<ReusablePhotoComponentModule> {
    private static final String[] INJECTS = {"members/com.amazon.rabbit.android.reusablephotocomponent.capturephoto.takephoto.TakePhotoTaskHandlerBuilder", "members/com.amazon.rabbit.android.reusablephotocomponent.capturephoto.resizephoto.ResizePhotoBuilder", "members/com.amazon.rabbit.android.reusablephotocomponent.capturephoto.confirmphoto.ConfirmPhotoBuilder", "members/com.amazon.rabbit.android.reusablephotocomponent.uploadphoto.deletephoto.DeleteImageDataBuilder", "members/com.amazon.rabbit.android.reusablephotocomponent.uploadphoto.fetchphoto.FetchImageBase64DataTask", "members/com.amazon.rabbit.android.reusablephotocomponent.uploadphoto.fetchphotometadata.FetchImageMetadataBuilder", "members/com.amazon.rabbit.android.reusablephotocomponent.publishuploadimagerequest.PublishUploadImageRequestBuilder", "members/com.amazon.rabbit.android.reusablephotocomponent.uploadphoto.shim.LaunchPhotoUploadStateMachineShimBuilder"};
    private static final Class<?>[] STATIC_INJECTIONS = new Class[0];
    private static final Class<?>[] INCLUDES = new Class[0];

    public ReusablePhotoComponentModule$$ModuleAdapter() {
        super(ReusablePhotoComponentModule.class, INJECTS, STATIC_INJECTIONS, false, INCLUDES, false, false);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.ModuleAdapter
    public ReusablePhotoComponentModule newModule() {
        return new ReusablePhotoComponentModule();
    }
}

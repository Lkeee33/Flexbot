package com.amazon.rabbit.android.reusablephotocomponent;

import com.amazon.rabbit.android.reusablephotocomponent.capturephoto.confirmphoto.ConfirmPhotoBuilder;
import com.amazon.rabbit.android.reusablephotocomponent.capturephoto.resizephoto.ResizePhotoBuilder;
import com.amazon.rabbit.android.reusablephotocomponent.capturephoto.takephoto.TakePhotoTaskHandlerBuilder;
import com.amazon.rabbit.android.reusablephotocomponent.publishuploadimagerequest.PublishUploadImageRequestBuilder;
import com.amazon.rabbit.android.reusablephotocomponent.uploadphoto.deletephoto.DeleteImageDataBuilder;
import com.amazon.rabbit.android.reusablephotocomponent.uploadphoto.fetchphoto.FetchImageBase64DataTask;
import com.amazon.rabbit.android.reusablephotocomponent.uploadphoto.fetchphotometadata.FetchImageMetadataBuilder;
import com.amazon.rabbit.android.reusablephotocomponent.uploadphoto.shim.LaunchPhotoUploadStateMachineShimBuilder;
import dagger.Module;
import kotlin.Metadata;

/* JADX INFO: compiled from: ReusablePhotoComponentModule.kt */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/reusablephotocomponent/ReusablePhotoComponentModule;", "", "<init>", "()V", "RabbitReusablePhotoComponent-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
@Module(complete = false, injects = {TakePhotoTaskHandlerBuilder.class, ResizePhotoBuilder.class, ConfirmPhotoBuilder.class, DeleteImageDataBuilder.class, FetchImageBase64DataTask.class, FetchImageMetadataBuilder.class, PublishUploadImageRequestBuilder.class, LaunchPhotoUploadStateMachineShimBuilder.class}, library = false)
public final class ReusablePhotoComponentModule {
}

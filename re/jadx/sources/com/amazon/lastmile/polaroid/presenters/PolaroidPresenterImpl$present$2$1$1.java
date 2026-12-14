package com.amazon.lastmile.polaroid.presenters;

import com.amazon.lastmile.mobile.analytics.AnalyticsClient;
import com.amazon.lastmile.polaroid.models.PolaroidEvent;
import com.amazon.lastmile.polaroid.models.PolaroidViewPhoto;
import com.amazon.lastmile.polaroid.models.PolaroidViewPhotosGroup;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: PolaroidPresenterImpl.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
@DebugMetadata(c = "com.amazon.lastmile.polaroid.presenters.PolaroidPresenterImpl$present$2$1$1", f = "PolaroidPresenterImpl.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
public final class PolaroidPresenterImpl$present$2$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ List<PolaroidViewPhotosGroup> $fetchedPhotos;
    final /* synthetic */ PolaroidPresenter.Input $input;
    int label;
    final /* synthetic */ PolaroidPresenterImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PolaroidPresenterImpl$present$2$1$1(PolaroidPresenterImpl polaroidPresenterImpl, PolaroidPresenter.Input input, List<PolaroidViewPhotosGroup> list, Continuation<? super PolaroidPresenterImpl$present$2$1$1> continuation) {
        super(2, continuation);
        this.this$0 = polaroidPresenterImpl;
        this.$input = input;
        this.$fetchedPhotos = list;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence invokeSuspend$lambda$1(PolaroidViewPhoto polaroidViewPhoto) {
        return polaroidViewPhoto.getPhoto().getId();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence invokeSuspend$lambda$2(PolaroidViewPhotosGroup polaroidViewPhotosGroup) {
        return polaroidViewPhotosGroup.getType().name();
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PolaroidPresenterImpl$present$2$1$1(this.this$0, this.$input, this.$fetchedPhotos, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((PolaroidPresenterImpl$present$2$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws IOException {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        AnalyticsClient analyticsClient = this.this$0.analyticsClient;
        String addressId = this.$input.getAddressId();
        List<PolaroidViewPhotosGroup> list = this.$fetchedPhotos;
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            CollectionsKt__MutableCollectionsKt.addAll(arrayList, ((PolaroidViewPhotosGroup) it.next()).getList());
        }
        String str = "CAROUSEL";
        analyticsClient.record(new PolaroidEvent.PolaroidPhotoDisplayed(addressId, CollectionsKt___CollectionsKt.joinToString$default(arrayList, ",", null, null, 0, null, new PolaroidPresenterImpl$present$2$1$1$$ExternalSyntheticLambda0(), 30, null), str, CollectionsKt___CollectionsKt.joinToString$default(this.$fetchedPhotos, ",", null, null, 0, null, new PolaroidPresenterImpl$present$2$1$1$$ExternalSyntheticLambda1(), 30, null), (String) null, 16, (DefaultConstructorMarker) null));
        return Unit.INSTANCE;
    }
}

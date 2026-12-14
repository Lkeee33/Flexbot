package com.amazon.lastmile.polaroid.graphics;

import com.amazon.lastmile.polaroid.models.Image;
import com.facebook.react.uimanager.ViewProps;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlinx.io.RawSource;

/* JADX INFO: compiled from: ImageLoader.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\bæ\u0080\u0001\u0018\u00002\u00020\u0001JF\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u001e\u0010\u0005\u001a\u001a\b\u0001\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0007\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00062\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\nH¦@¢\u0006\u0004\b\f\u0010\r¨\u0006\u000eÀ\u0006\u0003"}, d2 = {"Lcom/amazon/lastmile/polaroid/graphics/ImageLoader;", "", "loadSource", "Lkotlin/Result;", "Lcom/amazon/lastmile/polaroid/models/Image;", "source", "Lkotlin/Function1;", "Lkotlin/coroutines/Continuation;", "Lkotlinx/io/RawSource;", ViewProps.MAX_WIDTH, "", ViewProps.MAX_HEIGHT, "loadSource-BWLJW6A", "(Lkotlin/jvm/functions/Function1;IILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "polaroid-shared-public.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface ImageLoader {
    /* JADX INFO: renamed from: loadSource-BWLJW6A */
    Object mo13619loadSourceBWLJW6A(Function1<? super Continuation<? super RawSource>, ? extends Object> function1, int i2, int i3, Continuation<? super Result<? extends Image>> continuation);
}

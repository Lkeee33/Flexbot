package com.amazon.lastmile.mobile.workflow.resources;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.guidance.carousel.bric.views.ViewGuidanceCarouselImageHelperKt;
import com.amazon.rabbit.geostudio.models.RabbitGeoStudioLaunchContext;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.compose.resources.ResourceReaderKt;

/* JADX INFO: compiled from: Res.kt */
/* JADX INFO: loaded from: classes25.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\bÁ\u0002\u0018\u00002\u00020\u0001:\u0005\n\u000b\f\r\u000eB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0086@¢\u0006\u0002\u0010\bJ\u000e\u0010\t\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\u000f"}, d2 = {"Lcom/amazon/lastmile/mobile/workflow/resources/Res;", "", "<init>", "()V", "readBytes", "", RabbitGeoStudioLaunchContext.PARAM_PATH, "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getUri", ViewGuidanceCarouselImageHelperKt.RESOURCE_DEF_TYPE_DRAWABLE, "string", "array", "plurals", "font", "public_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class Res {
    public static final int $stable = 0;
    public static final Res INSTANCE = new Res();

    /* JADX INFO: compiled from: Res.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/lastmile/mobile/workflow/resources/Res$array;", "", "<init>", "()V", "public_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class array {
        public static final int $stable = 0;
        public static final array INSTANCE = new array();

        private array() {
        }
    }

    /* JADX INFO: compiled from: Res.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/lastmile/mobile/workflow/resources/Res$drawable;", "", "<init>", "()V", "public_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class drawable {
        public static final int $stable = 0;
        public static final drawable INSTANCE = new drawable();

        private drawable() {
        }
    }

    /* JADX INFO: compiled from: Res.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/lastmile/mobile/workflow/resources/Res$font;", "", "<init>", "()V", "public_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class font {
        public static final int $stable = 0;
        public static final font INSTANCE = new font();

        private font() {
        }
    }

    /* JADX INFO: compiled from: Res.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/lastmile/mobile/workflow/resources/Res$plurals;", "", "<init>", "()V", "public_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class plurals {
        public static final int $stable = 0;
        public static final plurals INSTANCE = new plurals();

        private plurals() {
        }
    }

    /* JADX INFO: compiled from: Res.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/lastmile/mobile/workflow/resources/Res$string;", "", "<init>", "()V", "public_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class string {
        public static final int $stable = 0;
        public static final string INSTANCE = new string();

        private string() {
        }
    }

    private Res() {
    }

    public final String getUri(String path) {
        Intrinsics.checkNotNullParameter(path, "path");
        return ResourceReaderKt.getResourceUri("composeResources/com.amazon.lastmile.mobile.workflow.resources/" + path);
    }

    public final Object readBytes(String str, Continuation<? super byte[]> continuation) {
        return ResourceReaderKt.readResourceBytes("composeResources/com.amazon.lastmile.mobile.workflow.resources/" + str, continuation);
    }
}

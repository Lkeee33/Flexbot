package com.amazon.rabbit.platform.aspects;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.exifinterface.media.ExifInterface;
import com.amazon.rabbit.brics.dependency.DependencyContext;
import com.amazon.rabbit.platform.aspects.PlatformAspectHandler;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PlatformAspectHandler.kt */
/* JADX INFO: loaded from: classes16.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b'\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\b\u0012\u0004\u0012\u0002H\u00010\u0003B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\b\u0010\b\u001a\u00020\u0005H\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lcom/amazon/rabbit/platform/aspects/DependencyAspectHandlerBuilder;", ExifInterface.GPS_DIRECTION_TRUE, "Lcom/amazon/rabbit/platform/aspects/PlatformAspectHandler;", "Lcom/amazon/rabbit/platform/aspects/AspectHandlerBuilder;", "dependencyContext", "Lcom/amazon/rabbit/brics/dependency/DependencyContext;", "<init>", "(Lcom/amazon/rabbit/brics/dependency/DependencyContext;)V", "context", "RabbitPlatform-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class DependencyAspectHandlerBuilder<T extends PlatformAspectHandler> implements AspectHandlerBuilder<T> {
    public static final int $stable = 8;
    private final DependencyContext dependencyContext;

    public DependencyAspectHandlerBuilder(DependencyContext dependencyContext) {
        Intrinsics.checkNotNullParameter(dependencyContext, "dependencyContext");
        this.dependencyContext = dependencyContext;
    }

    @Override // com.amazon.rabbit.platform.aspects.AspectHandlerBuilder
    /* JADX INFO: renamed from: context, reason: from getter */
    public DependencyContext getDependencyContext() {
        return this.dependencyContext;
    }
}

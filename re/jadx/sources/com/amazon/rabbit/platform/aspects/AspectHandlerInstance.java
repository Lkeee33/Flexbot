package com.amazon.rabbit.platform.aspects;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AspectProcessor.kt */
/* JADX INFO: loaded from: classes16.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0081\b\u0018\u00002\u00020\u0001B\u001d\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0006HÆ\u0003J#\u0010\u000f\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0014\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0013\u001a\u00020\u0014HÖ\u0081\u0004J\n\u0010\u0015\u001a\u00020\u0016HÖ\u0081\u0004R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0017"}, d2 = {"Lcom/amazon/rabbit/platform/aspects/AspectHandlerInstance;", "", "builder", "Lcom/amazon/rabbit/platform/aspects/AspectHandlerBuilder;", "Lcom/amazon/rabbit/platform/aspects/PlatformAspectHandler;", "model", "Lcom/amazon/rabbit/platform/aspects/ExtensionAspect;", "<init>", "(Lcom/amazon/rabbit/platform/aspects/AspectHandlerBuilder;Lcom/amazon/rabbit/platform/aspects/ExtensionAspect;)V", "getBuilder", "()Lcom/amazon/rabbit/platform/aspects/AspectHandlerBuilder;", "getModel", "()Lcom/amazon/rabbit/platform/aspects/ExtensionAspect;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "RabbitPlatformInternal-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class AspectHandlerInstance {
    public static final int $stable = 8;
    private final AspectHandlerBuilder<PlatformAspectHandler> builder;
    private final ExtensionAspect model;

    public AspectHandlerInstance(AspectHandlerBuilder<PlatformAspectHandler> builder, ExtensionAspect model) {
        Intrinsics.checkNotNullParameter(builder, "builder");
        Intrinsics.checkNotNullParameter(model, "model");
        this.builder = builder;
        this.model = model;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ AspectHandlerInstance copy$default(AspectHandlerInstance aspectHandlerInstance, AspectHandlerBuilder aspectHandlerBuilder, ExtensionAspect extensionAspect, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            aspectHandlerBuilder = aspectHandlerInstance.builder;
        }
        if ((i2 & 2) != 0) {
            extensionAspect = aspectHandlerInstance.model;
        }
        return aspectHandlerInstance.copy(aspectHandlerBuilder, extensionAspect);
    }

    public final AspectHandlerBuilder<PlatformAspectHandler> component1() {
        return this.builder;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final ExtensionAspect getModel() {
        return this.model;
    }

    public final AspectHandlerInstance copy(AspectHandlerBuilder<PlatformAspectHandler> builder, ExtensionAspect model) {
        Intrinsics.checkNotNullParameter(builder, "builder");
        Intrinsics.checkNotNullParameter(model, "model");
        return new AspectHandlerInstance(builder, model);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AspectHandlerInstance)) {
            return false;
        }
        AspectHandlerInstance aspectHandlerInstance = (AspectHandlerInstance) other;
        return Intrinsics.areEqual(this.builder, aspectHandlerInstance.builder) && Intrinsics.areEqual(this.model, aspectHandlerInstance.model);
    }

    public final AspectHandlerBuilder<PlatformAspectHandler> getBuilder() {
        return this.builder;
    }

    public final ExtensionAspect getModel() {
        return this.model;
    }

    public int hashCode() {
        return this.model.hashCode() + (this.builder.hashCode() * 31);
    }

    public String toString() {
        return "AspectHandlerInstance(builder=" + this.builder + ", model=" + this.model + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}

package com.amazon.rabbit.returns.business.interfaces;

import android.app.Activity;
import android.os.Bundle;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: NewsfeedTargetConfiguration.kt */
/* JADX INFO: loaded from: classes17.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B!\u0012\u000e\u0010\u0002\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00040\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u0011\u0010\r\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0006HÆ\u0003J%\u0010\u000f\u001a\u00020\u00002\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0014\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0013\u001a\u00020\u0014HÖ\u0081\u0004J\n\u0010\u0015\u001a\u00020\u0016HÖ\u0081\u0004R\u0019\u0010\u0002\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0017"}, d2 = {"Lcom/amazon/rabbit/returns/business/interfaces/NewsfeedTargetConfiguration;", "", "targetClass", "Ljava/lang/Class;", "Landroid/app/Activity;", "bundle", "Landroid/os/Bundle;", "<init>", "(Ljava/lang/Class;Landroid/os/Bundle;)V", "getTargetClass", "()Ljava/lang/Class;", "getBundle", "()Landroid/os/Bundle;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "RabbitReturns-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class NewsfeedTargetConfiguration {
    private final Bundle bundle;
    private final Class<? extends Activity> targetClass;

    public NewsfeedTargetConfiguration(Class<? extends Activity> targetClass, Bundle bundle) {
        Intrinsics.checkNotNullParameter(targetClass, "targetClass");
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        this.targetClass = targetClass;
        this.bundle = bundle;
    }

    public /* synthetic */ NewsfeedTargetConfiguration(Class cls, Bundle bundle, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(cls, (i2 & 2) != 0 ? new Bundle() : bundle);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ NewsfeedTargetConfiguration copy$default(NewsfeedTargetConfiguration newsfeedTargetConfiguration, Class cls, Bundle bundle, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            cls = newsfeedTargetConfiguration.targetClass;
        }
        if ((i2 & 2) != 0) {
            bundle = newsfeedTargetConfiguration.bundle;
        }
        return newsfeedTargetConfiguration.copy(cls, bundle);
    }

    public final Class<? extends Activity> component1() {
        return this.targetClass;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Bundle getBundle() {
        return this.bundle;
    }

    public final NewsfeedTargetConfiguration copy(Class<? extends Activity> targetClass, Bundle bundle) {
        Intrinsics.checkNotNullParameter(targetClass, "targetClass");
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        return new NewsfeedTargetConfiguration(targetClass, bundle);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof NewsfeedTargetConfiguration)) {
            return false;
        }
        NewsfeedTargetConfiguration newsfeedTargetConfiguration = (NewsfeedTargetConfiguration) other;
        return Intrinsics.areEqual(this.targetClass, newsfeedTargetConfiguration.targetClass) && Intrinsics.areEqual(this.bundle, newsfeedTargetConfiguration.bundle);
    }

    public final Bundle getBundle() {
        return this.bundle;
    }

    public final Class<? extends Activity> getTargetClass() {
        return this.targetClass;
    }

    public int hashCode() {
        return this.bundle.hashCode() + (this.targetClass.hashCode() * 31);
    }

    public String toString() {
        return "NewsfeedTargetConfiguration(targetClass=" + this.targetClass + ", bundle=" + this.bundle + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}

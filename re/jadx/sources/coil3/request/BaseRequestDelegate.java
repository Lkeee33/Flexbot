package coil3.request;

import java.util.concurrent.CancellationException;
import kotlin.jvm.JvmInline;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.Job;

/* JADX INFO: compiled from: RequestDelegate.kt */
/* JADX INFO: loaded from: classes22.dex */
@JvmInline
public final class BaseRequestDelegate implements RequestDelegate {
    public final Job job;

    public /* synthetic */ BaseRequestDelegate(Job job) {
        this.job = job;
    }

    /* JADX INFO: renamed from: box-impl, reason: not valid java name */
    public static final /* synthetic */ BaseRequestDelegate m10584boximpl(Job job) {
        return new BaseRequestDelegate(job);
    }

    /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
    public static Job m10585constructorimpl(Job job) {
        return job;
    }

    /* JADX INFO: renamed from: dispose-impl, reason: not valid java name */
    public static void m10586disposeimpl(Job job) {
        Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
    }

    /* JADX INFO: renamed from: equals-impl, reason: not valid java name */
    public static boolean m10587equalsimpl(Job job, Object obj) {
        return (obj instanceof BaseRequestDelegate) && Intrinsics.areEqual(job, ((BaseRequestDelegate) obj).job);
    }

    /* JADX INFO: renamed from: equals-impl0, reason: not valid java name */
    public static final boolean m10588equalsimpl0(Job job, Job job2) {
        return Intrinsics.areEqual(job, job2);
    }

    /* JADX INFO: renamed from: hashCode-impl, reason: not valid java name */
    public static int m10589hashCodeimpl(Job job) {
        return job.hashCode();
    }

    /* JADX INFO: renamed from: toString-impl, reason: not valid java name */
    public static String m10590toStringimpl(Job job) {
        return "BaseRequestDelegate(job=" + job + ')';
    }

    public final boolean equals(Object obj) {
        return m10587equalsimpl(this.job, obj);
    }

    public final int hashCode() {
        return m10589hashCodeimpl(this.job);
    }

    public final String toString() {
        return m10590toStringimpl(this.job);
    }
}

package coil3.transition;

import coil3.request.ErrorResult;
import coil3.request.ImageResult;
import coil3.request.SuccessResult;
import coil3.target.GenericViewTarget;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;

/* JADX INFO: compiled from: NoneTransition.kt */
/* JADX INFO: loaded from: classes22.dex */
public final class NoneTransition implements Transition {
    public final ImageResult result;
    public final GenericViewTarget target;

    /* JADX INFO: compiled from: NoneTransition.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcoil3/transition/NoneTransition$Factory;", "Lcoil3/transition/Transition$Factory;", "<init>", "()V", "coil-core_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Factory implements Transition.Factory {
        @Override // coil3.transition.Transition.Factory
        public final Transition create(GenericViewTarget genericViewTarget, ImageResult imageResult) {
            return new NoneTransition(genericViewTarget, imageResult);
        }
    }

    public NoneTransition(GenericViewTarget genericViewTarget, ImageResult imageResult) {
        this.target = genericViewTarget;
        this.result = imageResult;
    }

    @Override // coil3.transition.Transition
    public final void transition() {
        ImageResult imageResult = this.result;
        boolean z2 = imageResult instanceof SuccessResult;
        GenericViewTarget genericViewTarget = this.target;
        if (z2) {
            genericViewTarget.onSuccess(((SuccessResult) imageResult).image);
        } else {
            if (!(imageResult instanceof ErrorResult)) {
                throw new NoWhenBranchMatchedException();
            }
            genericViewTarget.onError(((ErrorResult) imageResult).image);
        }
    }
}

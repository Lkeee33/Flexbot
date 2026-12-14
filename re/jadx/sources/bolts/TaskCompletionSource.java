package bolts;

/* JADX INFO: loaded from: classes22.dex */
public class TaskCompletionSource<TResult> {
    public final Task<TResult> task = new Task<>();

    public final void setCancelled() {
        if (!this.task.trySetCancelled()) {
            throw new IllegalStateException("Cannot cancel a completed task.");
        }
    }

    public final void setError(Exception exc) {
        Task<TResult> task = this.task;
        synchronized (task.lock) {
            try {
                if (task.complete) {
                    throw new IllegalStateException("Cannot set the error on a completed task.");
                }
                task.complete = true;
                task.error = exc;
                task.errorHasBeenObserved = false;
                task.lock.notifyAll();
                task.runContinuations();
                if (!task.errorHasBeenObserved) {
                    Task.getUnobservedExceptionHandler();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void setResult(TResult tresult) {
        if (!this.task.trySetResult(tresult)) {
            throw new IllegalStateException("Cannot set the result of a completed task.");
        }
    }
}

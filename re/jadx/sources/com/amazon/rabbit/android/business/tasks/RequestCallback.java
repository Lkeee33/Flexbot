package com.amazon.rabbit.android.business.tasks;

import android.content.Context;
import android.os.Handler;
import androidx.fragment.app.Fragment;
import com.amazon.rabbit.android.presentation.alert.notification.RabbitNotificationType;
import com.amazon.rabbit.android.shared.notification.RabbitNotificationDispatcher;

/* JADX INFO: loaded from: classes28.dex */
public abstract class RequestCallback<T, E> extends BaseRequestCallback implements Callback<T, E> {
    private final boolean mIsSetToShowErrorNotification;
    private final RabbitNotificationDispatcher mRabbitNotificationDispatcher;

    public RequestCallback(Context context, Handler handler, RabbitNotificationDispatcher rabbitNotificationDispatcher) {
        this(context, handler, true, rabbitNotificationDispatcher);
    }

    public RequestCallback(Context context, Handler handler, boolean z2, RabbitNotificationDispatcher rabbitNotificationDispatcher) {
        super(context, handler);
        this.mIsSetToShowErrorNotification = z2;
        this.mRabbitNotificationDispatcher = rabbitNotificationDispatcher;
    }

    public RequestCallback(Fragment fragment, Handler handler, RabbitNotificationDispatcher rabbitNotificationDispatcher) {
        super(fragment, handler);
        this.mIsSetToShowErrorNotification = true;
        this.mRabbitNotificationDispatcher = rabbitNotificationDispatcher;
    }

    @Override // com.amazon.rabbit.android.business.tasks.Callback
    public final void onExecutionStart() {
        getHandler().post(new Runnable() { // from class: com.amazon.rabbit.android.business.tasks.RequestCallback.1
            @Override // java.lang.Runnable
            public void run() {
                RequestCallback.this.postExecutionStart();
            }
        });
    }

    @Override // com.amazon.rabbit.android.business.tasks.Callback
    public final void onNetworkFailure() {
        Context context;
        if (this.mIsSetToShowErrorNotification && (context = getContext()) != null) {
            this.mRabbitNotificationDispatcher.post(context, RabbitNotificationType.NO_INTERNET);
        }
        getHandler().post(new Runnable() { // from class: com.amazon.rabbit.android.business.tasks.RequestCallback.3
            @Override // java.lang.Runnable
            public void run() {
                RequestCallback.this.postNetworkError();
            }
        });
    }

    @Override // com.amazon.rabbit.android.business.tasks.Callback
    public final void onRequestFailed(final E e2, final int i2) {
        getHandler().post(new Runnable() { // from class: com.amazon.rabbit.android.business.tasks.RequestCallback.4
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference fix 'apply assigned field type' failed
            java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
            	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
            	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
            	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
             */
            @Override // java.lang.Runnable
            public void run() {
                RequestCallback.this.postRequestFailed(e2, i2);
            }
        });
    }

    @Override // com.amazon.rabbit.android.business.tasks.Callback
    public final void onSuccess(final T t2) {
        getHandler().post(new Runnable() { // from class: com.amazon.rabbit.android.business.tasks.RequestCallback.2
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.lang.Runnable
            public void run() {
                RequestCallback.this.postSuccess(t2);
            }
        });
    }

    public void postExecutionStart() {
    }

    public void postNetworkError() {
    }

    public abstract void postRequestFailed(E e2, int i2);

    public abstract void postSuccess(T t2);
}

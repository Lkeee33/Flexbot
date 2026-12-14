package com.amazon.rabbit.android.presentation.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.amazon.rabbit.databinding.ActiveNotificationViewBinding;

/* JADX INFO: loaded from: classes27.dex */
public class ActiveNotificationView extends LinearLayout {
    private static RetryCallback sDummyCallbacks = new RetryCallback() { // from class: com.amazon.rabbit.android.presentation.view.ActiveNotificationView.2
        @Override // com.amazon.rabbit.android.presentation.view.ActiveNotificationView.RetryCallback
        public void onClickRetry() {
        }
    };
    TextView mActiveNotification;
    Button mRetryButton;
    private RetryCallback mRetryCallback;

    public interface RetryCallback {
        void onClickRetry();
    }

    public ActiveNotificationView(Context context) {
        super(context);
        this.mRetryCallback = sDummyCallbacks;
        inflateView();
    }

    public ActiveNotificationView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mRetryCallback = sDummyCallbacks;
        inflateView();
    }

    public ActiveNotificationView(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        this.mRetryCallback = sDummyCallbacks;
        inflateView();
    }

    private void inflateView() {
        ActiveNotificationViewBinding activeNotificationViewBindingInflate = ActiveNotificationViewBinding.inflate(LayoutInflater.from(getContext()), this, true);
        this.mActiveNotification = activeNotificationViewBindingInflate.activeNotification;
        this.mRetryButton = activeNotificationViewBindingInflate.retryButton;
        initView();
    }

    private void initView() {
        this.mRetryButton.setOnClickListener(new View.OnClickListener() { // from class: com.amazon.rabbit.android.presentation.view.ActiveNotificationView.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                ActiveNotificationView.this.mRetryCallback.onClickRetry();
            }
        });
    }

    public void setNotification(String str) {
        this.mActiveNotification.setText(str);
    }

    public void setRetryCallback(RetryCallback retryCallback) {
        if (retryCallback != null) {
            this.mRetryCallback = retryCallback;
        } else {
            this.mRetryCallback = sDummyCallbacks;
        }
    }
}

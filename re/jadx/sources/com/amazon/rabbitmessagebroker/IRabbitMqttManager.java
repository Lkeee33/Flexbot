package com.amazon.rabbitmessagebroker;

import a.F$$ExternalSyntheticOutline0;
import android.app.Application;
import androidx.annotation.NonNull;
import com.amazon.android.dagger.DaggerAndroid;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.android.messagebroker.MessageBusAttestationInterceptor;
import com.amazon.rabbit.android.metrics.IRabbitEventClient;
import com.amazon.rabbit.platform.MessageQueueWeblab;
import com.amazon.rabbit.platform.TimeStampProvider;
import com.amazon.rabbit.platform.messagequeue.MessageQueueProvider;
import com.amazon.rabbitmessagebroker.auth.AccessTokenProvider;
import com.amazon.rabbitmessagebroker.configurator.ExponentialBackoffWithJitterRetryStrategy;
import com.amazon.rabbitmessagebroker.configurator.MessageBrokerConfiguratorClient;
import com.amazon.rabbitmessagebroker.configurator.MessageBrokerConfiguratorClientConfig;
import com.google.gson.Gson;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.UUID;
import javax.inject.Inject;
import okhttp3.OkHttpClient;

/* JADX INFO: loaded from: classes17.dex */
public interface IRabbitMqttManager {

    public interface CallbackIsNewSession {
        void onNewSession();
    }

    public interface CallbackIsReady {
        void onReady(boolean z2);
    }

    public interface CallbackMessageDelivery {
        void onResult(boolean z2);
    }

    public interface CallbackOnMessageArrived {
        void onMessageArrived(String str, MessageEnvelope messageEnvelope);
    }

    public static class Factory {
        private final Module module;

        @Inject
        javax.inject.Provider<MessageQueueProvider> queueProvider;

        @Inject
        TimeStampProvider timestampProvider;

        @Inject
        MessageQueueWeblab weblab;

        public Factory(Module module) {
            this.module = module;
            DaggerAndroid.inject(this);
        }

        private URL getEndpoint(String str) {
            try {
                return new URL(str + MessageBusAttestationInterceptor.PATH_REGISTER_USER_DEVICE);
            } catch (MalformedURLException e2) {
                throw new RuntimeException("Unable to construct Rabbit Message Broker URL", e2);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ void lambda$create$0() {
        }

        public IRabbitMqttManager create(CallbackOnMessageArrived callbackOnMessageArrived, CallbackIsReady callbackIsReady, CallbackIsNewSession callbackIsNewSession, String str) {
            return new RabbitMqttManager(new ConfigProvider(this.module.getAppInstanceId(), this.module.getAccessTokenProvider(), new MessageBrokerConfiguratorClient.Factory().create(MessageBrokerConfiguratorClientConfig.builder().gson(new Gson()).okHttpClient(this.module.getOkHttpClient()).serviceEndpoint(getEndpoint(str)).retryStrategy(ExponentialBackoffWithJitterRetryStrategy.builder().initialWaitMillis(100L).maxWaitMillis(3000L).numRetries(3).eventClient(this.module.getEventClient()).build()).build())), callbackOnMessageArrived, new MessageBrokerEventEmitter(this.module.getEventClient(), UUID.randomUUID().toString()), callbackIsReady, callbackIsNewSession, this.queueProvider, this.timestampProvider, this.weblab, ConnectivityNetworkStateSource.from(this.module.getApplication()));
        }

        public IRabbitMqttManager create(CallbackOnMessageArrived callbackOnMessageArrived, CallbackIsReady callbackIsReady, String str) {
            return create(callbackOnMessageArrived, callbackIsReady, new F$$ExternalSyntheticOutline0(), str);
        }
    }

    public static class Module {
        private final AccessTokenProvider accessTokenProvider;
        private final String appInstanceId;
        private final Application application;
        private final IRabbitEventClient eventClient;
        private final OkHttpClient okHttpClient;

        public static class ModuleBuilder {
            private AccessTokenProvider accessTokenProvider;
            private String appInstanceId;
            private Application application;
            private IRabbitEventClient eventClient;
            private OkHttpClient okHttpClient;

            public ModuleBuilder accessTokenProvider(AccessTokenProvider accessTokenProvider) {
                this.accessTokenProvider = accessTokenProvider;
                return this;
            }

            public ModuleBuilder appInstanceId(String str) {
                this.appInstanceId = str;
                return this;
            }

            public ModuleBuilder application(Application application) {
                this.application = application;
                return this;
            }

            public Module build() {
                return new Module(this.application, this.okHttpClient, this.eventClient, this.appInstanceId, this.accessTokenProvider);
            }

            public ModuleBuilder eventClient(IRabbitEventClient iRabbitEventClient) {
                this.eventClient = iRabbitEventClient;
                return this;
            }

            public ModuleBuilder okHttpClient(OkHttpClient okHttpClient) {
                this.okHttpClient = okHttpClient;
                return this;
            }

            public String toString() {
                return "IRabbitMqttManager.Module.ModuleBuilder(application=" + this.application + ", okHttpClient=" + this.okHttpClient + ", eventClient=" + this.eventClient + ", appInstanceId=" + this.appInstanceId + ", accessTokenProvider=" + this.accessTokenProvider + CrashDetailKeys.CLOSED_PARENTHESIS;
            }
        }

        public Module(Application application, OkHttpClient okHttpClient, IRabbitEventClient iRabbitEventClient, String str, AccessTokenProvider accessTokenProvider) {
            this.application = application;
            this.okHttpClient = okHttpClient;
            this.eventClient = iRabbitEventClient;
            this.appInstanceId = str;
            this.accessTokenProvider = accessTokenProvider;
        }

        public static ModuleBuilder builder() {
            return new ModuleBuilder();
        }

        public AccessTokenProvider getAccessTokenProvider() {
            return this.accessTokenProvider;
        }

        public String getAppInstanceId() {
            return this.appInstanceId;
        }

        public Application getApplication() {
            return this.application;
        }

        public IRabbitEventClient getEventClient() {
            return this.eventClient;
        }

        public OkHttpClient getOkHttpClient() {
            return this.okHttpClient;
        }
    }

    void connect();

    void disconnect();

    void publish(String str, @NonNull MessageEnvelope messageEnvelope, CallbackMessageDelivery callbackMessageDelivery);

    @Deprecated
    void publish(String str, @NonNull byte[] bArr, CallbackMessageDelivery callbackMessageDelivery);

    void setSelectiveSubscriptionEnabled(boolean z2);

    void subscribeAllTopics();
}

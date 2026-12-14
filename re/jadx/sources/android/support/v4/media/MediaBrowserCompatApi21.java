package android.support.v4.media;

import android.content.ComponentName;
import android.content.Context;
import android.media.browse.MediaBrowser;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Messenger;
import android.os.RemoteException;
import android.support.v4.media.session.IMediaSession;
import android.support.v4.media.session.MediaSessionCompat;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.core.app.BundleCompat;
import androidx.media.MediaBrowserProtocol;
import java.lang.ref.WeakReference;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
@RequiresApi(21)
public class MediaBrowserCompatApi21 {
    static final String NULL_MEDIA_ITEM_ID = "android.support.v4.media.MediaBrowserCompat.NULL_MEDIA_ITEM";

    public interface ConnectionCallback {
    }

    public static class ConnectionCallbackProxy<T extends ConnectionCallback> extends MediaBrowser.ConnectionCallback {
        public final T mConnectionCallback;

        public ConnectionCallbackProxy(T t2) {
            this.mConnectionCallback = t2;
        }

        @Override // android.media.browse.MediaBrowser.ConnectionCallback
        public final void onConnected() {
            MediaBrowserCompat.ConnectionCallback connectionCallback = MediaBrowserCompat.ConnectionCallback.this;
            MediaBrowserCompat.ConnectionCallback.ConnectionCallbackInternal connectionCallbackInternal = connectionCallback.mConnectionCallbackInternal;
            if (connectionCallbackInternal != null) {
                MediaBrowserCompat.MediaBrowserImplApi21 mediaBrowserImplApi21 = (MediaBrowserCompat.MediaBrowserImplApi21) connectionCallbackInternal;
                MediaBrowserCompat.CallbackHandler callbackHandler = mediaBrowserImplApi21.mHandler;
                Object obj = mediaBrowserImplApi21.mBrowserObj;
                Bundle extras = MediaBrowserCompatApi21.getExtras(obj);
                if (extras != null) {
                    extras.getInt(MediaBrowserProtocol.EXTRA_SERVICE_VERSION, 0);
                    IBinder binder = BundleCompat.getBinder(extras, MediaBrowserProtocol.EXTRA_MESSENGER_BINDER);
                    if (binder != null) {
                        Bundle bundle = mediaBrowserImplApi21.mRootHints;
                        MediaBrowserCompat.ServiceBinderWrapper serviceBinderWrapper = new MediaBrowserCompat.ServiceBinderWrapper();
                        serviceBinderWrapper.mMessenger = new Messenger(binder);
                        serviceBinderWrapper.mRootHints = bundle;
                        mediaBrowserImplApi21.mServiceBinderWrapper = serviceBinderWrapper;
                        Messenger messenger = new Messenger(callbackHandler);
                        mediaBrowserImplApi21.mCallbacksMessenger = messenger;
                        callbackHandler.getClass();
                        callbackHandler.mCallbacksMessengerRef = new WeakReference<>(messenger);
                        try {
                            MediaBrowserCompat.ServiceBinderWrapper serviceBinderWrapper2 = mediaBrowserImplApi21.mServiceBinderWrapper;
                            Context context = mediaBrowserImplApi21.mContext;
                            Messenger messenger2 = mediaBrowserImplApi21.mCallbacksMessenger;
                            serviceBinderWrapper2.getClass();
                            Bundle bundle2 = new Bundle();
                            bundle2.putString(MediaBrowserProtocol.DATA_PACKAGE_NAME, context.getPackageName());
                            bundle2.putBundle(MediaBrowserProtocol.DATA_ROOT_HINTS, serviceBinderWrapper2.mRootHints);
                            serviceBinderWrapper2.sendRequest(6, bundle2, messenger2);
                        } catch (RemoteException unused) {
                            Log.i("MediaBrowserCompat", "Remote error registering client messenger.");
                        }
                    }
                    IMediaSession iMediaSessionAsInterface = IMediaSession.Stub.asInterface(BundleCompat.getBinder(extras, MediaBrowserProtocol.EXTRA_SESSION_BINDER));
                    if (iMediaSessionAsInterface != null) {
                        mediaBrowserImplApi21.mMediaSessionToken = MediaSessionCompat.Token.fromToken(MediaBrowserCompatApi21.getSessionToken(obj), iMediaSessionAsInterface);
                    }
                }
            }
            connectionCallback.onConnected();
        }

        @Override // android.media.browse.MediaBrowser.ConnectionCallback
        public final void onConnectionFailed() {
            MediaBrowserCompat.ConnectionCallback connectionCallback = MediaBrowserCompat.ConnectionCallback.this;
            MediaBrowserCompat.ConnectionCallback.ConnectionCallbackInternal connectionCallbackInternal = connectionCallback.mConnectionCallbackInternal;
            connectionCallback.onConnectionFailed();
        }

        @Override // android.media.browse.MediaBrowser.ConnectionCallback
        public final void onConnectionSuspended() {
            MediaBrowserCompat.ConnectionCallback connectionCallback = MediaBrowserCompat.ConnectionCallback.this;
            MediaBrowserCompat.ConnectionCallback.ConnectionCallbackInternal connectionCallbackInternal = connectionCallback.mConnectionCallbackInternal;
            if (connectionCallbackInternal != null) {
                MediaBrowserCompat.MediaBrowserImplApi21 mediaBrowserImplApi21 = (MediaBrowserCompat.MediaBrowserImplApi21) connectionCallbackInternal;
                mediaBrowserImplApi21.mServiceBinderWrapper = null;
                mediaBrowserImplApi21.mCallbacksMessenger = null;
                mediaBrowserImplApi21.mMediaSessionToken = null;
                MediaBrowserCompat.CallbackHandler callbackHandler = mediaBrowserImplApi21.mHandler;
                callbackHandler.getClass();
                callbackHandler.mCallbacksMessengerRef = new WeakReference<>(null);
            }
            connectionCallback.onConnectionSuspended();
        }
    }

    public static class MediaItem {
        private MediaItem() {
        }

        public static Object getDescription(Object obj) {
            return ((MediaBrowser.MediaItem) obj).getDescription();
        }

        public static int getFlags(Object obj) {
            return ((MediaBrowser.MediaItem) obj).getFlags();
        }
    }

    public interface SubscriptionCallback {
        void onChildrenLoaded(List list);

        void onError();
    }

    public static class SubscriptionCallbackProxy<T extends SubscriptionCallback> extends MediaBrowser.SubscriptionCallback {
        public final T mSubscriptionCallback;

        public SubscriptionCallbackProxy(T t2) {
            this.mSubscriptionCallback = t2;
        }

        @Override // android.media.browse.MediaBrowser.SubscriptionCallback
        public final void onChildrenLoaded(@NonNull String str, List<MediaBrowser.MediaItem> list) {
            this.mSubscriptionCallback.onChildrenLoaded(list);
        }

        @Override // android.media.browse.MediaBrowser.SubscriptionCallback
        public final void onError(@NonNull String str) {
            this.mSubscriptionCallback.onError();
        }
    }

    private MediaBrowserCompatApi21() {
    }

    public static void connect(Object obj) {
        ((MediaBrowser) obj).connect();
    }

    public static Object createBrowser(Context context, ComponentName componentName, Object obj, Bundle bundle) {
        return new MediaBrowser(context, componentName, (MediaBrowser.ConnectionCallback) obj, bundle);
    }

    public static Object createConnectionCallback(ConnectionCallback connectionCallback) {
        return new ConnectionCallbackProxy(connectionCallback);
    }

    public static Object createSubscriptionCallback(SubscriptionCallback subscriptionCallback) {
        return new SubscriptionCallbackProxy(subscriptionCallback);
    }

    public static void disconnect(Object obj) {
        ((MediaBrowser) obj).disconnect();
    }

    public static Bundle getExtras(Object obj) {
        return ((MediaBrowser) obj).getExtras();
    }

    public static String getRoot(Object obj) {
        return ((MediaBrowser) obj).getRoot();
    }

    public static ComponentName getServiceComponent(Object obj) {
        return ((MediaBrowser) obj).getServiceComponent();
    }

    public static Object getSessionToken(Object obj) {
        return ((MediaBrowser) obj).getSessionToken();
    }

    public static boolean isConnected(Object obj) {
        return ((MediaBrowser) obj).isConnected();
    }

    public static void subscribe(Object obj, String str, Object obj2) {
        ((MediaBrowser) obj).subscribe(str, (MediaBrowser.SubscriptionCallback) obj2);
    }

    public static void unsubscribe(Object obj, String str) {
        ((MediaBrowser) obj).unsubscribe(str);
    }
}

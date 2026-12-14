package android.support.v4.media.session;

import android.content.Context;
import android.media.Rating;
import android.os.BadParcelableException;
import android.os.Binder;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteCallbackList;
import android.os.ResultReceiver;
import android.os.SystemClock;
import android.support.v4.media.MediaDescriptionCompat;
import android.support.v4.media.MediaMetadataCompat;
import android.support.v4.media.RatingCompat;
import android.util.Log;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import androidx.camera.view.PendingValue$$ExternalSyntheticOutline0;
import androidx.core.app.BundleCompat;
import androidx.media.MediaSessionManager;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class MediaSessionCompat {

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public static final String ACTION_ARGUMENT_CAPTIONING_ENABLED = "android.support.v4.media.session.action.ARGUMENT_CAPTIONING_ENABLED";

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public static final String ACTION_ARGUMENT_EXTRAS = "android.support.v4.media.session.action.ARGUMENT_EXTRAS";

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public static final String ACTION_ARGUMENT_MEDIA_ID = "android.support.v4.media.session.action.ARGUMENT_MEDIA_ID";

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public static final String ACTION_ARGUMENT_QUERY = "android.support.v4.media.session.action.ARGUMENT_QUERY";

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public static final String ACTION_ARGUMENT_RATING = "android.support.v4.media.session.action.ARGUMENT_RATING";

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public static final String ACTION_ARGUMENT_REPEAT_MODE = "android.support.v4.media.session.action.ARGUMENT_REPEAT_MODE";

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public static final String ACTION_ARGUMENT_SHUFFLE_MODE = "android.support.v4.media.session.action.ARGUMENT_SHUFFLE_MODE";

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public static final String ACTION_ARGUMENT_URI = "android.support.v4.media.session.action.ARGUMENT_URI";
    public static final String ACTION_FLAG_AS_INAPPROPRIATE = "android.support.v4.media.session.action.FLAG_AS_INAPPROPRIATE";
    public static final String ACTION_FOLLOW = "android.support.v4.media.session.action.FOLLOW";

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public static final String ACTION_PLAY_FROM_URI = "android.support.v4.media.session.action.PLAY_FROM_URI";

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public static final String ACTION_PREPARE = "android.support.v4.media.session.action.PREPARE";

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public static final String ACTION_PREPARE_FROM_MEDIA_ID = "android.support.v4.media.session.action.PREPARE_FROM_MEDIA_ID";

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public static final String ACTION_PREPARE_FROM_SEARCH = "android.support.v4.media.session.action.PREPARE_FROM_SEARCH";

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public static final String ACTION_PREPARE_FROM_URI = "android.support.v4.media.session.action.PREPARE_FROM_URI";

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public static final String ACTION_SET_CAPTIONING_ENABLED = "android.support.v4.media.session.action.SET_CAPTIONING_ENABLED";

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public static final String ACTION_SET_RATING = "android.support.v4.media.session.action.SET_RATING";

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public static final String ACTION_SET_REPEAT_MODE = "android.support.v4.media.session.action.SET_REPEAT_MODE";

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public static final String ACTION_SET_SHUFFLE_MODE = "android.support.v4.media.session.action.SET_SHUFFLE_MODE";
    public static final String ACTION_SKIP_AD = "android.support.v4.media.session.action.SKIP_AD";
    public static final String ACTION_UNFOLLOW = "android.support.v4.media.session.action.UNFOLLOW";
    public static final String ARGUMENT_MEDIA_ATTRIBUTE = "android.support.v4.media.session.ARGUMENT_MEDIA_ATTRIBUTE";
    public static final String ARGUMENT_MEDIA_ATTRIBUTE_VALUE = "android.support.v4.media.session.ARGUMENT_MEDIA_ATTRIBUTE_VALUE";
    private static final String DATA_CALLING_PACKAGE = "data_calling_pkg";
    private static final String DATA_CALLING_PID = "data_calling_pid";
    private static final String DATA_CALLING_UID = "data_calling_uid";
    private static final String DATA_EXTRAS = "data_extras";
    public static final int FLAG_HANDLES_MEDIA_BUTTONS = 1;
    public static final int FLAG_HANDLES_QUEUE_COMMANDS = 4;
    public static final int FLAG_HANDLES_TRANSPORT_CONTROLS = 2;

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public static final String KEY_EXTRA_BINDER = "android.support.v4.media.session.EXTRA_BINDER";

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public static final String KEY_SESSION_TOKEN2_BUNDLE = "android.support.v4.media.session.SESSION_TOKEN2_BUNDLE";

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public static final String KEY_TOKEN = "android.support.v4.media.session.TOKEN";
    private static final int MAX_BITMAP_SIZE_IN_DP = 320;
    public static final int MEDIA_ATTRIBUTE_ALBUM = 1;
    public static final int MEDIA_ATTRIBUTE_ARTIST = 0;
    public static final int MEDIA_ATTRIBUTE_PLAYLIST = 2;
    static final String TAG = "MediaSessionCompat";
    static int sMaxBitmapSize;
    public final MediaControllerCompat mController;
    public final MediaSessionImplApi21 mImpl;

    /* JADX INFO: renamed from: android.support.v4.media.session.MediaSessionCompat$3, reason: invalid class name */
    public final class AnonymousClass3 extends Callback {
    }

    public static abstract class Callback {
        public CallbackHandler mCallbackHandler = null;
        public final Object mCallbackObj = MediaSessionCompatApi24.createCallback(new StubApi24());
        public WeakReference<Object> mSessionImpl;

        public class CallbackHandler extends Handler {
            private static final int MSG_MEDIA_PLAY_PAUSE_KEY_DOUBLE_TAP_TIMEOUT = 1;

            public CallbackHandler(Looper looper) {
                super(looper);
            }

            @Override // android.os.Handler
            public final void handleMessage(Message message) {
                if (message.what == 1) {
                    Callback.this.getClass();
                }
            }
        }

        @RequiresApi(21)
        public class StubApi21 implements MediaSessionCompatApi21.Callback {
            public StubApi21() {
            }

            @Override // android.support.v4.media.session.MediaSessionCompatApi21.Callback
            public final void onCommand(String str, Bundle bundle, ResultReceiver resultReceiver) {
                try {
                    boolean zEquals = str.equals(MediaControllerCompat.COMMAND_GET_EXTRA_BINDER);
                    Callback callback = Callback.this;
                    if (zEquals) {
                        MediaSessionImplApi21 mediaSessionImplApi21 = (MediaSessionImplApi21) callback.mSessionImpl.get();
                        if (mediaSessionImplApi21 != null) {
                            Bundle bundle2 = new Bundle();
                            Token token = mediaSessionImplApi21.mToken;
                            IMediaSession iMediaSession = token.mExtraBinder;
                            BundleCompat.putBinder(bundle2, MediaSessionCompat.KEY_EXTRA_BINDER, iMediaSession == null ? null : iMediaSession.asBinder());
                            bundle2.putBundle(MediaSessionCompat.KEY_SESSION_TOKEN2_BUNDLE, token.mSessionToken2Bundle);
                            resultReceiver.send(0, bundle2);
                            return;
                        }
                        return;
                    }
                    if (str.equals(MediaControllerCompat.COMMAND_ADD_QUEUE_ITEM)) {
                        callback.getClass();
                        return;
                    }
                    if (str.equals(MediaControllerCompat.COMMAND_ADD_QUEUE_ITEM_AT)) {
                        bundle.getInt(MediaControllerCompat.COMMAND_ARGUMENT_INDEX);
                        callback.getClass();
                    } else if (str.equals(MediaControllerCompat.COMMAND_REMOVE_QUEUE_ITEM)) {
                        callback.getClass();
                    } else if (str.equals(MediaControllerCompat.COMMAND_REMOVE_QUEUE_ITEM_AT)) {
                    } else {
                        callback.getClass();
                    }
                } catch (BadParcelableException unused) {
                    Log.e(MediaSessionCompat.TAG, "Could not unparcel the extra data.");
                }
            }

            @Override // android.support.v4.media.session.MediaSessionCompatApi21.Callback
            public final void onCustomAction(String str, Bundle bundle) {
                MediaSessionCompat.ensureClassLoader(bundle.getBundle(MediaSessionCompat.ACTION_ARGUMENT_EXTRAS));
                boolean zEquals = str.equals(MediaSessionCompat.ACTION_PLAY_FROM_URI);
                Callback callback = Callback.this;
                if (zEquals) {
                    callback.getClass();
                    return;
                }
                if (str.equals(MediaSessionCompat.ACTION_PREPARE)) {
                    callback.getClass();
                    return;
                }
                if (str.equals(MediaSessionCompat.ACTION_PREPARE_FROM_MEDIA_ID)) {
                    bundle.getString(MediaSessionCompat.ACTION_ARGUMENT_MEDIA_ID);
                    callback.getClass();
                    return;
                }
                if (str.equals(MediaSessionCompat.ACTION_PREPARE_FROM_SEARCH)) {
                    bundle.getString(MediaSessionCompat.ACTION_ARGUMENT_QUERY);
                    callback.getClass();
                    return;
                }
                if (str.equals(MediaSessionCompat.ACTION_PREPARE_FROM_URI)) {
                    callback.getClass();
                    return;
                }
                if (str.equals(MediaSessionCompat.ACTION_SET_CAPTIONING_ENABLED)) {
                    bundle.getBoolean(MediaSessionCompat.ACTION_ARGUMENT_CAPTIONING_ENABLED);
                    callback.getClass();
                    return;
                }
                if (str.equals(MediaSessionCompat.ACTION_SET_REPEAT_MODE)) {
                    bundle.getInt(MediaSessionCompat.ACTION_ARGUMENT_REPEAT_MODE);
                    callback.getClass();
                } else if (str.equals(MediaSessionCompat.ACTION_SET_SHUFFLE_MODE)) {
                    bundle.getInt(MediaSessionCompat.ACTION_ARGUMENT_SHUFFLE_MODE);
                    callback.getClass();
                } else if (!str.equals(MediaSessionCompat.ACTION_SET_RATING)) {
                    callback.getClass();
                } else {
                    callback.getClass();
                }
            }

            @Override // android.support.v4.media.session.MediaSessionCompatApi21.Callback
            public final void onFastForward() {
                Callback.this.getClass();
            }

            @Override // android.support.v4.media.session.MediaSessionCompatApi21.Callback
            public final void onMediaButtonEvent() {
            }

            @Override // android.support.v4.media.session.MediaSessionCompatApi21.Callback
            public final void onPause() {
                Callback.this.getClass();
            }

            @Override // android.support.v4.media.session.MediaSessionCompatApi21.Callback
            public final void onPlay() {
                Callback.this.getClass();
            }

            @Override // android.support.v4.media.session.MediaSessionCompatApi21.Callback
            public final void onPlayFromMediaId() {
            }

            @Override // android.support.v4.media.session.MediaSessionCompatApi21.Callback
            public final void onPlayFromSearch() {
            }

            @Override // android.support.v4.media.session.MediaSessionCompatApi21.Callback
            public final void onRewind() {
                Callback.this.getClass();
            }

            @Override // android.support.v4.media.session.MediaSessionCompatApi21.Callback
            public final void onSeekTo() {
            }

            @Override // android.support.v4.media.session.MediaSessionCompatApi21.Callback
            public final void onSetRating(Rating rating) {
                RatingCompat.fromRating(rating);
            }

            @Override // android.support.v4.media.session.MediaSessionCompatApi21.Callback
            public final void onSkipToNext() {
                Callback.this.getClass();
            }

            @Override // android.support.v4.media.session.MediaSessionCompatApi21.Callback
            public final void onSkipToPrevious() {
                Callback.this.getClass();
            }

            @Override // android.support.v4.media.session.MediaSessionCompatApi21.Callback
            public final void onSkipToQueueItem() {
            }

            @Override // android.support.v4.media.session.MediaSessionCompatApi21.Callback
            public final void onStop() {
                Callback.this.getClass();
            }
        }

        @RequiresApi(23)
        public class StubApi23 extends StubApi21 implements MediaSessionCompatApi23$Callback {
            @Override // android.support.v4.media.session.MediaSessionCompatApi23$Callback
            public final void onPlayFromUri() {
            }
        }

        @RequiresApi(24)
        public class StubApi24 extends StubApi23 implements MediaSessionCompatApi24.Callback {
            public StubApi24() {
                super();
            }

            @Override // android.support.v4.media.session.MediaSessionCompatApi24.Callback
            public final void onPrepare() {
                Callback.this.getClass();
            }

            @Override // android.support.v4.media.session.MediaSessionCompatApi24.Callback
            public final void onPrepareFromMediaId() {
            }

            @Override // android.support.v4.media.session.MediaSessionCompatApi24.Callback
            public final void onPrepareFromSearch() {
            }

            @Override // android.support.v4.media.session.MediaSessionCompatApi24.Callback
            public final void onPrepareFromUri() {
            }
        }
    }

    @RequiresApi(21)
    public static class MediaSessionImplApi21 {
        public final RemoteCallbackList<IMediaControllerCallback> mExtraControllerCallbacks = new RemoteCallbackList<>();
        public final Object mSessionObj;
        public final Token mToken;

        public class ExtraSession extends IMediaSession.Stub {
            public ExtraSession() {
            }

            @Override // android.support.v4.media.session.IMediaSession
            public final void registerCallbackListener(IMediaControllerCallback iMediaControllerCallback) {
                MediaSessionImplApi21 mediaSessionImplApi21 = MediaSessionImplApi21.this;
                mediaSessionImplApi21.getClass();
                String callingPackage = MediaSessionCompatApi24.getCallingPackage(mediaSessionImplApi21.mSessionObj);
                if (callingPackage == null) {
                    callingPackage = MediaSessionManager.RemoteUserInfo.LEGACY_CONTROLLER;
                }
                mediaSessionImplApi21.mExtraControllerCallbacks.register(iMediaControllerCallback, new MediaSessionManager.RemoteUserInfo(callingPackage, Binder.getCallingPid(), Binder.getCallingUid()));
            }
        }

        public MediaSessionImplApi21(Object obj) {
            Object objVerifySession = MediaSessionCompatApi21.verifySession(obj);
            this.mSessionObj = objVerifySession;
            this.mToken = new Token(MediaSessionCompatApi21.getSessionToken(objVerifySession), new ExtraSession(), null);
        }
    }

    public static final class QueueItem implements Parcelable {
        public static final Parcelable.Creator<QueueItem> CREATOR = new Parcelable.Creator<QueueItem>() { // from class: android.support.v4.media.session.MediaSessionCompat.QueueItem.1
            @Override // android.os.Parcelable.Creator
            public final QueueItem createFromParcel(Parcel parcel) {
                return new QueueItem(parcel);
            }

            @Override // android.os.Parcelable.Creator
            public final QueueItem[] newArray(int i2) {
                return new QueueItem[i2];
            }
        };
        public static final int UNKNOWN_ID = -1;
        public final MediaDescriptionCompat mDescription;
        public final long mId;
        public final Object mItem;

        public QueueItem(Parcel parcel) {
            this.mDescription = MediaDescriptionCompat.CREATOR.createFromParcel(parcel);
            this.mId = parcel.readLong();
        }

        public QueueItem(Object obj, MediaDescriptionCompat mediaDescriptionCompat, long j2) {
            if (mediaDescriptionCompat == null) {
                throw new IllegalArgumentException("Description cannot be null.");
            }
            if (j2 == -1) {
                throw new IllegalArgumentException("Id cannot be QueueItem.UNKNOWN_ID");
            }
            this.mDescription = mediaDescriptionCompat;
            this.mId = j2;
            this.mItem = obj;
        }

        public static QueueItem fromQueueItem(Object obj) {
            if (obj != null) {
                return new QueueItem(obj, MediaDescriptionCompat.fromMediaDescription(MediaSessionCompatApi21.QueueItem.getDescription(obj)), MediaSessionCompatApi21.QueueItem.getQueueId(obj));
            }
            return null;
        }

        public static List<QueueItem> fromQueueItemList(List<?> list) {
            if (list == null) {
                return null;
            }
            ArrayList arrayList = new ArrayList();
            Iterator<?> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(fromQueueItem(it.next()));
            }
            return arrayList;
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("MediaSession.QueueItem {Description=");
            sb.append(this.mDescription);
            sb.append(", Id=");
            return PendingValue$$ExternalSyntheticOutline0.m(this.mId, " }", sb);
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i2) {
            this.mDescription.writeToParcel(parcel, i2);
            parcel.writeLong(this.mId);
        }
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public static final class ResultReceiverWrapper implements Parcelable {
        public static final Parcelable.Creator<ResultReceiverWrapper> CREATOR = new Parcelable.Creator<ResultReceiverWrapper>() { // from class: android.support.v4.media.session.MediaSessionCompat.ResultReceiverWrapper.1
            @Override // android.os.Parcelable.Creator
            public final ResultReceiverWrapper createFromParcel(Parcel parcel) {
                ResultReceiverWrapper resultReceiverWrapper = new ResultReceiverWrapper();
                resultReceiverWrapper.mResultReceiver = (ResultReceiver) ResultReceiver.CREATOR.createFromParcel(parcel);
                return resultReceiverWrapper;
            }

            @Override // android.os.Parcelable.Creator
            public final ResultReceiverWrapper[] newArray(int i2) {
                return new ResultReceiverWrapper[i2];
            }
        };
        public ResultReceiver mResultReceiver;

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i2) {
            this.mResultReceiver.writeToParcel(parcel, i2);
        }
    }

    public static final class Token implements Parcelable {
        public static final Parcelable.Creator<Token> CREATOR = new Parcelable.Creator<Token>() { // from class: android.support.v4.media.session.MediaSessionCompat.Token.1
            @Override // android.os.Parcelable.Creator
            public final Token createFromParcel(Parcel parcel) {
                return new Token(parcel.readParcelable(null), null, null);
            }

            @Override // android.os.Parcelable.Creator
            public final Token[] newArray(int i2) {
                return new Token[i2];
            }
        };
        public IMediaSession mExtraBinder;
        public final Object mInner;
        public Bundle mSessionToken2Bundle;

        public Token(Object obj, IMediaSession iMediaSession, Bundle bundle) {
            this.mInner = obj;
            this.mExtraBinder = iMediaSession;
            this.mSessionToken2Bundle = bundle;
        }

        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
        public static Token fromBundle(Bundle bundle) {
            if (bundle == null) {
                return null;
            }
            IMediaSession iMediaSessionAsInterface = IMediaSession.Stub.asInterface(BundleCompat.getBinder(bundle, MediaSessionCompat.KEY_EXTRA_BINDER));
            Bundle bundle2 = bundle.getBundle(MediaSessionCompat.KEY_SESSION_TOKEN2_BUNDLE);
            Token token = (Token) bundle.getParcelable(MediaSessionCompat.KEY_TOKEN);
            if (token == null) {
                return null;
            }
            return new Token(token.mInner, iMediaSessionAsInterface, bundle2);
        }

        public static Token fromToken(Object obj) {
            return fromToken(obj, null);
        }

        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
        public static Token fromToken(Object obj, IMediaSession iMediaSession) {
            if (obj != null) {
                return new Token(MediaSessionCompatApi21.verifyToken(obj), iMediaSession, null);
            }
            return null;
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Token)) {
                return false;
            }
            Object obj2 = ((Token) obj).mInner;
            Object obj3 = this.mInner;
            if (obj3 == null) {
                return obj2 == null;
            }
            if (obj2 == null) {
                return false;
            }
            return obj3.equals(obj2);
        }

        public final int hashCode() {
            Object obj = this.mInner;
            if (obj == null) {
                return 0;
            }
            return obj.hashCode();
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i2) {
            parcel.writeParcelable((Parcelable) this.mInner, i2);
        }
    }

    public MediaSessionCompat(Context context, MediaSessionImplApi21 mediaSessionImplApi21) {
        new ArrayList();
        this.mImpl = mediaSessionImplApi21;
        Object obj = mediaSessionImplApi21.mSessionObj;
        if (!MediaSessionCompatApi21.hasCallback(obj)) {
            AnonymousClass3 anonymousClass3 = new AnonymousClass3();
            Handler handler = new Handler();
            MediaSessionCompatApi21.setCallback(obj, anonymousClass3.mCallbackObj, handler);
            anonymousClass3.mSessionImpl = new WeakReference<>(mediaSessionImplApi21);
            Callback.CallbackHandler callbackHandler = anonymousClass3.mCallbackHandler;
            if (callbackHandler != null) {
                callbackHandler.removeCallbacksAndMessages(null);
            }
            anonymousClass3.mCallbackHandler = new Callback.CallbackHandler(handler.getLooper());
        }
        this.mController = new MediaControllerCompat(context, this);
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public static void ensureClassLoader(@Nullable Bundle bundle) {
        if (bundle != null) {
            bundle.setClassLoader(MediaSessionCompat.class.getClassLoader());
        }
    }

    public static MediaSessionCompat fromMediaSession(Context context, Object obj) {
        if (context == null || obj == null) {
            return null;
        }
        return new MediaSessionCompat(context, new MediaSessionImplApi21(obj));
    }

    public static PlaybackStateCompat getStateWithUpdatedPosition(PlaybackStateCompat playbackStateCompat, MediaMetadataCompat mediaMetadataCompat) {
        if (playbackStateCompat != null) {
            float f2 = playbackStateCompat.mSpeed;
            int i2 = playbackStateCompat.mState;
            long j2 = playbackStateCompat.mPosition;
            long j3 = -1;
            if (j2 != -1 && (i2 == 3 || i2 == 4 || i2 == 5)) {
                long j4 = playbackStateCompat.mUpdateTime;
                long j5 = 0;
                if (j4 > 0) {
                    long jElapsedRealtime = SystemClock.elapsedRealtime();
                    long j6 = ((long) ((jElapsedRealtime - j4) * f2)) + j2;
                    if (mediaMetadataCompat != null) {
                        Bundle bundle = mediaMetadataCompat.mBundle;
                        if (bundle.containsKey(MediaMetadataCompat.METADATA_KEY_DURATION)) {
                            j3 = bundle.getLong(MediaMetadataCompat.METADATA_KEY_DURATION, 0L);
                        }
                    }
                    if (j3 >= 0 && j6 > j3) {
                        j5 = j3;
                    } else if (j6 >= 0) {
                        j5 = j6;
                    }
                    PlaybackStateCompat.Builder builder = new PlaybackStateCompat.Builder(playbackStateCompat);
                    builder.mState = i2;
                    builder.mPosition = j5;
                    builder.mUpdateTime = jElapsedRealtime;
                    builder.mRate = f2;
                    return new PlaybackStateCompat(builder.mState, builder.mPosition, builder.mBufferedPosition, builder.mRate, builder.mActions, builder.mErrorCode, builder.mErrorMessage, builder.mUpdateTime, builder.mCustomActions, builder.mActiveItemId, builder.mExtras);
                }
            }
        }
        return playbackStateCompat;
    }
}

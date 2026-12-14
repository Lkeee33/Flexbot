package android.support.v4.media;

import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.support.v4.media.session.MediaSessionCompat;
import androidx.annotation.RestrictTo;

/* JADX INFO: loaded from: classes.dex */
public final class MediaDescriptionCompat implements Parcelable {
    public static final long BT_FOLDER_TYPE_ALBUMS = 2;
    public static final long BT_FOLDER_TYPE_ARTISTS = 3;
    public static final long BT_FOLDER_TYPE_GENRES = 4;
    public static final long BT_FOLDER_TYPE_MIXED = 0;
    public static final long BT_FOLDER_TYPE_PLAYLISTS = 5;
    public static final long BT_FOLDER_TYPE_TITLES = 1;
    public static final long BT_FOLDER_TYPE_YEARS = 6;
    public static final Parcelable.Creator<MediaDescriptionCompat> CREATOR = new Parcelable.Creator<MediaDescriptionCompat>() { // from class: android.support.v4.media.MediaDescriptionCompat.1
        @Override // android.os.Parcelable.Creator
        public final MediaDescriptionCompat createFromParcel(Parcel parcel) {
            return MediaDescriptionCompat.fromMediaDescription(MediaDescriptionCompatApi21.fromParcel(parcel));
        }

        @Override // android.os.Parcelable.Creator
        public final MediaDescriptionCompat[] newArray(int i2) {
            return new MediaDescriptionCompat[i2];
        }
    };

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public static final String DESCRIPTION_KEY_MEDIA_URI = "android.support.v4.media.description.MEDIA_URI";

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public static final String DESCRIPTION_KEY_NULL_BUNDLE_FLAG = "android.support.v4.media.description.NULL_BUNDLE_FLAG";
    public static final String EXTRA_BT_FOLDER_TYPE = "android.media.extra.BT_FOLDER_TYPE";
    public static final String EXTRA_DOWNLOAD_STATUS = "android.media.extra.DOWNLOAD_STATUS";
    public static final long STATUS_DOWNLOADED = 2;
    public static final long STATUS_DOWNLOADING = 1;
    public static final long STATUS_NOT_DOWNLOADED = 0;
    public final CharSequence mDescription;
    public Object mDescriptionObj;
    public final Bundle mExtras;
    public final Bitmap mIcon;
    public final Uri mIconUri;
    public final String mMediaId;
    public final Uri mMediaUri;
    public final CharSequence mSubtitle;
    public final CharSequence mTitle;

    public static final class Builder {
        public CharSequence mDescription;
        public Bundle mExtras;
        public Bitmap mIcon;
        public Uri mIconUri;
        public String mMediaId;
        public Uri mMediaUri;
        public CharSequence mSubtitle;
        public CharSequence mTitle;
    }

    public MediaDescriptionCompat(String str, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, Bitmap bitmap, Uri uri, Bundle bundle, Uri uri2) {
        this.mMediaId = str;
        this.mTitle = charSequence;
        this.mSubtitle = charSequence2;
        this.mDescription = charSequence3;
        this.mIcon = bitmap;
        this.mIconUri = uri;
        this.mExtras = bundle;
        this.mMediaUri = uri2;
    }

    public static MediaDescriptionCompat fromMediaDescription(Object obj) {
        Uri uri;
        Bundle bundle = null;
        if (obj == null) {
            return null;
        }
        Builder builder = new Builder();
        builder.mMediaId = MediaDescriptionCompatApi21.getMediaId(obj);
        builder.mTitle = MediaDescriptionCompatApi21.getTitle(obj);
        builder.mSubtitle = MediaDescriptionCompatApi21.getSubtitle(obj);
        builder.mDescription = MediaDescriptionCompatApi21.getDescription(obj);
        builder.mIcon = MediaDescriptionCompatApi21.getIconBitmap(obj);
        builder.mIconUri = MediaDescriptionCompatApi21.getIconUri(obj);
        Bundle extras = MediaDescriptionCompatApi21.getExtras(obj);
        if (extras != null) {
            MediaSessionCompat.ensureClassLoader(extras);
            uri = (Uri) extras.getParcelable(DESCRIPTION_KEY_MEDIA_URI);
        } else {
            uri = null;
        }
        if (uri == null) {
            bundle = extras;
        } else if (!extras.containsKey(DESCRIPTION_KEY_NULL_BUNDLE_FLAG) || extras.size() != 2) {
            extras.remove(DESCRIPTION_KEY_MEDIA_URI);
            extras.remove(DESCRIPTION_KEY_NULL_BUNDLE_FLAG);
            bundle = extras;
        }
        builder.mExtras = bundle;
        if (uri != null) {
            builder.mMediaUri = uri;
        } else {
            builder.mMediaUri = MediaDescriptionCompatApi23.getMediaUri(obj);
        }
        MediaDescriptionCompat mediaDescriptionCompat = new MediaDescriptionCompat(builder.mMediaId, builder.mTitle, builder.mSubtitle, builder.mDescription, builder.mIcon, builder.mIconUri, builder.mExtras, builder.mMediaUri);
        mediaDescriptionCompat.mDescriptionObj = obj;
        return mediaDescriptionCompat;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final String toString() {
        return ((Object) this.mTitle) + ", " + ((Object) this.mSubtitle) + ", " + ((Object) this.mDescription);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        Object objBuild = this.mDescriptionObj;
        if (objBuild == null) {
            Object objNewInstance = MediaDescriptionCompatApi21.Builder.newInstance();
            MediaDescriptionCompatApi21.Builder.setMediaId(objNewInstance, this.mMediaId);
            MediaDescriptionCompatApi21.Builder.setTitle(objNewInstance, this.mTitle);
            MediaDescriptionCompatApi21.Builder.setSubtitle(objNewInstance, this.mSubtitle);
            MediaDescriptionCompatApi21.Builder.setDescription(objNewInstance, this.mDescription);
            MediaDescriptionCompatApi21.Builder.setIconBitmap(objNewInstance, this.mIcon);
            MediaDescriptionCompatApi21.Builder.setIconUri(objNewInstance, this.mIconUri);
            MediaDescriptionCompatApi21.Builder.setExtras(objNewInstance, this.mExtras);
            MediaDescriptionCompatApi23.Builder.setMediaUri(objNewInstance, this.mMediaUri);
            objBuild = MediaDescriptionCompatApi21.Builder.build(objNewInstance);
            this.mDescriptionObj = objBuild;
        }
        MediaDescriptionCompatApi21.writeToParcel(objBuild, parcel, i2);
    }
}

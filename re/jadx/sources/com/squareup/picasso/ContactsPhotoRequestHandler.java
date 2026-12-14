package com.squareup.picasso;

import android.annotation.TargetApi;
import android.content.ContentResolver;
import android.content.Context;
import android.content.UriMatcher;
import android.net.Uri;
import android.provider.ContactsContract;
import androidx.appcompat.widget.SuggestionsAdapter$$ExternalSyntheticOutline0;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes19.dex */
public final class ContactsPhotoRequestHandler extends RequestHandler {
    private static final int ID_CONTACT = 3;
    private static final int ID_DISPLAY_PHOTO = 4;
    private static final int ID_LOOKUP = 1;
    private static final int ID_THUMBNAIL = 2;
    private static final UriMatcher matcher;
    public final Context context;

    @TargetApi(14)
    public static class ContactPhotoStreamIcs {
        private ContactPhotoStreamIcs() {
        }

        public static InputStream get(ContentResolver contentResolver, Uri uri) {
            return ContactsContract.Contacts.openContactPhotoInputStream(contentResolver, uri, true);
        }
    }

    static {
        UriMatcher uriMatcher = new UriMatcher(-1);
        matcher = uriMatcher;
        uriMatcher.addURI("com.android.contacts", "contacts/lookup/*/#", 1);
        uriMatcher.addURI("com.android.contacts", "contacts/lookup/*", 1);
        uriMatcher.addURI("com.android.contacts", "contacts/#/photo", 2);
        uriMatcher.addURI("com.android.contacts", "contacts/#", 3);
        uriMatcher.addURI("com.android.contacts", "display_photo/#", 4);
    }

    public ContactsPhotoRequestHandler(Context context) {
        this.context = context;
    }

    @Override // com.squareup.picasso.RequestHandler
    public final boolean canHandleRequest(Request request) {
        Uri uri = request.uri;
        return "content".equals(uri.getScheme()) && ContactsContract.Contacts.CONTENT_URI.getHost().equals(uri.getHost()) && matcher.match(request.uri) != -1;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0035 A[PHI: r3
      0x0035: PHI (r3v4 android.net.Uri) = (r3v2 android.net.Uri), (r3v1 android.net.Uri) binds: [B:15:0x0031, B:7:0x0016] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // com.squareup.picasso.RequestHandler
    public final RequestHandler.Result load(Request request, int i2) throws IOException {
        InputStream inputStreamOpenInputStream;
        ContentResolver contentResolver = this.context.getContentResolver();
        Uri uriLookupContact = request.uri;
        int iMatch = matcher.match(uriLookupContact);
        if (iMatch != 1) {
            if (iMatch != 2) {
                if (iMatch == 3) {
                    inputStreamOpenInputStream = ContactPhotoStreamIcs.get(contentResolver, uriLookupContact);
                } else if (iMatch != 4) {
                    throw new IllegalStateException(SuggestionsAdapter$$ExternalSyntheticOutline0.m(uriLookupContact, "Invalid uri: "));
                }
            }
            inputStreamOpenInputStream = contentResolver.openInputStream(uriLookupContact);
        } else {
            uriLookupContact = ContactsContract.Contacts.lookupContact(contentResolver, uriLookupContact);
            if (uriLookupContact == null) {
                inputStreamOpenInputStream = null;
            } else {
                inputStreamOpenInputStream = ContactPhotoStreamIcs.get(contentResolver, uriLookupContact);
            }
        }
        if (inputStreamOpenInputStream != null) {
            return new RequestHandler.Result(inputStreamOpenInputStream, Picasso.LoadedFrom.DISK);
        }
        return null;
    }
}

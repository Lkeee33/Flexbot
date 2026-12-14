package com.squareup.picasso;

import android.media.ExifInterface;
import android.net.Uri;
import java.io.IOException;

/* JADX INFO: loaded from: classes19.dex */
public final class FileRequestHandler extends ContentStreamRequestHandler {
    public static int getFileExifRotation(Uri uri) throws IOException {
        int attributeInt = new ExifInterface(uri.getPath()).getAttributeInt(androidx.exifinterface.media.ExifInterface.TAG_ORIENTATION, 1);
        if (attributeInt == 3) {
            return 180;
        }
        if (attributeInt != 6) {
            return attributeInt != 8 ? 0 : 270;
        }
        return 90;
    }

    @Override // com.squareup.picasso.ContentStreamRequestHandler, com.squareup.picasso.RequestHandler
    public final boolean canHandleRequest(Request request) {
        return "file".equals(request.uri.getScheme());
    }

    @Override // com.squareup.picasso.ContentStreamRequestHandler, com.squareup.picasso.RequestHandler
    public final RequestHandler.Result load(Request request, int i2) throws IOException {
        return new RequestHandler.Result(null, this.context.getContentResolver().openInputStream(request.uri), Picasso.LoadedFrom.DISK, getFileExifRotation(request.uri));
    }
}

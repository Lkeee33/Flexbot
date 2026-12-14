package com.squareup.picasso;

import android.content.Context;
import java.io.IOException;

/* JADX INFO: loaded from: classes19.dex */
public class ContentStreamRequestHandler extends RequestHandler {
    public final Context context;

    public ContentStreamRequestHandler(Context context) {
        this.context = context;
    }

    @Override // com.squareup.picasso.RequestHandler
    public boolean canHandleRequest(Request request) {
        return "content".equals(request.uri.getScheme());
    }

    @Override // com.squareup.picasso.RequestHandler
    public RequestHandler.Result load(Request request, int i2) throws IOException {
        return new RequestHandler.Result(this.context.getContentResolver().openInputStream(request.uri), Picasso.LoadedFrom.DISK);
    }
}

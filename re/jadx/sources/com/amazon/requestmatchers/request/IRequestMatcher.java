package com.amazon.requestmatchers.request;

import com.amazon.requestmatchers.RequestMethod;
import com.amazon.requestmatchers.StringValuePattern;
import com.amazon.requestmatchers.UrlPathPattern;
import com.amazon.requestmatchers.ValueMatcher;
import java.util.List;
import okhttp3.mockwebserver.RecordedRequest;

/* JADX INFO: loaded from: classes18.dex */
public interface IRequestMatcher extends ValueMatcher<RecordedRequest> {
    List<StringValuePattern> getBodyMatchers();

    RequestMethod getRequestMethod();

    UrlPathPattern getUrlMatcher();
}

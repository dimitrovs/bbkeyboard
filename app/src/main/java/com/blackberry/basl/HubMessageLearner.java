package com.blackberry.basl;

import com.blackberry.nuanceshim.NuanceSDK;
import com.google.common.annotations.VisibleForTesting;
import com.google.common.base.Preconditions;

/* JADX INFO: loaded from: classes.dex */
import java.io.IOException;

class HubMessageLearner {
    private static final String TAG = "HubMessageLearner";
    private final NuanceSDK mNuanceSDK;

    HubMessageLearner(NuanceSDK nuanceSDK) {
        Preconditions.checkNotNull(nuanceSDK);
        this.mNuanceSDK = nuanceSDK;
    }

    void filterAndLearn(HubMessage hubMessage) throws InterruptedException, IOException {
        String strFilterContent = filterContent(hubMessage);
        ThreadUtils.checkForInterrupts();
        if (strFilterContent.isEmpty()) {
            return;
        }
        this.mNuanceSDK.scanBuffer(strFilterContent);
    }

    @VisibleForTesting
    protected String filterContent(HubMessage hubMessage) throws InterruptedException {
        String strFilter;
        String content = hubMessage.getContent();
        if (hubMessage.isPlainText()) {
            StringBuilder sb = new StringBuilder();
            String[] strArrSplit = hubMessage.getContent().split(OutOfBoxContentFilter.NEW_LINE);
            ThreadUtils.checkForInterrupts();
            for (String str : strArrSplit) {
                sb.append(OutOfBoxFilters.MESSAGE_HTML_FILTER.filter(str));
                sb.append(OutOfBoxContentFilter.NEW_LINE);
            }
            ThreadUtils.checkForInterrupts();
            strFilter = sb.toString();
        } else {
            strFilter = OutOfBoxFilters.MESSAGE_HTML_FILTER.filter(content);
        }
        ThreadUtils.checkForInterrupts();
        return OutOfBoxFilters.MESSAGE_CONTENT_FILTER.filter(strFilter);
    }
}

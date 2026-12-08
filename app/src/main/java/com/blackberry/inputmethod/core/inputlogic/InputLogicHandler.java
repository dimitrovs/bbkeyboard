package com.blackberry.inputmethod.core.inputlogic;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import com.blackberry.inputmethod.core.BlackBerryIME;
import com.blackberry.inputmethod.core.EnumC0690f;
import com.blackberry.inputmethod.core.Suggest;
import com.blackberry.inputmethod.core.SuggestedWords;

/* JADX INFO: renamed from: com.blackberry.inputmethod.core.c.b */
/* JADX INFO: loaded from: classes.dex */
class InputLogicHandler implements Handler.Callback {

    /* JADX INFO: renamed from: d */
    public static final InputLogicHandler f3498d = new InputLogicHandler() { // from class: com.blackberry.inputmethod.core.c.b.1
        @Override // com.blackberry.inputmethod.core.inputlogic.InputLogicHandler
        /* JADX INFO: renamed from: a */
        public void mo4515a() {
        }

        @Override // com.blackberry.inputmethod.core.inputlogic.InputLogicHandler
        /* JADX INFO: renamed from: a */
        public void mo4516a(int i) {
        }

        @Override // com.blackberry.inputmethod.core.inputlogic.InputLogicHandler
        /* JADX INFO: renamed from: a */
        public void getSuggestedWords(int i, int i2, Suggest.OnGetSuggestedWordsCallback onGetSuggestedWordsCallback) {
        }

        @Override // com.blackberry.inputmethod.core.inputlogic.InputLogicHandler
        /* JADX INFO: renamed from: a */
        public void mo4518a(int i, EnumC0690f enumC0690f) {
        }

        @Override // com.blackberry.inputmethod.core.inputlogic.InputLogicHandler
        /* JADX INFO: renamed from: c */
        public void mo4520c() {
        }

        @Override // com.blackberry.inputmethod.core.inputlogic.InputLogicHandler
        /* JADX INFO: renamed from: e */
        public void mo4522e() {
        }

        @Override // com.blackberry.inputmethod.core.inputlogic.InputLogicHandler, android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            return true;
        }
    };

    /* JADX INFO: renamed from: a */
    final Handler mNonUIThreadHandler;

    /* JADX INFO: renamed from: b */
    final BlackBerryIME f3500b;

    /* JADX INFO: renamed from: c */
    final InputLogic mInputLogic;

    /* JADX INFO: renamed from: e */
    private final Object mLock;

    /* JADX INFO: renamed from: f */
    private boolean mInBatchInput;

    private InputLogicHandler() {
        this.mLock = new Object();
        this.mNonUIThreadHandler = null;
        this.f3500b = null;
        this.mInputLogic = null;
    }

    public InputLogicHandler(BlackBerryIME blackBerryIME, InputLogic inputLogic) {
        this.mLock = new Object();
        HandlerThread handlerThread = new HandlerThread(InputLogicHandler.class.getSimpleName());
        handlerThread.start();
        this.mNonUIThreadHandler = new Handler(handlerThread.getLooper(), this);
        this.f3500b = blackBerryIME;
        this.mInputLogic = inputLogic;
    }

    /* JADX INFO: renamed from: a */
    public void mo4515a() {
        this.mNonUIThreadHandler.removeCallbacksAndMessages(null);
    }

    /* JADX INFO: renamed from: b */
    public void m4519b() {
        this.mNonUIThreadHandler.getLooper().quitSafely();
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        if (message.what == 1) {
            this.f3500b.m4053a(message.arg1, message.arg2, (Suggest.OnGetSuggestedWordsCallback) message.obj);
        }
        return true;
    }

    /* JADX INFO: renamed from: c */
    public void mo4520c() {
        synchronized (this.mLock) {
            this.mInBatchInput = true;
        }
    }

    /* JADX INFO: renamed from: d */
    public boolean isInBatchInput() {
        return this.mInBatchInput;
    }

    /* JADX INFO: renamed from: a */
    private void m4512a(int i, final boolean z, final EnumC0690f enumC0690f) {
        synchronized (this.mLock) {
            if (this.mInBatchInput) {
                this.mInputLogic.f3470f.m4358k();
                com.blackberry.inputmethod.llama.LlamaEngine.getInstance().setSwipeFinished(z);  // not in the original app
                getSuggestedWords(z ? 3 : 2, i, new Suggest.OnGetSuggestedWordsCallback() { // from class: com.blackberry.inputmethod.core.c.b.2
                    @Override // com.blackberry.inputmethod.core.Suggest.OnGetSuggestedWordsCallback
                    /* JADX INFO: renamed from: a */
                    public void onGetSuggestedWords(SuggestedWords suggestedWords) {
                        if (suggestedWords.m4287b()) {
                            suggestedWords = InputLogicHandler.this.mInputLogic.f3465a;
                        }
                        if (InputLogicHandler.this.mInBatchInput) {
                            if (z) {
                                InputLogicHandler.this.mInBatchInput = false;
                                InputLogicHandler.this.f3500b.f3244b.m4164a(suggestedWords, enumC0690f);
                            } else {
                                InputLogicHandler.this.f3500b.f3244b.m4163a(suggestedWords);
                            }
                        }
                    }
                });
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public void mo4516a(int i) {
        synchronized (this.mLock) {
            m4512a(i, false, EnumC0690f.UNKNOWN);
        }
    }

    /* JADX INFO: renamed from: e */
    public void mo4522e() {
        synchronized (this.mLock) {
            this.mInBatchInput = false;
            this.mInputLogic.f3470f.m4359l();
        }
    }

    /* JADX INFO: renamed from: a */
    public void mo4518a(int i, EnumC0690f enumC0690f) {
        synchronized (this.mLock) {
            m4512a(i, true, enumC0690f);
        }
    }

    /* JADX INFO: renamed from: a */
    public void getSuggestedWords(int i, int i2, Suggest.OnGetSuggestedWordsCallback onGetSuggestedWordsCallback) {
        this.mNonUIThreadHandler.obtainMessage(1, i, i2, onGetSuggestedWordsCallback).sendToTarget();
    }
}

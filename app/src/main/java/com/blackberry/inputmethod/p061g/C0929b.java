package com.blackberry.inputmethod.p061g;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.Uri;
import android.os.Parcelable;
import com.blackberry.inputmethod.core.C0732s;
import com.blackberry.inputmethod.core.SuggestedWords;
import com.blackberry.inputmethod.core.enterprise.C0688a;
import com.blackberry.inputmethod.core.enterprise.C0689b;
import com.blackberry.inputmethod.core.p075d.p057a.C0682b;
import com.blackberry.inputmethod.core.utils.C0861ab;
import com.blackberry.inputmethod.core.utils.ExecutorUtils;
import com.blackberry.keyboard.R;
import com.blackberry.nuanceshim.NuanceSDK;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: renamed from: com.blackberry.inputmethod.g.b */
/* JADX INFO: loaded from: classes.dex */
public class C0929b implements C0689b.d, NuanceSDK.InterfaceC1133b {

    /* JADX INFO: renamed from: a */
    static HashSet<String> f4732a = new HashSet<>();

    /* JADX INFO: renamed from: b */
    private static final String f4733b = "b";

    /* JADX INFO: renamed from: c */
    private final AbstractC0928a f4734c;

    /* JADX INFO: renamed from: e */
    private AbstractC0928a f4736e;

    /* JADX INFO: renamed from: f */
    private C0689b f4737f;

    /* JADX INFO: renamed from: g */
    private final Context f4738g;

    /* JADX INFO: renamed from: d */
    private int f4735d = 0;

    /* JADX INFO: renamed from: h */
    private boolean f4739h = true;

    /* JADX INFO: renamed from: i */
    private BroadcastReceiver f4740i = null;

    /* JADX INFO: renamed from: j */
    private final BroadcastReceiver f4741j = new BroadcastReceiver() { // from class: com.blackberry.inputmethod.g.b.10
        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            C0929b.this.m6061j();
        }
    };

    public C0929b(final Context context) {
        this.f4738g = context;
        C0732s.m4875a().setCallbackHandler(this);
        this.f4734c = new C0931d(context);
        this.f4737f = new C0689b(context, this);
        this.f4736e = new C0930c(context, this.f4737f);
        this.f4738g.registerReceiver(this.f4741j, new IntentFilter("com.blackberry.inputmethod.swiftkey.DynamicLearningManager.EMAIL_INTENT"));
        ExecutorUtils.getExecutor("dynamic_learning_executor").execute(new Runnable() { // from class: com.blackberry.inputmethod.g.b.1
            @Override // java.lang.Runnable
            public void run() {
                C0929b.this.m6044a(context);
            }
        });
    }

    /* JADX INFO: renamed from: a */
    public void m6064a(boolean z) {
        this.f4739h = z;
        C0732s.m4875a().setIsExplicitLearning(!z);
    }

    /* JADX INFO: renamed from: a */
    public boolean m6066a() {
        return this.f4735d == 2;
    }

    /* JADX INFO: renamed from: e */
    private AbstractC0928a m6055e() {
        AbstractC0928a abstractC0928a = this.f4736e;
        if (abstractC0928a != null && abstractC0928a.f4729b) {
            return this.f4736e;
        }
        AbstractC0928a abstractC0928a2 = this.f4734c;
        if (abstractC0928a2 == null || !abstractC0928a2.f4729b) {
            return null;
        }
        return this.f4734c;
    }

    @Override // com.blackberry.inputmethod.core.enterprise.C0689b.d
    /* JADX INFO: renamed from: a */
    public void mo4635a(C0689b.a aVar) {
        switch (aVar) {
            case DISABLED:
                ExecutorUtils.getExecutor("dynamic_learning_executor").execute(new Runnable() { // from class: com.blackberry.inputmethod.g.b.4
                    @Override // java.lang.Runnable
                    public void run() {
                        C0929b.this.m6060i();
                    }
                });
                break;
            case ENABLED:
                ExecutorUtils.getExecutor("dynamic_learning_executor").execute(new Runnable() { // from class: com.blackberry.inputmethod.g.b.5
                    @Override // java.lang.Runnable
                    public void run() {
                        C0929b c0929b = C0929b.this;
                        c0929b.m6044a(c0929b.f4738g);
                    }
                });
                break;
        }
    }

    /* JADX INFO: renamed from: f */
    private void m6056f() {
        AbstractC0928a abstractC0928a = this.f4736e;
        if (abstractC0928a == null || !abstractC0928a.f4729b) {
            return;
        }
        this.f4736e.f4729b = false;
    }

    /* JADX INFO: renamed from: g */
    private void m6058g() {
        this.f4734c.m6039a();
        AbstractC0928a abstractC0928a = this.f4736e;
        if (abstractC0928a != null) {
            abstractC0928a.m6039a();
        }
    }

    /* JADX INFO: renamed from: b */
    public void m6067b() {
        ExecutorUtils.getExecutor("dynamic_learning_executor").execute(new Runnable() { // from class: com.blackberry.inputmethod.g.b.6
            @Override // java.lang.Runnable
            public void run() {
                if (C0929b.this.f4735d == 2 && C0929b.this.f4736e != null && C0929b.this.f4736e.f4729b) {
                    C0929b.this.f4736e.mo6041b();
                }
            }
        });
    }

    /* JADX INFO: renamed from: c */
    public void m6069c() {
        C0732s.m4875a().setCallbackHandler(null);
        m6067b();
        m6058g();
        this.f4737f.m4629a();
        BroadcastReceiver broadcastReceiver = this.f4740i;
        if (broadcastReceiver != null) {
            this.f4738g.unregisterReceiver(broadcastReceiver);
            this.f4740i = null;
        }
        BroadcastReceiver broadcastReceiver2 = this.f4741j;
        if (broadcastReceiver2 != null) {
            this.f4738g.unregisterReceiver(broadcastReceiver2);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m6063a(SuggestedWords.SuggestedWordInfo suggestedWordInfo, boolean z) {
        if (suggestedWordInfo == null || (!this.f4739h && !z)) {
            C0732s.m4875a().clear();
        } else {
            m6049b(suggestedWordInfo);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m6062a(SuggestedWords.SuggestedWordInfo suggestedWordInfo) {
        m6063a(suggestedWordInfo, false);
    }

    /* JADX INFO: renamed from: a */
    public void m6065a(final String[] strArr, final C0682b.b bVar) {
        if (this.f4739h) {
            if (strArr.length <= 500) {
                m6050b(strArr, bVar);
            } else {
                ExecutorUtils.getExecutor("dynamic_learning_executor").execute(new Runnable() { // from class: com.blackberry.inputmethod.g.b.7
                    @Override // java.lang.Runnable
                    public void run() {
                        C0929b.this.m6050b(strArr, bVar);
                    }
                });
            }
        }
    }

    /* JADX INFO: renamed from: b */
    private void m6049b(SuggestedWords.SuggestedWordInfo suggestedWordInfo) {
        AbstractC0928a abstractC0928aM6055e = m6055e();
        if (abstractC0928aM6055e != null) {
            abstractC0928aM6055e.m6040a(suggestedWordInfo);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public void m6050b(String[] strArr, C0682b.b bVar) {
        if (bVar == C0682b.b.ALL) {
            C0732s.m4875a().addContactsWords(strArr);
        } else {
            C0732s.m4875a().addContactsWords(strArr, bVar == C0682b.b.WORK);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m6044a(Context context) {
        if (this.f4735d != 0) {
            return;
        }
        try {
            if (C0688a.m4625d(context)) {
                this.f4735d = 1;
                this.f4737f.m4631b(context, NuanceSDK.DYNAMIC_MODEL_ABSTRACT_DIR, f4732a.size() > 0 ? (String[]) f4732a.toArray(new String[0]) : new String[]{NuanceSDK.DYNAMIC_MODEL_FILE_NAME_WORK}, new C0689b.c() { // from class: com.blackberry.inputmethod.g.b.8
                    @Override // com.blackberry.inputmethod.core.enterprise.C0689b.c
                    /* JADX INFO: renamed from: a */
                    public void mo4634a(C0689b.b bVar, String str) {
                        if (bVar == C0689b.b.RESULT_OK || bVar == C0689b.b.RESULT_FILE_NOT_FOUND) {
                            C0929b.this.f4735d = 2;
                        } else {
                            C0861ab.m5534e(C0929b.f4733b, "Failed to copy work model files.");
                            C0929b.this.f4735d = 0;
                        }
                    }
                });
            } else {
                C0861ab.m5534e(f4733b, "Hybrid Agent is not Available");
                this.f4735d = 0;
            }
        } catch (Exception e) {
            C0861ab.m5531b(f4733b, e, "Failed to copy work model files");
            this.f4735d = 0;
        }
    }

    /* JADX INFO: renamed from: h */
    private void m6059h() {
        if (this.f4740i != null) {
            return;
        }
        this.f4740i = new BroadcastReceiver() { // from class: com.blackberry.inputmethod.g.b.9
            @Override // android.content.BroadcastReceiver
            public void onReceive(Context context, Intent intent) {
                if ("android.intent.action.MANAGED_PROFILE_REMOVED".equals(intent.getAction())) {
                    ExecutorUtils.getExecutor("dynamic_learning_executor").execute(new Runnable() { // from class: com.blackberry.inputmethod.g.b.9.1
                        @Override // java.lang.Runnable
                        public void run() {
                            C0929b.this.m6060i();
                        }
                    });
                    C0929b.this.f4738g.unregisterReceiver(C0929b.this.f4740i);
                    C0929b.this.f4740i = null;
                }
            }
        };
        this.f4738g.registerReceiver(this.f4740i, new IntentFilter("android.intent.action.MANAGED_PROFILE_REMOVED"));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: i */
    public synchronized void m6060i() {
        if (this.f4735d == 2) {
            C0930c.m6070a(this.f4738g);
            this.f4736e = null;
            this.f4735d = 0;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: j */
    public void m6061j() {
        ExecutorUtils.getExecutor("dynamic_learning_executor").execute(new Runnable() { // from class: com.blackberry.inputmethod.g.b.2
            @Override // java.lang.Runnable
            public void run() {
                ArrayList<Uri> arrayList = new ArrayList<>();
                for (String str : NuanceSDK.DYNAMIC_MODEL_FILE_ARRAY) {
                    arrayList.add(C0688a.m4617a(C0929b.this.f4738g, NuanceSDK.DYNAMIC_MODEL_ABSTRACT_DIR, str));
                }
                if (C0929b.this.f4735d == 2) {
                    Iterator<String> it = C0929b.f4732a.iterator();
                    while (it.hasNext()) {
                        arrayList.add(C0688a.m4617a(C0929b.this.f4738g, NuanceSDK.DYNAMIC_MODEL_ABSTRACT_DIR, it.next()));
                    }
                }
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(C0929b.this.f4738g.getString(R.string.language_model_email_intent_body));
                Intent intent = new Intent("android.intent.action.SEND_MULTIPLE");
                intent.setType("text/xml");
                intent.addFlags(1);
                intent.putExtra("android.intent.extra.SUBJECT", C0929b.this.f4738g.getString(R.string.language_model_email_intent_subject));
                intent.putExtra("android.intent.extra.TEXT", arrayList2);
                intent.putParcelableArrayListExtra("android.intent.extra.STREAM", arrayList);
                Intent intentCreateChooser = Intent.createChooser(intent, C0929b.this.f4738g.getString(R.string.language_model_email_intent_action));
                intentCreateChooser.addFlags(268435456);
                C0929b.this.f4738g.startActivity(intentCreateChooser);
            }
        });
    }

    @Override // com.blackberry.nuanceshim.NuanceSDK.InterfaceC1133b
    /* JADX INFO: renamed from: b */
    public void mo6068b(boolean z) {
        if (z) {
            AbstractC0928a abstractC0928a = this.f4736e;
            if (abstractC0928a == null || abstractC0928a.f4729b) {
                return;
            }
            this.f4736e.f4729b = true;
            f4732a.add(C0732s.m4875a().getDLMFilePath());
            m6059h();
            return;
        }
        m6056f();
        this.f4734c.f4729b = true;
    }
}

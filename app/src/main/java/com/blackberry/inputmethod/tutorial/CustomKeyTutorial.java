package com.blackberry.inputmethod.tutorial;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import com.blackberry.keyboard.R;

/* JADX INFO: loaded from: classes.dex */
public class CustomKeyTutorial extends Activity {
    @Override // android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.onboarding_customkey);
        m7738a();
    }

    /* JADX INFO: renamed from: a */
    public void m7738a() {
        ((Button) findViewById(R.id.text_custom_key_setup_button)).setOnClickListener(new View.OnClickListener() { // from class: com.blackberry.inputmethod.tutorial.CustomKeyTutorial.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                CustomKeyTutorial.this.startActivity(new Intent("com.blackberry.settings.SHOW_CUSTOM_KEY_SETTINGS"));
            }
        });
        ((Button) findViewById(R.id.text_custom_key_not_now_button)).setOnClickListener(new View.OnClickListener() { // from class: com.blackberry.inputmethod.tutorial.CustomKeyTutorial.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                CustomKeyTutorial.this.finish();
            }
        });
    }
}

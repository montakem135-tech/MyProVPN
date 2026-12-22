package com.myprovpn.app;

import android.app.Activity;
import android.os.Bundle;
import android.graphics.Color;
import android.view.Gravity;
import android.widget.*;

public class MainActivity extends Activity {

    int green = Color.rgb(78, 204, 163);
    TextView status;
    Spinner countries;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        LinearLayout root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setGravity(Gravity.CENTER);
        root.setPadding(30, 30, 30, 30);
        root.setBackgroundColor(Color.rgb(20, 25, 45));

        TextView title = new TextView(this);
        title.setText("🛡️ My Pro VPN VIP");
        title.setTextColor(green);
        title.setTextSize(28);
        title.setGravity(Gravity.CENTER);
        root.addView(title);

        status = new TextView(this);
        status.setText("غير متصل");
        status.setTextColor(Color.WHITE);
        status.setTextSize(20);
        status.setGravity(Gravity.CENTER);
        status.setPadding(10, 35, 10, 35);
        root.addView(status);

        String[] servers = {
            "اختر الدولة",
            "أمريكا 🇺🇸",
            "ألمانيا 🇩🇪",
            "اليابان 🇯🇵",
            "سنغافورة 🇸🇬"
        };

        countries = new Spinner(this);
        ArrayAdapter<String> adapter = new ArrayAdapter<>(
            this,
            android.R.layout.simple_spinner_dropdown_item,
            servers
        );
        countries.setAdapter(adapter);
        root.addView(countries);

        Button connect = new Button(this);
        connect.setText("إعداد الاتصال");
        connect.setTextSize(18);
        root.addView(connect);

        TextView info = new TextView(this);
        info.setText(
            "\nMy Pro VPN VIP\n" +
            "محرك الاتصال: يحتاج إعداد WireGuard\n" +
            "السرعة: غير متاحة قبل الاتصال\n" +
            "IP: غير متاح"
        );
        info.setTextColor(Color.LTGRAY);
        info.setTextSize(15);
        info.setGravity(Gravity.CENTER);
        root.addView(info);

        connect.setOnClickListener(v ->
            status.setText("يلزم إعداد سيرفر VPN حقيقي أولاً")
        );

        setContentView(root);
    }
}

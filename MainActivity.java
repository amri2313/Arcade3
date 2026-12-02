package com.example.usbminigames;

import android.app.Activity;
import android.hardware.usb.UsbDevice;
import android.hardware.usb.UsbManager;
import android.os.Bundle;
import android.view.Gravity;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import java.util.HashMap;

public class MainActivity extends Activity {
    private UsbManager usbManager;
    private TextView status;
    private TextView devices;

    @Override public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        usbManager = (UsbManager) getSystemService(USB_SERVICE);

        LinearLayout page = new LinearLayout(this);
        page.setOrientation(LinearLayout.VERTICAL);
        page.setPadding(32, 48, 32, 32);
        page.setGravity(Gravity.CENTER_HORIZONTAL);

        TextView title = new TextView(this);
        title.setText("USB MINIGAMES — LINK TEST");
        title.setTextSize(24);
        title.setGravity(Gravity.CENTER);
        page.addView(title);

        status = new TextView(this);
        status.setTextSize(16);
        status.setPadding(0, 28, 0, 20);
        page.addView(status);

        Button refresh = new Button(this);
        refresh.setText("CHECK USB CONNECTION");
        refresh.setOnClickListener(v -> refreshDevices());
        page.addView(refresh);

        devices = new TextView(this);
        devices.setTextSize(14);
        devices.setPadding(0, 24, 0, 0);
        page.addView(devices);

        TextView note = new TextView(this);
        note.setTextSize(13);
        note.setPadding(0, 32, 0, 0);
        note.setText("This first build checks whether Android exposes a USB device to this phone. It does NOT yet establish phone-to-phone gameplay. A normal charging cable alone does not guarantee that two Android phones can communicate; compatible USB roles and device support must be verified.");
        page.addView(note);

        ScrollView scroll = new ScrollView(this);
        scroll.addView(page);
        setContentView(scroll);
        refreshDevices();
    }

    private void refreshDevices() {
        HashMap<String, UsbDevice> found = usbManager.getDeviceList();
        if (found == null || found.isEmpty()) {
            status.setText("No USB device is currently visible to Android.");
            devices.setText("Connect a USB data cable/adapter, then tap CHECK USB CONNECTION.");
            return;
        }
        status.setText("Android reports " + found.size() + " USB device(s).");
        StringBuilder out = new StringBuilder();
        for (UsbDevice d : found.values()) {
            out.append("Device: ").append(d.getDeviceName()).append("\n")
               .append("Vendor ID: ").append(d.getVendorId()).append("\n")
               .append("Product ID: ").append(d.getProductId()).append("\n")
               .append("Class: ").append(d.getDeviceClass()).append("\n\n");
        }
        devices.setText(out.toString());
    }
}

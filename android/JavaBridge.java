package com.x2v0.nsvcago;

import android.util.Log;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;

/**
 * JavaBridge — мост Go <-> Java (Process + JSON-RPC заглушка).
 * Демонстрирует паттерн: Go пишет JSON в stdout, Java читает; Java отвечает в stdin.
 * (В полной версии — доступ к Android API: микрофон, камера, FCM.)
 */
public class JavaBridge {
    private static final String TAG = "nsvca-go-bridge";

    public static void run() {
        new Thread(() -> {
            try {
                BufferedReader in = new BufferedReader(new InputStreamReader(System.in));
                PrintWriter out = new PrintWriter(new OutputStreamWriter(System.out), true);
                String line;
                while ((line = in.readLine()) != null) {
                    Log.d(TAG, "go -> " + line);
                    // Заглушка: отвечаем эхом
                    out.println("{\"result\":\"pong\",\"echo\":\"" + line.replace("\"", "\\\"") + "\"}");
                }
            } catch (Exception e) {
                Log.e(TAG, "bridge error", e);
            }
        }).start();
    }
}

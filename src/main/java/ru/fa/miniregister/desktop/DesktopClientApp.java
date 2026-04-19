package ru.fa.miniregister.desktop;

import javax.swing.*;
import java.awt.*;
import java.net.URI;
import java.net.http.*;
import java.nio.charset.StandardCharsets;

public class DesktopClientApp {

    private final HttpClient http = HttpClient.newHttpClient();
    private final JTextArea out = new JTextArea(18, 80);

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new DesktopClientApp().show());
    }

    public void show() {
        JFrame frame = new JFrame("MiniRegister Desktop Client (Swing)");
        frame.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);

        JButton btnLoad = new JButton("GET /api/records");
        JButton btnCreate = new JButton("POST /api/records (sample)");

        btnLoad.addActionListener(e -> loadRecords());
        btnCreate.addActionListener(e -> createSample());

        JPanel top = new JPanel(new FlowLayout(FlowLayout.LEFT));
        top.add(btnLoad);
        top.add(btnCreate);

        out.setFont(new Font(Font.MONOSPACED, Font.PLAIN, 12));
        out.setLineWrap(true);
        out.setWrapStyleWord(true);

        frame.getContentPane().add(top, BorderLayout.NORTH);
        frame.getContentPane().add(new JScrollPane(out), BorderLayout.CENTER);

        frame.pack();
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);

        out.setText("1) Запустите сервер Spring Boot.\n2) Нажмите GET.\n");
    }

    private void loadRecords() {
        HttpRequest req = HttpRequest.newBuilder()
                .uri(URI.create("http://localhost:8080/api/records"))
                .GET()
                .build();

        http.sendAsync(req, HttpResponse.BodyHandlers.ofString(StandardCharsets.UTF_8))
                .thenAccept(resp -> SwingUtilities.invokeLater(() -> {
                    out.setText("HTTP " + resp.statusCode() + "\n" + resp.body());
                }))
                .exceptionally(ex -> {
                    SwingUtilities.invokeLater(() -> out.setText("ERROR: " + ex));
                    return null;
                });
    }

    private void createSample() {
        String json = """
                {
                  "title": "Обращение студента из Swing",
                  "description": "Создано кнопкой GUI",
                  "status": "NEW"
                }
                """;

        HttpRequest req = HttpRequest.newBuilder()
                .uri(URI.create("http://localhost:8080/api/records"))
                .header("Content-Type", "application/json")
                .POST(HttpRequest.BodyPublishers.ofString(json, StandardCharsets.UTF_8))
                .build();

        http.sendAsync(req, HttpResponse.BodyHandlers.ofString(StandardCharsets.UTF_8))
                .thenAccept(resp -> SwingUtilities.invokeLater(() -> {
                    out.setText("HTTP " + resp.statusCode() + "\n" + resp.body());
                }))
                .exceptionally(ex -> {
                    SwingUtilities.invokeLater(() -> out.setText("ERROR: " + ex));
                    return null;
                });
    }
}

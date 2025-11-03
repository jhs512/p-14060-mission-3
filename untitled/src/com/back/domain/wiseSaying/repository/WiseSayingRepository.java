package com.back.domain.wiseSaying.repository;

import com.back.domain.wiseSaying.entity.WiseSaying;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class WiseSayingRepository {
    private static final int MAXSIZE = 100;
    private WiseSaying[] wiseSayings;
    private int lastId;

    public WiseSayingRepository() {
        this.wiseSayings = new WiseSaying[MAXSIZE];
        this.lastId = getLastId();
        loadWiseSayings();
    }

    private void loadWiseSayings() {
        try {
            for (int i = 1; i <= lastId; i++) {
                String fileName = "./db/wiseSaying/" + i + ".json";
                File file = new File(fileName);
                if (file.exists()) {
                    wiseSayings[i - 1] = readJsonFile(fileName);
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private WiseSaying readJsonFile(String filePath) {
        try (BufferedReader reader = new BufferedReader(new FileReader(filePath))) {
            StringBuilder sb = new StringBuilder();
            String line;
            while ((line = reader.readLine()) != null) {
                sb.append(line.trim());
            }
            String json = sb.toString();
            return parseWiseSaying(json);
        } catch (IOException e) {
            System.out.println("에러 발생");
            e.printStackTrace();
            return null;
        }
    }

    private WiseSaying parseWiseSaying(String json) {
        WiseSaying wiseSaying = new WiseSaying();
        String idStr = json.split("\"id\"\\s*:\\s*")[1].split(",")[0].trim();
        wiseSaying.setId(Integer.parseInt(idStr));
        String contentStr = json.split("\"content\"\\s*:\\s*\"")[1].split("\"")[0];
        wiseSaying.setContent(contentStr);
        String authorStr = json.split("\"author\"\\s*:\\s*\"")[1].split("\"")[0];
        wiseSaying.setAuthor(authorStr);
        return wiseSaying;
    }

    public int getLastId() {
        try {
            File dir = new File("./db/wiseSaying");
            if (!dir.exists()) {
                dir.mkdirs();
            }

            try (BufferedReader reader = new BufferedReader(new FileReader("./db/wiseSaying/lastId.txt"))) {
                String line = reader.readLine();
                return Integer.parseInt(line);
            }
        } catch (Exception e) {
            e.getStackTrace();
            return 0;
        }
    }

    public void add(String content, String author) {
        int id = ++lastId;
        wiseSayings[id - 1] = new WiseSaying(id, content, author);
        saveLastId(id);
        saveToFile(id, wiseSayings[id - 1]);
    }

    private void saveLastId(int id) {
        try {
            File dir = new File("./db/wiseSaying");
            if (!dir.exists()) {
                dir.mkdirs();
            }

            try (OutputStream output = new FileOutputStream("./db/wiseSaying/lastId.txt")) {
                output.write(String.valueOf(id).getBytes());
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void saveToFile(int id, WiseSaying wiseSaying) {
        try {
            File dir = new File("./db/wiseSaying");
            if (!dir.exists()) {
                dir.mkdirs();
            }

            try (OutputStream output = new FileOutputStream("./db/wiseSaying/" + id + ".json")) {
                String outputString = "{\n\t\"id\" : " + id + ",\n\t\"content\":\"" + wiseSaying.getContent() + "\",\n\t\"author\":\"" + wiseSaying.getAuthor() + "\"\n}";
                output.write(outputString.getBytes());
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }


    public List<WiseSaying> findAll() {
        List<WiseSaying> result = new ArrayList<>();
        for (int i = lastId - 1; i >= 0; i--) {
            if (wiseSayings[i] != null) {
                result.add(wiseSayings[i]);
            }
        }
        return result;
    }

    public boolean delete(int id) {
        if (id >= 1 && wiseSayings[id - 1] != null) {
            wiseSayings[id - 1] = null;
            deleteFile(id);
            return true;
        }
        return false;
    }

    private void deleteFile(int id) {
        try {
            File file = new File("./db/wiseSaying/" + id + ".json");
            if (file.exists()) {
                file.delete();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public WiseSaying findById(int id) {
        if (id >= 1 && id <= lastId && wiseSayings[id - 1] != null) {
            return wiseSayings[id - 1];
        }
        return null;
    }

    public void update(int id, String content, String author) {
        if (wiseSayings[id - 1] != null) {
            wiseSayings[id - 1].setContent(content);
            wiseSayings[id - 1].setAuthor(author);
            saveToFile(id, wiseSayings[id - 1]);
        }
    }

    public void buildJson() {
        try {
            File dir = new File("./db/wiseSaying");
            if (!dir.exists()) {
                dir.mkdirs();
            }

            StringBuilder outputString = new StringBuilder("[");
            boolean first = true;

            try (OutputStream output = new FileOutputStream("./db/wiseSaying/data.json")) {
                for (int i = 1; i <= lastId; i++) {
                    if (wiseSayings[i - 1] != null) {
                        if (!first) {
                            outputString.append(",\n");
                        }
                        first = false;
                        int id = wiseSayings[i - 1].getId();
                        String content = wiseSayings[i - 1].getContent();
                        String author = wiseSayings[i - 1].getAuthor();
                        outputString.append("{\n\t\"id\" : ").append(id).append(",\n\t\"content\":\"").append(content).append("\",\n\t\"author\":\"").append(author).append("\"\n}");
                    }
                }
                outputString.append(']');
                output.write(outputString.toString().getBytes());
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

package com.back.domain.wiseSaying.controller;

import com.back.domain.wiseSaying.entity.WiseSaying;
import com.back.domain.wiseSaying.service.WiseSayingService;

import java.util.List;
import java.util.Scanner;

public class WiseSayingController {
    private Scanner scanner;
    private WiseSayingService wiseSayingService;

    public WiseSayingController(Scanner scanner) {
        this.scanner = scanner;
        this.wiseSayingService = new WiseSayingService();
    }

    public void write() {
        System.out.print("명언 : ");
        String content = scanner.nextLine();

        System.out.print("작가 : ");
        String author = scanner.nextLine();

        int number = wiseSayingService.write(content, author);
        System.out.println(number + "번 명언이 등록되었습니다.");
    }

    public void list() {
        List<WiseSaying> wiseSayings = wiseSayingService.list();
        for (WiseSaying wiseSaying : wiseSayings) {
            System.out.println(wiseSaying.getId() + " / " + wiseSaying.getAuthor() + " / " + wiseSaying.getContent());
        }
    }

    public void remove(String command) {
        String numbersOnly = command.replaceAll("[^0-9]", "");
        int id = Integer.parseInt(numbersOnly);

        if (wiseSayingService.remove(id)) {
            System.out.println(id + "번 명언이 삭제되었습니다");
        } else {
            System.out.println(id + "번 명언은 존재하지 않습니다");
        }
    }

    public void modify(String command) {
        String numbersOnly = command.replaceAll("[^0-9]", "");
        int id = Integer.parseInt(numbersOnly);

        WiseSaying wiseSaying = wiseSayingService.findById(id);
        if (wiseSaying != null) {
            System.out.println("명언(기존) " + wiseSaying.getContent());
            System.out.print("명언 : ");
            String content = scanner.nextLine();

            System.out.println("작가(기존) " + wiseSaying.getAuthor());
            System.out.print("작가 : ");
            String author = scanner.nextLine();

            wiseSayingService.modify(id, content, author);
        } else {
            System.out.println(id + "번 명언은 존재하지 않습니다");
        }
    }

    public void buildJson() {
        wiseSayingService.buildJson();
    }
}

package com.back.domain.wiseSaying.service;

import com.back.domain.wiseSaying.entity.WiseSaying;
import com.back.domain.wiseSaying.repository.WiseSayingRepository;

import java.util.List;

public class WiseSayingService {
    private WiseSayingRepository wiseSayingRepository;

    public WiseSayingService() {
        this.wiseSayingRepository = new WiseSayingRepository();
    }

    public int write(String content, String author) {
        wiseSayingRepository.add(content, author);
        return wiseSayingRepository.getLastId();
    }

    public List<WiseSaying> list() {
        return wiseSayingRepository.findAll();
    }

    public boolean remove(int id) {
        return wiseSayingRepository.delete(id);
    }

    public void modify(int id, String content, String author) {
        wiseSayingRepository.update(id, content, author);
    }

    public WiseSaying findById(int id) {
        return wiseSayingRepository.findById(id);
    }

    public void buildJson() {
        wiseSayingRepository.buildJson();
    }
}

package com.growthdummy.demo;

import java.util.List;
import java.util.Map;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/podcasts")
public class PodcastController {

    private final PodcastService service;

    public PodcastController(PodcastService service) {
        this.service = service;
    }

    @GetMapping
    public List<Podcast> list() {
        return service.findAll();
    }

    @PostMapping
    public Podcast create(@RequestBody Map<String, String> body) {
        String name = body.get("name");
        // potential NullPointerException if "name" is absent (smell)
        return service.create(name.trim());
    }
}

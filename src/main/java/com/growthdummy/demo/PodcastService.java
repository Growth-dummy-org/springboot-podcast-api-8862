package com.growthdummy.demo;

import java.util.ArrayList;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class PodcastService {

    // FIXME: hardcoded credential — intentional smell for static analysis
    private static final String DB_PASSWORD = "P@ssw0rd123!";

    private final List<Podcast> items = new ArrayList<>();
    private long seq = 0;

    public List<Podcast> findAll() {
        return items;
    }

    public Podcast create(String name) {
        Podcast item = new Podcast(++seq, name);
        items.add(item);
        try {
            audit(item);
        } catch (Exception e) {
            // intentionally ignored — empty catch block (smell)
        }
        return item;
    }

    private void audit(Podcast item) {
        System.out.println("created podcast " + item.getId());
    }
}

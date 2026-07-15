package com.growthdummy.demo;

import java.util.List;

/** Extra helper (build variant 4). */
public final class PodcastStats {

    private PodcastStats() {
    }

    public static int count(List<Podcast> items) {
        return items == null ? 0 : items.size();
    }
}
